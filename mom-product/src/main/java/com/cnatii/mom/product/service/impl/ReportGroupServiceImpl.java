package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.enums.product.ReportStatusEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.product.dto.add.ReportGroupAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupBatchModifyDto;
import com.cnatii.mom.common.product.dto.modify.ReportGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ReportGroupMapper;
import com.cnatii.mom.product.mapper.ReportRecordMapper;
import com.cnatii.mom.product.service.ReportGroupService;
import com.cnatii.mom.product.vo.output.ReportGroupAppGetVo;
import com.cnatii.mom.product.vo.output.ReportGroupGetVo;
import com.cnatii.mom.product.vo.output.ReportYieldGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 报工汇总表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Service
@Slf4j
public class ReportGroupServiceImpl implements ReportGroupService {

    @Resource
    private ReportGroupBiz groupBiz;
    @Resource
    private ReportRecordBiz recordBiz;
    @Resource
    private AccountUserClient userClient;
    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;
    @Resource
    private ModelBiz modelBiz;
    @Resource
    private DataWorkshopClient dataWorkshopClient;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private HangerLineClient lineClient;
    @Resource
    private ReportRecordCropBiz recordCropBiz;
    @Resource
    private AccountDeptClient accountDeptClient;

    @Override
    public PageInfo<ReportGroupViewDto> queryReportGroupPage(ReportGroupQueryDto queryReportGroupDto) {
        PageInfo<ReportGroupViewDto> pageInfo = groupBiz.queryReportGroupPage(queryReportGroupDto);
        if (Objects.isNull(pageInfo)) {
            return new PageInfo<>();
        }
        pageInfo.getList().forEach(i -> {
            i.setStatusName(ReportStatusEnum.getNameByCode(i.getStatus()));
            i.setBtnsStatus(i.getStatus());
        });
        return pageInfo;
    }

    @Override
    public List<ReportGroupViewDto> queryList(ReportGroupQueryDto queryReportGroupDto) {
        queryReportGroupDto.setStatus(ReportStatusEnum.CLASS_AUDIT.getCode());
        List<ReportGroup> groupList = groupBiz.queryList(queryReportGroupDto);
        if (Objects.isNull(groupList)) {
            return null;
        }
        List<ReportGroupViewDto> list = ReportGroupMapper.INSTANCE.entityList2ViewDtoList(groupList);
        list.forEach(i -> {
            i.setDifference(i.getAuditCount() - i.getReportCount());
            i.setStatusName(ReportStatusEnum.getNameByCode(i.getStatus()));
            i.setProcessName(i.getProcessLibName());
        });
        return list;
    }

    @Override
    public PageInfo<ReportGroupViewDto> queryPageByGroup(ReportGroupQueryDto queryReportGroupDto) {
        queryReportGroupDto.setStatus(ReportStatusEnum.CLASS_AUDIT.getCode());
        PageInfo<ReportGroupViewDto> pageInfo = groupBiz.queryReportGroupPageByGroup(queryReportGroupDto);
        return pageInfo;
    }

    @Override
    public Boolean updateStatusGroup(String productLineId, String reportDate) {
        // .eqProductLineId(productLineId)
        List<ReportGroup> list = groupBiz.queryList(ReportGroupQueryDto.builder().eqReportDate(reportDate)
                .status(ReportStatusEnum.CLASS_AUDIT.getCode()).build());
        if (CollectionUtil.isEmpty(list)) {
            return false;
        }
        return groupBiz.updateStatus(list.stream().map(ReportGroup::getId).toList(), ReportStatusEnum.AUDITED.getCode());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean updateStatus(ReportGroupQueryDto queryReportGroupVo) {

        List<ReportGroup> list = groupBiz.queryList(queryReportGroupVo.setStatus(ReportStatusEnum.GROUP_AUDIT.getCode()));
        if (CollectionUtil.isEmpty(list)) {
            return false;
        }
        List<String> auditedIdList = new ArrayList<>();
        List<String> classAuditIdList = new ArrayList<>();
        list.forEach(i -> {
            if (Objects.equals(i.getReportCount(), i.getAuditCount())) {
                auditedIdList.add(i.getId());
            } else {
                classAuditIdList.add(i.getId());
            }
        });
        Boolean flag = false;
        if (CollectionUtil.isNotEmpty(auditedIdList)) {
            flag = groupBiz.updateStatus(auditedIdList, ReportStatusEnum.AUDITED.getCode());

        }
        if (CollectionUtil.isNotEmpty(classAuditIdList)) {
            flag = groupBiz.updateStatus(classAuditIdList, ReportStatusEnum.CLASS_AUDIT.getCode());
        }
        return flag;
    }

    @Override
    public Boolean recordGroup(String date) {
        Long count = groupBiz.queryCount(ReportGroupQueryDto.builder().eqReportDate(date).reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode()).build());
        if (count > 0) {
            return false;
        }

        List<ReportRecord> recordList = recordBiz.groupByData(date, false);
        if (CollectionUtil.isEmpty(recordList)) {
            return false;
        }
        //获取所有的用户信息
        List<AccountUserViewDto> userViewDtoList = userClient.getAllInfo(recordList.stream().map(ReportRecord::getUserId).toList());
        Map<String, AccountUserViewDto> userViewDtoMap = userViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
        //获取所有的款式信息
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(recordList.stream().map(ReportRecord::getModelId).toList()).build());
        Map<String, Model> modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        //获取所有颜色信息
        List<ModelColourGroup> colourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .idList(recordList.stream().map(ReportRecord::getModelColourGroupId).toList()).build());
        Map<String, ModelColourGroup> colourGroupMap = colourGroupList.stream().collect(Collectors.toMap(ModelColourGroup::getId, Function.identity()));

        List<HangerLineViewDto> lineList = lineClient.queryList(HangerLineQueryDto.builder().idList(recordList.stream().map(ReportRecord::getProductLineId).toList()).build());
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, HangerLineViewDto::getLineName));

        List<ReportGroupAddDto> addDtoList = new ArrayList<>();
        recordList.forEach(i -> {
            addDtoList.add(this.buildReportGroupAddDto(i, date, userViewDtoMap.getOrDefault(i.getUserId(), new AccountUserViewDto()),
                    modelMap.getOrDefault(i.getModelId(), new Model()), colourGroupMap.getOrDefault(i.getModelColourGroupId(), new ModelColourGroup()), lineMap.get(i.getProductLineId())));
        });
        return groupBiz.batchAdd(addDtoList);
    }

    @Override
    public Boolean recordGroupCrop(String date) {
        Long count = groupBiz.queryCount(ReportGroupQueryDto.builder().eqReportDate(date).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).build());
        if (count > 0) {
            return false;
        }

        List<ReportRecordCrop> recordList = recordCropBiz.groupByData(date);
        if (CollectionUtil.isEmpty(recordList)) {
            return false;
        }
        //获取所有的用户信息
        List<AccountUserViewDto> userViewDtoList = userClient.getAllInfo(recordList.stream().map(ReportRecordCrop::getUserId).toList());
        Map<String, AccountUserViewDto> userViewDtoMap = userViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
        //获取所有的款式信息
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(recordList.stream().map(ReportRecordCrop::getModelId).toList()).build());
        Map<String, Model> modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        //获取所有颜色信息
        List<ModelColourGroup> colourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .idList(recordList.stream().map(ReportRecordCrop::getModelColourGroupId).toList()).build());
        Map<String, ModelColourGroup> colourGroupMap = colourGroupList.stream().collect(Collectors.toMap(ModelColourGroup::getId, Function.identity()));

        List<AccountDeptViewDto> deptList = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(recordList.stream().map(ReportRecordCrop::getDeptId).toList()).build());
        Map<String, String> lineMap = deptList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName));

        List<ReportGroupAddDto> addDtoList = new ArrayList<>();
        recordList.forEach(i -> {
            addDtoList.add(this.buildReportGroupAddDto(i, date, userViewDtoMap.getOrDefault(i.getUserId(), new AccountUserViewDto()),
                    modelMap.getOrDefault(i.getModelId(), new Model()), colourGroupMap.getOrDefault(i.getModelColourGroupId(), new ModelColourGroup()), lineMap.get(i.getDeptId())));
        });
        return groupBiz.batchAdd(addDtoList);

    }

    @Override
    public String queryCfId() {
        List<DataWorkshopViewDto> list = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().eqName("车缝").build());
        if (CollectionUtil.isNotEmpty(list)) {
            return list.get(0).getId();
        }
        return null;
    }

    @Override
    public List<ReportRecordViewDto> queryDetail(String id) {
        ReportGroup group = groupBiz.queryById(id);
        if (Objects.isNull(group)) {
            throw new ServiceException("报工汇总表不存在的id");
        }
        List<ReportRecordViewDto> viewDtoList;
        // 如果是吊挂的报工信息汇总则查 ReportRecord 表
        if (Objects.equals(group.getReportType(), InspectTypeEnum.HANGER_LINE_OUT.getCode())) {
            ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder().modelId(group.getModelId()).articleNo(group.getArticleNo())
                    .eqProcessLibId(group.getProcessLibId()).eqUserId(group.getUserId()).reportDate(group.getReportDate())
                    .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode()).productLineId(group.getProductLineId())
                    .build();
            List<ReportRecord> recordList = recordBiz.queryGroup(recordQueryDto);
            viewDtoList = ReportRecordMapper.INSTANCE.entityList2ViewDtoList(recordList);
        } else { // 如果是裁剪的报工信息汇总则查 ReportRecordCrop 表
            viewDtoList = new ArrayList<>();
            ReportRecordCropQueryDto recordQueryDto = ReportRecordCropQueryDto.builder().modelId(group.getModelId()).eqArticleNo(group.getArticleNo())
                    .eqProcessLibId(group.getProcessLibId()).eqUserId(group.getUserId()).reportDate(group.getReportDate())
                    .reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).deptId(group.getProductLineId())
                    .build();
            List<ReportRecordCrop> recordList = recordCropBiz.queryGroup(recordQueryDto);
            recordList.forEach(i -> {
                ReportRecordViewDto o = new ReportRecordViewDto();
                BeanUtils.copyProperties(i, o);
                viewDtoList.add(o);
            });
        }
        if (CollectionUtil.isNotEmpty(viewDtoList)) {
            Integer total = viewDtoList.stream().mapToInt(ReportRecordViewDto::getReportCount).sum();
            viewDtoList.forEach(i -> {
                i.setPrintNextIdStr(i.getPrintNextId() + "");
                i.setAuditCount(i.getReportCount());
            });
            ReportRecordViewDto dto = new ReportRecordViewDto();
            dto.setPrintNextIdStr("合计");
            dto.setReportCount(total);
            dto.setAuditCount(total);
            viewDtoList.add(dto);
        }
        return viewDtoList;
    }

    @Override
    public Boolean audit(ReportGroupModifyDto modifyDto) {
        String auditor = LoginHelper.getUserId();
        LocalDateTime now = LocalDateTime.now();
        String nickname = LoginHelper.getLoginUser().getNickname();
//        if (Objects.equals(modifyDto.getReportType(), InspectTypeEnum.CROP_LINE_OUT.getCode())) {
        ReportRecordCropQueryDto build = ReportRecordCropQueryDto.builder()
                .eqModelCode(modifyDto.getModelCode())
                .articleNo(modifyDto.getArticleNo())
                .eqColourDetails(modifyDto.getColourDetails())
                .eqWorkshopId(modifyDto.getWorkshopId())
                .eqProcessLibId(modifyDto.getProcessLibId())
                .processLibName(modifyDto.getProcessLibName())
                .userId(modifyDto.getUserId())
                .printNextId(modifyDto.getPrintNextId())
                .eqProductLineId(modifyDto.getProductLineId())
                .build();
        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(build);
        if (CollUtil.isNotEmpty(reportRecordCrops)) {
            List<ReportRecordCrop> modifyDtos = new ArrayList<>();
            reportRecordCrops.forEach(item -> modifyDtos.add(ReportRecordCrop.builder().id(item.getId()).auditCount(item.getReportCount()).auditTime(now).auditor(auditor).auditName(nickname).auditStatus(modifyDto.getStatus().intValue()).build()));
            recordCropBiz.updateBatchById(modifyDtos);
        }
//        } else {
//            ReportRecordQueryDto build = ReportRecordQueryDto.builder()
//                    .eqModelCode(modifyDto.getModelCode())
//                    .articleNo(modifyDto.getArticleNo())
//                    .eqColourDetails(modifyDto.getColourDetails())
//                    .workshopId(modifyDto.getWorkshopId())
//                    .eqProcessLibId(modifyDto.getProcessLibId())
//                    .processLibName(modifyDto.getProcessLibName())
//                    .userId(modifyDto.getUserId())
//                    .printNextId(modifyDto.getPrintNextId())
//                    .productLineId(modifyDto.getProductLineId())
//                    .build();
//            List<ReportRecord> reportRecords = recordBiz.queryList(build);
//            if (CollUtil.isNotEmpty(reportRecords)) {
//                List<ReportRecord> modifyDtos = new ArrayList<>();
//                reportRecords.forEach(item -> modifyDtos.add(ReportRecord.builder().id(item.getId()).auditCount(item.getReportCount()).auditTime(now).auditor(auditor).auditName(nickname).auditStatus(modifyDto.getStatus()).build()));
//                recordBiz.updateBatchById(modifyDtos);
//            }
//        }
        return true;
    }

    /**
     * @Description: 批量审核
     * @Date: 2024/7/18 11:11
     */
    @Override
    public Boolean auditBatch(ReportGroupBatchModifyDto batchModifyDto) {
        Byte status = batchModifyDto.getStatus();
        List<ReportGroupModifyDto> list = batchModifyDto.getList();
        String auditor = LoginHelper.getUserId();
        LocalDateTime now = LocalDateTime.now();
        String nickname = LoginHelper.getLoginUser().getNickname();
        for (ReportGroupModifyDto modifyDto : list) {
//            if (Objects.equals(modifyDto.getReportType(), InspectTypeEnum.CROP_LINE_OUT.getCode())) {
            ReportRecordCropQueryDto build = ReportRecordCropQueryDto.builder()
                    .eqModelCode(modifyDto.getModelCode())
                    .articleNo(modifyDto.getArticleNo())
                    .eqColourDetails(modifyDto.getColourDetails())
                    .workshopId(modifyDto.getWorkshopId())
                    .eqProcessLibId(modifyDto.getProcessLibId())
                    .userId(modifyDto.getUserId())
                    .printNextId(modifyDto.getPrintNextId())
                    .productLineId(modifyDto.getProductLineId())
                    .build();
            List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(build);
            if (CollUtil.isNotEmpty(reportRecordCrops)) {
                List<ReportRecordCrop> modifyDtos = new ArrayList<>();
                reportRecordCrops.forEach(item ->
                        modifyDtos.add(ReportRecordCrop.builder()
                                .id(item.getId())
                                .auditCount(item.getReportCount())
                                .auditTime(now)
                                .auditor(auditor)
                                .auditName(nickname)
                                .auditStatus(status == 0 ? YieldApproveStatus.INIT.getCode() : YieldApproveStatus.APPROVE.getCode())
                                .build()));
                recordCropBiz.updateBatchById(modifyDtos);
            }
//            } else {
//                ReportRecordQueryDto build = ReportRecordQueryDto.builder()
//                        .eqModelCode(modifyDto.getModelCode())
//                        .articleNo(modifyDto.getArticleNo())
//                        .eqColourDetails(modifyDto.getColourDetails())
//                        .workshopId(modifyDto.getWorkshopId())
//                        .eqProcessLibId(modifyDto.getProcessLibId())
//                        .userId(modifyDto.getUserId())
//                        .printNextId(modifyDto.getPrintNextId())
//                        .productLineId(modifyDto.getProductLineId())
//                        .build();
//                List<ReportRecord> reportRecords = recordBiz.queryList(build);
//                if (CollUtil.isNotEmpty(reportRecords)) {
//                    List<ReportRecord> modifyDtos = new ArrayList<>();
//                    reportRecords.forEach(item -> modifyDtos.add(ReportRecord.builder().id(item.getId()).auditCount(item.getReportCount()).auditTime(now).auditor(auditor).auditName(nickname).auditStatus(status).build()));
//                    recordBiz.updateBatchById(modifyDtos);
//                }
//            }
        }
        return true;
    }


    @Override
    public PageInfo<ReportGroupAppGetVo> queryPageForApp(ReportGroupQueryDto queryDto) {
        // 默认查询当前部门下的用户
        if (CommonStringUtils.isEmpty(queryDto.getProductLineId()) && CommonStringUtils.isEmpty(queryDto.getUserId())) {
            List<AccountUserViewDto> userList = accountUserClient.queryList(AccountUserQueryDto.builder().eqDeptId(LoginHelper.getDeptId()).build());
            if (CollectionUtil.isEmpty(userList)) {
                throw new ServiceException("当前部门下没有用户");
            }
            queryDto.setUserIdList(userList.stream().map(AccountUserViewDto::getId).toList());
        }
        queryDto.setStatus(ReportStatusEnum.AUDITED.getCode());
        PageInfo<ReportGroupViewDto> info = groupBiz.queryByGroupUser(queryDto);

        PageInfo<ReportGroupAppGetVo> result = new PageInfo<>();
        if (CollUtil.isEmpty(info.getList())) {
            return result;
        }
        BeanUtils.copyProperties(info, result);
        List<ReportGroupViewDto> list = info.getList();
        List<ReportGroupAppGetVo> voList = new ArrayList<>();
        list.forEach(i -> {
            ReportGroupQueryDto groupQueryDto = ReportGroupQueryDto.builder().userId(i.getUserId()).reportDate(i.getReportDate()).build();
            List<ReportGroup> recordViewDtoList = groupBiz.groupByModel(groupQueryDto);
            ReportGroupAppGetVo vo = ReportGroupAppGetVo.builder().workNo(i.getWorkNo()).userName(i.getUserName())
                    .totalCount(i.getReportCount()).reportRecordGetVoList(ReportGroupMapper.INSTANCE.entityList2VoList(recordViewDtoList))
                    .build();
            voList.add(vo);
        });
        result.setList(voList);
        return result;
    }

    @Override
    public List<ReportGroupViewDto> queryCfHttpList(ReportGroupQueryDto queryReportGroupDto) {
        List<ReportGroup> groupList = groupBiz.queryList(queryReportGroupDto);
        if (Objects.isNull(groupList)) {
            return null;
        }

        List<ReportGroupViewDto> list = ReportGroupMapper.INSTANCE.entityList2ViewDtoList(groupList);

        list.forEach(i -> {
            i.setDifference(i.getAuditCount() - i.getReportCount());
            i.setStatusName(ReportStatusEnum.getNameByCode(i.getStatus()));
            i.setProcessName(i.getProcessLibName());
        });

        return list;
    }


    @Override
    public void queryReportGroupPageExport(ReportGroupQueryDto queryReportGroupDto, HttpServletResponse response) {
        if (CommonStringUtils.isEmpty(queryReportGroupDto.getProductLineId()) || CollectionUtil.isEmpty(queryReportGroupDto.getWorkshopIdList())) {
            throw new CheckedException("产线 或 工段名称不能为空");
        }
        List<ReportGroup> list = groupBiz.queryList(queryReportGroupDto);
        if (CollUtil.isEmpty(list)) {
            throw new CheckedException("无数据，无法导出");
        }
        List<ReportGroupGetVo> resultList = ReportGroupMapper.INSTANCE.entityList2VoList(list);

        ExcelUtil.exportExcel(resultList, "ReportGroup", ReportGroupGetVo.class, response);

    }

    @Override
    public PageInfo<ReportGroupViewDto> queryReportAuditPage(ReportGroupQueryDto queryReportGroupDto) {
        PageInfo<ReportGroupViewDto> pageInfo = groupBiz.queryReportAuditPage(queryReportGroupDto);

//        PageInfo<ReportGroupViewDto> pageInfo = null;
        if (Objects.isNull(pageInfo)) {
            return new PageInfo<>();
        }
        List<HangerLineViewDto> lineList = lineClient.queryList(HangerLineQueryDto.builder().build());
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, HangerLineViewDto::getLineName));
        pageInfo.getList().forEach(i -> {
            // 前端要求给个唯一值
            i.setId(IdUtil.getSnowflakeNextIdStr());
            i.setLineName(lineMap.get(i.getProductLineId()));
            i.setStatusName(ReportStatusEnum.getNameByCode(i.getStatus()));
            i.setBtnsStatus(i.getStatus());
        });
        return pageInfo;
    }


    private ReportGroupAddDto buildReportGroupAddDto(ReportRecord i, String date, AccountUserViewDto userViewDto, Model model, ModelColourGroup colourGroup, String lineName) {
        ReportGroupAddDto dto = new ReportGroupAddDto();
        dto.setProcessLibCode(i.getProcessLibCode());
        dto.setProcessLibName(i.getProcessLibName());
        dto.setWorkshopId(i.getWorkshopId());
        dto.setWorkshopName(i.getWorkshopName());
        dto.setWorkshopCode(i.getWorkshopCode());
        dto.setTenantId(i.getTenantId());
        dto.setModelId(i.getModelId());
        dto.setModelCode(model.getModelCode());
        dto.setStyleClassifyId(model.getStyleClassifyId());
        dto.setStyleClassifyName(model.getStyleClassifyName());
        dto.setModelColourGroupId(i.getModelColourGroupId());
        dto.setColourDetails(colourGroup.getColourDetails());
        dto.setArticleNo(colourGroup.getColourArticleNo());
        dto.setProcessLibId(i.getProcessLibId());
        dto.setUserId(i.getUserId());
        dto.setWorkNo(userViewDto.getWorkNo());
        dto.setUserName(userViewDto.getName());
        dto.setProductLineId(i.getProductLineId());
        dto.setProductDeptId(i.getProductDeptId());
        dto.setReportCount(i.getReportCount());
        dto.setAuditCount(i.getReportCount());
        dto.setReportDate(date);
        dto.setLineName(lineName);
        dto.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode());
        LocalDate time = LocalDate.parse(date, DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD));
        //大于等于28的改到下个月账单
        if (time.getDayOfMonth() >= 28) {
            time = time.with(TemporalAdjusters.firstDayOfMonth());
            time = time.plusMonths(1);
            dto.setBillDate(time);
        } else {
            dto.setBillDate(time);
        }
        return dto;
    }

    private ReportGroupAddDto buildReportGroupAddDto(ReportRecordCrop i, String date, AccountUserViewDto userViewDto, Model model, ModelColourGroup colourGroup, String lineName) {
        ReportGroupAddDto dto = new ReportGroupAddDto();
        dto.setProcessLibCode(i.getProcessLibCode());
        dto.setProcessLibName(i.getProcessLibName());
        dto.setWorkshopId(i.getWorkshopId());
        dto.setWorkshopName(i.getWorkshopName());
        dto.setWorkshopCode(i.getWorkshopCode());
        dto.setTenantId(i.getTenantId());
        dto.setModelId(i.getModelId());
        dto.setModelCode(model.getModelCode());
        dto.setStyleClassifyId(model.getStyleClassifyId());
        dto.setStyleClassifyName(model.getStyleClassifyName());
        dto.setModelColourGroupId(i.getModelColourGroupId());
        dto.setColourDetails(colourGroup.getColourDetails());
        dto.setArticleNo(colourGroup.getColourArticleNo());
        dto.setProcessLibId(i.getProcessLibId());
        dto.setUserId(i.getUserId());
        dto.setWorkNo(userViewDto.getWorkNo());
        dto.setUserName(userViewDto.getName());
        dto.setReportCount(i.getReportCount());
        dto.setAuditCount(i.getReportCount());
        dto.setReportDate(date);
        dto.setProductLineId(i.getDeptId());
        dto.setProductDeptId(i.getDeptId());
        dto.setLineName(lineName);
        dto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        LocalDate time = LocalDate.parse(date, DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD));
        //大于等于28的改到下个月账单
        if (time.getDayOfMonth() >= 28) {
            time = time.with(TemporalAdjusters.firstDayOfMonth());
            time = time.plusMonths(1);
            dto.setBillDate(time);
        } else {
            dto.setBillDate(time);
        }
        return dto;
    }

}

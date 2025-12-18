package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.crop.client.*;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.*;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.entity.vo.ColumnsDTO;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.entity.vo.TableConfigDTO;
import com.cnatii.mom.common.enums.crop.CropPrintType;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.data.WorkshopPhaseEnum;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.hanger.ReportType;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.AnalysisStatus;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.client.*;
import com.cnatii.mom.common.hanger.dto.add.OutLineSumBatchModifyDto;
import com.cnatii.mom.common.hanger.dto.add.OutlineSumAddDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.dao.ReportRecordDao;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ReportRecordMapper;
import com.cnatii.mom.product.service.ModelColourGroupService;
import com.cnatii.mom.product.service.ReportRecordService;
import com.cnatii.mom.product.vo.input.*;
import com.cnatii.mom.product.vo.input.poi.EasyPoiReportRecordByPart;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.ReportRecordMoreQueryVoV2;
import com.cnatii.mom.product.vo.query.ReportRecordQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URLEncoder;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 报工记录表 服务实现类
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@RequiredArgsConstructor
@Service
@Slf4j
@Transactional(rollbackFor = Exception.class)
public class ReportRecordServiceImpl implements ReportRecordService {

    private final ReportRecordBiz recordBiz;
    private final ReportRecordCropBiz recordCropBiz;
    private final ReportGroupBiz groupBiz;
    private final CropPlanBiz cropPlanBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;
    private final ModelColourGroupService modelColourGroupService;
    private final ModelBiz modelBiz;
    private final ReportRecordDao dao;
    private final ModelAnalysisBiz modelAnalysisBiz;
    private final ModelAnalysisProcessBiz modelAnalysisProcessBiz;
    private final InstructFormCropSortBiz instructFormCropSortBiz;
    private final ModelDispatchHangerBiz dispatchHangerBiz;
    private final ReportGroupPrintBiz reportGroupPrintBiz;
    private final ModelWorkshopCourseBiz modelWorkshopCourseBiz;
    private final ModelPartBiz modelPartBiz;
    private final InstructSettingSortBiz instructSettingSortBiz;
    @Resource
    private DataWorkshopClient workshopClient;
    @Resource
    private RankClient rankClient;
    @Resource
    private RankProcessFlowClient rankProcessFlowClient;
    @Resource
    private InstructSpreaderDetailClient spreaderDetailClient;
    @Resource
    private DataWorkshopClient dataWorkshopClient;
    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    private HangerLineClient hangerLineClient;
    @Resource
    private HangerLineDeptClient hangerLineDeptClient;
    @Resource
    private DataProcessLibClient dataProcessLibClient;
    @Resource
    private InstructFormPrintClient instructFormPrintClient;
    @Resource
    private AccountDeptClient accountDeptClient;
    @Resource
    private AccountUserClient userClient;

    @Resource
    private YieldDayClient yieldDayClient;

    @Resource
    private OutlineSumClient outlineSumClient;

    @Resource
    private HangerDispatchClient hangerDispatchClient;

    @Resource
    private DispatchProcessClient dispatchProcessClient;

    @Resource
    private CropSupermarketClient cropSupermarketClient;

    @Resource
    private ModelBomBiz modelBomBiz;

    @Resource
    private InstructFormMarkerPropClient instructFormMarkerPropClient;

    @Resource
    private InstructCropBiz instructCropBiz;

    @Resource
    private InspectClient inspectClient;

    @Resource
    private MatingKittingProgressClient matingKittingProgressClient;

    @Resource
    private ModelAnalysisDispatchProcessBiz modelAnalysisDispatchProcessBiz;
    @Resource
    private ModelAnalysisDispatchBiz modelAnalysisDispatchBiz;

    @Resource
    private ModelAnalysisDispatchProcessPersonBiz modelAnalysisDispatchProcessPersonBiz;

    @Resource
    private ModelWorkSchemeBiz modelWorkSchemeBiz;

    @Override
    public List<MatingStatisticViewDto> matingStatistic(MatingStatisticQueryDto queryDto) {
        List<MatingStatisticViewDto> list = new ArrayList<>();

        List<ReportRecord> dataList = dao.selectList(new LambdaQueryWrapper<ReportRecord>()
                .eq(ReportRecord::getFinished, true)
                .gt(ReportRecord::getUpdateTime, queryDto.getStartCreateTime())
                .le(ReportRecord::getUpdateTime, queryDto.getEndCreateTime()));
        log.info("统计配套报工记录，报工记录条数{}", dataList.size());
        if (CollectionUtil.isEmpty(dataList)) {
            return list;
        }
        List<String> workshopIdList = dataList.stream()
                .map(ReportRecord::getWorkshopId)
                .collect(Collectors.toList());
        List<DataWorkshopViewDto> dataWorkshopViewDtos = workshopClient.queryList(DataWorkshopQueryDto.builder()
                .idList(workshopIdList).build());

        //按照裁剪单号分组，减少频繁查询
        Map<String, List<ReportRecord>> collect1 = dataList.stream().collect(Collectors.groupingBy(
                s -> s.getModelId() + "-" + s.getCropCode()));
        log.info("统计配套报工记录，裁剪单号条数{}", collect1.size());
        for (List<ReportRecord> value : collect1.values()) {
            CropPlan cropPlan = cropPlanBiz.queryByModel(ProductCropPlanQueryDto.builder()
                    .eqModelId(value.get(0).getModelId())
                    .cropCode(value.get(0).getCropCode())
                    .build());
            Map<String, List<ReportRecord>> collect = value.stream().collect(Collectors.groupingBy(
                    ReportRecord::getPrintId));
            //按照裁剪包分组，减少频繁查询
            for (String printId : collect.keySet()) {
                //查询包次信息
                List<InstructFormPrintViewDto> printViewDtos = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder()
                        .id(printId).build());
                if (CollectionUtil.isEmpty(printViewDtos)) {
                    log.warn("获取不到包次信息，跳过：{}", printId);
                    continue;
                }
                InstructFormPrintViewDto print = printViewDtos.get(0);
                for (ReportRecord data : collect.get(printId)) {
                    DataWorkshopViewDto dataWorkshopViewDto = dataWorkshopViewDtos.stream()
                            .filter(s -> s.getId().equals(data.getWorkshopId()))
                            .findFirst().orElse(null);
                    if (dataWorkshopViewDto == null) {
                        log.info("工段不存在：{}", data.getWorkshopName());
                        continue;
                    }
                    if (!WorkshopPhaseEnum.CUSTOM.getCode().equals(dataWorkshopViewDto.getWorkshopPhase())) {
                        log.info("工段不是配套，跳过：{}", data.getWorkshopName());
                        continue;
                    }
                    list.add(getMatingStatisticViewDto(data, print, cropPlan));
                }
            }
        }
        log.info("统计配套报工记录，配套详情条数{}", list.size());
        return list;
    }

    private MatingStatisticViewDto getMatingStatisticViewDto(ReportRecord data, InstructFormPrintViewDto print, CropPlan cropPlan) {
        MatingStatisticViewDto viewDto = MatingStatisticViewDto.builder()
                .modelCode(data.getModelCode())
                .modelId(data.getModelId())
                .instructFormCode(cropPlan.getInstructFormCode())
                .instructFormId(cropPlan.getInstructFormId())
                .workshopId(data.getWorkshopId())
                .workshopCode(data.getWorkshopCode())
                .workshopName(data.getWorkshopName())
                .printId(data.getPrintId())
                .number(print.getNumber())
                .nextId(print.getNextId())
                .articleNo(print.getArticleNo())
                .color(print.getColor())
                .size(print.getMeasures())
                .modelPartId(print.getModelPartId())
                .modelPartName(print.getModelPartName())
                .partCode(print.getPartCode())
                .tenantId(print.getTenantId())
                .processCode(data.getProcessLibCode())
                .processId(data.getProcessLibId())
                .processName(data.getProcessLibName())
                .build();
        viewDto.setTenantId(data.getTenantId());
        return viewDto;
    }


    @Override
    public List<ReportRecordViewDto> listByReportGroupId(String reportGroupId) {
        ReportGroup group = groupBiz.queryById(reportGroupId);
        if (Objects.isNull(group)) {
            return null;
        }
        List<ReportRecord> recordList = recordBiz.queryList(ReportRecordQueryDto.builder().eqModelId(group.getModelId())
                .eqModelColourGroupId(group.getModelColourGroupId()).eqProcessLibId(group.getProcessLibId()).eqUserId(group.getUserId())
                .productLineId(group.getProductLineId()).createTimeStr(group.getReportDate()).build());
        if (CollectionUtil.isEmpty(recordList)) {
            return null;
        }

        //取出工序的详细数据
//        List<DataProcessLibViewDto> processLibViewDtoList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder()
//                .processCodeList(list.stream().map(ReportRecordViewDto::getProcessLibCode).toList()).build());
//        if (CollUtil.isNotEmpty(processLibViewDtoList)) {
//            List<String> errorMsg = new ArrayList<>();
//            processLibViewDtoList.stream().collect(Collectors.groupingBy(DataProcessLibViewDto::getProcessCode)).forEach((tmpProcessCode, tmpList)->{
//                if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
//                    errorMsg.add(tmpProcessCode);
//                }
//            });
//            if (CollUtil.isNotEmpty(errorMsg)) {
//                throw new CheckedException("工序代码:" + String.join(",", errorMsg) + "重复，请处理过数据后重试");
//            }
//        }
//        Map<String, DataProcessLibViewDto> processLibMap = processLibViewDtoList.stream()
//                .collect(Collectors.toMap(DataProcessLibViewDto::getProcessCode, Function.identity()));
//        list.forEach(i -> i.setProcessName(processLibMap.getOrDefault(i.getProcessLibCode(), new DataProcessLibViewDto()).getProcessName()));
        return ReportRecordMapper.INSTANCE.entityList2ViewDtoList(recordList);
    }

    @Override
    public PageInfo<ReportRecordViewDto> queryReportRecordPage(ReportRecordQueryDto queryReportRecordDto) {
        if (CollUtil.isNotEmpty(queryReportRecordDto.getReportDateList())) {
            queryReportRecordDto.setStartReportDate(queryReportRecordDto.getReportDateList().get(0));
            queryReportRecordDto.setEndReportDate(queryReportRecordDto.getReportDateList().get(1));
            //因为reportDateList在条件中存在，会增加不必要的查询条件，因此这里查询要置空
            queryReportRecordDto.setReportDateList(null);
        }
        queryReportRecordDto.setSortColumn("+productLineId,+processLibId");
        PageInfo<ReportRecordViewDto> info = recordBiz.queryReportRecordPage(queryReportRecordDto);
        if (Objects.nonNull(info) && CollectionUtil.isNotEmpty(info.getList())) {
            List<ReportRecordViewDto> list = info.getList();
            List<String> lineIdList = list.stream().map(ReportRecordViewDto::getProductLineId).collect(Collectors.toList());
            // 处理线体名称
            List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
            Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, HangerLineViewDto::getLineName));
            for (ReportRecordViewDto i : list) {
                i.setProcessName(i.getProcessLibName());
                if (Objects.equals(i.getReportType(), InspectTypeEnum.HANGER_LINE_OUT.getCode())) {
                    i.setLineName(lineMap.getOrDefault(i.getProductLineId(), ""));
                }
            }
            info.setList(list);
        }
        return info;
    }

    /**
     * 同安查询报工记录
     *
     * @param queryReportRecordDto
     * @return
     */
    @Override
    public PageInfo<ReportRecordViewDto> taQueryReportPage(ReportRecordQueryDto queryReportRecordDto) {
        if (CollUtil.isNotEmpty(queryReportRecordDto.getReportDateList())) {
            queryReportRecordDto.setStartReportDate(queryReportRecordDto.getReportDateList().get(0));
            queryReportRecordDto.setEndReportDate(queryReportRecordDto.getReportDateList().get(1));
            //因为reportDateList在条件中存在，会增加不必要的查询条件，因此这里查询要置空
            queryReportRecordDto.setReportDateList(null);
        }
        queryReportRecordDto.setSortColumn("+productLineId,+processLibId");
        PageInfo<ReportRecordViewDto> info = recordBiz.queryReportRecordPage(queryReportRecordDto);
        if (Objects.nonNull(info) && CollectionUtil.isNotEmpty(info.getList())) {
            List<ReportRecordViewDto> list = info.getList();

            List<String> deptIdList = list.stream().map(ReportRecordViewDto::getProductDeptId).distinct().toList();
            List<AccountDeptViewDto> deptViewDtos = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
            Map<String, String> deptMap = deptViewDtos.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName));

            // 处理线体名称
            for (ReportRecordViewDto i : list) {
                i.setProcessName(i.getProcessLibName());
                i.setDeptName(deptMap.getOrDefault(i.getProductDeptId(), ""));

                i.setAuditStatusName(YieldApproveStatus.getNameByCode(i.getAuditStatus().intValue()));
                if (i.getAuditStatus().equals(YieldApproveStatus.END.getCode().byteValue())) {
                    i.setAuditStatusName("审核通过");
                }

                //待审核按钮状态设置 0-可操作，1-已审核不可操作
                i.setBtnsStatus(1);
                if (i.getAuditStatus().equals(YieldApproveStatus.SUBMIT.getCode().byteValue())) {
                    i.setBtnsStatus(0);
                }
            }


            info.setList(list);
        }
        return info;
    }

    /**
     * 取消报工
     *
     * @param recordModifyDto
     * @return
     */
    @Override
    public Boolean recordCancel(ReportRecordModifyDto recordModifyDto) {


        //查询
        ReportRecord reportRecord = recordBiz.queryById(recordModifyDto.getId());
        if (!reportRecord.getAuditStatus().equals(YieldApproveStatus.SUBMIT.getCode().byteValue())
                && !reportRecord.getAuditStatus().equals(YieldApproveStatus.REJECT.getCode().byteValue())) {
            throw new ServiceException("已审核通过不可取消");
        }
        return recordBiz.delete(recordModifyDto.getId());
    }

    /**
     * APP-车缝线外报工-报工提交二次校验
     *
     * @param vo
     * @return
     */
    @Override
    public ObjectNode hangerReportPrompt(ReportRecordBagPostVoV2 vo) {
        // 返回数据
        ObjectNode objectNode = JsonUtils.createJson();
        // 二次提示是否开启  ture：开启 false: 关闭
        objectNode.put("isPrompt", false);
        objectNode.put("messages", "");

        if (CollUtil.isEmpty(vo.getBagIdList())) {
            return objectNode;
        }
        String bagId = vo.getBagIdList().get(0);
        List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder()
                .id(bagId).build());
        if (CollUtil.isEmpty(printViewDtoList)) {
            return objectNode;
        }
        if (CollUtil.isEmpty(vo.getProcessInfoList())) {
            return objectNode;
        }
        List<String> processNameList = vo.getProcessInfoList().stream().map(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibName).distinct().toList();
        InstructFormPrintViewDto printViewDto = printViewDtoList.get(0);
        //查询当前顺序号下工序报工了多少数量
        ReportRecordQueryDto queryDto = ReportRecordQueryDto.builder()
                .modelId(printViewDto.getModelId())
                .articleNo(printViewDto.getArticleNo())
                .eqMeasures(printViewDto.getMeasures())
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode())
                .printNextId(printViewDto.getNextId())
                .userId(LoginHelper.getUserId()).build();
        queryDto.setSortColumn("-createTime");
        List<ReportRecord> reportRecords = recordBiz.queryList(queryDto);
        LinkedHashMap<LocalDateTime, List<ReportRecord>> reportTimeMap;
        if (CollUtil.isNotEmpty(reportRecords)) {
            reportTimeMap = reportRecords.stream().collect(Collectors.groupingBy(ReportRecord::getCreateTime, LinkedHashMap::new, Collectors.toList()));
            LocalDateTime firstKey;
            if (!reportTimeMap.isEmpty()) {
                firstKey = reportTimeMap.keySet().iterator().next();
                if (reportTimeMap.containsKey(firstKey)) {
                    List<ReportRecord> reportRecordList = reportTimeMap.get(firstKey);
                    List<String> reportProcessNameList = reportRecordList.stream().map(ReportRecord::getProcessLibName).distinct().toList();
                    if (!new HashSet<>(reportProcessNameList).containsAll(processNameList) || reportProcessNameList.size() != processNameList.size()) {
                        String messages = "该次报工数据与上次不一致，上次报工工序为:" + StringUtils.join(reportProcessNameList, ",");
                        objectNode.put("messages", messages);
                        objectNode.put("isPrompt", true);
                    }
                }
            }
        }
        return objectNode;
    }


    @Override
    public void exportReport(ReportRecordQueryDto queryVo, HttpServletResponse response) {
        List<ReportRecord> recordList = recordBiz.queryList(queryVo);
        if (CollUtil.isEmpty(recordList)) {
            throw new CheckedException("无数据，无法导出");
        }
        List<ReportRecordGetVo> list = ReportRecordMapper.INSTANCE.entityList2VoList(recordList);

        for (ReportRecordGetVo i : list) {
            i.setProcessName(i.getProcessLibName());
        }
        ExcelUtil.exportExcel(list, "ReportRecord", ReportRecordGetVo.class, response);
    }

    @Override
    public List<ReportRecordViewDto> listDetail(ReportRecordQueryDto queryReportRecordDto) {
        List<ReportRecord> recordList = recordBiz.queryList(queryReportRecordDto);
        if (CollectionUtil.isEmpty(recordList)) {
            return null;
        }
        List<ReportRecordViewDto> list = ReportRecordMapper.INSTANCE.entityList2ViewDtoList(recordList);
        list.forEach(i -> i.setProcessName(i.getProcessLibName()));
        return list;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean addFenBao(ReportRecordFenbaoPostVo vo) {

        // 床次检验 是否报工过
        List<ReportRecordFenbaoPostVo.CropBedInfo> cropBedInfoList = vo.getCropBedInfoList();
        List<InstructFormPrintViewDto> addPrintList = new ArrayList<>();
        List<String> spreaderDetailIdList = new ArrayList<>();
        cropBedInfoList.forEach(i -> {
            // 查询该床次是否没有提交过
            InstructSpreaderDetailQueryDto detailQueryDto = InstructSpreaderDetailQueryDto.builder()
                    .eqInstructFormId(i.getInstructFormId()).bedNum(i.getBedNum()).reportStatus(Boolean.FALSE).build();
            List<InstructSpreaderDetailViewDto> viewDtoList = spreaderDetailClient.queryList(detailQueryDto);
            if (CollectionUtil.isNotEmpty(viewDtoList)) {
                InstructSpreaderDetailViewDto detailViewDto = viewDtoList.iterator().next();
                spreaderDetailIdList.add(detailViewDto.getId());
                //查询该床次下的所有包次
                List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder()
                        .instructFormId(detailViewDto.getInstructFormId()).bedNumber(detailViewDto.getBedNum())
                        .nePrintType(CropPrintType.MAX.getValue()).build());
                if (CollectionUtil.isNotEmpty(printViewDtoList)) {
                    addPrintList.addAll(printViewDtoList);
                }
            }
        });

        if (CollectionUtil.isEmpty(addPrintList)) {
            throw new ServiceException("所有床次下没有包次");
        }

        DataProcessLibViewDto processLib = this.buildFenBaoProcessLib();
        List<ReportRecordAddDto> addReportRecordDtoList = addPrintList.stream().map(i -> this.buildReportRecordAddDto(processLib, i, InspectTypeEnum.FB.getCode(), null, null, null)).toList();
        //新增 裁剪床次报工记录表
        Boolean flag = recordBiz.batchAdd(addReportRecordDtoList);
        if (!flag) {
            throw new ServiceException("新增报工记录表失败");
        }
        flag = spreaderDetailClient.updateReportStatus(spreaderDetailIdList);
        if (!flag) {
            throw new ServiceException("更新拉布详情报工状态失败");
        }
        flag = instructFormPrintClient.updateReportStatus(addReportRecordDtoList.stream().map(ReportRecordAddDto::getPrintId).toList());
        if (!flag) {
            throw new ServiceException("更新菲票报工状态失败");
        }

        return flag;
    }

    @Override
    public Boolean addCrop(ReportRecordAddDto addReportRecordDto) {
        ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().
                eqModelId(addReportRecordDto.getModelId()).colourArticleNo(addReportRecordDto.getArticleNo()).build());
        Model model = modelBiz.queryById(addReportRecordDto.getModelId());
        addReportRecordDto.setModelCode(model.getModelCode());
        addReportRecordDto.setStyleClassifyId(model.getStyleClassifyId());
        addReportRecordDto.setStyleClassifyName(model.getStyleClassifyName());
        addReportRecordDto.setModelColourGroupId(modelColourGroup.getId());
        addReportRecordDto.setColourDetails(modelColourGroup.getColourDetails());
        addReportRecordDto.setArticleNo(modelColourGroup.getColourArticleNo());
        //todo 放入产线主键
        //dto.setProductLineId();
        return recordBiz.add(addReportRecordDto);
    }

    @Override
    public List<ReportRecordViewDto> queryListProcess(ReportRecordQueryDto queryReportRecordDto) {
        List<ReportRecordViewDto> list = new ArrayList<>();
        //如果有查询条件
        if (CommonStringUtils.isNotEmpty(queryReportRecordDto.getModelCode()) || CollectionUtil.isNotEmpty(queryReportRecordDto.getWorkshopIdList())) {
            List<ReportRecord> recordList = recordBiz.queryList(queryReportRecordDto);
            if (CollectionUtil.isEmpty(recordList)) {
                return new ArrayList<>();
            }
            Map<String, ReportRecord> recordMap = recordList.stream().collect(Collectors.toMap(ReportRecord::getProcessLibId, Function.identity(), (v1, v2) -> v2));
            recordMap.forEach((k, v) -> {
                ReportRecordViewDto dto = new ReportRecordViewDto();
                dto.setProcessLibId(v.getProcessLibId());
                dto.setProcessLibName(v.getProcessLibName());
                dto.setProcessLibCode(v.getProcessLibCode());
                list.add(dto);
            });
        } else {         //如果没有查询条件, 默认查所有的工序
            List<DataProcessLibViewDto> processLibViewDtoList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().build());
            if (CollectionUtil.isEmpty(processLibViewDtoList)) {
                return new ArrayList<>();
            }
            processLibViewDtoList.forEach(i -> {
                ReportRecordViewDto dto = new ReportRecordViewDto();
                dto.setProcessLibId(i.getId());
                dto.setProcessLibName(i.getProcessName());
                dto.setProcessLibCode(i.getProcessCode());
                list.add(dto);
            });

        }
        return list;
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean addBianHao(ReportRecordBagPostVoV2 vo) {
        if (CollectionUtil.isEmpty(vo.getBagIdList())) {
            throw new ServiceException("包id不能为空");
        }
        List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto
                .builder()
                .idList(vo.getBagIdList())
                .build());
        if (CollectionUtil.isEmpty(printViewDtoList)) {
            throw new ServiceException("不存在的包id");
        }
        printViewDtoList.forEach(i -> {
            if (Objects.equals(i.getPrintType(), CropPrintType.MAX.getValue())) {
                throw new ServiceException("不支持扫大包码进行报工");
            }
        });

        DataProcessLibViewDto processLibViewDto = this.buildBianHaoProcessLib();
        //如果recordList里有记录, 说明已经报过工了
        List<ReportRecord> recordList = recordBiz.queryList(ReportRecordQueryDto.builder()
                .printIdList(vo.getBagIdList())
                .workshopId(processLibViewDto.getWorkshop())
                .build());
        List<String> bagIdList = recordList.stream().map(ReportRecord::getPrintId).toList();
        List<ReportRecordAddDto> addReportRecordDtoList = printViewDtoList.stream()
                .filter(i -> !bagIdList.contains(i.getId()))
                .map(i -> this.buildReportRecordAddDto(processLibViewDto, i, InspectTypeEnum.BH.getCode(), null, null, null))
                .toList();
        if (CollectionUtil.isEmpty(addReportRecordDtoList)) {
            throw new ServiceException("这批包已经报过工了");
        }
        return recordBiz.batchAdd(addReportRecordDtoList);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean taAddBianHao(ReportRecordBianHaoPostVo vo) {

        if (CollUtil.isEmpty(vo.getBianHaoInfoList())) {
            throw new ServiceException("报工数据未传");
        }
        DataProcessLibViewDto processLibViewDto = this.buildBianHaoProcessLib();

        List<ReportRecordBianHaoPostVo.BianHaoInfoList> bianHaoInfoList = vo.getBianHaoInfoList();

        //过滤已报工数据
        List<String> bagUniqueList = new ArrayList<>();
        bianHaoInfoList.forEach(i -> {
            i.setBagUnique(i.getSuit() + "," + i.getCropInstructFormMarkerPropId() + "," + i.getBedNumber() + "," + i.getMeasures() + "," + i.getMeasuresSort());
            bagUniqueList.add(i.getBagUnique());
        });

        //如果recordList里有记录, 说明已经报过工了
        List<ReportRecord> recordList = recordBiz.queryList(ReportRecordQueryDto.builder().bagUniqueList(bagUniqueList)
                .workshopId(processLibViewDto.getWorkshop()).reportType(InspectTypeEnum.BH.getCode()).build());
        List<String> filterBagUniqueList = recordList.stream().map(ReportRecord::getBagUnique).toList();

        List<ReportRecordAddDto> recordAddDtos = new ArrayList<>();
        List<CropSupermarketAddDto> cropSupermarketAddDtos = new ArrayList<>();
        bianHaoInfoList.forEach(printViewDto -> {
            //校验已报工数据
            if (filterBagUniqueList.contains(printViewDto.getBagUnique())) {
                return;
            }


            List<String> articleNoList = Arrays.stream(printViewDto.getArticleNo().split("/")).toList();
            List<ModelColourGroup> modelColourGroupList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().
                    eqModelId(printViewDto.getModelId()).colourArticleNoList(articleNoList).build());
            Model model = modelBiz.queryById(printViewDto.getModelId());

            //报工数据
            ReportRecordAddDto dto = new ReportRecordAddDto();
            dto.setBedNumber(printViewDto.getBedNumber());
            dto.setPrintPartCode(printViewDto.getPartCode());
            dto.setPrintNumber(printViewDto.getNumber());
            String bagUnique = printViewDto.getSuit() + "," + printViewDto.getCropInstructFormMarkerPropId() + "," + printViewDto.getBedNumber() + "," + printViewDto.getMeasures() + "," + printViewDto.getMeasuresSort();
            dto.setBagUnique(bagUnique);
            dto.setProcessLibId(processLibViewDto.getId());
            dto.setProcessLibCode(processLibViewDto.getProcessCode());
            dto.setProcessLibName(processLibViewDto.getProcessName());
            dto.setWorkshopId(processLibViewDto.getWorkshop());
            dto.setWorkshopName(processLibViewDto.getWorkshopName());
            dto.setWorkshopCode(processLibViewDto.getWorkshopCode());
            dto.setModelId(printViewDto.getModelId());
            dto.setModelCode(model.getModelCode());
            dto.setStyleClassifyId(model.getStyleClassifyId());
            dto.setStyleClassifyName(model.getStyleClassifyName());
            dto.setModelColourGroupId(modelColourGroupList.stream().map(ModelColourGroup::getId).collect(Collectors.joining("/")));
            dto.setColourDetails(modelColourGroupList.stream().map(ModelColourGroup::getColourDetails).collect(Collectors.joining("/")));
            dto.setArticleNo(modelColourGroupList.stream().map(ModelColourGroup::getColourArticleNo).collect(Collectors.joining("/")));
            LoginUser loginUser = LoginHelper.getLoginUser();
            if( loginUser != null) {
                dto.setDeptId(loginUser.getDeptId());
                dto.setUserId(loginUser.getUserId());
                dto.setWorkNo(loginUser.getUsername());
                dto.setUserName(loginUser.getNickname());
            }

            dto.setMeasures(printViewDto.getMeasures());
            dto.setMeasuresSort(printViewDto.getMeasuresSort());
            //报工数量
            dto.setReportCount(printViewDto.getNumber());
            dto.setReportDate(CommonDateUtils.getDate());
            dto.setFinished((byte) 1);
            dto.setReportType(InspectTypeEnum.BH.getCode());
            //裁剪指令单
            dto.setInstructFormMarkerPropId(printViewDto.getCropInstructFormMarkerPropId());
            dto.setProductInstructCropId(printViewDto.getProductInstructCropId());
            dto.setSuit(printViewDto.getSuit());
            recordAddDtos.add(dto);

            //裁片入库(同步裁片入库)
            CropSupermarketAddDto supermarketAddDto = CropSupermarketAddDto.builder().build();
            supermarketAddDto.setModelId(printViewDto.getModelId());
            supermarketAddDto.setPartCode(printViewDto.getPartCode());
            supermarketAddDto.setBedNumber(printViewDto.getBedNumber());
            supermarketAddDto.setMeasures(printViewDto.getMeasures());
            supermarketAddDto.setMeasuresSort(printViewDto.getMeasuresSort());
            supermarketAddDto.setCropInstructFormBedId(printViewDto.getCropInstructFormBedId());
            supermarketAddDto.setCropInstructFormMarkerPropId(printViewDto.getCropInstructFormMarkerPropId());
            cropSupermarketAddDtos.add(supermarketAddDto);
        });
        if (CollectionUtil.isEmpty(recordAddDtos)) {
            throw new ServiceException("这批包已经报过工了");
        }

        Boolean addReportFlag = recordBiz.batchAdd(recordAddDtos);


        handleSyncMatingKittingProgress(recordAddDtos);

        //todo 待定，裁片入库维度暂时不清楚
        Boolean addSupermarketFlag = cropSupermarketClient.batchAddStore(cropSupermarketAddDtos);

        return addReportFlag && addSupermarketFlag;
    }

    private void handleSyncMatingKittingProgress(List<ReportRecordAddDto> recordAddDtos) {

        //对应款号、季度、货号、国家、尺码  + 裁剪指令单  的所有部件编号报工数最小值
        //报工能拿到的数据

        //1、根据保存编号获取 对应的款、货号、尺码 、套装
        //2、查询bom
        //3、查询裁剪任务
        //4、查询裁剪任务对应的裁剪指令单

        //多色合裁的时候(菲票货号可能会存在 货号1/货号2 这种情况，需要拆分一下做统计处理)
        recordAddDtos = recordAddDtos.stream().map(m -> {
            List<ReportRecordAddDto> recordAddList = new ArrayList<>();
            String[] articleNoList = m.getArticleNo().split("/");
            for (String articleNo : articleNoList) {
                ReportRecordAddDto recordAdd = BeanUtil.copyProperties(m, ReportRecordAddDto.class);
                recordAdd.setArticleNo(articleNo);
                recordAddList.add(recordAdd);
            }
            return recordAddList;
        }).flatMap(Collection::stream).toList();


        //修改数据
        List<MatingKittingProgressModifyDto> progressModifyDtos = new ArrayList<>();
        //按照裁剪指令单设置
        Map<String, List<ReportRecordAddDto>> cropIdGroup = recordAddDtos.stream().collect(Collectors.groupingBy(ReportRecordAddDto::getProductInstructCropId));
        cropIdGroup.forEach((cropId, recordAddDtoList) -> {
            //按照货号分组
            Map<String, List<ReportRecordAddDto>> articleNoGroup = recordAddDtoList.stream().collect(Collectors.groupingBy(ReportRecordAddDto::getArticleNo));
            articleNoGroup.forEach((articleNo, articleNoRecordAddDtoList) -> {
                //查询裁剪任务的指令单数据
                InstructCrop instructCrop = instructCropBiz.queryById(cropId);
                //查询款式货号对应套装的bom布种
                ModelBomQueryDto bomQueryDto = ModelBomQueryDto.builder()
                        .modelId(articleNoRecordAddDtoList.get(0).getModelId())
                        .articleNo(articleNo)
                        .build();
                if (StrUtil.isNotBlank(instructCrop.getSuit())){
                    bomQueryDto.setSuitType(instructCrop.getSuit());
                }
                List<ModelBom> bomViewDtoList = modelBomBiz.queryList(bomQueryDto);
                //过滤全部bom(这里不需要判空，能走到这一步说明肯定是有bom的)
                List<String> partCodeList = bomViewDtoList.stream().filter(f -> StrUtil.isNotBlank(f.getPartCode())
                        &&  (f.getKittingSettingStatus() == null || f.getKittingSettingStatus()))
                        .map(ModelBom::getPartCode).distinct().toList();

                //查询裁剪指令单的编号报工数据
                ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder()
                        .productInstructCropId(cropId)
                        .measuresList(articleNoRecordAddDtoList.stream().map(ReportRecordAddDto::getMeasures).toList())
                        .reportType(articleNoRecordAddDtoList.get(0).getReportType())
                        .articleNo(articleNo)
                        .build();
                List<ReportRecord> reportRecords = recordBiz.queryList(recordQueryDto);

                Map<String, Map<String, Integer>> sizeAndPartCodeAndNumMap = reportRecords.stream()
                        .collect(Collectors.groupingBy(ReportRecord::getMeasures, Collectors.groupingBy(ReportRecord::getPrintPartCode, Collectors.summingInt(ReportRecord::getReportCount))));

                //遍历对应尺码已报工数据
                sizeAndPartCodeAndNumMap.forEach((size, partCodeAndNumMap) -> {
                    Set<String> partCodeSet = partCodeAndNumMap.keySet();
                    //如果全部布种都有确认裁剪，查询最小布种完整数量
                    if (partCodeSet.containsAll(partCodeList)) {
                        int minNum = partCodeAndNumMap.values().stream().min(Integer::compareTo).orElse(0);
                        if (minNum > 0) {
                            MatingKittingProgressModifyDto progressModifyDto = MatingKittingProgressModifyDto
                                    .builder()
                                    .productInstructCropId(instructCrop.getId())
                                    .productInstructCropCode(instructCrop.getInstructCropCode())
                                    .articleNo(articleNo)
                                    .modelId(instructCrop.getModelId())
                                    .measures(size)
                                    .bianhaoReportNum(minNum)
                                    .build();
                            progressModifyDtos.add(progressModifyDto);
                        }
                    }
                });
            });
        });
        //批量修改编号报工数据
        if (CollUtil.isNotEmpty(progressModifyDtos)) {
            matingKittingProgressClient.batchModifyNum(progressModifyDtos);
        }
    }


    /**
     * 同步线外任务报工
     *
     * @param localDate
     * @return
     */
    @Override
    public Boolean reportRecordAddSummary(LocalDate localDate) {
//        //按照时间查询为统计汇总的报表
//        List<ReportRecord> reportRecords = recordBiz.queryList(ReportRecordQueryDto.builder().reportDate(localDate.toString()).summaryStatus(Boolean.FALSE).build());
//        if (CollUtil.isEmpty(reportRecords)){
//            log.warn("未查询到线外产量上报");
//            return false;
//        }
//
//        List<YieldApproveAddDto> approveAddDtos = new ArrayList<>();
//        //根据 款号 + 货号 + 用户 + 工序分组
//        Map<String, List<ReportRecord>> summaryGroupMap = reportRecords.stream().collect(Collectors.groupingBy(f -> f.getModelCode() + "-" + f.getArticleNo() + "-" + f.getUserId() + "-" + f.getProcessLibId()));
//        for (Map.Entry<String, List<ReportRecord>> summaryMap : summaryGroupMap.entrySet()) {
//            List<ReportRecord> reportRecordList = summaryMap.getValue();
//            //报工数量 汇总统计
//            int dayNumSum = reportRecordList.stream().mapToInt(ReportRecord::getReportCount).sum();
//            ReportRecord reportRecord = reportRecordList.get(0);
//
//            YieldApproveAddDto approveAddDto = YieldApproveAddDto.builder().build();
//            //当日总量
//            approveAddDto.setDayNum(dayNumSum);
//            approveAddDto.setModelId(reportRecord.getModelId());
//            approveAddDto.setModelCode(reportRecord.getModelCode());
//            approveAddDto.setArticleNo(reportRecord.getArticleNo());
//            approveAddDto.setColor(reportRecord.getColourDetails());
//            approveAddDto.setProcessLibId(reportRecord.getProcessLibId());
//            approveAddDto.setProcessLibCode(reportRecord.getProcessLibCode());
//            approveAddDto.setProcessLibName(reportRecord.getProcessLibName());
//            //产线--> 空数据
//            approveAddDto.setLineId(reportRecord.getProductLineId());
////            approveAddDto.setLineCode(reportRecord.getLineCode());
////            approveAddDto.setLineName(yieldDayViewDto.getLineName());
//            approveAddDto.setUserId(reportRecord.getUserId());
//            approveAddDto.setUserName(reportRecord.getUserName());
//            //工号
//            approveAddDto.setUserWorkCode(reportRecord.getWorkNo());
//            //报工日期使用传过来的时间
//            approveAddDto.setPresentDate(localDate);
//            //状态默认未审核
//            approveAddDto.setApproveStatus(YieldApproveStatus.INIT.getCode());
//            //租户
//            approveAddDto.setTenantId(reportRecord.getTenantId());
//            //报工类型-->线内报工
//            approveAddDto.setReportType(YieldApproveReportType.OFF_LINE.getCode());
//
//            approveAddDtos.add(approveAddDto);
//
//        }
//
//
//        //批量插入吊挂产量上报表数据
//        Boolean batchAddBoolean = yieldApproveClient.batchAdd(approveAddDtos);
//
//        if (batchAddBoolean){
//            //批量更新已经汇总过的数据
//            reportRecords.forEach(f -> {
//                //已经汇总过的数据
//                f.setSummaryStatus(Boolean.TRUE);
//            });
//            //修改以汇总的数据
//            recordBiz.updateBatchById(reportRecords);
//        }
//

        return false;
    }

    /**
     * 车缝线外报工提交
     *
     * @param vo vo
     * @return {@link Boolean }
     */
    @Override
    public Boolean hangerReportAdd(ReportRecordBagPostVoV2 vo) {
        if (CommonStringUtils.isEmpty(vo.getLineId()) && CommonStringUtils.isEmpty(vo.getDeptId())) {
            throw new ServiceException("产线id和部门ID不能都是空");
        }
        String bagId = vo.getBagIdList().get(0);
        List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder()
                .id(bagId).build());
        InstructFormPrintViewDto printViewDto = checkGetInstructFormPrintViewDto(vo, printViewDtoList);
        //获取报工人
        LoginUser user = LoginHelper.getLoginUser();
        //获取当前提交的工序的键值对
        Map<String, List<ReportRecordBagPostVoV2.ProcessInfo>> submitProcessMap = vo.getProcessInfoList().stream()
                .collect(Collectors.groupingBy(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibCode));
        //查询当前可报工的总数
        int maxReportCount = getSumPrintNumber(printViewDto);
        //查询当前顺序号下工序报工了多少数量
        List<ReportRecord> reportRecords = recordBiz.queryCountByProcessCode(ReportRecordQueryDto.builder()
                .modelId(printViewDto.getModelId())
                .articleNo(printViewDto.getArticleNo())
                .eqMeasures(printViewDto.getMeasures())
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode())
                .printNextId(printViewDto.getNextId()).build());
        Map<String, List<ReportRecord>> alreadyReportMap = new HashMap<>();
        List<String> errorMsg = new ArrayList<>();
        if (CollUtil.isNotEmpty(reportRecords)) {
            alreadyReportMap = reportRecords.stream().collect(Collectors.groupingBy(ReportRecord::getProcessLibCode));
        }
        //校验报工数量是否上限
        Map<String, List<ReportRecord>> finalAlreadyReportMap = alreadyReportMap;
        int finalMaxReportCount = maxReportCount;
        checkReportCount(submitProcessMap, errorMsg, finalAlreadyReportMap, finalMaxReportCount);
        // 1. query the bag already reported process and count
        List<ReportRecord> recordList = recordBiz.queryCountByProcessCode(ReportRecordQueryDto.builder()
                .printId(printViewDto.getId())
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode()).build());
        List<String> doneProcessIdList = new ArrayList<>();
        int finalMaxReportCount1 = maxReportCount;
        recordList.stream().collect(Collectors.groupingBy(ReportRecord::getProcessLibCode)).forEach((processCode, alreadyList) -> {
            int reportCount = alreadyList.stream().mapToInt(ReportRecord::getReportCount).sum();
            if (reportCount >= finalMaxReportCount1) {
                doneProcessIdList.add(processCode);
            }
        });
        //工序代码重复校验
        checkRepeat(vo);
        // 2. step1 data compare with this user submit process
        Map<String, ReportRecordBagPostVoV2.ProcessInfo> processInfoMap = vo.getProcessInfoList().stream()
                .collect(Collectors.toMap(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibCode, Function.identity(), (v1, v2) -> v2));
        //取出工序的详细数据
        Map<String, DataProcessLibViewDto> map = getStringDataProcessLibViewDtoMap(processInfoMap.keySet());
        // build ReportRecordAddDto
        List<ReportRecordAddDto> addReportRecordDtoList = new ArrayList<>();
        DataWorkshopViewDto workshopViewDto = workshopClient.queryByCode(WorkshopCodeEnum.DG.getCode());
        if (Objects.isNull(workshopViewDto)) {
            throw new ServiceException("未查询到吊挂工段");
        }
        processInfoMap.forEach((k, v) -> {
            DataProcessLibViewDto dto = map.getOrDefault(k, new DataProcessLibViewDto());
            dto.setWorkshop(workshopViewDto.getId());
            dto.setWorkshopName(workshopViewDto.getName());
            dto.setWorkshopCode(workshopViewDto.getCode());
            // 没有报工的工序
            if (!doneProcessIdList.contains(k)) {
                addReportRecordDtoList.add(this.buildReportRecordAddDto(dto, printViewDto, InspectTypeEnum.HANGER_LINE_OUT.getCode(), vo.getLineId(), vo.getDeptId(), v));
            }
        });
        if (CollectionUtil.isEmpty(addReportRecordDtoList)) {
            throw new ServiceException("没有可报工的工序");
        }
        recordBiz.batchAdd(addReportRecordDtoList);
        //写入报工数据
        return true;
    }

    private static InstructFormPrintViewDto checkGetInstructFormPrintViewDto(ReportRecordBagPostVoV2 vo, List<InstructFormPrintViewDto> printViewDtoList) {
        if (CollectionUtil.isEmpty(vo.getProcessInfoList())) {
            throw new ServiceException("工序信息列表没有数据，请检查提交的参数");
        }
        if (CollectionUtil.isEmpty(printViewDtoList)) {
            throw new ServiceException("不存在的包id");
        }
        InstructFormPrintViewDto printViewDto = printViewDtoList.get(0);
        // 报工检验
        if (Objects.equals(printViewDto.getPrintType(), CropPrintType.MAX.getValue())) {
            throw new ServiceException("吊挂报工不支持扫大包码");
        }
        return printViewDto;
    }


    /**
     * 车缝线外报工提交
     *
     * @param vo vo
     * @return {@link Boolean }
     */
    @Override
    public Boolean hangerDispatchReportAdd(ReportRecordBagPostVoV3 vo) {

        if (StrUtil.isBlank(vo.getDispatchId())) {
            throw new ServiceException("派工主数据必填:dispatchId");
        }
        if (CollectionUtil.isEmpty(vo.getProcessInfoList())) {
            throw new ServiceException("工序信息列表没有数据，请检查提交的参数");
        }


        //获取当前提交的工序的键值对
        Map<String, ReportRecordBagPostVoV3.ProcessInfo> processInfoMap = vo.getProcessInfoList().stream()
                .collect(Collectors.toMap(ReportRecordBagPostVoV3.ProcessInfo::getProcessLibCode, Function.identity(), (v1, v2) -> v2));


        //获取该工序最大报工数量
        List<MatingKittingProgressViewDto> progressViewDtos = matingKittingProgressClient.queryList(MatingKittingProgressQueryDto.builder().modelId(vo.getModelId()).articleNo(vo.getArticleNo()).build());
        if (CollUtil.isEmpty(progressViewDtos)) {
            throw new ServiceException("查询不到已配套数据");
        }
        //配套总数(齐套 + 配套交接数量)
        int kittingNumSum = progressViewDtos.stream().mapToInt(m -> {
            if (m.getKittingNum() == null) {
                m.setKittingNum(0);
            }
            if (m.getKittingDeliverNum() == null) {
                m.setKittingDeliverNum(0);
            }
            return m.getKittingNum() + m.getKittingDeliverNum();
        }).sum();

        List<String> processIdList = processInfoMap.values().stream().map(ReportRecordBagPostVoV3.ProcessInfo::getProcessLibId).toList();
        //获取该工序已报工数量
        List<ReportRecord> reportRecords = recordBiz.queryList(ReportRecordQueryDto.builder()
                .modelId(vo.getModelId()).articleNo(vo.getArticleNo())
                .processLibIdList(processIdList)
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode()).build());
        //获取该工序已报工数量
        Map<String, Integer> alreadyReportMap = new HashMap<>();
        if (CollUtil.isNotEmpty(reportRecords)) {
            Map<String, Integer> map = reportRecords.stream().collect(Collectors.groupingBy(ReportRecord::getProcessLibCode, Collectors.summingInt(ReportRecord::getReportCount)));
            alreadyReportMap.putAll(map);
        }

        //取出工序的详细数据
        Map<String, DataProcessLibViewDto> map = getStringDataProcessLibViewDtoMap(processInfoMap.keySet());
        // build ReportRecordAddDto
        List<ReportRecordAddDto> addReportRecordDtoList = new ArrayList<>();
        DataWorkshopViewDto workshopViewDto = workshopClient.queryByCode(WorkshopCodeEnum.CF.getCode());
        if (Objects.isNull(workshopViewDto)) {
            throw new ServiceException("未查询到车缝工段");
        }
        processInfoMap.forEach((k, v) -> {
            if (alreadyReportMap.getOrDefault(v.getProcessLibCode(), 0) + v.getNumber() > kittingNumSum) {
                throw new ServiceException("工序:" + v.getProcessLibName() + ",当前报工:" + v.getNumber() + ",历史报工:" + alreadyReportMap.getOrDefault(v.getProcessLibCode(), 0) + ",大于总可报工:" + kittingNumSum);
            }

            DataProcessLibViewDto processLibViewDto = map.getOrDefault(k, new DataProcessLibViewDto());
            processLibViewDto.setWorkshop(workshopViewDto.getId());
            processLibViewDto.setWorkshopName(workshopViewDto.getName());
            processLibViewDto.setWorkshopCode(workshopViewDto.getCode());


            ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().
                    eqModelId(vo.getModelId()).colourArticleNo(vo.getArticleNo()).build());
            Model model = modelBiz.queryById(vo.getModelId());
            ReportRecordAddDto dto = new ReportRecordAddDto();
            //款 + 货号 + 工序code
            String bagUnique = vo.getModelId() + "," + vo.getArticleNo() + "," + processLibViewDto.getProcessCode();
            dto.setBagUnique(bagUnique);
            dto.setProcessLibId(v.getProcessLibId());
            dto.setProcessLibCode(v.getProcessLibCode());
            dto.setProcessLibName(v.getProcessLibName());
            dto.setWorkshopId(processLibViewDto.getWorkshop());
            dto.setWorkshopName(processLibViewDto.getWorkshopName());
            dto.setWorkshopCode(processLibViewDto.getWorkshopCode());
            dto.setModelId(vo.getModelId());
            dto.setModelCode(model.getModelCode());
            dto.setStyleClassifyId(model.getStyleClassifyId());
            dto.setStyleClassifyName(model.getStyleClassifyName());
            dto.setModelColourGroupId(modelColourGroup.getId());
            dto.setColourDetails(modelColourGroup.getColourDetails());
            dto.setArticleNo(modelColourGroup.getColourArticleNo());
            LoginUser loginUser = LoginHelper.getLoginUser();
            assert loginUser != null;
            dto.setDeptId(loginUser.getDeptId());
            dto.setUserId(loginUser.getUserId());
            dto.setWorkNo(loginUser.getUsername());
            dto.setUserName(loginUser.getNickname());
            dto.setReportCount(v.getNumber());
            dto.setReportDate(CommonDateUtils.getDate());
            dto.setFinished((byte) 1);
            dto.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode());
            dto.setAuditStatus(YieldApproveStatus.SUBMIT.getCode().byteValue());
            // 放入产线主键
//            dto.setProductLineId(vo.);
            dto.setProductDeptId(vo.getDeptId());
            //任务id替代派工id
            dto.setInstructFormId(vo.getDispatchId());
//            dto.setItemColour(printViewDto.getItemColour());
            addReportRecordDtoList.add(dto);
        });

        if (CollectionUtil.isEmpty(addReportRecordDtoList)) {
            throw new ServiceException("没有可报工的工序");
        }

        //写入报工数据
        return recordBiz.batchAdd(addReportRecordDtoList);
    }

    private Map<String, DataProcessLibViewDto> getStringDataProcessLibViewDtoMap(Set<String> processCodeSet) {
        List<DataProcessLibViewDto> processLibViewDtoList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder()
                .processCodeList(processCodeSet.stream().toList()).build());
        if (CollUtil.isEmpty(processLibViewDtoList)) {
            throw new ServiceException("临时工序库未找到工序");
        }
        if (processCodeSet.size() != processLibViewDtoList.size()) {
            List<String> processCodeList = processCodeSet.stream().toList();
            List<String> existProcessCodeList = processLibViewDtoList.stream().map(DataProcessLibViewDto::getProcessCode).toList();
            List<String> notExistProcessCodeList = processCodeList.stream().filter(i -> !existProcessCodeList.contains(i)).toList();
            if (CollUtil.isNotEmpty(notExistProcessCodeList)) {
                throw new ServiceException("工序库中不存在工序代码：" + String.join(",", notExistProcessCodeList));
            }
        }
        List<String> checkProcessCodeErrorMsg = new ArrayList<>();
        processLibViewDtoList.stream().collect(Collectors.groupingBy(DataProcessLibViewDto::getProcessCode)).forEach((tmpProcessCode, tmpList) -> {
            if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                checkProcessCodeErrorMsg.add(tmpProcessCode);
            }
        });
        if (CollUtil.isNotEmpty(checkProcessCodeErrorMsg)) {
            throw new CheckedException("临时工序库，工序代码:" + String.join(",", checkProcessCodeErrorMsg) + "重复,请查验");
        }
        Map<String, DataProcessLibViewDto> map = processLibViewDtoList.stream().collect(Collectors.toMap(DataProcessLibViewDto::getProcessCode, Function.identity()));
        return map;
    }

    private static OutlineSumAddDto initOutLineSumDto(List<ReportRecordAddDto> tmpList, InstructFormPrintViewDto printViewDto, LoginUser user) {
        OutlineSumAddDto tmpAdd = new OutlineSumAddDto();
        tmpAdd.setModelId(printViewDto.getModelId());
        tmpAdd.setModelCode(printViewDto.getModelCode());
        tmpAdd.setArticleNo(printViewDto.getArticleNo());
        tmpAdd.setColor(printViewDto.getColor());
        if (DefaultProcess.FOOTAGE.getCode().equals(tmpList.get(0).getProcessLibCode())) {
            tmpAdd.setReportType(ReportType.SINGLE.getCode());
        } else {
            tmpAdd.setReportType(ReportType.PACKAGE.getCode());
        }
        tmpAdd.setPrintNextId(printViewDto.getNextId());
        tmpAdd.setMeasures(printViewDto.getMeasures());
        tmpAdd.setWorkshopId(tmpList.get(0).getWorkshopId());
        tmpAdd.setWorkshopCode(tmpList.get(0).getWorkshopCode());
        tmpAdd.setWorkshopName(tmpList.get(0).getWorkshopName());
        tmpAdd.setProcessId(tmpList.get(0).getProcessLibId());
        tmpAdd.setProcessCode(tmpList.get(0).getProcessLibCode());
        tmpAdd.setProcessName(tmpList.get(0).getProcessLibName());
        tmpAdd.setReportDeptId(user.getDeptId());
        tmpAdd.setReportPersonId(user.getUserId());
        tmpAdd.setReportPersonWorkNo(user.getUsername());
        tmpAdd.setReportPersonName(user.getNickname());
        tmpAdd.setReportNum(tmpList.stream().mapToInt(ReportRecordAddDto::getReportCount).sum());
        tmpAdd.setReportDate(LocalDate.now());
        return tmpAdd;
    }

    private void checkRepeat(ReportRecordBagPostVoV2 vo) {
        if (CollUtil.isNotEmpty(vo.getProcessInfoList())) {
            List<String> checkProcessCodeErrorMsg = new ArrayList<>();
            vo.getProcessInfoList().stream().collect(Collectors.groupingBy(ReportRecordBagPostVoV2.ProcessInfo::getProcessLibCode)).forEach((tmpProcessCode, tmpList) -> {
                if (CollUtil.isNotEmpty(tmpList) && tmpList.size() > 1) {
                    checkProcessCodeErrorMsg.add(tmpProcessCode);
                }
            });
            if (CollUtil.isNotEmpty(checkProcessCodeErrorMsg)) {
                throw new CheckedException("提交的工序，工序代码:" + String.join(",", checkProcessCodeErrorMsg) + "重复,请查验");
            }
        }
    }

    private void checkReportCount(Map<String, List<ReportRecordBagPostVoV2.ProcessInfo>> submitProcessMap, List<String> errorMsg,
                                  Map<String, List<ReportRecord>> finalAlreadyReportMap, int finalMaxReportCount) {
        submitProcessMap.forEach((processCode, tmpSubmitList) -> {
            int submitCount = tmpSubmitList.stream().mapToInt(ReportRecordBagPostVoV2.ProcessInfo::getNumber).sum();
            int alreadyCount = 0;
            if (CollUtil.isNotEmpty(finalAlreadyReportMap) && finalAlreadyReportMap.containsKey(processCode)) {
                alreadyCount = finalAlreadyReportMap.get(processCode).stream().mapToInt(ReportRecord::getReportCount).sum();
            }
            if (submitCount + alreadyCount > finalMaxReportCount) {
                errorMsg.add(tmpSubmitList.get(0).getProcessLibName());
            }
        });
        if (CollUtil.isNotEmpty(errorMsg)) {
            throw new CheckedException("工序" + String.join(",", errorMsg) + "合计报工数量达到上限");
        }
    }

    private int getMaxReportCount(int maxReportCount, List<InstructFormPrintViewDto> allPrintList, Map<String, String> articleNoIndexPartCode) {
        if (CollUtil.isNotEmpty(allPrintList)) {
            Map<String, List<InstructFormPrintViewDto>> modelPartMap = allPrintList.stream().filter(i -> articleNoIndexPartCode.getOrDefault(i.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(i.getPartCode()))
                    .collect(Collectors.groupingBy(i -> i.getModelPartName() + "-" + i.getModelPartId()));
            if (CollUtil.isEmpty(modelPartMap)) {
                throw new CheckedException("当前菲票货号下的部位,没有主身对应的主身布种");
            }
            //获取任意一个键值对,获取分组后的List,然后计算顺序号总数(因为数量统计只到顺序号级别，考虑到多裁片，因此用裁片分组，然后任取其一)
            Map.Entry<String, List<InstructFormPrintViewDto>> next = modelPartMap.entrySet().iterator().next();
            maxReportCount = next.getValue().stream().mapToInt(InstructFormPrintViewDto::getNumber).sum();
        }
        return maxReportCount;
    }

    @Override
    public List<BaoGongGetVo> queryHangerProcessList(ReportRecordMoreQueryVoV2 vo) {
        InstructFormPrintViewDto printViewDto = getInstructFormPrintViewDto(vo);
        //取顺序号下的数量
        int sumPrintNumber = getSumPrintNumber(printViewDto);
        RankQueryDto build = RankQueryDto.builder()
                .eqDeptId(vo.getDeptId())
                .eqLineId(vo.getLineId())
                .eqArticleNo(printViewDto.getArticleNo())
                .modelId(printViewDto.getModelId())
                .build();
        if (StringUtils.isNotBlank(vo.getDeptId())) {
            build.setEqLineId(null);
        }
        // 查询人机排位信息
        List<RankViewDto> rankList = rankClient.queryList(build);
        String rankId = "";
        String articleNo = "";
        String lineId = "";
        if (CollUtil.isNotEmpty(rankList)) {
            rankId = rankList.get(0).getId();
            articleNo = rankList.get(0).getArticleNo();
            lineId = rankList.get(0).getLineId();
        }
        if (CollUtil.isEmpty(rankList)) {
            List<DispatchViewDto> dispatchList = dispatchProcessClient.queryDispatchList(DispatchQueryDto.builder()
                    .modelId(printViewDto.getModelId()).articleNo(printViewDto.getArticleNo()).build());
            if (CollUtil.isNotEmpty(dispatchList)) {
                rankId = dispatchList.get(0).getId();
                articleNo = dispatchList.get(0).getArticleNo();
            }
        }
        if (StrUtil.isBlank(rankId)) {
            throw new ServiceException("没有查到对应工序流的信息");
        }
//        RankViewDto rank = rankList.get(0);
        RankProcessFlowQueryDto flowQueryDto = RankProcessFlowQueryDto.builder()
                .eqRankId(rankId)
                .eqArticleNo(printViewDto.getArticleNo())
                .eqModelId(printViewDto.getModelId())
                .lineType(LineType.OUT_LINE.getCode().byteValue())
                .processName(vo.getProcessName())
                .disableFlag(DisableFlag.ABLE.getCode())
                .build();
        flowQueryDto.setSortColumn("+sortNum");
        //1 先查出这个包 拥有的所有工序
        List<RankProcessFlowViewDto> list = rankProcessFlowClient.queryList(flowQueryDto);
        if (CollectionUtil.isEmpty(list)) {
            throw new CheckedException("未查询到包次对应的线外工序");
        }
        //2 在查这个包已经被报的工序
        List<ReportRecord> recordList = recordBiz.queryCountByProcessCode(ReportRecordQueryDto.builder()
//                .printId(printViewDto.getId())
                .modelId(printViewDto.getModelId()).articleNo(printViewDto.getArticleNo())
                .printNextId(printViewDto.getNextId())
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode()).build());
//        List<String> doneProcessIdList = recordList.stream().map(ReportRecord::getProcessLibId).toList();
        List<String> doneProcessCodeList = new ArrayList<>();
        Map<String, Integer> reportCountMap = new HashMap<>();
        recordList.stream().collect(Collectors.groupingBy(ReportRecord::getProcessLibCode)).forEach((processCode, tmpRecordList) -> {
            int reportCount = tmpRecordList.stream().mapToInt(ReportRecord::getReportCount).sum();
            reportCountMap.put(processCode, reportCount);
            if (reportCount >= sumPrintNumber) {
                doneProcessCodeList.add(processCode);
            }
        });
        List<BaoGongGetVo.ProcessInfo> processInfoList = new ArrayList<>();
        list.forEach(i -> {
            // 已经报过的工序不用在返回
            if (!doneProcessCodeList.contains(i.getProcessCode())) {
                BaoGongGetVo.ProcessInfo processInfo = new BaoGongGetVo.ProcessInfo();
                processInfo.setProcessLibId(i.getProcessId());
                processInfo.setSorNum(i.getSortNum());
                processInfo.setProcessLibCode(i.getProcessCode());
                processInfo.setProcessLibName(i.getProcessName());
                processInfo.setWorkshopId(i.getWorkshopId());
                if (CollUtil.isNotEmpty(reportCountMap) && reportCountMap.containsKey(i.getProcessCode())) {
                    int remainingQuantity = sumPrintNumber - reportCountMap.get(i.getProcessCode());
                    processInfo.setAllowReportNumber(remainingQuantity);
                    processInfo.setCurrentNumber(remainingQuantity > printViewDto.getNumber() ? printViewDto.getNumber() : remainingQuantity);
                } else {
                    processInfo.setAllowReportNumber(sumPrintNumber);
                    processInfo.setCurrentNumber(printViewDto.getNumber());
                }
                processInfoList.add(processInfo);
            }
        });
        if (CollectionUtil.isEmpty(processInfoList)) {
            throw new ServiceException("该包次下暂无可报工序");
        }
        /*把这些工序进行 派工 和 未派工 分组*/
        // 查询该员工的派工信息
        List<ModelDispatchHanger> dispatchHangerList = dispatchHangerBiz.queryList(ModelDispatchHangerQueryDto.builder()
                .userIds(vo.getUserId()).eqArticleNo(articleNo).lineId(lineId).build());
        List<String> dispatchProcessCodeList = dispatchHangerList.stream().map(ModelDispatchHanger::getProcessCode).toList();
        List<BaoGongGetVo.ProcessInfo> pgList = new ArrayList<>();
        List<BaoGongGetVo.ProcessInfo> wpgList = new ArrayList<>();
        if (CollectionUtil.isEmpty(dispatchProcessCodeList)) {
            wpgList.addAll(processInfoList);
        } else {
            processInfoList.forEach(i -> {
                if (dispatchProcessCodeList.contains(i.getProcessLibCode())) {
                    pgList.add(i);
                } else {
                    wpgList.add(i);
                }
            });
        }

        List<BaoGongGetVo> resultList = new ArrayList<>();
        BaoGongGetVo zpgw = new BaoGongGetVo();
        zpgw.setProcessInfoList(pgList);
        zpgw.setWorkshopId("pg");
        zpgw.setWorkshopCode("pg");
        zpgw.setWorkshopName("派工工序");
        resultList.add(zpgw);

        zpgw = new BaoGongGetVo();
        zpgw.setProcessInfoList(wpgList);
        zpgw.setWorkshopId("wpg");
        zpgw.setWorkshopCode("wpg");
        zpgw.setWorkshopName("未派工工序");
        resultList.add(zpgw);
        return resultList;
    }

    private int getSumPrintNumber(InstructFormPrintViewDto printViewDto) {
        int sumPrintNumber = 0;
        List<InstructFormPrintViewDto> allNextData = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder()
                .modelId(printViewDto.getModelId()).eqArticleNo(printViewDto.getArticleNo()).nextId(printViewDto.getNextId()).build());
        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder()
                .modelId(printViewDto.getModelId())/*
                .colourArticleNoList(allNextData.stream().map(InstructFormPrintViewDto::getArticleNo).distinct().toList())*/.build());


        sumPrintNumber = getMaxReportCount(sumPrintNumber, allNextData, articleNoIndexPartCode);
        if (sumPrintNumber == 0) {
            throw new CheckedException("获取对应菲票数量失败");
        }
        return sumPrintNumber;
    }

    private InstructFormPrintViewDto getInstructFormPrintViewDto(ReportRecordMoreQueryVoV2 vo) {
        if (CommonStringUtils.isEmpty(vo.getDeptId()) && CommonStringUtils.isEmpty(vo.getLineId())) {
            throw new ServiceException("班组id不能为空");
        }
        String bagId = vo.getBagIdList().iterator().next();
        List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto
                .builder().id(bagId).build());
        if (CollectionUtil.isEmpty(printViewDtoList)) {
            throw new ServiceException("不存在的包id");
        }
        InstructFormPrintViewDto printViewDto = printViewDtoList.iterator().next();
        // 报工检验
        if (Objects.equals(printViewDto.getPrintType(), CropPrintType.MAX.getValue())) {
            throw new ServiceException("吊挂报工不支持扫大包码进行报工");
        }
        if (Objects.equals(printViewDto.getPrintType(), CropPrintType.REPAIR_PRINT.getValue())) {
            throw new ServiceException("吊挂报工不支持扫补裁菲票进行报工");
        }
        return printViewDto;
    }


    @Override
    public List<InstructFormPrintViewDto> queryPrintListOther(ReportRecordQueryDto dto) {
        List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder().id(dto.getPrintId()).build());
        if (CollectionUtil.isEmpty(printViewDtoList)) {
            throw new ServiceException("不存在的包id");
        }
        InstructFormPrintViewDto printViewDto = printViewDtoList.iterator().next();
        if (CropPrintType.MAX.getValue().equals(printViewDto.getPrintType())) {
            throw new ServiceException("大包码不支持报工");
        }

        if (StrUtil.isNotBlank(printViewDto.getCropInstructFormMarkerPropId())) {
            //兼容裁片检验新逻辑
            if (!CropPrintType.CLOTH_PRINT.getValue().equals(printViewDto.getPrintType())) {
                //这里卷包即是大包
//                throw new ServiceException("裁片检验|印绣花验片,仅支持大包扫码");
                printViewDto = instructFormPrintClient.queryByPrintId(printViewDto.getParentId());
            }
//
//            //如果是小包码，反查询大包码
//            if (printViewDto.getPrintType().equals(CropPrintType.MIN.getValue())){
//                printViewDto = instructFormPrintClient.queryByPrintId(printViewDto.getParentId());
//            }

            if (dto.getReportType().equals(InspectTypeEnum.CROP_PIECE.getCode())) {
                //1. 扫描大包码，扫描后带出对应包码同床次尺码的其他所有未报工部件，默认选中扫描的部件
                String bagUnique = printViewDto.getCropInstructFormMarkerPropId() + "," + printViewDto.getBedNumber() + "," + printViewDto.getMeasures() + "," + printViewDto.getModelPartId();
                List<ReportRecord> recordList = recordBiz.queryList(ReportRecordQueryDto.builder().bagUnique(bagUnique)
                        .reportType(dto.getReportType()).build());
                Map<String, List<ReportRecord>> printIdMap = recordList.stream().collect(Collectors.groupingBy(ReportRecord::getPrintId));


                //查询是否有完工提交的数据，如有则提示异常
                List<InspectViewDto> inspectViewDtos = inspectClient.queryList(InspectQueryDto.builder()
                        .instructFormMarkerPropId(printViewDto.getCropInstructFormMarkerPropId())
                        .bedNumber(printViewDto.getBedNumber())
                        .measures(printViewDto.getMeasures())
                        .submitCompleteType(Boolean.TRUE)
                        .build());
                if (CollUtil.isNotEmpty(inspectViewDtos)) {
                    throw new ServiceException("当前床次尺码已有数据验片是完工提交");
                }

                // 已经报了 该工序的 小包id
                List<String> filterPrintIdList = printIdMap.keySet().stream().toList();
                InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder()
                        .cropInstructFormMarkerPropId(printViewDto.getCropInstructFormMarkerPropId())
                        .bedNumber(printViewDto.getBedNumber())
                        .measures(printViewDto.getMeasures())
                        //除去已报工的菲票数据
                        .neIdList(filterPrintIdList)
                        .printType(printViewDto.getPrintType())
                        .build();
                List<InstructFormPrintViewDto> info = instructFormPrintClient.queryList(printQueryDto);
                if (CollUtil.isEmpty(info)) {
                    return null;
                }
                //将流向放在前面
                return info.stream().sorted(Comparator.comparing(m -> StrUtil.isBlank(m.getFlowDirection()) ? null : m.getFlowDirection(), Comparator.nullsLast(Comparator.naturalOrder()))).toList();

            } else if (dto.getReportType().equals(InspectTypeEnum.CROP_FLOWER.getCode())) {
                //验片状态
                List<ReportRecord> recordList = recordBiz.queryList(ReportRecordQueryDto.builder()
                        .instructFormPrintId(printViewDto.getId())
                        .reportType(dto.getReportType()).build());
                if (CollUtil.isNotEmpty(recordList)) {
                    printViewDto.setInspectCompleteStatus(Boolean.TRUE);
                }
                //1. 扫描大包码，带出当前扫码的信息
                return List.of(printViewDto);
            }


            //没有逻辑处理
            return List.of(printViewDto);

        }


        //  这个包次的同批次包的 所有报工的记录
        String bagUnique = printViewDto.getInstructFormId() + "," + printViewDto.getBedNumber() + "," + printViewDto.getNextId();
        List<ReportRecord> recordList = recordBiz.queryList(ReportRecordQueryDto.builder().bagUnique(bagUnique)
                .reportType(dto.getReportType()).build());
        Map<String, List<ReportRecord>> printIdMap = recordList.stream().collect(Collectors.groupingBy(ReportRecord::getPrintId));

        // 已经报了 该工序的 小包id
        List<String> filterPrintIdList = printIdMap.keySet().stream().toList();
        InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder().instructFormId(printViewDto.getInstructFormId())
                .bedNumber(printViewDto.getBedNumber()).nextId(printViewDto.getNextId())
                .neIdList(filterPrintIdList).printType(printViewDto.getPrintType()).build();
        List<InstructFormPrintViewDto> info = instructFormPrintClient.queryList(printQueryDto);
        //将流向放在前面
        return info.stream().sorted(Comparator.comparing(m -> StrUtil.isBlank(m.getFlowDirection()) ? null : m.getFlowDirection(), Comparator.nullsLast(Comparator.naturalOrder()))).toList();
    }


    /**
     * 扫码编号查询
     *
     * @param queryReportRecordDto 查询dto
     * @return {@link List }<{@link InstructFormPrintViewDto }>
     */
    @Override
    public List<InstructFormPrintViewDto> refQueryPrintList(ReportRecordQueryDto queryReportRecordDto) {
        List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto
                .builder().id(queryReportRecordDto.getPrintId()).build());
        if (CollectionUtil.isEmpty(printViewDtoList)) {
            throw new ServiceException("不存在的包id");
        }
        InstructFormPrintViewDto printViewDto = printViewDtoList.iterator().next();
        if (CropPrintType.MAX.getValue().equals(printViewDto.getPrintType())) {
            throw new ServiceException("大包码不支持报工");
        }

        // 查询加工方案
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().modelId(printViewDto.getModelId())
                .suit(printViewDto.getSuit()).build());
        if (modelWorkScheme == null) {
            throw new ServiceException("没有对应的加工方案");
        }
        // 查询加工方案裁片流向表
        List<ModelWorkshopCourse> workshopCourseList = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto.builder().workSchemeId(modelWorkScheme.getId()).status(Boolean.TRUE)
                .dataWorkshopCode(WorkshopCodeEnum.BH.getCode()).build());
        if (CollUtil.isEmpty(workshopCourseList)) {
            throw new ServiceException("加工方案裁片流向查询不到对应数据");
        }
        List<String> modelPartIdList = workshopCourseList.stream().map(ModelWorkshopCourse::getModelPartId).distinct().toList();
        //  这个包次的同批次包的 所有报工的记录
//        String bagUnique = printViewDto.getInstructFormId() + "," + printViewDto.getBedNumber() + "," + printViewDto.getNextId();

        List<ReportRecord> recordList = recordBiz.queryList(ReportRecordQueryDto.builder()
                        .instructFormId(printViewDto.getInstructFormId()).bedNumber(printViewDto.getBedNumber())
                .nextId(printViewDto.getNextId()).reportType(queryReportRecordDto.getReportType()).build());
        Map<String, List<ReportRecord>> printIdMap = recordList.stream().collect(Collectors.groupingBy(ReportRecord::getPrintId));

        // 已经报了 该工序的 小包id
        List<String> filterPrintIdList = printIdMap.keySet().stream().toList();
        InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder().instructFormId(printViewDto.getInstructFormId())
                .bedNumber(printViewDto.getBedNumber()).nextId(printViewDto.getNextId()).modelPartIdList(modelPartIdList)
                .notIdList(filterPrintIdList).printType(printViewDto.getPrintType()).build();
        return instructFormPrintClient.queryList(printQueryDto);
    }


    @Override
    public List<InstructFormPrintViewDto> queryPrintBianHaoList(ReportRecordQueryDto dto) {

        if (StrUtil.isNotBlank(dto.getPrintId())) {
            List<InstructFormPrintViewDto> printViewDtoList = instructFormPrintClient.queryList(InstructFormPrintQueryDto.builder().id(dto.getPrintId()).build());
            if (CollectionUtil.isEmpty(printViewDtoList)) {
                throw new ServiceException("不存在的包id:printId");
            }
        } else if (StrUtil.isBlank(dto.getModelCode())) {
            throw new ServiceException("菲票id不填款号必填:modelCode");
        }

        //1. 展示的数据为所有裁剪未报工的床次，具体尺码展示
        //2. 支持手动检索，支持扫码，代入检索条件，选中对应尺码（如果扫码的床次未报工，toast提示：当前扎包床次未裁剪，请裁剪后操作）
        //3. 勾选后点击报工提交，弹出二次确认弹窗，通过后，记录提交人和提交时间，报工数量为层数
        //4. 勾选后点击整床报工，校验是否勾选的是同一任务号同一布种同一床次，否则toast提示：请勾选相同床次报工；校验通过弹出二次确认弹窗，通过后，记录提交人和提交时间，报工数量为层数
        //5. 提交成功后自动将此床次对应尺码/此床次所有尺码所有裁片入虚拟仓、虚拟裁片车
        //6. 注意：编号报工，对应床次尺码报工后，不能再次报工，除非删除报工记录
        //条件款号、布种、床次、菲票id
        InstructFormPrintQueryDto printQueryDto = InstructFormPrintQueryDto.builder().id(dto.getId())
                .modelCode(dto.getModelCode())
                .partCode(dto.getPartCode())
                .bedNumber(dto.getBedNumber())
                .id(dto.getPrintId())
                .build();
        //展示数据 （裁剪任务号）、颜色、国家、布种、床次、尺码(S 1B)、数量
        List<InstructFormPrintViewDto> info = instructFormPrintClient.queryRecordBianHaoList(printQueryDto);
        if (CollUtil.isEmpty(info)) {
            throw new ServiceException("查询不到已确认裁剪任务的编号数据");
        }

        //返回给前端的唯一主键
        info.forEach(f -> {
            f.setKey(f.getSuit() + "," + f.getCropInstructFormMarkerPropId() + "," + f.getBedNumber() + "," + f.getMeasures() + "," + f.getMeasuresSort());
        });

        List<String> bagUniqueList = info.stream().map(InstructFormPrintViewDto::getKey).distinct().toList();

        //查询已报工数据
        //  这个包次的同批次包的 所有报工的记录
        List<ReportRecord> recordList = recordBiz.queryList(ReportRecordQueryDto.builder().bagUniqueList(bagUniqueList).reportType(dto.getReportType()).build());
        if (CollUtil.isNotEmpty(recordList)) {
            List<String> filteBagUniqueList = recordList.stream().map(ReportRecord::getBagUnique).distinct().toList();
            List<InstructFormPrintViewDto> printViewDtos = info.stream()
                    .filter(
                            m -> !filteBagUniqueList.contains(m.getSuit() + "," + m.getCropInstructFormMarkerPropId() + "," + m.getBedNumber() + "," + m.getMeasures() + "," + m.getMeasuresSort())
                    ).toList();
            if (CollUtil.isEmpty(printViewDtos)) {
                throw new ServiceException("扫码对应的编号已全部报工");
            }
            return printViewDtos;
        }

        return info;
    }

    @Override
    public Boolean addCropBatch(List<ReportRecordAddDto> list) {
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("报工数据不能为空");
        }

        ReportRecordAddDto dto = list.iterator().next();

        ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().
                eqModelId(dto.getModelId()).colourArticleNo(dto.getArticleNo()).build());
        Model model = modelBiz.queryById(dto.getModelId());
        if (Objects.isNull(modelColourGroup) || Objects.isNull(model)) {
            throw new ServiceException("款号或者货号不存在");
        }
        list.forEach(i -> {
            i.setModelCode(model.getModelCode());
            i.setStyleClassifyId(model.getStyleClassifyId());
            i.setStyleClassifyName(model.getStyleClassifyName());
            i.setModelColourGroupId(modelColourGroup.getId());
            i.setColourDetails(modelColourGroup.getColourDetails());
            i.setArticleNo(modelColourGroup.getColourArticleNo());
        });

        Boolean batchAddFlag = recordBiz.batchAdd(list);
//        if (StrUtil.isNotBlank(list.get(0).getInstructFormMarkerPropId())){
//            handleSyncMatingKittingProgress(list);
//        }
        return batchAddFlag;
    }

    @Override
    public PageInfo<ReportRecordBHGetVo> queryPageBianHao(ReportRecordQueryDto queryReportRecordDto) {
        queryReportRecordDto.setReportType(InspectTypeEnum.BH.getCode());
        PageInfo<ReportRecordViewDto> info = recordBiz.queryRecordPageGroupBHOne(queryReportRecordDto);
        PageInfo<ReportRecordBHGetVo> result = new PageInfo<>();
        if (CollUtil.isEmpty(info.getList())) {
            return result;
        }
        BeanUtils.copyProperties(info, result);
        List<ReportRecordViewDto> list = info.getList();
        List<ReportRecordBHGetVo> voList = new ArrayList<>();
        list.forEach(i -> {
            ReportRecordQueryDto queryDto = ReportRecordQueryDto.builder().modelId(i.getModelId()).eqModelCode(i.getModelCode())
                    .reportDate(i.getReportDate()).userId(i.getUserId()).reportType(i.getReportType()).build();
            List<ReportRecordViewDto> recordViewDtoList = recordBiz.queryReportRecordPageGroupBH(queryDto);
            recordViewDtoList.forEach(j -> j.setColourDetails(j.getItemColour()));
            ReportRecordBHGetVo vo = ReportRecordBHGetVo.builder().modelId(i.getModelId()).modelCode(i.getModelCode()).printNextId(i.getPrintNextId())
                    .totalCount(i.getReportCount()).reportRecordGetVoList(ReportRecordMapper.INSTANCE.viewDtoList2Vo(recordViewDtoList))
                    .build();
            voList.add(vo);
        });
        result.setList(voList);
        return result;
    }


    @Override
    public PageInfo<ReportRecordGetVo> queryPageTaBianHao(ReportRecordQueryDto queryReportRecordDto) {
        queryReportRecordDto.setReportType(InspectTypeEnum.BH.getCode());

        if (StrUtil.isNotBlank(queryReportRecordDto.getPartCode())) {
            queryReportRecordDto.setPrintPartCode(queryReportRecordDto.getPartCode());
        }

        //查询分页
        PageInfo<ReportRecordViewDto> viewDtoPageInfo = recordBiz.queryReportRecordPage(queryReportRecordDto);
        if (viewDtoPageInfo == null) {
            return null;
        }
        PageInfo<ReportRecordGetVo> result = ReportRecordMapper.INSTANCE.viewDtoList2VoPage(viewDtoPageInfo);

        //裁剪指令单
        Map<String, InstructFormMarkerPropViewDto> markerPropViewDtoMap = getStringInstructFormMarkerPropViewDtoMap(result);

        result.getList().forEach(i -> {

            if (markerPropViewDtoMap.containsKey(i.getInstructFormMarkerPropId())) {
                InstructFormMarkerPropViewDto markerPropViewDto = markerPropViewDtoMap.get(i.getInstructFormMarkerPropId());
                i.setCountryName(markerPropViewDto.getCountryName());
                i.setCropMarkerPropTaskCode(markerPropViewDto.getCropMarkerPropTaskCode());
            }
        });

        return result;
    }

    private Map<String, InstructFormMarkerPropViewDto> getStringInstructFormMarkerPropViewDtoMap(PageInfo<ReportRecordGetVo> result) {
        Map<String, InstructFormMarkerPropViewDto> markerPropViewDtoMap = new HashMap<>();
        List<String> instructFormMarkerPropIdList = result.getList().stream().map(ReportRecordGetVo::getInstructFormMarkerPropId).distinct().toList();
        if (CollUtil.isNotEmpty(instructFormMarkerPropIdList)) {
            List<InstructFormMarkerPropViewDto> markerPropViewDtoList = instructFormMarkerPropClient.queryList(InstructFormMarkerPropQueryDto.builder().idList(instructFormMarkerPropIdList).build());
            if (CollUtil.isNotEmpty(markerPropViewDtoList)) {
                markerPropViewDtoMap = markerPropViewDtoList.stream().collect(Collectors.toMap(InstructFormMarkerPropViewDto::getId, Function.identity()));
            }
        } else {
            markerPropViewDtoMap = new HashMap<>();
        }
        return markerPropViewDtoMap;
    }

    @Override
    public PageInfo<ReportRecordBHGetVo> queryPageHanger(ReportRecordQueryDto queryReportRecordDto) {
        ReportGroupPrintQueryDto printQueryDto = new ReportGroupPrintQueryDto();
        BeanUtils.copyProperties(queryReportRecordDto, printQueryDto);
        PageInfo<ReportGroupPrintViewDto> info = reportGroupPrintBiz.queryPageGroupOne(printQueryDto);
        if (CollUtil.isEmpty(info.getList())) {
            return new PageInfo<>();
        }
        PageInfo<ReportRecordBHGetVo> result = new PageInfo<>();
        BeanUtils.copyProperties(info, result);
        List<ReportGroupPrintViewDto> list = info.getList();
        //获取参数(款式主键,款号，报工日期，用户主键)
        List<String> modelIdList = list.stream().map(ReportGroupPrintViewDto::getModelId).filter(StrUtil::isNotBlank).distinct().toList();
//        List<String> reportDateList = list.stream().map(ReportGroupPrintViewDto::getReportDate).filter(StrUtil::isNotBlank).distinct().toList();
        List<String> userIdList = list.stream().map(ReportGroupPrintViewDto::getUserId).filter(StrUtil::isNotBlank).distinct().toList();
        List<ReportRecord> reportRecords = recordBiz.queryList(ReportRecordQueryDto.builder()
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode())
                .modelIdList(modelIdList)
                .printNextId(queryReportRecordDto.getPrintNextId())
                .processLibName(queryReportRecordDto.getProcessLibName())
                .startReportDate(queryReportRecordDto.getStartReportDate())
                .endReportDate(queryReportRecordDto.getEndReportDate())
//                .reportDateList(reportDateList)
                .userIdList(userIdList).build());
        Map<String, List<ReportRecord>> secondDateMap = new HashMap<>();
        if (CollUtil.isNotEmpty(reportRecords)) {
            secondDateMap = reportRecords.stream().collect(Collectors.groupingBy(i -> i.getArticleNo() + "-" + i.getUserId()));
        }

        //取车缝线内
//        List<ReportGroupPrint> reportGroupPrints = reportGroupPrintBiz.queryList(ReportGroupPrintQueryDto.builder().modelIdList(modelIdList)
//                .startReportDate(queryReportRecordDto.getStartReportDate())
//                .endReportDate(queryReportRecordDto.getEndReportDate())
//                .userIdList(queryReportRecordDto.getUserIdList())
//                .reportType(InspectTypeEnum.HANGER_LINE_INNER.getCode())
//                .build());
//        Map<String, List<ReportGroupPrint>> groupPrintMap = new HashMap<>();
//        if (CollUtil.isNotEmpty(reportGroupPrints)) {
//            groupPrintMap = reportGroupPrints.stream().collect(Collectors.groupingBy(i -> i.getArticleNo() + "-" + i.getUserId()));
//        }
        //取车缝线内优化后
        Map<String, List<YieldDayViewDto>> dayMap = null;
        LocalDate startYieldDayDate = LocalDateTimeUtil.parseDate(queryReportRecordDto.getStartReportDate(), "yyyy-MM-dd");
        LocalDate endYieldDayDate = LocalDateTimeUtil.parseDate(queryReportRecordDto.getEndReportDate(), "yyyy-MM-dd");
        List<YieldDayViewDto> dayList = yieldDayClient.querySumCountByModelId(YieldDayQueryDto.builder()
                .modelIdList(modelIdList).startDayDate(startYieldDayDate).endDayDate(endYieldDayDate)
                .userIdList(queryReportRecordDto.getUserIdList()).build());
        if (CollUtil.isNotEmpty(dayList)) {
            dayMap = dayList.stream().collect(Collectors.groupingBy(i -> i.getArticleNo() + "-" + i.getUserId()));
        }

        List<ReportRecordBHGetVo> voList = new ArrayList<>();
        //一级
        for (ReportGroupPrintViewDto viewDto : list) {
            //            ReportGroupPrintQueryDto cropQueryDto = ReportGroupPrintQueryDto.builder()
//                    .modelId(i.getModelId()).eqModelCode(i.getModelCode())
//                    .reportDate(i.getReportDate()).userId(i.getUserId()).build();
//            List<ReportGroupPrint> groupPrintList = reportGroupPrintBiz.queryList(cropQueryDto);
            List<ReportRecordGetVo> recordList = new ArrayList<>();
            //二级
            if (CollUtil.isNotEmpty(secondDateMap) && secondDateMap.containsKey(viewDto.getArticleNo() + "-" + viewDto.getUserId())) {
                List<ReportRecord> tmpSecondList = secondDateMap.get(viewDto.getArticleNo() + "-" + viewDto.getUserId());
                tmpSecondList.stream().collect(Collectors.groupingBy(ReportRecord::getProcessLibCode)).forEach((param, tmpList) -> {
                    ReportRecordGetVo tmpRecord = new ReportRecordGetVo();
                    tmpRecord.setProcessLibId(tmpList.get(0).getProcessLibId());
                    tmpRecord.setProcessLibCode(tmpList.get(0).getProcessLibCode());
                    tmpRecord.setProcessLibName(tmpList.get(0).getProcessLibName());
//                    tmpRecord.setPrintNextId(tmpList.get(0).getPrintNextId());
                    tmpRecord.setItemColour(tmpList.get(0).getItemColour());
                    tmpRecord.setReportCount(tmpList.stream().mapToInt(ReportRecord::getReportCount).sum());
                    tmpRecord.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode().intValue());
                    //写入三级
                    List<ReportRecordGetVo> thirdList = new ArrayList<>();
                    tmpList.stream().collect(Collectors.groupingBy(ReportRecord::getPrintNextId)).forEach((printNextId, nextIdList) -> {
                        ReportRecordGetVo tmpNextIdRecord = new ReportRecordGetVo();
                        tmpNextIdRecord.setProcessLibId(nextIdList.get(0).getProcessLibId());
                        tmpNextIdRecord.setProcessLibCode(nextIdList.get(0).getProcessLibCode());
                        tmpNextIdRecord.setProcessLibName(nextIdList.get(0).getProcessLibName());
                        tmpNextIdRecord.setPrintNextId(nextIdList.get(0).getPrintNextId());
//                    tmpRecord.setPrintNextId(tmpList.get(0).getPrintNextId());
                        tmpNextIdRecord.setItemColour(nextIdList.get(0).getItemColour());
                        tmpNextIdRecord.setReportDate(nextIdList.stream().sorted(Comparator.comparing(ReportRecord::getReportDate).reversed())
                                .map(ReportRecord::getReportDate).findFirst().orElse(null));
                        tmpNextIdRecord.setReportCount(nextIdList.stream().mapToInt(ReportRecord::getReportCount).sum());
                        tmpNextIdRecord.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode().intValue());
                        thirdList.add(tmpNextIdRecord);
                    });
                    thirdList.sort(Comparator.comparing(ReportRecordGetVo::getReportDate));
                    tmpRecord.setThirdData(thirdList);
                    recordList.add(tmpRecord);
                });
            }
            //recordList根据printNextId排序
//            if (CollUtil.isNotEmpty(recordList)) {
//                recordList.sort(Comparator.comparing(ReportRecordGetVo::getPrintNextId));
//            }

            //线内二级
//            if (CollUtil.isNotEmpty(groupPrintMap) && groupPrintMap.containsKey(viewDto.getArticleNo() + "-" + viewDto.getUserId())) {
//                List<ReportGroupPrint> tmpGroupPrintList = groupPrintMap.get(viewDto.getArticleNo() + "-" + viewDto.getUserId());
//                tmpGroupPrintList.stream().collect(Collectors.groupingBy(ReportGroupPrint::getProcessLibCode)).forEach((processLibCode, tmpList) -> {
//                    ReportRecordGetVo tmpRecord = new ReportRecordGetVo();
//                    tmpRecord.setProcessLibId(tmpList.get(0).getProcessLibId());
//                    tmpRecord.setProcessLibCode(tmpList.get(0).getProcessLibCode());
//                    tmpRecord.setProcessLibName(tmpList.get(0).getProcessLibName());
////                    tmpRecord.setPrintNextId(reportGroupPrint.getPrintNextId());
////                    tmpRecord.setItemColour(tmpList.get(0).getColourDetails());
////                    tmpRecord.setReportCount(reportGroupPrint.getReportCount());
//                    tmpRecord.setReportCount(tmpList.stream().mapToInt(ReportGroupPrint::getReportCount).sum());
//                    tmpRecord.setReportType(InspectTypeEnum.HANGER_LINE_INNER.getCode().intValue());
//                    recordList.add(tmpRecord);
//                });
//            }
            //优化后的线内二级
            if (CollUtil.isNotEmpty(dayMap) && dayMap.containsKey(viewDto.getArticleNo() + "-" + viewDto.getUserId())) {
                List<YieldDayViewDto> tmpYieldDay = dayMap.get(viewDto.getArticleNo() + "-" + viewDto.getUserId());
                tmpYieldDay.stream().collect(Collectors.groupingBy(YieldDayViewDto::getProcessLibCode)).forEach((processCode, tmpList) -> {
                    ReportRecordGetVo tmpRecord = new ReportRecordGetVo();
                    tmpRecord.setProcessLibId(tmpList.get(0).getProcessLibId());
                    tmpRecord.setProcessLibCode(tmpList.get(0).getProcessLibCode());
                    tmpRecord.setProcessLibName(tmpList.get(0).getProcessLibName());
                    tmpRecord.setReportCount(tmpList.stream().mapToInt(YieldDayViewDto::getDayNum).sum());
                    tmpRecord.setReportType(InspectTypeEnum.HANGER_LINE_INNER.getCode().intValue());
                    recordList.add(tmpRecord);
                });
            }
            //报工数求和
            int totalCount = 0;
            if (CollUtil.isNotEmpty(recordList)) {
                totalCount = recordList.stream().mapToInt(ReportRecordGetVo::getReportCount).sum();
            }

            ReportRecordBHGetVo vo = ReportRecordBHGetVo.builder()
                    .modelId(viewDto.getModelId())
                    .modelCode(viewDto.getModelCode())
                    .printNextId(viewDto.getPrintNextId())
                    .articleNo(viewDto.getArticleNo())
                    .totalCount(totalCount).reportRecordGetVoList(recordList)
                    .build();
            voList.add(vo);
        }
        result.setList(voList);
        return result;
    }


    /**
     * 查询车缝线外报工派工记录
     *
     * @param queryReportRecordDto
     * @return
     */
    @Override
    public DispatchBaoGongGetVo queryDispatchHanger(ReportRecordQueryDto queryReportRecordDto) {
        //校验
        if (StrUtil.isBlank(queryReportRecordDto.getDispatchId())) {
            throw new ServiceException("派工主键必填");
        }

        //派工主表数据
        DispatchBaoGongGetVo baoGongGetVo = new DispatchBaoGongGetVo();

        //查询派工主数据
        ModelAnalysisDispatch analysisDispatch = modelAnalysisDispatchBiz.queryById(queryReportRecordDto.getDispatchId());
        baoGongGetVo.setModelId(analysisDispatch.getModelId());
        baoGongGetVo.setModelCode(analysisDispatch.getModelCode());
        baoGongGetVo.setDispatchId(analysisDispatch.getId());
        baoGongGetVo.setArticleNo(analysisDispatch.getArticleNo());
        baoGongGetVo.setColor(analysisDispatch.getColor());
        baoGongGetVo.setStyleClassifyName(analysisDispatch.getStyleClassifyName());
        baoGongGetVo.setDeptName(analysisDispatch.getDeptName());
        baoGongGetVo.setDeptId(analysisDispatch.getDeptId());

        //查询匹配对呀分配员工的工序数据
        List<ModelAnalysisDispatchProcessPerson> processPersonList = modelAnalysisDispatchProcessPersonBiz.queryList(ModelAnalysisDispatchProcessPersonQueryDto
                .builder()
                .dispatchId(queryReportRecordDto.getDispatchId())
                .userId(LoginHelper.getUserId())
                .build());
        if (CollUtil.isNotEmpty(processPersonList)) {

            //查询报工历史
            Map<String, Integer> reportRecordCountGroup = new HashMap<>();
            Map<String, Integer> waitReportRecordCountGroup = new HashMap<>();
            handleHistoryRecordMap(queryReportRecordDto, reportRecordCountGroup, waitReportRecordCountGroup);

            //查询报工信息
            ArrayList<DispatchBaoGongGetVo.ProcessInfo> processInfos = getReportProcessInfos(processPersonList, reportRecordCountGroup, waitReportRecordCountGroup);
            baoGongGetVo.setProcessInfoList(processInfos);
        }

        return baoGongGetVo;
    }


    /**
     * 查询车缝线外报工派工明细
     *
     * @param queryReportRecordDto
     * @return
     */
    @Override
    public List<ReportRecordNewGetVo> listDispatchHangerDetail(ReportRecordQueryDto queryReportRecordDto) {


        ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder()
                .instructFormId(queryReportRecordDto.getDispatchId())
                .processLibId(queryReportRecordDto.getProcessLibId()).build();
        //查询报工明细数据
        List<ReportRecord> reportRecords = recordBiz.queryList(recordQueryDto);
        if (CollUtil.isEmpty(reportRecords)) {
            return null;
        }
        List<ReportRecordNewGetVo> reportRecordNewGetVos = BeanUtil.copyToList(reportRecords, ReportRecordNewGetVo.class);

        //（0-编辑，1-重新提交  2-无）
        //查询报工数
        handleResultReportRecordNewGetVoList(reportRecordNewGetVos);

        return reportRecordNewGetVos;
    }


    /**
     * 重新提交报工
     *
     * @param recordModifyDto
     * @return
     */
    @Override
    public Boolean resubmit(ReportRecordModifyDto recordModifyDto) {

        ReportRecord reportRecord = recordBiz.queryById(recordModifyDto.getId());
        if (!reportRecord.getAuditStatus().equals(YieldApproveStatus.SUBMIT.getCode().byteValue())
                && !reportRecord.getAuditStatus().equals(YieldApproveStatus.REJECT.getCode().byteValue())) {
            throw new ServiceException("非待审核与驳回状态不可提交");
        }

        if (recordModifyDto.getReportCount() == null) {
            throw new ServiceException("报工数量不可为空");
        }


        return recordBiz.updateById(ReportRecord.builder().id(recordModifyDto.getId())
                .reportCount(recordModifyDto.getReportCount())
                .auditStatus(YieldApproveStatus.SUBMIT.getCode().byteValue()).build());
    }

    /**
     * 查询车缝线外报工派工明细
     *
     * @param queryReportRecordDto
     * @return
     */
    @Override
    public PageInfo<ReportRecordNewGetVo> pageDispatchHangerDetail(ReportRecordQueryDto queryReportRecordDto) {

        queryReportRecordDto.setUserId(LoginHelper.getUserId());
        PageInfo<ReportRecordViewDto> viewDtoPageInfo = recordBiz.queryReportRecordPage(queryReportRecordDto);
        if (viewDtoPageInfo == null) {
            return null;
        }
        PageInfo<ReportRecordNewGetVo> getVoPageInfo = new PageInfo<>();
        BeanUtil.copyProperties(viewDtoPageInfo, getVoPageInfo);

        List<ReportRecordNewGetVo> reportRecordNewGetVos = BeanUtil.copyToList(viewDtoPageInfo.getList(), ReportRecordNewGetVo.class);
        //初始化处理数据
        handleResultReportRecordNewGetVoList(reportRecordNewGetVos);
        getVoPageInfo.setList(reportRecordNewGetVos);

        return getVoPageInfo;
    }


    /**
     * 同安查询当天车缝线外报工明细
     *
     * @param queryReportRecordDto
     * @return
     */
    @Override
    public List<ReportRecordNewGetVo> taQueryTodayOutLineReportRecord(ReportRecordQueryDto queryReportRecordDto) {
        //报工日期
        String reportDate = LocalDateTimeUtil.format(LocalDate.now(), "yyyy-MM-dd");
        //报工人
        String userId = LoginHelper.getUserId();
        List<ReportRecord> reportRecords = recordBiz.queryList(ReportRecordQueryDto.builder()
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode())
                .reportDate(reportDate)
                .eqUserId(userId)
                .build());

        if (CollUtil.isEmpty(reportRecords)) {
            return null;
        }
        List<ReportRecordNewGetVo> reportRecordNewGetVos = BeanUtil.copyToList(reportRecords, ReportRecordNewGetVo.class);
        //返回初始化数据
        handleResultReportRecordNewGetVoList(reportRecordNewGetVos);
        return reportRecordNewGetVos;
    }


    /**
     * 同安查询车缝线外报工派工记录
     *
     * @param queryReportRecordDto
     * @return
     */
    @Override
    public PageInfo<ReportRecordTaHangerGetVo> taQueryPageHanger(ReportRecordQueryDto queryReportRecordDto) {

        if (CollUtil.isEmpty(queryReportRecordDto.getReportDateList())) {
            throw new ServiceException("时间区间必填");
        }
        queryReportRecordDto.setStartReportDate(queryReportRecordDto.getReportDateList().get(0));
        queryReportRecordDto.setEndReportDate(queryReportRecordDto.getReportDateList().get(1));
        queryReportRecordDto.setReportDateList(null);

        //派工id查询
        queryReportRecordDto.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode());
        queryReportRecordDto.setSelectColumns(List.of("DISTINCT instruct_form_id"));

        //查询时间区间的报工记录
        List<ReportRecord> reportRecords = recordBiz.queryList(queryReportRecordDto);
        if (CollUtil.isEmpty(reportRecords)) {
            return null;
        }

        //过滤派工id
        List<String> dispatchIdList = reportRecords.stream().map(ReportRecord::getInstructFormId).distinct().toList();

        //查询派工主表
        PageInfo<ModelAnalysisDispatchViewDto> viewDtoPageInfo = modelAnalysisDispatchBiz.queryModelAnalysisDispatchPage(ModelAnalysisDispatchQueryDto.builder().idList(dispatchIdList).build());
        if (viewDtoPageInfo == null) {
            return null;
        }
        //查询报工记录
        List<ReportRecord> reportRecordList = recordBiz.queryList(ReportRecordQueryDto.builder().instructFormIdList(dispatchIdList).build());
        List<ReportRecordNewGetVo> recordNewGetVos = BeanUtil.copyToList(reportRecordList, ReportRecordNewGetVo.class);

        //分组
        Map<String, List<ReportRecordNewGetVo>> instructFormIdGroup = recordNewGetVos.stream().collect(Collectors.groupingBy(ReportRecordNewGetVo::getInstructFormId));

        List<ReportRecordTaHangerGetVo> recordTaHangerGetVos = new ArrayList<>();
        viewDtoPageInfo.getList().forEach(f -> {
            ReportRecordTaHangerGetVo recordTaHangerGetVo = ReportRecordTaHangerGetVo
                    .builder()
                    .id(f.getId())
                    .dispatchId(f.getId())
                    .modelId(f.getModelId())
                    .modelCode(f.getModelCode())
                    .articleNo(f.getArticleNo())
                    .reportRecordNewList(instructFormIdGroup.get(f.getId()))
                    .build();
            recordTaHangerGetVos.add(recordTaHangerGetVo);
        });

        PageInfo<ReportRecordTaHangerGetVo> getVoPageInfo = new PageInfo<>();
        BeanUtil.copyProperties(viewDtoPageInfo, getVoPageInfo);
        getVoPageInfo.setList(recordTaHangerGetVos);

        return getVoPageInfo;
    }


    private void handleResultReportRecordNewGetVoList(List<ReportRecordNewGetVo> reportRecordNewGetVos) {


        //查询顺序号
        List<String> dispatchIdList = reportRecordNewGetVos.stream().map(ReportRecordNewGetVo::getInstructFormId).distinct().toList();
//        List<ModelAnalysisDispatchProcess> dispatchProcesses = modelAnalysisDispatchProcessBiz.queryList(ModelAnalysisDispatchProcessQueryDto.builder().dispatchIdList(dispatchIdList).build());
        List<ModelAnalysisDispatchProcess> dispatchProcesses = modelAnalysisDispatchProcessBiz.queryList(ModelAnalysisDispatchProcessQueryDto.builder().dispatchIdList(dispatchIdList).build());
        Map<String, Byte> processSortNumMap = dispatchProcesses.stream().collect(Collectors.toMap(m -> m.getDispatchId() + "-" + m.getProcessId(), ModelAnalysisDispatchProcess::getSortNum));

        //查询班组
        HashMap<String, String> deptMap = new HashMap<>();
        List<String> deptIdList = reportRecordNewGetVos.stream().map(m -> m.getProductDeptId()).filter(Objects::nonNull).distinct().toList();
        if (CollUtil.isNotEmpty(deptIdList)) {
            List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.queryDeptOneList(AccountDeptQueryDto.builder().idList(deptIdList).build());
            if (CollUtil.isNotEmpty(accountDeptViewDtos)) {
                deptMap.putAll(accountDeptViewDtos.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName)));
            }
        }

        //（0-编辑，1-重新提交  2-无）
        //查询报工数
        reportRecordNewGetVos.forEach(f -> {

            //班组名称
            f.setProductDeptName(deptMap.get(f.getProductDeptId()));

            //报工工序顺序
            Byte sortNum = processSortNumMap.get(f.getInstructFormId() + "-" + f.getProcessLibId());
            if (sortNum != null) {
                f.setSortNum(sortNum.intValue());
            }

            //按钮名称
            if (f.getAuditStatus().equals(YieldApproveStatus.END.getCode().byteValue())) {
                f.setAuditStatusName(YieldApproveStatus.APPROVE.getValue());
            } else {
                f.setAuditStatusName(YieldApproveStatus.getNameByCode(f.getAuditStatus().intValue()));
            }
            //按钮状态
            if (f.getAuditStatus().equals(YieldApproveStatus.SUBMIT.getCode().byteValue())) {
                f.setBtnsStatus(0);
            } else if (f.getAuditStatus().equals(YieldApproveStatus.REJECT.getCode().byteValue())) {
                f.setBtnsStatus(1);
            } else {
                f.setBtnsStatus(2);
            }
        });
    }


    private ArrayList<DispatchBaoGongGetVo.ProcessInfo> getReportProcessInfos(List<ModelAnalysisDispatchProcessPerson> processPersonList, Map<String, Integer> reportRecordCountGroup, Map<String, Integer> waitReportRecordCountGroup) {
        List<ModelAnalysisDispatchProcess> dispatchProcesses = modelAnalysisDispatchProcessBiz.queryList(ModelAnalysisDispatchProcessQueryDto.builder()
                .idList(processPersonList.stream().map(ModelAnalysisDispatchProcessPerson::getDispatchProcessId).toList())
                .build());
        //组装数据
        ArrayList<DispatchBaoGongGetVo.ProcessInfo> processInfos = new ArrayList<>();
        dispatchProcesses.forEach(dispatchProcess -> {
            DispatchBaoGongGetVo.ProcessInfo processInfo = new DispatchBaoGongGetVo.ProcessInfo();
            processInfos.add(processInfo);
            processInfo.setDispatchId(dispatchProcess.getDispatchId());
            processInfo.setProcessLibId(dispatchProcess.getProcessId());
            processInfo.setProcessLibCode(dispatchProcess.getProcessCode());
            processInfo.setProcessLibName(dispatchProcess.getProcessName());
            processInfo.setSorNum(dispatchProcess.getSortNum());

            processInfo.setNumber(reportRecordCountGroup.get(dispatchProcess.getDispatchId() + "," + dispatchProcess.getProcessId()));
            processInfo.setWaitReviewNumber(waitReportRecordCountGroup.get(dispatchProcess.getDispatchId() + "," + dispatchProcess.getProcessId()));

        });
        return processInfos;
    }

    private void handleHistoryRecordMap(ReportRecordQueryDto queryReportRecordDto, Map<String, Integer> reportRecordCountGroup, Map<String, Integer> waitReportRecordCountGroup) {
        List<ReportRecord> reportRecords = recordBiz.queryList(ReportRecordQueryDto.builder().reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode()).instructFormId(queryReportRecordDto.getDispatchId()).build());
        if (CollUtil.isNotEmpty(reportRecords)) {
            Map<String, Integer> map = reportRecords.stream()
                    .collect(Collectors.groupingBy(g -> g.getInstructFormId() + "," + g.getProcessLibId(), Collectors.summingInt(ReportRecord::getReportCount)));
            reportRecordCountGroup.putAll(map);
            Map<String, Integer> waitMap = reportRecords.stream()
                    .filter(f -> f.getAuditStatus().equals(YieldApproveStatus.SUBMIT.getCode().byteValue()))
                    .collect(Collectors.groupingBy(g -> g.getInstructFormId() + "," + g.getProcessLibId(), Collectors.summingInt(ReportRecord::getReportCount)));
            waitReportRecordCountGroup.putAll(waitMap);
        }
    }


    @Override
    public PageInfo<ObjectNode> queryReportRecordListByType(ReportRecordQueryDto recordQueryDto, ObjectNode mergeNode) {

        //1、校验
        verify(recordQueryDto);

        DataWorkshopViewDto workshopViewDto = getDataWorkshopViewDto(recordQueryDto.getWorkshopId());
        // 获取款式信息
        Model model = getModel(recordQueryDto);

        //注：这里根据是否挂片查询对应的顺序号挂片数据,但是没有相应的状态，只能多查一遍拿到顺序号了
        if (fillNextIdList(recordQueryDto, workshopViewDto, model)) {
            return null;
        }
        
        InstructFormCropSortQueryDto sortQueryDto =
                InstructFormCropSortQueryDto.builder().index(recordQueryDto.getIndex()).size(recordQueryDto.getSize()).modelId(model.getId()).serialNumberList(recordQueryDto.getNextIdList()).serialNumber(recordQueryDto.getNextId()).build();
        sortQueryDto.setSortColumn("+serialNumber");
        PageInfo<InstructFormCropSortViewDto> viewDtoPageInfo = instructFormCropSortBiz.queryInstructFormCropSortPage(sortQueryDto);
        if (viewDtoPageInfo == null) {
            return null;
        }
        List<InstructFormCropSortViewDto> pageInfoList = viewDtoPageInfo.getList();
        List<Integer> serialNumberList = pageInfoList.stream().map(InstructFormCropSortViewDto::getSerialNumber).toList();


        //2、报工数据、工序查询
        List<String> processLibIdList = new ArrayList<>();
        Map<String, List<RankProcessFlowViewDto>> articleNoProcessLibIdGroup = new HashMap<>();
        Map<Integer, Map<String, List<ReportRecord>>> nextIdAndProcessLibIdGroup = new HashMap<>();
        Map<Integer, Map<String, List<ReportRecordCrop>>> cropNextIdAndProcessLibIdGroup = new HashMap<>();
        String productLine = "";
        //查询配套或者吊挂的报工记录数据
        if (workshopViewDto.getCode().equals(WorkshopCodeEnum.DG.getCode())) {
            //吊挂-车缝报表
            if (StrUtil.isBlank(recordQueryDto.getProductLineId())) {
                throw new ServiceException("吊挂产线未选择");
            }
            List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().id(recordQueryDto.getProductLineId()).build());
            if (hangerLineViewDtos != null) {
                productLine = hangerLineViewDtos.iterator().next().getLineName();
            }
            nextIdAndProcessLibIdGroup = getNextIdAndProcessLibIdGroup(recordQueryDto, serialNumberList, model);
            articleNoProcessLibIdGroup = getArticleNoProcessLibIdGroup(recordQueryDto, pageInfoList, model, articleNoProcessLibIdGroup);
        } else {
            //配套-配套报表
            cropNextIdAndProcessLibIdGroup = getCropNextIdAndProcessLibIdGroup(recordQueryDto, serialNumberList, model);
            processLibIdList = getProcessLibIdList(recordQueryDto, model, processLibIdList);
        }


        List<String> processLibIdMergeList = new ArrayList<>();

        HashMap<String, Integer> numberMap = new HashMap<>();
        //3、组装数据
        List<ObjectNode> objectNodes = new ArrayList<>();
        processLibIdMergeList = addObjectNodes(pageInfoList, objectNodes, model, workshopViewDto, numberMap,
                productLine, nextIdAndProcessLibIdGroup, articleNoProcessLibIdGroup, processLibIdMergeList,
                cropNextIdAndProcessLibIdGroup, processLibIdList);

        //合计合并
        mergeNode.put("modelCode", "合计");

        ObjectNode json = JsonUtils.createJson();
//        json.put("rowSpan",1);
        json.put("colSpan", 5);
        mergeNode.putPOJO("modelCode_cellConfig", json);

        ObjectNode json1 = JsonUtils.createJson();
        json1.put("colSpan", 0);
        mergeNode.put("articleNo", "articleNo");
        mergeNode.putPOJO("articleNo_cellConfig", json1);
        mergeNode.put("color", "color");
        mergeNode.putPOJO("color_cellConfig", json1);
        mergeNode.put("workshopName", "workshopName");
        mergeNode.putPOJO("workshopName_cellConfig", json1);
        mergeNode.put("nextId", "nextId");
        mergeNode.putPOJO("nextId_cellConfig", json1);

        mergeNode.put("quality", numberMap.get("quality"));
        for (String processLibId : processLibIdMergeList) {
            Integer num = numberMap.get(processLibId);
            if (num != null) {
                mergeNode.put(processLibId, num);
            }
        }


        //4、返回数据
        PageInfo<ObjectNode> pageInfo = new PageInfo<>();
        BeanUtil.copyProperties(viewDtoPageInfo, pageInfo);
        pageInfo.setList(objectNodes);
        return pageInfo;
    }


    /**
     *  获取流程模型列表
     *
     * @param recordQueryDto 查询参数
     * @return {@link Model }
     */
    private Model getModel(ReportRecordQueryDto recordQueryDto) {
        Model model = modelBiz.queryById(recordQueryDto.getModelId());
        if (ObjectUtil.isEmpty(model)) {
            throw new ServiceException("款式不存在");
        }
        return model;
    }

    /**
     * 获取不需要查询的阶段code
     * @return
     */
    private List<String> getNotStageCodeList() {
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        return dictCodeList;
    }

    /**
     * 统一校验
     * @param recordQueryDto
     */
    private static void verify(ReportRecordQueryDto recordQueryDto) {
        if (StrUtil.isBlank(recordQueryDto.getModelId())
                || StrUtil.isBlank(recordQueryDto.getWorkshopId())) {
            throw new ServiceException("款号、工段不能为空");
        }
    }

    /**
     * 工段查询
     * @param recordQueryDto
     * @return
     */
    private DataWorkshopViewDto getDataWorkshopViewDto(String recordQueryDto) {
        DataWorkshopViewDto workshopViewDto = dataWorkshopClient.queryById(recordQueryDto);
        if (ObjectUtil.isEmpty(workshopViewDto)) {
            throw new ServiceException("工段不存在");
        }
        return workshopViewDto;
    }

    /**
     * 组装数据
     */
    private static List<String> addObjectNodes(List<InstructFormCropSortViewDto> pageInfoList, List<ObjectNode> objectNodes, Model model, DataWorkshopViewDto workshopViewDto, HashMap<String, Integer> numberMap, String productLine, Map<Integer, Map<String, List<ReportRecord>>> nextIdAndProcessLibIdGroup, Map<String, List<RankProcessFlowViewDto>> articleNoProcessLibIdGroup, List<String> processLibIdMergeList, Map<Integer, Map<String, List<ReportRecordCrop>>> cropNextIdAndProcessLibIdGroup, List<String> processLibIdList) {
        for (InstructFormCropSortViewDto viewDto : pageInfoList) {
            ObjectNode node = JsonUtils.createJson();
            objectNodes.add(node);
            node.put("modelCode", model.getModelCode());
            node.put("articleNo", viewDto.getArticleNo());
            node.put("color", viewDto.getColour());
            node.put("workshopName", workshopViewDto.getName());
            node.put("nextId", viewDto.getSerialNumber());
            node.put("quality", viewDto.getQuality());

            numberMap.merge("quality", viewDto.getQuality(), Integer::sum);
            //产线
            node.put("productLine", productLine);

            //按照吊挂、或配套工段获取不同的数据来源
            if (workshopViewDto.getCode().equals(WorkshopCodeEnum.DG.getCode())) {
                Map<String, List<ReportRecord>> processLibIdGroup = nextIdAndProcessLibIdGroup.get(viewDto.getSerialNumber());
                if (processLibIdGroup == null) {
                    continue;
                }

                //吊挂产线数据需要按照人机排位，货号的工序展示
                List<RankProcessFlowViewDto> processViewDtos = articleNoProcessLibIdGroup.get(viewDto.getArticleNo());
                if (CollUtil.isNotEmpty(processViewDtos)) {
                    processLibIdMergeList = processViewDtos.stream().map(RankProcessFlowViewDto::getProcessId).toList();
                    for (String processLibId : processLibIdMergeList) {
                        List<ReportRecord> reportRecords = processLibIdGroup.get(processLibId);
                        if (CollUtil.isNotEmpty(reportRecords)) {
                            int reportCount = reportRecords.stream().mapToInt(ReportRecord::getReportCount).sum();
                            node.put(processLibId, reportCount);
                            numberMap.merge(processLibId, reportCount, Integer::sum);
                        }

                    }
                }

            } else {

                Map<String, List<ReportRecordCrop>> processLibIdGroup = cropNextIdAndProcessLibIdGroup.get(viewDto.getSerialNumber());
                if (processLibIdGroup == null) {
                    continue;
                }

                processLibIdMergeList = processLibIdList;
                for (String processLibId : processLibIdList) {
                    List<ReportRecordCrop> reportRecords = processLibIdGroup.get(processLibId);
                    if (CollUtil.isNotEmpty(reportRecords)) {
                        int reportCount = reportRecords.stream().mapToInt(ReportRecordCrop::getReportCount).sum();
                        node.put(processLibId, reportCount);
                        numberMap.merge(processLibId, reportCount, Integer::sum);
                    }

                }
            }
        }
        return processLibIdMergeList;
    }

    private Map<Integer, Map<String, List<ReportRecord>>> getNextIdAndProcessLibIdGroup(ReportRecordQueryDto recordQueryDto, List<Integer> serialNumberList, Model model) {
        Map<Integer, Map<String, List<ReportRecord>>> nextIdAndProcessLibIdGroup;
        //查询工序报工信息
        ReportRecordQueryDto reportQueryDto =
                ReportRecordQueryDto.builder()
                        .printNextIdList(serialNumberList).productLineId(recordQueryDto.getProductLineId()).workshopId(recordQueryDto.getWorkshopId()).modelId(model.getId())
                        .build();

        List<ReportRecord> reportRecordList = recordBiz.queryList(reportQueryDto);
        //按照顺序号、组别分组
        nextIdAndProcessLibIdGroup = reportRecordList.stream().collect(Collectors.groupingBy(ReportRecord::getPrintNextId, Collectors.groupingBy(ReportRecord::getProcessLibId)));
        return nextIdAndProcessLibIdGroup;
    }

    private List<String> getProcessLibIdList(ReportRecordQueryDto recordQueryDto, Model model, List<String> processLibIdList) {
        ModelAnalysisQueryDto analysisQueryDto = ModelAnalysisQueryDto.builder().eqModelId(model.getId()).stage(AnalysisStage.PROCESS_ANALYSIS.getCode()).status(AnalysisStatus.APPROVED.getCode()).build();
        ModelAnalysis queryByModel = modelAnalysisBiz.queryByModel(analysisQueryDto);
        if (ObjectUtil.isNotEmpty(queryByModel)) {
            ModelAnalysisProcessQueryDto processQueryDto = ModelAnalysisProcessQueryDto.builder().workshop(recordQueryDto.getWorkshopId()).eqAnalysisId(queryByModel.getId()).build();
            processQueryDto.setSortColumn("+sortNumber");
            List<ModelAnalysisProcess> modelAnalysisProcesses = modelAnalysisProcessBiz.queryList(processQueryDto);

            if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {
                //工序信息
                processLibIdList = modelAnalysisProcesses.stream().map(ModelAnalysisProcess::getProcessId).distinct().toList();
            }
        }
        return processLibIdList;
    }

    private Map<Integer, Map<String, List<ReportRecordCrop>>> getCropNextIdAndProcessLibIdGroup(ReportRecordQueryDto recordQueryDto, List<Integer> serialNumberList, Model model) {
        Map<Integer, Map<String, List<ReportRecordCrop>>> cropNextIdAndProcessLibIdGroup;
        //查询工序报工信息
        ReportRecordCropQueryDto cropQueryDto =
                ReportRecordCropQueryDto.builder()
                        .printNextIdList(serialNumberList).workshopId(recordQueryDto.getWorkshopId()).modelId(model.getId())
                        .build();

        List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(cropQueryDto);
        //按照顺序号、组别分组
        cropNextIdAndProcessLibIdGroup = reportRecordCrops.stream().collect(Collectors.groupingBy(ReportRecordCrop::getPrintNextId, Collectors.groupingBy(ReportRecordCrop::getProcessLibId)));
        return cropNextIdAndProcessLibIdGroup;
    }

    private Map<String, List<RankProcessFlowViewDto>> getArticleNoProcessLibIdGroup(ReportRecordQueryDto recordQueryDto, List<InstructFormCropSortViewDto> pageInfoList, Model model, Map<String, List<RankProcessFlowViewDto>> articleNoProcessLibIdGroup) {
        List<String> articleNoList = pageInfoList.stream().map(InstructFormCropSortViewDto::getArticleNo).distinct().toList();
        // 查询人机排位信息
        List<RankViewDto> rankList = rankClient.queryList(RankQueryDto.builder().eqLineId(recordQueryDto.getProductLineId()).modelId(model.getId()).build());
        if (CollectionUtil.isNotEmpty(rankList)) {
            List<String> rankIdList = rankList.stream().map(RankViewDto::getId).toList();
            RankProcessFlowQueryDto flowQueryDto = RankProcessFlowQueryDto.builder().rankIdList(rankIdList).modelId(model.getId()).articleNoList(articleNoList)
                    .eqModelId(model.getId()).lineType(LineType.OUT_LINE.getCode().byteValue())
                    .build();
            flowQueryDto.setSortColumn("+sortNum");
            //1 先查出这个包 拥有的所有工序
            List<RankProcessFlowViewDto> list = rankProcessFlowClient.queryList(flowQueryDto);
            if (CollectionUtil.isEmpty(list)) {
                throw new ServiceException("该包次的人机排位未配置线外工序");
            }
            //工序信息
            articleNoProcessLibIdGroup = list.stream().collect(Collectors.groupingBy(RankProcessFlowViewDto::getArticleNo));
        }
        return articleNoProcessLibIdGroup;
    }

    private boolean fillNextIdList(ReportRecordQueryDto recordQueryDto, DataWorkshopViewDto workshopViewDto, Model model) {
        if (recordQueryDto.getCouponStatus() != null) {

            if (workshopViewDto.getCode().equals(WorkshopCodeEnum.DG.getCode())) {
                //查询工序报工信息
                ReportRecordQueryDto reportQueryDto =
                        ReportRecordQueryDto.builder()
                                .printNextIdList(recordQueryDto.getNextIdList()).productLineId(recordQueryDto.getProductLineId()).workshopId(recordQueryDto.getWorkshopId()).modelId(model.getId())
                                .build();
                //报表查询需求:增加字段挂片数并取挂片数信息。增加挂片状态，可将有挂片数的快速筛选
                if (recordQueryDto.getCouponStatus() != null) {
                    //已挂片
                    if (recordQueryDto.getCouponStatus() == 1) {
                        //挂片
                        reportQueryDto.setEqProcessLibCode("G01");
                    }/*else {
                    //未挂数据
                    recordQueryDto.setNeProcessLibCode("G01");
                }*/
                }
                List<ReportRecord> reportRecordList = recordBiz.queryList(reportQueryDto);
                if (CollUtil.isEmpty(reportRecordList)) {
                    return true;
                }
                List<Integer> nextIdList = reportRecordList.stream().map(ReportRecord::getPrintNextId).distinct().toList();
                recordQueryDto.setNextIdList(nextIdList);
            } else {
                //配套-配套报表

                //查询工序报工信息
                ReportRecordCropQueryDto cropQueryDto =
                        ReportRecordCropQueryDto.builder()
                                .printNextIdList(recordQueryDto.getNextIdList()).workshopId(recordQueryDto.getWorkshopId()).modelId(model.getId())
                                .build();
                //报表查询需求:增加字段挂片数并取挂片数信息。增加挂片状态，可将有挂片数的快速筛选
                if (recordQueryDto.getCouponStatus() != null) {
                    //已挂片
                    if (recordQueryDto.getCouponStatus() == 1) {
                        //挂片
                        cropQueryDto.setEqProcessLibCode("G01");
                    }/*else {
                    //未挂数据
                    recordQueryDto.setNeProcessLibCode("G01");
                }*/
                }
                List<ReportRecordCrop> reportRecordCrops = recordCropBiz.queryList(cropQueryDto);
                if (CollUtil.isEmpty(reportRecordCrops)) {
                    return true;
                }

                List<Integer> nextIdList = reportRecordCrops.stream().map(ReportRecordCrop::getPrintNextId).distinct().toList();
                recordQueryDto.setNextIdList(nextIdList);
            }


        }
        return false;
    }

    @Override
    public DynamicTableTitleVo queryReportRecordListByTypeTableTitle(ReportRecordQueryVo queryVo) {
        //校验
        if (StrUtil.isBlank(queryVo.getModelId())
                || StrUtil.isBlank(queryVo.getWorkshopId())) {
            throw new ServiceException("款号、工段不能为空");
        }

        DataWorkshopViewDto workshopViewDto = getDataWorkshopViewDto(queryVo.getWorkshopId());

        //分页查询顺序号数据
        Model model = modelBiz.queryById(queryVo.getModelId());
        if (ObjectUtil.isEmpty(model)) {
            throw new ServiceException("款号查询不到数据");
        }


        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(true)
                .isHidePagination(false)
                .leftFixedColNum(7)
                .wrapperClassName("zf-common-footerTotal-children")
                .rowKey(queryVo.getModelId())
                .columns(columnsList)
                .build();
        columnsList.add(ColumnsDTO.builder().title("款号").dataIndex("modelCode").build());
        columnsList.add(ColumnsDTO.builder().title("货号").dataIndex("articleNo").build());
        columnsList.add(ColumnsDTO.builder().title("颜色").dataIndex("color").build());
        columnsList.add(ColumnsDTO.builder().title("工段").dataIndex("workshopName").build());
        columnsList.add(ColumnsDTO.builder().title("顺序号").dataIndex("nextId").build());
        columnsList.add(ColumnsDTO.builder().title("件数").dataIndex("quality").build());
        columnsList.add(ColumnsDTO.builder().title("生产线").dataIndex("productLine").build());


        //查询配套或者吊挂的报工记录数据
        if (workshopViewDto.getCode().equals(WorkshopCodeEnum.DG.getCode())) {
            fillDGData(queryVo, model, columnsList);

        } else {
            //配套-配套报表

            fillCropData(model, workshopViewDto, columnsList);

        }


        return DynamicTableTitleVo.builder().tableConfig(vo).build();
    }

    private void fillCropData(Model model, DataWorkshopViewDto workshopViewDto, List<ColumnsDTO> columnsList) {
        ColumnsDTO columnsDTO = null;
        ModelAnalysisQueryDto analysisQueryDto = ModelAnalysisQueryDto.builder().eqModelId(model.getId()).stage(AnalysisStage.PROCESS_ARRANGE.getCode()).status(AnalysisStatus.APPROVED.getCode()).build();
        ModelAnalysis queryByModel = modelAnalysisBiz.queryByModel(analysisQueryDto);
        if (ObjectUtil.isNotEmpty(queryByModel)) {
            ModelAnalysisProcessQueryDto processQueryDto = ModelAnalysisProcessQueryDto.builder().eqAnalysisId(queryByModel.getId()).build();
            processQueryDto.setModelId(model.getId());
            processQueryDto.setWorkshop(workshopViewDto.getId());
            processQueryDto.setDisableFlag(DisableFlag.ABLE.getCode());
            processQueryDto.setSortColumn("+sortNumber");
            List<ModelAnalysisProcess> modelAnalysisProcesses = modelAnalysisProcessBiz.queryList(processQueryDto);

            if (CollUtil.isNotEmpty(modelAnalysisProcesses)) {

                //去重工序
                LinkedHashMap<String, List<ModelAnalysisProcess>> linkedHashMap = modelAnalysisProcesses.stream().collect(Collectors.groupingBy(ModelAnalysisProcess::getProcessId, LinkedHashMap::new, Collectors.toList()));


                for (Map.Entry<String, List<ModelAnalysisProcess>> listEntry : linkedHashMap.entrySet()) {
                    ModelAnalysisProcess modelAnalysisProcess = listEntry.getValue().get(0);
                    if ("G01".equals(modelAnalysisProcess.getProcessCode())) {
                        columnsDTO = ColumnsDTO.builder()
                                .title(modelAnalysisProcess.getProcessName())
                                .dataIndex(modelAnalysisProcess.getProcessId())
                                .build();
                        continue;
                    }
                    columnsList.add(ColumnsDTO.builder()
                            .title(modelAnalysisProcess.getProcessName())
                            .dataIndex(modelAnalysisProcess.getProcessId())
                            .build());
                }
                if (columnsDTO != null) {
                    //已存挂片
                    columnsList.add(columnsDTO);
                }
            } else {
                //只查询工序库的挂片
                List<DataProcessLibViewDto> libViewDtos = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().eqProcessCode(DefaultProcess.HANGING_PIECE.getCode()).build());
                if (CollUtil.isNotEmpty(libViewDtos)) {
                    DataProcessLibViewDto processLibViewDto = libViewDtos.get(0);
                    columnsList.add(ColumnsDTO.builder()
                            .title(processLibViewDto.getProcessName())
                            .dataIndex(processLibViewDto.getId())
                            .build());
                }
            }
        }
    }

    private void fillDGData(ReportRecordQueryVo queryVo, Model model, List<ColumnsDTO> columnsList) {

        ColumnsDTO columnsDTO = null;
        //吊挂-车缝报表
        if (StrUtil.isBlank(queryVo.getProductLineId())) {
            throw new ServiceException("吊挂产线未选择");
        }
        // 查询人机排位信息
        List<RankViewDto> rankList = rankClient.queryList(RankQueryDto.builder().eqLineId(queryVo.getProductLineId()).modelId(model.getId()).build());
        if (CollectionUtil.isNotEmpty(rankList)) {
            List<String> rankIdList = rankList.stream().map(RankViewDto::getId).toList();
            RankProcessFlowQueryDto processFlowQueryDto = RankProcessFlowQueryDto.builder().rankIdList(rankIdList)
                    .eqModelId(model.getId()).lineType(LineType.OUT_LINE.getCode().byteValue())
                    .disableFlag(DisableFlag.ABLE.getCode())
                    .build();
            List<RankProcessFlowViewDto> rankProcessViewDtos = rankProcessFlowClient.queryList(processFlowQueryDto);

            if (CollectionUtil.isNotEmpty(rankProcessViewDtos)) {
                //工序信息
                for (RankProcessFlowViewDto rankProcessViewDto : rankProcessViewDtos) {

                    if ("G01".equals(rankProcessViewDto.getProcessCode())) {
                        columnsDTO = ColumnsDTO.builder()
                                .title(rankProcessViewDto.getProcessName())
                                .dataIndex(rankProcessViewDto.getProcessId())
                                .build();
                        continue;
                    }
                    columnsList.add(ColumnsDTO.builder()
                            .title(rankProcessViewDto.getProcessName())
                            .dataIndex(rankProcessViewDto.getProcessId())
                            .build());
                }

            }
        }
        //表头工序挂片
        if (columnsDTO != null) {
            //已存挂片
            columnsList.add(columnsDTO);
        } else {
            //只查询工序库的挂片
            List<DataProcessLibViewDto> libViewDtos = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder().eqProcessCode(DefaultProcess.HANGING_PIECE.getCode()).build());
            if (CollUtil.isNotEmpty(libViewDtos)) {
                DataProcessLibViewDto processLibViewDto = libViewDtos.get(0);
                columnsList.add(ColumnsDTO.builder()
                        .title(processLibViewDto.getProcessName())
                        .dataIndex(processLibViewDto.getId())
                        .build());
            }
        }
    }

    @Override
    public PageInfo<InstructFormPrintViewDto> queryPageProcess(ReportRecordQueryDto queryReportRecordDto) {
        if (StrUtil.isBlank(queryReportRecordDto.getPrintId()) && StrUtil.isBlank(queryReportRecordDto.getModelCode())
                && Objects.isNull(queryReportRecordDto.getPrintNextId())) {
            throw new ServiceException("款号 或 包码不能为空");
        }
        Set<String> printIdSet = new HashSet<>();
        // 查询吊挂的报工信息
        queryReportRecordDto.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode());
        List<ReportRecord> recordList = recordBiz.queryList(queryReportRecordDto);
        if (CollUtil.isNotEmpty(recordList)) {
            recordList.forEach(i -> printIdSet.add(i.getPrintId()));
        }

        // 查询配套的报工信息
        ReportRecordCropQueryDto cropQueryDto = new ReportRecordCropQueryDto();
        BeanUtils.copyProperties(queryReportRecordDto, cropQueryDto);
        cropQueryDto.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        List<ReportRecordCrop> recordCropList = recordCropBiz.queryList(cropQueryDto);
        if (CollUtil.isNotEmpty(recordCropList)) {
            recordCropList.forEach(i -> printIdSet.add(i.getPrintId()));
        }
        if (CollUtil.isEmpty(printIdSet)) {
            return new PageInfo<>();
        }
        InstructFormPrintQueryDto queryDto = InstructFormPrintQueryDto.builder().idList(new ArrayList<>(printIdSet)).index(queryReportRecordDto.getIndex()).size(queryReportRecordDto.getSize()).build();
        return instructFormPrintClient.queryPage(queryDto);
    }

    @Override
    public List<ReportRecordViewDto> queryPageProcessDetail(ReportRecordQueryDto queryReportRecordDto) {
        if (CommonStringUtils.isEmpty(queryReportRecordDto.getPrintId())) {
            if (StrUtil.isEmpty(queryReportRecordDto.getModelCode()) || queryReportRecordDto.getPrintNextId() == null) {
                throw new CheckedException("款号及顺序号查询时必须输入");
            }
        }
        //如果是扫码查报表，要反查对应的菲票信息
        InstructFormPrintViewDto instructFormPrintViewDto = null;
        if (StrUtil.isNotBlank(queryReportRecordDto.getPrintId())) {
            instructFormPrintViewDto = instructFormPrintClient.queryByPrintId(queryReportRecordDto.getPrintId());
            if (instructFormPrintViewDto == null) {
                throw new CheckedException("查询不到对应的菲票信息");
            }
            queryReportRecordDto.setEqModelCode(instructFormPrintViewDto.getModelCode());
            queryReportRecordDto.setNextId(instructFormPrintViewDto.getNextId());
        }

        // 查询车缝线外的报工记录
        List<ReportRecordViewDto> list = new ArrayList<>();
        ReportRecordQueryDto build = new ReportRecordQueryDto();
        build.setReportType(InspectTypeEnum.HANGER_LINE_OUT.getCode());
        build.setEqModelCode(queryReportRecordDto.getModelCode());
        build.setPrintNextId(queryReportRecordDto.getPrintNextId());
        List<ReportRecord> recordList = recordBiz.queryList(build);
        if (CollUtil.isNotEmpty(recordList)) {
            List<String> lineIdList = recordList.stream().map(ReportRecord::getProductLineId).distinct().toList();
            // 处理线体名称
            List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
            Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, HangerLineViewDto::getLineName));
            List<ReportRecordViewDto> l = ReportRecordMapper.INSTANCE.entityList2ViewDtoList(recordList);
            l.forEach(i -> i.setLineName(lineMap.getOrDefault(i.getProductLineId(), "")));
            list.addAll(l);
        }
        // 查询配套线外的报工记录
        ReportRecordCropQueryDto cropBuild = new ReportRecordCropQueryDto();
        cropBuild.setReportType(InspectTypeEnum.CROP_LINE_OUT.getCode());
        cropBuild.setEqModelCode(queryReportRecordDto.getModelCode());
        cropBuild.setPrintNextId(queryReportRecordDto.getPrintNextId());
        List<ReportRecordCrop> recordCropList = recordCropBiz.queryList(cropBuild);
        if (CollUtil.isNotEmpty(recordCropList)) {
            List<String> deptIdList = recordCropList.stream().map(ReportRecordCrop::getDeptId).distinct().toList();
            List<AccountDeptViewDto> deptList = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
            Map<String, String> deptMap = deptList.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName));
            List<ReportRecordViewDto> l = new ArrayList<>();
            recordCropList.forEach(i -> {
                ReportRecordViewDto o = new ReportRecordViewDto();
                BeanUtils.copyProperties(i, o);
                o.setLineName(deptMap.getOrDefault(i.getDeptId(), ""));
                l.add(o);
            });
            list.addAll(l);
        }
        return list;
    }

    @Override
    public Boolean addBGForPC(ReportRecordForPCPostVo vo) {
        if (CommonStringUtils.isEmpty(vo.getProductLineId())) {
            throw new ServiceException("产线不能为空");
        }
        ReportRecord reportRecord = recordBiz.queryById(vo.getId());
        if (Objects.isNull(reportRecord)) {
            throw new ServiceException("报工记录不存在");
        }
        AccountUserViewDto userViewDto = userClient.getUserById(vo.getUserId());
        if (Objects.isNull(userViewDto)) {
            throw new ServiceException("用户不存在");
        }
        ReportRecordAddDto dto = new ReportRecordAddDto();
        BeanUtils.copyProperties(reportRecord, dto);
        dto.setReportCount(vo.getReportCount());
        dto.setReportDate(vo.getReportDate());
        dto.setUserId(userViewDto.getId());
        dto.setWorkNo(userViewDto.getWorkNo());
        dto.setUserName(userViewDto.getName());
        dto.setDeptId(userViewDto.getDeptId());
        dto.setProductLineId(vo.getProductLineId());
        dto.setProductDeptId(vo.getProductDeptId());
        dto.setCreator(null);
        dto.setCreateName(null);
        dto.setCreateTime(null);
        dto.setUpdater(null);
        dto.setUpdateName(null);
        dto.setUpdateTime(null);
        return recordBiz.add(dto);
    }


    /**
     * 款式编码-件数：基础信息，取对应款对应顺序号对应时间件数。
     * 员工:对应顺序号下编号员工编号人员
     * 时间：对应加工流转方案中最后一个裁片编号完成时间。
     * 裁片/数量：对应裁片编号扫码报工数量
     * <p>
     * 编号报工->表头
     *
     * @param queryReportRecordDto
     * @return
     */
    @Override
    public DynamicTableTitleVo queryReportRecordTableTitle(ReportRecordQueryDto queryReportRecordDto) {

        //款号、顺序号、员工、加工方案
        String modelId = queryReportRecordDto.getModelId();
        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("款号必填");
        }

        //查询款式
        Model model = modelBiz.queryById(modelId);
        if (ObjectUtil.isEmpty(model)) {
            throw new ServiceException("当前款式不存在");
        }


        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(false)
                .isHidePagination(false)
                .leftFixedColNum(7)
//                .isDynamicOperation(true)
                .wrapperClassName("zf-common-footerTotal-children")
                .rowKey(model.getId())
                .columns(columnsList)
                .build();

        columnsList.add(ColumnsDTO.builder().title("款式编码").dataIndex("modelCode").build());
        columnsList.add(ColumnsDTO.builder().title("货号").dataIndex("articleNo").build());
        columnsList.add(ColumnsDTO.builder().title("颜色").dataIndex("color").width(90).build());
        columnsList.add(ColumnsDTO.builder().title("国家").dataIndex("country").width(90).build());
        columnsList.add(ColumnsDTO.builder().title("顺序号").dataIndex("nextId").width(90).build());
        //员工
        columnsList.add(ColumnsDTO.builder().title("员工").dataIndex("userName").width(90).build());
        //流转时间
        columnsList.add(ColumnsDTO.builder().title("时间").dataIndex("courseDate").build());

        columnsList.add(ColumnsDTO.builder().title("件数").dataIndex("quality").build());


        //查询加工方案勾选的裁片信息
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().modelId(model.getId()).status(Boolean.TRUE).build();
        List<ModelWorkshopCourse> workshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);
        if (CollUtil.isEmpty(workshopCourses)) {
            throw new ServiceException("当前款数据裁片未在加工方案维护");
        }

        List<String> modelPartIdList = workshopCourses.stream().map(ModelWorkshopCourse::getModelPartId).distinct().toList();
        List<ModelPart> modelPartViewDtos = modelPartBiz.queryList(ModelPartQueryDto.builder().idList(modelPartIdList).build());

        for (ModelPart modelPart : modelPartViewDtos) {
            columnsList.add(ColumnsDTO.builder().title(modelPart.getPartName()).dataIndex(modelPart.getId()).build());
        }

        return DynamicTableTitleVo.builder().tableConfig(vo).build();
    }

    /**
     * 查询编号报工详情数据
     *
     * @param queryReportRecordDto
     * @return
     */
    @Override
    public List<ObjectNode> queryReportRecordDetail(ReportRecordQueryDto queryReportRecordDto) {

        if (StrUtil.isBlank(queryReportRecordDto.getModelId()) || queryReportRecordDto.getNextId() == null) {
            throw new ServiceException("顺序号,款信息必填");
        }
        //报表行数据
        ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder()
                .reportType(InspectTypeEnum.BH.getCode())
                .modelId(queryReportRecordDto.getModelId())
                .printNextId(queryReportRecordDto.getNextId()).build();
        List<ReportRecord> reportRecordList = recordBiz.queryList(recordQueryDto);
        if (CollUtil.isEmpty(reportRecordList)) {
            return null;
        }

        List<ObjectNode> objectNodes = new ArrayList<>();

        Map<String, Map<String, List<ReportRecord>>> partCodeGroup = reportRecordList.stream().collect(Collectors.groupingBy(ReportRecord::getPrintPartCode, Collectors.groupingBy(ReportRecord::getModelPartName)));
        for (Map.Entry<String, Map<String, List<ReportRecord>>> partCodeEntry : partCodeGroup.entrySet()) {

            for (Map.Entry<String, List<ReportRecord>> partNameEntry : partCodeEntry.getValue().entrySet()) {


                List<ReportRecord> nameEntryValue = partNameEntry.getValue();
                nameEntryValue.forEach(f -> {
                    ObjectNode node = JsonUtils.createJson();
                    objectNodes.add(node);

                    node.put("nextId", queryReportRecordDto.getNextId());
                    node.put("partCode", partCodeEntry.getKey());
                    node.put("modelPartName", partNameEntry.getKey());
                    node.put("userName", f.getUserName());
                    node.put("reportDate", f.getReportDate() != null ? f.getReportDate() : "");
                });
            }
        }
        return objectNodes;

    }

    /**
     * 查询编号报工报表列表数据
     *
     * @param queryReportRecordDto
     * @param mergeNode
     * @return
     */
    @Override
    public PageInfo<ObjectNode> queryReportRecord(ReportRecordQueryDto queryReportRecordDto, ObjectNode mergeNode) {
        //1、款号、顺序号、员工、加工方案
        String modelId = queryReportRecordDto.getModelId();
        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("款号必填");
        }

        //查询款式
        Model model = modelBiz.queryById(modelId);
        if (ObjectUtil.isEmpty(model)) {
            throw new ServiceException("当前款式不存在");
        }
        //顺序号分页查询(以工作指令单的顺序号为准)
        //2、查询工作指令单
        List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().modelId(model.getId()).countryNameJoint(queryReportRecordDto.getCountry()).build());
        if (CollUtil.isEmpty(instructSettingSorts)) {
            throw new ServiceException("查询国家没有信息");
        }
        Map<String, String> instructFormIdAndCountryMap = instructSettingSorts.stream().collect(Collectors.toMap(InstructSettingSort::getInstructFormId, InstructSettingSort::getCountryNameJoint, (k1, k2) -> k2));
        List<String> productInstructFormIdList = instructSettingSorts.stream().map(InstructSettingSort::getInstructFormId).toList();


        //3、加工方案裁片信息
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder()
//                .dataWorkshopCode(queryReportRecordDto.getWorkshopCode())
                .dataWorkshopIdList(queryReportRecordDto.getWorkshopIdList())
                .modelId(model.getId())
                .status(Boolean.TRUE)
                .build();
        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);
        if (CollUtil.isEmpty(modelWorkshopCourses)) {
            throw new ServiceException("加工方案裁片全部未勾选");
        }
        List<String> modelPartIdList = modelWorkshopCourses.stream().map(ModelWorkshopCourse::getModelPartId).distinct().toList();
        ModelPartQueryDto partQueryDto = ModelPartQueryDto.builder().idList(modelPartIdList).build();
        List<ModelPart> modelPartList = modelPartBiz.queryList(partQueryDto);

        //4、分页查询工作指令单顺序号数据
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().modelId(model.getId()).build();
        cropSortQueryDto.setSortColumn("+serialNumber");
        cropSortQueryDto.setIndex(queryReportRecordDto.getIndex());
        cropSortQueryDto.setSize(queryReportRecordDto.getSize());
        cropSortQueryDto.setSerialNumber(queryReportRecordDto.getNextId());
        cropSortQueryDto.setSerialNumberList(queryReportRecordDto.getNextIdList());
        cropSortQueryDto.setInstructFormIdList(productInstructFormIdList);

        //过滤顺序号标准绑定数据
        if (queryReportRecordDto.getNextId() != null) {
            cropSortQueryDto.setSerialNumber(queryReportRecordDto.getNextId());
        }

        //按照员工查询只能去报工查询，再查一遍顺序表数据
        if (StrUtil.isNotBlank(queryReportRecordDto.getUserId())) {
            ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder()
                    .reportType(InspectTypeEnum.BH.getCode())
                    .modelId(model.getId())
//                .workshopCode(queryReportRecordDto.getWorkshopCode())
                    .workshopIdList(queryReportRecordDto.getWorkshopIdList())
                    .userId(queryReportRecordDto.getUserId())
                    .build();
            List<ReportRecord> reportRecordList = recordBiz.queryList(recordQueryDto);
            if (CollUtil.isEmpty(reportRecordList)) {
                return null;
            }
            List<Integer> nextidList = reportRecordList.stream().map(ReportRecord::getPrintNextId).distinct().toList();
            cropSortQueryDto.setSerialNumberList(nextidList);
        }

        //分页查询顺序号
        PageInfo<InstructFormCropSortViewDto> dtoPageInfo = instructFormCropSortBiz.queryInstructFormCropSortPage(cropSortQueryDto);
        if (dtoPageInfo == null) {
            return null;
        }
        //处理数据
        List<InstructFormCropSortViewDto> pageInfoList = dtoPageInfo.getList();


        //查询编号报工对应顺序号的数据
        Map<Integer, Map<String, List<ReportRecord>>> nextIdGroup = new HashMap<>();
        List<Integer> serialNumberList = pageInfoList.stream().map(InstructFormCropSortViewDto::getSerialNumber).toList();
        ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder()
                .reportType(InspectTypeEnum.BH.getCode())
                .modelId(model.getId())
                .printNextIdList(serialNumberList)
//                .workshopCode(queryReportRecordDto.getWorkshopCode())
                .workshopIdList(queryReportRecordDto.getWorkshopIdList())
                .build();
        List<ReportRecord> reportRecordList = recordBiz.queryList(recordQueryDto);
        if (CollUtil.isNotEmpty(reportRecordList)) {
            nextIdGroup = reportRecordList.stream().collect(Collectors.groupingBy(ReportRecord::getPrintNextId, Collectors.groupingBy(ReportRecord::getModelPartName)));
        }


        HashMap<String, Integer> numberMap = new HashMap<>();
        ArrayList<ObjectNode> objectNodes = new ArrayList<>(pageInfoList.size());
        Map<Integer, Map<String, List<ReportRecord>>> finalNextIdGroup = nextIdGroup;
        pageInfoList.forEach(f -> {

            //分页查询初始化数据
            pageListReportRecordInitParse(f, objectNodes, model, instructFormIdAndCountryMap, numberMap, finalNextIdGroup, modelPartList);
        });


        //处理mergeNode数据
        mergeNodeHandleSet(mergeNode, numberMap, modelPartList);


        //4、返回数据
        PageInfo<ObjectNode> pageInfo = new PageInfo<>();
        BeanUtil.copyProperties(dtoPageInfo, pageInfo);
        pageInfo.setList(objectNodes);
        return pageInfo;
    }

    private static void pageListReportRecordInitParse(InstructFormCropSortViewDto f, ArrayList<ObjectNode> objectNodes, Model model, Map<String, String> instructFormIdAndCountryMap, HashMap<String, Integer> numberMap, Map<Integer, Map<String, List<ReportRecord>>> finalNextIdGroup, List<ModelPart> modelPartList) {
        ObjectNode node = JsonUtils.createJson();
        objectNodes.add(node);
        node.put("modelCode", model.getModelCode());
        node.put("modelId", model.getId());
        node.put("articleNo", f.getArticleNo());
        node.put("color", f.getColour());
        node.put("country", instructFormIdAndCountryMap.get(f.getInstructFormId()));
        node.put("nextId", f.getSerialNumber());
        node.put("quality", f.getQuality());

        numberMap.merge("quality", f.getQuality(), Integer::sum);


        node.put("btnsStatus", 1);

        Map<String, List<ReportRecord>> partNameGroup = finalNextIdGroup.get(f.getSerialNumber());
        if (partNameGroup != null) {
            String usernameJoint = partNameGroup.values().stream().flatMap(List::stream).map(ReportRecord::getUserName).distinct().collect(Collectors.joining("/"));
            //员工
            node.put("userName", usernameJoint);

            //当前加工方案，最后一个裁片编号完成时间
            String courseDate = null;
            for (ModelPart modelPart : modelPartList) {
                //对应裁片的报工数据
                List<ReportRecord> reportRecords = partNameGroup.get(modelPart.getPartName());
                if (reportRecords != null) {
                    int reportCount = reportRecords.stream().mapToInt(ReportRecord::getReportCount).sum();
                    node.put(modelPart.getId(), reportCount);
                    numberMap.merge(modelPart.getId(), reportCount, Integer::sum);
                    courseDate = reportRecords.stream().map(ReportRecord::getReportDate).sorted().findFirst().orElse(null);
                }

                //裁片流转时间
                node.put("courseDate", courseDate);
            }
        }
    }

    private static void mergeNodeHandleSet(ObjectNode mergeNode, HashMap<String, Integer> numberMap, List<ModelPart> modelPartList) {
        //合并数量
        mergeNode.put("modelCode", "合计");
        ObjectNode json = JsonUtils.createJson();
//        json.put("rowSpan",1);
        json.put("colSpan", 7);
        mergeNode.putPOJO("modelCode_cellConfig", json);

        ObjectNode json1 = JsonUtils.createJson();
        json1.put("colSpan", 0);

        mergeNode.put("articleNo", "articleNo");
        mergeNode.putPOJO("articleNo_cellConfig", json1);

        mergeNode.put("color", "color");
        mergeNode.putPOJO("color_cellConfig", json1);

        mergeNode.put("nextId", "nextId");
        mergeNode.putPOJO("nextId_cellConfig", json1);


        mergeNode.put("country", "country");
        mergeNode.putPOJO("country_cellConfig", json1);

        mergeNode.put("userName", "userName");
        mergeNode.putPOJO("userName_cellConfig", json1);


        mergeNode.put("courseDate", "courseDate");
        mergeNode.putPOJO("courseDate_cellConfig", json1);


        mergeNode.put("quality", numberMap.get("quality"));

        for (ModelPart modelPart : modelPartList) {

            Integer reportCount = numberMap.get(modelPart.getId());
            if (reportCount != null) {
                mergeNode.put(modelPart.getId(), reportCount);
            }
        }
    }

    /**
     * 导出编号报工列表
     *
     * @param queryReportRecordDto
     * @param response
     */
    @Override
    public void exportReportRecord(ReportRecordQueryDto queryReportRecordDto, HttpServletResponse response) {
        //1、查询导出标题头
        //款号、顺序号、员工、加工方案
        String modelId = queryReportRecordDto.getModelId();
        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("款号必填");
        }
        //查询款式
        Model model = modelBiz.queryById(modelId);
        if (ObjectUtil.isEmpty(model)) {
            throw new ServiceException("当前款式不存在");
        }
        List<ExcelExportEntity> headList = new ArrayList<>();

        headList.add(new ExcelExportEntity("款式编码", "modelCode"));
        headList.add(new ExcelExportEntity("货号", "articleNo"));
        headList.add(new ExcelExportEntity("颜色", "color"));
        headList.add(new ExcelExportEntity("国家", "country"));
        headList.add(new ExcelExportEntity("顺序号", "nextId"));
        headList.add(new ExcelExportEntity("员工", "userName"));
        //裁片流转时间
        headList.add(new ExcelExportEntity("时间", "courseDate"));
        headList.add(new ExcelExportEntity("件数", "quality"));
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder()
                .dataWorkshopIdList(queryReportRecordDto.getWorkshopIdList()).modelId(model.getId()).status(Boolean.TRUE).build();
        List<ModelWorkshopCourse> workshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);
        if (CollUtil.isEmpty(workshopCourses)) {
            throw new ServiceException("当前款数据裁片未在加工方案维护");
        }

        List<String> modelPartIdList = workshopCourses.stream().map(ModelWorkshopCourse::getModelPartId).distinct().toList();
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().idList(modelPartIdList).build());
        //对应裁片
        for (ModelPart modelPart : modelPartList) {
            headList.add(new ExcelExportEntity(modelPart.getPartName(), modelPart.getId()));
        }

        //2、查出填充数据
        List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().modelId(model.getId()).countryNameJoint(queryReportRecordDto.getCountry()).build());
        if (CollUtil.isEmpty(instructSettingSorts)) {
            throw new ServiceException("查询国家没有信息");
        }
        Map<String, String> instructFormIdAndCountryMap = instructSettingSorts.stream().collect(Collectors.toMap(InstructSettingSort::getInstructFormId, InstructSettingSort::getCountryNameJoint, (k1, k2) -> k2));
        List<String> productInstructFormIdList = instructSettingSorts.stream().map(InstructSettingSort::getInstructFormId).toList();


        //4、查询工作指令单顺序号数据(查询条件设置)
        InstructFormCropSortQueryDto cropSortQueryDto = getInstructFormCropSortQueryDto(queryReportRecordDto, model, productInstructFormIdList);
        //分页查询顺序号
        List<InstructFormCropSort> sortList = instructFormCropSortBiz.queryList(cropSortQueryDto);
        if (sortList == null) {
            throw new ServiceException("当前条件查询不到顺序号数据");
        }

        //查询编号报工对应顺序号的数据
        Map<Integer, Map<String, List<ReportRecord>>> nextIdGroup = new HashMap<>();
        List<Integer> serialNumberList = sortList.stream().map(InstructFormCropSort::getSerialNumber).toList();
        ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder()
                .reportType(InspectTypeEnum.BH.getCode())
                .modelId(model.getId())
                .printNextIdList(serialNumberList)
                .workshopIdList(queryReportRecordDto.getWorkshopIdList())
                .build();
        List<ReportRecord> reportRecordList = recordBiz.queryList(recordQueryDto);
        if (CollUtil.isNotEmpty(reportRecordList)) {
            nextIdGroup = reportRecordList.stream().collect(Collectors.groupingBy(ReportRecord::getPrintNextId, Collectors.groupingBy(ReportRecord::getModelPartName)));
        }


        HashMap<String, Integer> numberMap = new HashMap<>();
        Map<Integer, Map<String, List<ReportRecord>>> finalNextIdGroup = nextIdGroup;

        //返回数据
        List<Map<String, Object>> datas = sortList.stream().map(m -> {
            Map<String, Object> map = getCropSortMap(m, model, instructFormIdAndCountryMap, finalNextIdGroup, modelPartList, numberMap);
            return map;
        }).collect(Collectors.toList());

        //合计数据处理
        Map<String, Object> map = new HashMap<>();
        map.put("courseDate", "合计");
        map.put("quality", numberMap.get("quality"));
        for (ModelPart modelPart : modelPartList) {

            Integer reportCount = numberMap.get(modelPart.getId());
            if (reportCount != null) {
                map.put(modelPart.getId(), reportCount);
            }
        }
        datas.add(map);

        try {
            ExportParams exportParams = new ExportParams();
            Workbook sheets = ExcelExportUtil.exportExcel(exportParams, headList, datas);
            String fileName = queryReportRecordDto.getModelCode() + "_款编号报工数据" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            //写入流中
            ServletOutputStream outputStream = response.getOutputStream();
            sheets.write(outputStream);
            sheets.close();
            outputStream.close();
        } catch (Exception e) {
            log.error("ReportRecordServiceImpl.exportReportRecord:" + e.getMessage());
            throw new ServiceException("导出文件异常");
        }
    }

    /**
     * 对象组装设置
     *
     * @param m
     * @param model
     * @param instructFormIdAndCountryMap
     * @param finalNextIdGroup
     * @param modelPartList
     * @param numberMap
     * @return
     */
    private static Map<String, Object> getCropSortMap(InstructFormCropSort m, Model model, Map<String, String> instructFormIdAndCountryMap, Map<Integer, Map<String, List<ReportRecord>>> finalNextIdGroup, List<ModelPart> modelPartList, HashMap<String, Integer> numberMap) {
        Map<String, Object> map = new HashMap<>();
        map.put("modelCode", model.getModelCode());
        map.put("articleNo", m.getArticleNo());
        map.put("colour", m.getColour());
        map.put("country", instructFormIdAndCountryMap.get(m.getInstructFormId()));
        map.put("nextId", m.getSerialNumber());
        map.put("quality", m.getQuality());

        Map<String, List<ReportRecord>> partNameGroup = finalNextIdGroup.get(m.getSerialNumber());
        if (partNameGroup != null) {
            String usernameJoint = partNameGroup.values().stream().flatMap(List::stream).map(ReportRecord::getUserName).distinct().collect(Collectors.joining("/"));
            //员工
            map.put("userName", usernameJoint);

            //当前加工方案，最后一个裁片编号完成时间
            String courseDate = null;
            for (ModelPart modelPart : modelPartList) {
                //对应裁片的报工数据
                List<ReportRecord> reportRecords = partNameGroup.get(modelPart.getPartName());
                if (reportRecords != null) {
                    int reportCount = reportRecords.stream().mapToInt(ReportRecord::getReportCount).sum();
                    map.put(modelPart.getId(), reportCount);
                    numberMap.merge(modelPart.getId(), reportCount, Integer::sum);
                    courseDate = reportRecords.stream().map(ReportRecord::getReportDate).sorted().findFirst().orElse(null);
                }

                //裁片流转时间
                map.put("courseDate", courseDate);
            }
        }
        return map;
    }

    private InstructFormCropSortQueryDto getInstructFormCropSortQueryDto(ReportRecordQueryDto queryReportRecordDto, Model model, List<String> productInstructFormIdList) {
        InstructFormCropSortQueryDto cropSortQueryDto = InstructFormCropSortQueryDto.builder().modelId(model.getId()).build();
        cropSortQueryDto.setSortColumn("+serialNumber");
        cropSortQueryDto.setIndex(queryReportRecordDto.getIndex());
        cropSortQueryDto.setSize(queryReportRecordDto.getSize());
        cropSortQueryDto.setSerialNumber(queryReportRecordDto.getNextId());
        cropSortQueryDto.setSerialNumberList(queryReportRecordDto.getNextIdList());
        cropSortQueryDto.setInstructFormIdList(productInstructFormIdList);


        //按照员工查询只能去报工查询，再查一遍顺序表数据
        if (StrUtil.isNotBlank(queryReportRecordDto.getUserId())) {
            ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder()
                    .reportType(InspectTypeEnum.BH.getCode())
                    .modelId(model.getId())
                    .workshopIdList(queryReportRecordDto.getWorkshopIdList())
                    .userId(queryReportRecordDto.getUserId())
                    .build();
            List<ReportRecord> reportRecordList = recordBiz.queryList(recordQueryDto);
            if (CollUtil.isEmpty(reportRecordList)) {
                throw new ServiceException("当前条件查询不到报工数据");
            }
            List<Integer> nextidList = reportRecordList.stream().map(ReportRecord::getPrintNextId).distinct().toList();
            cropSortQueryDto.setSerialNumberList(nextidList);
        }
        return cropSortQueryDto;
    }

    @Override
    public void queryReportExport(ReportRecordQueryDto queryReportRecordDto, HttpServletResponse response) {
        if (CommonStringUtils.isEmpty(queryReportRecordDto.getProductLineId()) || CollectionUtil.isEmpty(queryReportRecordDto.getWorkshopIdList())) {
            throw new CheckedException("产线 或 工段不能为空");
        }
        queryReportRecordDto.setSortColumn("+processLibId,+userId,+printNextId,+printId,-id");
        List<ReportRecord> list = recordBiz.queryList(queryReportRecordDto);
        if (CollUtil.isEmpty(list)) {
            throw new CheckedException("无数据，无法导出");
        }
        List<String> lineIdList = list.stream().map(ReportRecord::getProductLineId).collect(Collectors.toList());
        // 处理线体名称
        List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, HangerLineViewDto::getLineName));
        List<ReportRecordCropGetVo> result = new ArrayList<>();
        for (ReportRecord i : list) {
            ReportRecordCropGetVo vo = new ReportRecordCropGetVo();
            BeanUtils.copyProperties(i, vo);
            vo.setProcessLibName(i.getProcessLibName());
            vo.setLineName(lineMap.getOrDefault(i.getProductLineId(), ""));
            result.add(vo);
        }
        ExcelUtil.exportExcel(result, "ReportRecordDetail", ReportRecordCropGetVo.class, response);
    }


    /**
     * 虚构一个编号报工的工序
     *
     * @return
     */
    private DataProcessLibViewDto buildBianHaoProcessLib() {
        //从redis查找工段
        DataWorkshopViewDto workshop = getDataWorkshopViewDtoByRedis("编号");
        DataProcessLibViewDto processLibViewDto = new DataProcessLibViewDto();
        processLibViewDto.setId("");
        processLibViewDto.setProcessCode("");
        processLibViewDto.setProcessName("编号报工");
        processLibViewDto.setWorkshop(workshop.getId());
        processLibViewDto.setWorkshopName(workshop.getName());
        processLibViewDto.setWorkshopCode(workshop.getCode());
        return processLibViewDto;
    }

    private DataProcessLibViewDto buildFenBaoProcessLib() {
        //从redis查找工段
        DataWorkshopViewDto workshop = getDataWorkshopViewDtoByRedis("分包");
        DataProcessLibViewDto processLibViewDto = new DataProcessLibViewDto();
        processLibViewDto.setId("");
        processLibViewDto.setProcessCode("");
        processLibViewDto.setProcessName("");
        processLibViewDto.setWorkshop(workshop.getId());
        processLibViewDto.setWorkshopName(workshop.getName());
        processLibViewDto.setWorkshopCode(workshop.getCode());
        return processLibViewDto;
    }

    private DataWorkshopViewDto getDataWorkshopViewDtoByRedis(String dataWorkshopName) {
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.DATA_WORKSHOP_NAME + dataWorkshopName;
        DataWorkshopViewDto workshop = RedisUtils.getCacheObject(redisKey);
        if (Objects.isNull(workshop)) {
            List<DataWorkshopViewDto> workshopViewDtoList = workshopClient.queryList(DataWorkshopQueryDto.builder().name(dataWorkshopName).build());
            if (CollectionUtil.isEmpty(workshopViewDtoList)) {
                throw new ServiceException(dataWorkshopName + " 工段 不存在; 请先在 基础数据-工段管理 配置相关工段");
            }
            workshop = workshopViewDtoList.get(0);
            RedisUtils.setCacheObject(redisKey, workshop, Duration.ofHours(4));
        }
        return workshop;
    }

    private ReportRecordAddDto buildReportRecordAddDto(DataProcessLibViewDto processLibViewDto,
                                                       InstructFormPrintViewDto printViewDto, Byte reportType,
                                                       String lineId, String productDeptId, ReportRecordBagPostVoV2.ProcessInfo processInfo) {
        ModelColourGroup modelColourGroup = modelColourGroupBiz.queryByModel(ModelColourGroupQueryDto.builder().
                eqModelId(printViewDto.getModelId()).colourArticleNo(printViewDto.getArticleNo()).build());
        Model model = modelBiz.queryById(printViewDto.getModelId());
        ReportRecordAddDto dto = new ReportRecordAddDto();
        dto.setBedNumber(printViewDto.getBedNumber());
        dto.setModelPartCode(printViewDto.getModelPartCode());
        dto.setModelPartName(printViewDto.getModelPartName());
        dto.setPrintId(printViewDto.getId());
        dto.setPrintCropTimes(printViewDto.getCropTimes());
        dto.setPrintPartCode(printViewDto.getPartCode());
        dto.setPrintNextId(printViewDto.getNextId());
        dto.setPrintPackageNumber(printViewDto.getPackageNumber());
        dto.setPrintNumber(printViewDto.getNumber());
        dto.setPrintPiecesCopy(printViewDto.getPiecesCopy());
        dto.setPrintPgNumber(printViewDto.getPgNumber());
        dto.setPrintFlowDirection(printViewDto.getFlowDirection());
        dto.setPrintSort(printViewDto.getSort());
        dto.setPrintCode(printViewDto.getCode());
        String bagUnique = printViewDto.getInstructFormId() + "," + printViewDto.getBedNumber() + "," + printViewDto.getNextId() + "," + printViewDto.getModelPartId();
        dto.setBagUnique(bagUnique);
        dto.setProcessLibId(processLibViewDto.getId());
        dto.setProcessLibCode(processLibViewDto.getProcessCode());
        dto.setProcessLibName(processLibViewDto.getProcessName());
        dto.setWorkshopId(processLibViewDto.getWorkshop());
        dto.setWorkshopName(processLibViewDto.getWorkshopName());
        dto.setWorkshopCode(processLibViewDto.getWorkshopCode());
        dto.setCropCode(printViewDto.getCropCode());
        dto.setModelId(printViewDto.getModelId());
        dto.setModelCode(model.getModelCode());
        dto.setStyleClassifyId(model.getStyleClassifyId());
        dto.setStyleClassifyName(model.getStyleClassifyName());
        dto.setModelColourGroupId(modelColourGroup.getId());
        dto.setColourDetails(modelColourGroup.getColourDetails());
        dto.setArticleNo(modelColourGroup.getColourArticleNo());
        LoginUser loginUser = LoginHelper.getLoginUser();
        assert loginUser != null;
        dto.setDeptId(loginUser.getDeptId());
        dto.setUserId(loginUser.getUserId());
        dto.setWorkNo(loginUser.getUsername());
        dto.setUserName(loginUser.getNickname());
        dto.setMeasures(printViewDto.getMeasures());
        if (processInfo != null) {
            dto.setReportCount(processInfo.getNumber());
        } else {
            dto.setReportCount(printViewDto.getNumber());
        }
        dto.setReportDate(CommonDateUtils.getDate());
        dto.setFinished((byte) 1);
        dto.setReportType(reportType);
        // 放入产线主键
        dto.setProductLineId(lineId);
        dto.setProductDeptId(productDeptId);
        dto.setInstructFormId(printViewDto.getInstructFormId());
        dto.setItemColour(printViewDto.getItemColour());
        return dto;
    }


    @Override
    public PageInfo<ReportRecordViewDto> queryReportRecordGroupByPart(ReportRecordQueryDto queryReportRecordDto,
                                                                      JSONObject totalJb, List<TotalVO> totalNum) {
        if (CollUtil.isNotEmpty(queryReportRecordDto.getReportDateList())) {
            queryReportRecordDto.setStartReportDate(queryReportRecordDto.getReportDateList().get(0));
            queryReportRecordDto.setEndReportDate(queryReportRecordDto.getReportDateList().get(1));
            // 由于此处是范围查询，并且mp中有 in 报工日期的条件  所以这里置空
            queryReportRecordDto.setReportDateList(null);
        } else {
            queryReportRecordDto.setStartReportDate(LocalDate.now().with(TemporalAdjusters.firstDayOfMonth()).toString());
            queryReportRecordDto.setEndReportDate(LocalDate.now().with(TemporalAdjusters.lastDayOfMonth()).toString());
        }
        queryReportRecordDto.setReportType(InspectTypeEnum.BH.getCode());
        PageInfo<ReportRecordViewDto> pageInfo = recordBiz.queryReportRecordGroupByPart(queryReportRecordDto);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return null;
        }
        // 顺序号件数合计与报工合计
        totalJb.put("printNumber", pageInfo.getList().stream().filter(item -> item.getPrintNumber() != null).mapToInt(ReportRecordViewDto::getPrintNumber).sum());
        totalJb.put("reportCount", pageInfo.getList().stream().filter(item -> item.getReportCount() != null).mapToInt(ReportRecordViewDto::getReportCount).sum());

        //需要做整个查询的汇总，所以这里需要重新查询一次数据
        List<ReportRecordViewDto> totalSumList = recordBiz.queryReportRecordListGroupByPart(queryReportRecordDto);
        //包含这些就是花片汇总
        List<String> flowDirectionList = List.of("印绣", "印", "绣", "贴合", "激光", "膜");
        //汇总处理
        int count1 = totalSumList.stream()
                .filter(f -> {
                    if (StrUtil.isBlank(f.getPrintFlowDirection())) {
                        return false;
                    }
                    return Arrays.stream(f.getPrintFlowDirection().split(",")).anyMatch(flowDirectionList::contains);
                }).mapToInt(ReportRecordViewDto::getReportCount).sum();
        TotalVO totalVO = new TotalVO();
        totalVO.setTitle("花片汇总");
        totalVO.setNumber(count1 + "");
        totalNum.add(totalVO);

        //所有减去花片汇总
        int count2 = totalSumList.stream().mapToInt(ReportRecordViewDto::getReportCount).sum() - count1;
        totalVO = new TotalVO();
        totalVO.setTitle("大货汇总");
        totalVO.setNumber(count2 + "");
        totalNum.add(totalVO);
        return pageInfo;
    }

    @Override
    public void exportReportRecordGroupByPart(ReportRecordQueryDto queryReportRecordDto, HttpServletResponse response) {
        if (StrUtil.isBlank(queryReportRecordDto.getModelCode())) {
            throw new ServiceException("款号不能为空");
        }
        Model model = modelBiz.queryByModel(ModelQueryDto.builder().eqModelCode(queryReportRecordDto.getModelCode()).build());
        if (ObjectUtil.isEmpty(model)) {
            throw new ServiceException("当前款式不存在");
        }
        queryReportRecordDto.setReportType(InspectTypeEnum.BH.getCode());
        List<ReportRecordViewDto> reportRecordViewDtos = recordBiz.queryReportRecordListGroupByPart(queryReportRecordDto);
        if (CollUtil.isEmpty(reportRecordViewDtos)) {
            throw new ServiceException("当前无数据");
        }
        int printNumberSum = reportRecordViewDtos.stream().filter(item -> item.getPrintNumber() != null).mapToInt(ReportRecordViewDto::getPrintNumber).sum();
        int reportCountSum = reportRecordViewDtos.stream().filter(item -> item.getReportCount() != null).mapToInt(ReportRecordViewDto::getReportCount).sum();
        List<EasyPoiReportRecordByPart> easyPoiList = BeanUtil.copyToList(reportRecordViewDtos, EasyPoiReportRecordByPart.class);
        easyPoiList.add(EasyPoiReportRecordByPart.builder().modelPartName("合计").printNumber(printNumberSum).reportCount(reportCountSum).build());
        ExcelUtil.exportExcel(easyPoiList, "编号报工明细表", EasyPoiReportRecordByPart.class, response);
    }

    /**
     * 查询当天车缝线外报工明细
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordBHGetVo }>
     */
    @Override
    public List<ReportRecordBHGetVo> queryTodayOutLineReportRecord(ReportRecordQueryDto queryDto) {
        //报工日期
        String reportDate = LocalDateTimeUtil.format(LocalDate.now(), "yyyy-MM-dd");
        //报工人
        String userId = LoginHelper.getUserId();
        List<ReportRecord> reportRecords = recordBiz.queryList(ReportRecordQueryDto.builder()
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode())
                .reportDate(reportDate)
                .processLibName(queryDto.getProcessLibName())
                .printNextId(queryDto.getPrintNextId())
                .eqUserId(userId).build());
        if (CollUtil.isEmpty(reportRecords)) {
            return null;
        }
        //产线键值对
        List<String> lineIdList = reportRecords.stream().map(ReportRecord::getProductLineId).distinct().toList();
        List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        Map<String, HangerLineViewDto> lineMap = null;
        if (CollUtil.isNotEmpty(lineList)) {
            lineMap = lineList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, Function.identity()));
        }

        List<ReportRecordBHGetVo> returnList = new ArrayList<>();
        Map<String, HangerLineViewDto> finalLineMap = lineMap;
        reportRecords.stream().collect(Collectors.groupingBy(i -> i.getProductLineId() + i.getModelId())).forEach((param, tmpList) -> {
            //取值所用临时对象
            ReportRecord reportRecord = tmpList.get(0);
            //拼装对象
            ReportRecordBHGetVo tmpVo = new ReportRecordBHGetVo();
            if (CollUtil.isNotEmpty(finalLineMap) && finalLineMap.containsKey(reportRecord.getProductLineId())) {
                tmpVo.setLineName(finalLineMap.get(reportRecord.getProductLineId()).getLineName());
            }
            tmpVo.setModelCode(reportRecord.getModelCode());
            tmpVo.setTotalCount(tmpList.stream().mapToInt(ReportRecord::getReportCount).sum());
            tmpVo.setReportRecordGetVoList(ReportRecordMapper.INSTANCE.entityList2VoList(tmpList));
            returnList.add(tmpVo);
        });
        return returnList;
    }

    /**
     * 提交配片报工
     *
     * @param addDto 添加dto
     */
    @Override
    public void submitPartFitting(ReportRecordAddDto addDto) {
        //获取指定工序
        DataProcessLibViewDto processInfo = dataProcessLibClient.queryModel(DataProcessLibQueryDto.builder().eqProcessCode(DefaultProcess.FOOTAGE.getCode()).build());

        ReportRecordBagPostVoV2 request = new ReportRecordBagPostVoV2();
        request.setBagIdList(CollUtil.toList(addDto.getInstructFormPrintId()));
        request.setLineId("-");
        ReportRecordBagPostVoV2.ProcessInfo saveProcess = new ReportRecordBagPostVoV2.ProcessInfo();
        saveProcess.setProcessLibId(processInfo.getId());
        saveProcess.setProcessLibName(processInfo.getProcessName());
        saveProcess.setProcessLibCode(processInfo.getProcessCode());
        saveProcess.setNumber(addDto.getReportNum());
        saveProcess.setWorkshopId(processInfo.getWorkshop());
        request.setProcessInfoList(CollUtil.toList(saveProcess));

        //生产产线
        if (StrUtil.isNotBlank(addDto.getDeptId())) {
            //根据班组查询产线
            List<LineDeptViewDto> lineDeptViewDtos = hangerLineDeptClient.queryList(LineDeptQueryDto.builder().deptId(addDto.getDeptId()).build());
            if (CollUtil.isNotEmpty(lineDeptViewDtos)) {
                request.setLineId(lineDeptViewDtos.get(0).getHangerLineId());
            }
            //生产班组
            request.setDeptId(addDto.getDeptId());
        } else {

            //做兼容，防止app未更新，这里没有班组
            //没有班组数据，根据菲票查询派工数据（按照扫码逻辑来）
            InstructFormPrintViewDto printViewDto = instructFormPrintClient.queryBySimpleId(addDto.getInstructFormPrintId());
            if (printViewDto == null) {
                throw new CheckedException("获取不到对应的菲票");
            }
            List<DispatchViewDto> dispatchViewDtos = hangerDispatchClient.queryList(com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto.builder().modelId(printViewDto.getModelId()).articleNo(printViewDto.getArticleNo()).build());
            if (CollUtil.isNotEmpty(dispatchViewDtos)) {
                DispatchViewDto result = dispatchViewDtos.get(0);
                //生产班组
                request.setDeptId(result.getDeptId());

                //根据班组查询产线
                List<LineDeptViewDto> lineDeptViewDtos = hangerLineDeptClient.queryList(LineDeptQueryDto.builder().deptId(result.getDeptId()).build());
                if (CollUtil.isNotEmpty(lineDeptViewDtos)) {
                    request.setLineId(lineDeptViewDtos.get(0).getHangerLineId());
                }
            }
        }

        this.hangerReportAdd(request);
    }

    /**
     * 查询报工记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordViewDto }>
     */
    @Override
    public List<ReportRecordViewDto> queryReportList(ReportRecordQueryDto queryDto) {
        //获取当前菲票
        InstructFormPrintViewDto print = instructFormPrintClient.queryBySimpleId(queryDto.getInstructFormPrintId());
        //查询报工记录
        List<ReportRecord> reportRecords = recordBiz.querySomeColumnList(ReportRecordQueryDto.builder()
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode())
                .modelId(print.getModelId()).articleNo(print.getArticleNo()).printNextId(print.getNextId()).build());
        return ReportRecordMapper.INSTANCE.entityList2ViewDtoList(reportRecords);
    }

    @Override
    public Boolean delete(String id) {

        ReportRecord reportRecord = recordBiz.queryById(id);
        if (reportRecord == null) {
            throw new ServiceException("报工数据不存在");
        }
        //删除报工行数据
        boolean removeByIdFlg = recordBiz.removeById(id);

        //修改老厂数据
        List<OutlineSumViewDto> alreadySumReportList = outlineSumClient.queryList(OutlineSumQueryDto.builder()
                .modelId(reportRecord.getModelId()).articleNo(reportRecord.getArticleNo())
                .printNextId(reportRecord.getPrintNextId())
                .reportDate(LocalDate.parse(reportRecord.getReportDate()))
                .reportPersonId(reportRecord.getUserId())
                .processCode(reportRecord.getProcessLibCode())
                .build());

        //修改老厂的报工数据
        if (CollUtil.isNotEmpty(alreadySumReportList)) {
            OutlineSumViewDto sumViewDto = alreadySumReportList.get(0);
            sumViewDto.setReportNum(sumViewDto.getReportNum() - reportRecord.getReportCount());

            OutLineSumBatchModifyDto modifyDto = new OutLineSumBatchModifyDto();
            modifyDto.setModifyDtoList(List.of(ReportRecordMapper.INSTANCE.outLineSumViewDto2ModifyDto(sumViewDto)));
            outlineSumClient.batchModify(modifyDto);
        }

        return removeByIdFlg;
    }

    /**
     * 删除报工数据
     *
     * @param id
     * @return
     */
    @Override
    public Boolean deleteById(String id) {

        ReportRecord reportRecord = recordBiz.queryById(id);
        if (StrUtil.isBlank(reportRecord.getInstructFormMarkerPropId())) {
            return false;
        }

        //根据报工查询裁片超市删除
        cropSupermarketClient.deleteByModel(CropSupermarketQueryDto
                .builder()
                .modelId(reportRecord.getModelId())
                .partCode(reportRecord.getPrintPartCode())
                .instructFormMarkerPropId(reportRecord.getInstructFormMarkerPropId())
                .measures(reportRecord.getMeasures())
                .measuresSort(reportRecord.getMeasuresSort())
                .bedNumber(reportRecord.getBedNumber())
                .build());

        return recordBiz.delete(id);
    }

    @Override
    public Boolean batchPass(ReportRecordPutVo putVo) {
        if (CollUtil.isEmpty(putVo.getIdList())) {
            throw new ServiceException("未勾选审核数据");
        }
        List<ReportRecord> reportRecords = recordBiz.queryList(ReportRecordQueryDto.builder().idList(putVo.getIdList()).build());
        if (CollUtil.isEmpty(reportRecords)) {
            throw new ServiceException("未找到对应的数据");
        }
        //报工数量查询
        Map<String, Integer> reportCountMap = reportRecords.stream().collect(Collectors.toMap(ReportRecord::getId, ReportRecord::getReportCount));

        List<ReportRecord> recordCrops = putVo.getIdList()
                .stream().map(m -> {
                    ReportRecord reportRecord = ReportRecord.builder().id(m).auditStatus(YieldApproveStatus.APPROVE.getCode().byteValue()).build();
                    Integer reportCount = reportCountMap.get(m);
                    if (putVo.getAuditCount() == null) {
                        reportRecord.setAuditCount(reportCount);
                    } else if (reportCount < putVo.getAuditCount()) {
                        throw new ServiceException("审核数量不能大于报工数量");
                    } else {
                        reportRecord.setAuditCount(putVo.getAuditCount());
                    }
                    reportRecord.setAuditor(LoginHelper.getUserId());
                    reportRecord.setAuditName(LoginHelper.getNickname());
                    reportRecord.setAuditTime(LocalDateTime.now());
                    return reportRecord;
                }).toList();
        return recordBiz.updateBatchById(recordCrops);
    }

    @Override
    public Boolean batchReject(ReportRecordPutVo putVo) {
        if (CollUtil.isEmpty(putVo.getIdList())) {
            throw new ServiceException("未勾选审核数据");
        }
        List<ReportRecord> recordCrops = putVo.getIdList()
                .stream().map(m -> ReportRecord.builder().id(m).auditStatus(YieldApproveStatus.REJECT.getCode().byteValue()).build()).toList();
        return recordBiz.updateBatchById(recordCrops);
    }


    @Override
    public PageInfo<ReportRecordViewDto> queryReportRecordDetailPage(ReportRecordQueryDto queryReportRecordDto) {

        if (StrUtil.isBlank(queryReportRecordDto.getModelId()) || queryReportRecordDto.getNextId() == null) {
            throw new ServiceException("顺序号,款信息必填");
        }
        //报表行数据
        ReportRecordQueryDto recordQueryDto = ReportRecordQueryDto.builder()
                .reportType(InspectTypeEnum.BH.getCode())
                .modelId(queryReportRecordDto.getModelId())
                .printNextId(queryReportRecordDto.getNextId())
                .index(queryReportRecordDto.getIndex())
                .size(queryReportRecordDto.getSize()).build();
        return recordBiz.queryReportRecordPage(recordQueryDto);
    }

    @Override
    public List<ReportGroupCheckViewDto> queryGroupVsTotalCheck(ReportRecordQueryDto dto) {
        List<OutlineSumViewDto> outlineSumViewDtos = outlineSumClient.queryList(OutlineSumQueryDto.builder().articleNo(dto.getArticleNo()).modelCode(dto.getModelCode()).build());
        if (CollUtil.isEmpty(outlineSumViewDtos)) {
            return Collections.emptyList();
        }
        // Step 1: 按尺码分组统计总检数量
        Map<String, Integer> totalCheckSizeMap = outlineSumViewDtos.stream()
                .filter(outlineSumViewDto -> DefaultProcess.FINAL_CHECK.getCode().equals(outlineSumViewDto.getProcessCode()))
                .filter(outlineSumViewDto -> StrUtil.isNotBlank(outlineSumViewDto.getMeasures())) // 过滤尺码为空
                .collect(Collectors.groupingBy(OutlineSumViewDto::getMeasures,
                        Collectors.summingInt(OutlineSumViewDto::getReportNum)));

        // Step 2: 按尺码分组统计组检数量
        Map<String, Integer> groupCountMap = outlineSumViewDtos.stream()
                .filter(outlineSumViewDto -> DefaultProcess.GROUP_CHECK.getCode().equals(outlineSumViewDto.getProcessCode()))
                .filter(outlineSumViewDto -> StrUtil.isNotBlank(outlineSumViewDto.getMeasures())) // 过滤尺码为空
                .collect(Collectors.groupingBy(OutlineSumViewDto::getMeasures,
                        Collectors.summingInt(OutlineSumViewDto::getReportNum)));


        // Step 3: 获取所有尺码集合用于遍历
        Set<String> allSizes = new HashSet<>();
        allSizes.addAll(groupCountMap.keySet());
        allSizes.addAll(totalCheckSizeMap.keySet());

        // Step 4: 构建最终结果
        List<ReportGroupCheckViewDto> result = new ArrayList<>();

        for (String size : allSizes) {
            Integer groupCount = groupCountMap.getOrDefault(size, 0);
            Integer totalCheckCount = totalCheckSizeMap.getOrDefault(size, 0);
            Integer remainingCount = groupCount - totalCheckCount;

            if (remainingCount <= 0) {
                continue; // 不显示已满的尺码
            }

            // Step 5: 查询一个示例记录用于填充基础信息（如款号、颜色、工序等）
            ReportRecord sample = null;

            // 先从组检记录中找一个示例行
            Optional<ReportRecord> sampleOpt = outlineSumViewDtos.stream()
                    .filter(sumViewDto -> DefaultProcess.GROUP_CHECK.getCode().equals(sumViewDto.getProcessCode()) &&
                            sumViewDto.getMeasures() != null && sumViewDto.getMeasures().equals(size))
                    .map(sumViewDto -> {
                        ReportRecord record = new ReportRecord();
                        record.setModelCode(sumViewDto.getModelCode());
                        record.setColourDetails(sumViewDto.getColor());
                        record.setProcessLibName(sumViewDto.getProcessName());
                        record.setProcessLibCode(sumViewDto.getProcessCode());
                        return record;
                    })
                    .findFirst();

            if (sampleOpt.isEmpty()) {
                continue; // 没有找到基础信息则跳过
            }
            sample = sampleOpt.get();

            // Step 6: 构建单个 SizeCount
            ReportGroupCheckViewDto.SizeCount sizeCount = new ReportGroupCheckViewDto.SizeCount(size, groupCount, 0, remainingCount);

            // Step 7: 构建主 DTO 并添加到结果
            ReportGroupCheckViewDto viewDto = ReportGroupCheckViewDto.builder()
                    .modelCode(sample.getModelCode())
                    .color(sample.getColourDetails())
                    .processLibName(DefaultProcess.FINAL_CHECK.getName())
                    .processLibCode(DefaultProcess.FINAL_CHECK.getCode())
                    .groupCount(groupCount)
                    .totalCheckCount(totalCheckCount)
                    .remainingCount(remainingCount)
                    .build();

            viewDto.setSizeCounts(Collections.singletonList(sizeCount));
            result.add(viewDto);

        }
        return result;
    }

    /**
     * 获取主身布种代码
     *
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return modelColourGroupService.queryArticleNoIndexPartCode(queryDto);
    }
}

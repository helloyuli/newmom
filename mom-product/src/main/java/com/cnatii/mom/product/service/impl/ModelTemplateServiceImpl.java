package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.cloud.commons.lang.StringUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountRoleClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.AuditProcessConfigClient;
import com.cnatii.mom.common.data.client.AuditProcessConfigConfirmClient;
import com.cnatii.mom.common.data.client.DataComponentClient;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.query.DataComponentQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.cnatii.mom.common.data.dto.view.DataComponentViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.AuditProcessConfigEnum;
import com.cnatii.mom.common.enums.product.*;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.dto.add.ModelTemplateAddDto;
import com.cnatii.mom.common.product.dto.add.ModelTemplateDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateBatchAuditDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateDetailModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ModelTemplateDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateLendDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateLendViewDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ModelTemplateDetailMapper;
import com.cnatii.mom.product.mapper.ModelTemplateLendMapper;
import com.cnatii.mom.product.mapper.ModelTemplateMapper;
import com.cnatii.mom.product.service.ModelTemplateService;
import com.cnatii.mom.product.vo.output.EasyPoiTemplateVo;
import com.cnatii.mom.product.vo.output.ModelTemplateReportGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;


/**
 * <p>
 * 模板管理主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Slf4j
@Service
public class ModelTemplateServiceImpl implements ModelTemplateService {

    @Resource
    private ModelTemplateBiz biz;

    @Resource
    private ModelTemplateDetailBiz detailBiz;

    @Resource
    private ModelTemplateLendBiz modelTemplateLendBiz;

    @Resource
    private ModelTemplateLendDetailBiz modelTemplateLendDetailBiz;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private ModelTemplateDetailBiz modelTemplateDetailBiz;

    @Resource
    private ModelBiz modelBiz;

    @Resource
    private DataComponentClient componentClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private AccountRoleClient accountRoleClient;

    @Resource
    private AuditProcessConfigClient auditProcessConfigClient;

    @Resource
    private AuditProcessConfigConfirmClient auditProcessConfigConfirmClient;

    @Resource
    private AccountDeptClient accountDeptClient;


    /**
     * 模板申请分页查询
     *
     * @param queryModelTemplateDto
     * @return
     */
    @Override
    public PageInfo<ModelTemplateViewDto> queryModelTemplatePage(ModelTemplateQueryDto queryModelTemplateDto) {
        initQueryDto(queryModelTemplateDto);
        PageInfo<ModelTemplateViewDto> modelTemplateViewDtoPageInfo = biz.queryModelTemplatePage(queryModelTemplateDto);
        if (modelTemplateViewDtoPageInfo == null) {
            return null;
        }
        List<String> modelTemplateList = modelTemplateViewDtoPageInfo.getList().stream().map(ModelTemplateViewDto::getId).toList();
        //查询模板详情中得部件
        List<ModelTemplateDetail> modelTemplateDetails = modelTemplateDetailBiz.queryList(ModelTemplateDetailQueryDto.builder().templateIdList(modelTemplateList).build());
        Map<String, List<ModelTemplateDetail>> templateDetailgroup = new HashMap<>();
        if (CollUtil.isNotEmpty(modelTemplateDetails)) {
            templateDetailgroup = modelTemplateDetails.stream().collect(Collectors.groupingBy(ModelTemplateDetail::getTemplateId));
        }

        // 查询借出/归还的模板详情
        Map<String, List<ModelTemplateLendDetail>> modelTemplateLendDetailMap = new HashMap<>();
        List<ModelTemplateLendDetail> modelTemplateLendDetails = modelTemplateLendDetailBiz.queryList(ModelTemplateLendDetailQueryDto.builder().templateIdList(modelTemplateList).build());
        if (CollUtil.isNotEmpty(modelTemplateLendDetails)){
            modelTemplateLendDetailMap = modelTemplateLendDetails.stream().collect(Collectors.groupingBy(ModelTemplateLendDetail::getTemplateId));
        }

        //查询最后的领用人和领用时间
        List<ModelTemplateLend> modelTemplateLends = modelTemplateLendBiz.queryList(ModelTemplateLendQueryDto.builder()
                .templateIdList(modelTemplateList).lendType(LendType.LEND.getCode()).build());
        Map<String, List<ModelTemplateLend>> lateLendsListMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelTemplateLends)) {
            lateLendsListMap = modelTemplateLends.stream().collect(Collectors.groupingBy(ModelTemplateLend::getTemplateId));
        }
        List<ModelTemplateViewDto> list = modelTemplateViewDtoPageInfo.getList();

        // 提取款式主键信息
        List<String> modelIds = list.stream().map(ModelTemplateViewDto::getModelId).distinct().toList();
        Map<String, Integer> modelMap = getModelMap(modelIds);

        for (ModelTemplateViewDto modelTemplateViewDto : list) {
            handleData(modelTemplateViewDto, templateDetailgroup, lateLendsListMap,modelTemplateLendDetailMap, modelMap);
        }
        return modelTemplateViewDtoPageInfo;

    }

    /**
     *  获取模型列表
     *
     * @param modelIds 模型ID
     * @return {@link Map }<{@link String }, {@link Model }>
     */
    private Map<String, Integer> getModelMap(List<String> modelIds) {
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelIds).build());
        if (CollUtil.isEmpty(modelList)) {
            return new HashMap<>();
        }
        return modelList.stream().filter(model -> model.getReproduceTimes() != null).collect(Collectors.toMap(Model::getId, Model::getReproduceTimes));
    }


    private static void handleData(ModelTemplateViewDto modelTemplateViewDto, Map<String, List<ModelTemplateDetail>> templateDetailgroup,
                                   Map<String, List<ModelTemplateLend>> lateLendsListMap,Map<String, List<ModelTemplateLendDetail>> modelTemplateLendDetailMap, Map<String, Integer> modelMap) {
        modelTemplateViewDto.setApplyTypeName(TemplateApplyStatusEnum.getNameByCode(modelTemplateViewDto.getApplyType()));
        modelTemplateViewDto.setDataStatusName(TemplateStatusEnum.getNameByCode(modelTemplateViewDto.getDataStatus()));
        extracted(modelTemplateViewDto);
        if (modelTemplateViewDto.getPlanFinishDate() != null) {
            if (modelTemplateViewDto.getPlanFinishDate().isEqual(LocalDate.now()) && (modelTemplateViewDto.getDataStatus() == 0 || modelTemplateViewDto.getDataStatus() == 1)) {
                modelTemplateViewDto.setFinishDateType(TemplateFinishDateType.TO_BE_FINISHED.getName());
                modelTemplateViewDto.setRowColorType("3");
            }
            if (modelTemplateViewDto.getPlanFinishDate().isBefore(LocalDate.now()) && (modelTemplateViewDto.getDataStatus() == 0 || modelTemplateViewDto.getDataStatus() == 1)) {
                modelTemplateViewDto.setFinishDateType(TemplateFinishDateType.FINISHED.getName());
                modelTemplateViewDto.setRowColorType("3");
            }
        }
        if (CollUtil.isNotEmpty(templateDetailgroup) && templateDetailgroup.containsKey(modelTemplateViewDto.getId())) {
            List<ModelTemplateDetail> templateDetailList = getModelTemplateDetails(modelTemplateViewDto, templateDetailgroup);
            // 领出数量
            Long lendNumber = 0L;
            // 归还数量
            Long returnNumber = 0L;
            Long finishNumber = templateDetailList.stream().filter(f -> f.getFinishNumber()!= null).map(ModelTemplateDetail::getFinishNumber).reduce(Long::sum).orElse(0L);
            if (modelTemplateLendDetailMap.containsKey(modelTemplateViewDto.getId())){
                lendNumber = modelTemplateLendDetailMap.get(modelTemplateViewDto.getId()).stream().filter(f -> f.getLendType().equals(LendType.LEND.getCode())).map(ModelTemplateLendDetail::getLendNumber).reduce(Long::sum).orElse(0L);
                returnNumber = modelTemplateLendDetailMap.get(modelTemplateViewDto.getId()).stream().filter(f -> f.getLendType().equals(LendType.RETURN.getCode())).map(ModelTemplateLendDetail::getLendNumber).reduce(Long::sum).orElse(0L);
            }
            // 剩余数量
            modelTemplateViewDto.setRemainNumber(finishNumber > lendNumber ? finishNumber - lendNumber: 0L);
            // 已借出数量
            modelTemplateViewDto.setBorrowNumber(lendNumber);
            // 已回收数量
            modelTemplateViewDto.setReturnNumber(returnNumber);
        }

        if (CollUtil.isNotEmpty(lateLendsListMap) && lateLendsListMap.containsKey(modelTemplateViewDto.getId())) {
            List<ModelTemplateLend> templateLends = lateLendsListMap.get(modelTemplateViewDto.getId());
            if (CollUtil.isNotEmpty(templateLends)) {
                List<ModelTemplateLend> templateLendsList = templateLends.stream().sorted(Comparator.comparing(ModelTemplateLend::getLendDate).reversed()).toList();
                ModelTemplateLend templateLend = templateLendsList.get(0);
                modelTemplateViewDto.setLendDate(templateLend.getLendDate());
                modelTemplateViewDto.setLendPersonName(templateLend.getLendPersonName());
            }
        }

        Integer reproduceTimes = modelMap.get(modelTemplateViewDto.getModelId());
        if (reproduceTimes != null) {
            modelTemplateViewDto.setStageName(modelTemplateViewDto.getStageName() + "(复" + reproduceTimes + ")");
        }

    }

    private static List<ModelTemplateDetail> getModelTemplateDetails(ModelTemplateViewDto modelTemplateViewDto, Map<String, List<ModelTemplateDetail>> templateDetailgroup) {
        List<ModelTemplateDetail> templateDetailList = templateDetailgroup.get(modelTemplateViewDto.getId());
        modelTemplateViewDto.setSumApplyNumber(templateDetailList.stream().mapToLong(ModelTemplateDetail::getApplyNumber).sum());
        if (CollUtil.isNotEmpty(templateDetailList)) {
            String modelPartName = templateDetailList.stream()
                    .filter(f -> f.getReceiveType().equals(ReceiveType.MODEL.getCode())).map(ModelTemplateDetail::getPartName)
                    .collect(Collectors.joining(","));
            String machineModelPartName = templateDetailList.stream()
                    .filter(f -> f.getReceiveType().equals(ReceiveType.MACHINE_MODEL.getCode())).map(ModelTemplateDetail::getPartName)
                    .collect(Collectors.joining(","));
            String modelPartMemo = templateDetailList.stream()
                    .filter(f -> f.getReceiveType().equals(ReceiveType.MODEL.getCode())).map(ModelTemplateDetail::getMemo)
                    .findFirst().orElse("");
            String machineModelPartMemo = templateDetailList.stream()
                    .filter(f -> f.getReceiveType().equals(ReceiveType.MACHINE_MODEL.getCode())).map(ModelTemplateDetail::getMemo)
                    .findFirst().orElse("");
            modelTemplateViewDto.setModelPartNameStr(modelPartName);
            modelTemplateViewDto.setMachineModelPartNameStr(machineModelPartName);
            modelTemplateViewDto.setModelPartMemo(modelPartMemo);
            modelTemplateViewDto.setMachineMemo(machineModelPartMemo);

            String patternModelPartName = templateDetailList.stream()
                    .filter(f -> f.getReceiveType().equals(ReceiveType.PATTERN_MODEL.getCode())).map(ModelTemplateDetail::getPartName)
                    .collect(Collectors.joining(","));

            String patternModelPartMemo = templateDetailList.stream()
                    .filter(f -> f.getReceiveType().equals(ReceiveType.PATTERN_MODEL.getCode())).map(ModelTemplateDetail::getMemo)
                    .findFirst().orElse("");

            modelTemplateViewDto.setPatternModelPartNameStr(patternModelPartName);
            modelTemplateViewDto.setPatternMemo(patternModelPartMemo);

            String otherModelPartName = templateDetailList.stream()
                    .filter(f -> f.getReceiveType().equals(ReceiveType.OTHER_MODEL.getCode())).map(ModelTemplateDetail::getPartName)
                    .collect(Collectors.joining(","));
            String otherModelPartMemo = templateDetailList.stream()
                    .filter(f -> f.getReceiveType().equals(ReceiveType.OTHER_MODEL.getCode())).map(ModelTemplateDetail::getMemo)
                    .findFirst().orElse("");

            modelTemplateViewDto.setOtherModelPartNameStr(otherModelPartName);
            modelTemplateViewDto.setOtherMemo(otherModelPartMemo);
        }
        return templateDetailList;
    }

    /**
     * 初始化查询条件
     *
     * @param queryModelTemplateDto 查询模型模板dto
     */
    private void initQueryDto(ModelTemplateQueryDto queryModelTemplateDto) {
        //拆分开始时间和结束时间
        if (CollUtil.isNotEmpty(queryModelTemplateDto.getPlanFinishDateList())) {
            List<String> planFinishDateList = queryModelTemplateDto.getPlanFinishDateList();
            LocalDate startDateTime = LocalDateTimeUtil.parseDate(planFinishDateList.get(0));
            LocalDate endDateTime = LocalDateTimeUtil.parseDate(planFinishDateList.get(1));
            queryModelTemplateDto.setPlanCreateTime(startDateTime);
            queryModelTemplateDto.setPlanEndCreateTime(endDateTime);
        }

        if (CollUtil.isNotEmpty(queryModelTemplateDto.getApplyDateList())) {
            List<String> applyDateList = queryModelTemplateDto.getApplyDateList();
            LocalDate startDateTime = LocalDateTimeUtil.parseDate(applyDateList.get(0));
            LocalDate endDateTime = LocalDateTimeUtil.parseDate(applyDateList.get(1));
            queryModelTemplateDto.setApplyCreateTime(startDateTime);
            queryModelTemplateDto.setApplyEndCreateTime(endDateTime);
        }

        if (CollUtil.isNotEmpty(queryModelTemplateDto.getReceiveDateList())) {
            List<String> receiveDateList = queryModelTemplateDto.getReceiveDateList();
            LocalDate startDateTime = LocalDateTimeUtil.parseDate(receiveDateList.get(0));
            LocalDate endDateTime = LocalDateTimeUtil.parseDate(receiveDateList.get(1));
            queryModelTemplateDto.setReceiveCreateTime(startDateTime);
            queryModelTemplateDto.setReceiveEndCreateTime(endDateTime);
        }
    }

    private static void extracted(ModelTemplateViewDto modelTemplateViewDto) {
        if (modelTemplateViewDto.getQueryDataStatus() == null) {
            if (TemplateStatusEnum.TO_BE_DESIGNED.getCode().equals(modelTemplateViewDto.getDataStatus())) {
                //编辑按钮
                modelTemplateViewDto.setBtnsStatus("4");
            }
            if (TemplateStatusEnum.PLATE_TO_BE_MADE.getCode().equals(modelTemplateViewDto.getDataStatus())) {
                modelTemplateViewDto.setBtnsStatus("5");
            }

            if (TemplateStatusEnum.WAITING_TO_BE_CLAIMED.getCode().equals(modelTemplateViewDto.getDataStatus())) {
                //查看领用详情按钮
                modelTemplateViewDto.setBtnsStatus("6");
            }
            if (TemplateStatusEnum.RECOVERED.getCode().equals(modelTemplateViewDto.getDataStatus())) {
                //回收详情按钮
                modelTemplateViewDto.setBtnsStatus("7");
            }
            if (TemplateStatusEnum.COMPLETED.getCode().equals(modelTemplateViewDto.getDataStatus())) {
                //不显示按钮
                modelTemplateViewDto.setBtnsStatus("8");
            }

        } else {
            if (TemplateStatusEnum.TO_BE_DESIGNED.getCode().equals(modelTemplateViewDto.getQueryDataStatus())) {
                //设计完成按钮
                modelTemplateViewDto.setBtnsStatus("1");
            }
            if (TemplateStatusEnum.PLATE_TO_BE_MADE.getCode().equals(modelTemplateViewDto.getQueryDataStatus())) {
                //制版完成按钮
                modelTemplateViewDto.setBtnsStatus("2");
            }
            if (TemplateStatusEnum.WAITING_TO_BE_CLAIMED.getCode().equals(modelTemplateViewDto.getQueryDataStatus()) ||
                    TemplateStatusEnum.COMPLETED.getCode().equals(modelTemplateViewDto.getQueryDataStatus())) {
                //领用详情按钮
                modelTemplateViewDto.setBtnsStatus("3");
            }
        }
    }

    /**
     * 模板申请新增
     *
     * @param modelTemplateAddDto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void create(ModelTemplateAddDto modelTemplateAddDto) {
        checkData(modelTemplateAddDto);
        //查询款式信息
        Model modelMessage = modelBiz.queryById(modelTemplateAddDto.getModelId());
        ModelTemplateAddDto templateAddDto = getModelTemplateAddDto(modelTemplateAddDto, modelMessage);
        String templateId = biz.add(templateAddDto);
        if (StrUtil.isBlank(templateId)) {
            throw new CheckedException("插入模板记录失败");
        }
        //对部位进行校验
//        List<ModelTemplateDetailAddDto> checkPartCodeList = modelTemplateAddDto.getDetailList().stream().filter(i -> CollUtil.isEmpty(i.getPartCodeList())).toList();
//        if (CollUtil.isNotEmpty(checkPartCodeList)) {
//            throw new CheckedException("存在没有选择部位的记录。");
//        }
        //领用详情
//        List<String> partCodeList = modelTemplateAddDto.getDetailList().stream().map(ModelTemplateDetailAddDto::getPartId).toList();
        Set<String> partCodeSet = new HashSet<>();
        StringBuilder partCodeBuffer = new StringBuilder();
        int key = 0;
        for (ModelTemplateDetailAddDto modelTemplateDetailAddDto : modelTemplateAddDto.getDetailList()) {
            key++;
            if (CollUtil.isEmpty(modelTemplateDetailAddDto.getPartCodeList())) {
                partCodeBuffer.append("序号").append(key).append(":").append(modelTemplateDetailAddDto.getReceiveTypeName()).append("未选择部件\n");
                continue;
            }
            partCodeSet.addAll(modelTemplateDetailAddDto.getPartCodeList());
        }
        if (!partCodeBuffer.isEmpty() && CollUtil.isEmpty(partCodeSet)) {
            throw new ServiceException(partCodeBuffer.toString());
        }
        //查询部件名称
        List<DataComponentViewDto> componentList = componentClient.queryList(DataComponentQueryDto
                .builder().codeList(new ArrayList<>(partCodeSet)).build());
//        Map<String, DataComponentViewDto> componentViewDtoMap = new HashMap<>();
//        if (CollUtil.isNotEmpty(dataComponentViewDto)) {
//            componentViewDtoMap = dataComponentViewDto.stream().collect(Collectors.toMap(DataComponentViewDto::getId, Function.identity()));
//        }
        //这里还需要查到刚新增得模板申请得id
//        List<ModelTemplate> applyNoList = biz.queryList(ModelTemplateQueryDto.builder().applyNo(templateAddDto.getApplyNo()).build());
//        List<String> templateId = applyNoList.stream().map(ModelTemplate::getId).toList();
        for (ModelTemplateDetailAddDto modelTemplateDetailAddDto : modelTemplateAddDto.getDetailList()) {
            // partCodeList 为空则跳过该行
            if (CollUtil.isEmpty(modelTemplateDetailAddDto.getPartCodeList())) {
                continue;
            }

            if (CollUtil.isEmpty(modelTemplateDetailAddDto.getMeasureList())
                    && modelTemplateDetailAddDto.getApplyNumber() == null && StrUtil.isBlank(modelTemplateDetailAddDto.getMemo())) {
                continue;
            }
            voidance(modelTemplateDetailAddDto);
            modelTemplateDetailAddDto.setTemplateId(templateId);
//            if (CollUtil.isNotEmpty(componentViewDtoMap) && componentViewDtoMap.containsKey(modelTemplateDetailAddDto.getPartId())) {
//                DataComponentViewDto componentViewDto = componentViewDtoMap.get(modelTemplateDetailAddDto.getPartId());
//                modelTemplateDetailAddDto.setPartName(componentViewDto.getName());
//                modelTemplateDetailAddDto.setPartCode(componentViewDto.getCode());
//            } else {
//                throw new ServiceException("部件与数据库不匹配，请检验。");
//            }
            if (CollUtil.isNotEmpty(componentList)) {
                List<DataComponentViewDto> choosePartList = componentList.stream().filter(i -> modelTemplateDetailAddDto.getPartCodeList().contains(i.getCode())).toList();
                if (CollUtil.isNotEmpty(choosePartList)) {
                    modelTemplateDetailAddDto.setPartName(choosePartList.stream().map(DataComponentViewDto::getName).distinct().collect(Collectors.joining(",")));
                    modelTemplateDetailAddDto.setPartCode(choosePartList.stream().map(DataComponentViewDto::getCode).distinct().collect(Collectors.joining(",")));
                }
            }
            if (CollUtil.isNotEmpty(modelTemplateDetailAddDto.getMeasureList())) {
                modelTemplateDetailAddDto.setMeasure(String.join(",", modelTemplateDetailAddDto.getMeasureList()));
            }
        }


        if (CollUtil.isNotEmpty(modelTemplateAddDto.getDetailList())) {
            modelTemplateDetailBiz.batchAdd(modelTemplateAddDto.getDetailList());
        }
        //通知模具员
        noticeEvent(modelMessage);
    }

    private static void checkData(ModelTemplateAddDto modelTemplateAddDto) {
        if (StrUtil.isBlank(modelTemplateAddDto.getModelId())) {
            throw new ServiceException("款号不能为空");
        }
        if (CollUtil.isEmpty(modelTemplateAddDto.getDetailList())) {
            throw new ServiceException("领用详情信息为空,请完善信息");
        }
    }

    private ModelTemplateAddDto getModelTemplateAddDto(ModelTemplateAddDto modelTemplateAddDto, Model modelMessage) {
        ModelTemplateAddDto templateAddDto = ModelTemplateAddDto.builder().build();
        //查询库里的流水号生成申请单号
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String tem = "Tem";
        int maxSerialNumber = getMaxSerialNumber(today);
        String appleNo = tem + today.format(formatter) + String.format("%03d", maxSerialNumber);

        extracted(modelTemplateAddDto, templateAddDto);

        if (modelMessage != null) {
            if (StrUtil.isBlank(modelTemplateAddDto.getApplyNo())) {
                templateAddDto.setApplyNo(appleNo);
            } else {
                templateAddDto.setApplyNo(modelTemplateAddDto.getApplyNo());
            }
            templateAddDto.setModelId(modelTemplateAddDto.getModelId());
            templateAddDto.setModelCode(modelMessage.getModelCode());
            templateAddDto.setBrandId(modelMessage.getBrandId());
            templateAddDto.setBrandName(modelMessage.getBrandName());
            templateAddDto.setStyleClassifyId(modelMessage.getStyleClassifyId());
            templateAddDto.setStyleClassifyName(modelMessage.getStyleClassifyName());
            templateAddDto.setQuarterCode(modelMessage.getQuarterDictionaryDetailCode());
            templateAddDto.setQuarterName(modelMessage.getQuarterDictionaryDetailName());
            templateAddDto.setSearchCriteria(modelMessage.getModelCode() + modelMessage.getStyleClassifyName());
            templateAddDto.setApplyType(modelTemplateAddDto.getApplyType());
            templateAddDto.setDataStatus(modelTemplateAddDto.getDataStatus());
            templateAddDto.setStageName(modelMessage.getStageDictionaryDetailName());
            templateAddDto.setStageCode(modelMessage.getStageDictionaryDetailCode());
            if (modelTemplateAddDto.getDataStatus() == null) {
                templateAddDto.setDataStatus(TemplateStatusEnum.TO_BE_DESIGNED.getCode());
            }
            templateAddDto.setApplyDate(today);
            templateAddDto.setPlanFinishDate(modelTemplateAddDto.getPlanFinishDate());
            templateAddDto.setSerialNumber(maxSerialNumber);
        } else {
            throw new ServiceException("所选款式无款式信息");
        }
        return templateAddDto;
    }

    private void noticeEvent(Model modelMessage) {
        List<AccountRoleViewDto> roleList = accountRoleClient.queryList(AccountRoleQueryDto.builder().eqName("模具员").build());
        if (CollUtil.isNotEmpty(roleList)) {
            AccountRoleViewDto accountRoleViewDto = roleList.get(0);
            if (CollUtil.isNotEmpty(accountRoleViewDto.getUserList())) {
                //获取要通知得用户列表
                List<String> userIdList = accountRoleViewDto.getUserList().stream().map(AccountUserViewDto::getId).distinct().toList();
                //组装通知得文案以及通知消息
                MessageAddDto messageAddDto = new MessageAddDto();
                messageAddDto.setMsgType(MsgType.NOTICE.getCode());
                messageAddDto.setTopic("制版申请");
                messageAddDto.setContent("已收到款号为【" + modelMessage.getModelCode() + "】得模具制作申请，请计时登录系统查看。");
                messageAddDto.setChannelList(CollUtil.toList(Channel.STATION_MAIL.getCode(), Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
                messageAddDto.setRecipientList(userIdList);
                messageClient.addMessage(messageAddDto);
            }
        }
    }

    /**
     * 工艺师校验
     *
     * @param modelTemplateAddDto
     * @param templateAddDto
     */
    private void extracted(ModelTemplateAddDto modelTemplateAddDto, ModelTemplateAddDto templateAddDto) {
        if (CollUtil.isNotEmpty(modelTemplateAddDto.getCraftsmanIdList())) {
            List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto
                    .builder().idList(modelTemplateAddDto.getCraftsmanIdList()).build());
            if (CollUtil.isNotEmpty(accountUserViewDtos)) {
                templateAddDto.setCraftsmanId(accountUserViewDtos.stream().map(AccountUserViewDto::getId).filter(id -> modelTemplateAddDto.getCraftsmanIdList().contains(id)).collect(Collectors.joining(",")));
                templateAddDto.setCraftsmanName(accountUserViewDtos.stream().filter(f -> modelTemplateAddDto.getCraftsmanIdList().contains(f.getId())).map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
            } else {
                throw new ServiceException("工艺师信息不在系统中，请重新选择");
            }
        } else {
            templateAddDto.setCraftsmanId(null);
            templateAddDto.setCreateName(null);
        }
    }

    //领用详情校验
    private void voidance(ModelTemplateDetailAddDto modelTemplateDetailAddDto) {
        if (CollUtil.isEmpty(modelTemplateDetailAddDto.getMeasureList())) {
            throw new ServiceException("尺码不能为空");
        }
        if (modelTemplateDetailAddDto.getApplyNumber() != null && modelTemplateDetailAddDto.getApplyNumber() == 0) {
            throw new ServiceException("申请数量不能为0");
        }
    }

    /**
     * 查询主表流水号
     *
     * @param date
     * @return
     */
    private int getMaxSerialNumber(LocalDate date) {
        ModelTemplateQueryDto queryDto = ModelTemplateQueryDto.builder().applyDate(date).build();
        List<ModelTemplate> modelTemplates = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelTemplates)) {
            return 1;
        } else {
            return modelTemplates.stream().mapToInt(ModelTemplate::getSerialNumber).max().orElse(0) + 1;
        }
    }

    /**
     * 查询领用详情
     *
     * @param id 身份证件
     * @return {@link ModelTemplateViewDto }
     */
    @Override
    public ModelTemplateViewDto queryLendDetailById(String id, Integer lendType) {
        ModelTemplate modelTemplate = biz.queryById(id);
        if (modelTemplate == null) {
            throw new CheckedException("查不到指定数据，数据异常");
        }
        ModelTemplateViewDto modelTemplateViewDto = ModelTemplateMapper.INSTANCE.entity2ViewDto(modelTemplate);
        //获取领用明细
        List<ModelTemplateLendDetail> lendDetailList = modelTemplateLendDetailBiz.queryList(ModelTemplateLendDetailQueryDto.builder()
                .templateId(id).lendType(lendType).build());
        Map<String, List<ModelTemplateLendDetail>> lendDetailMap = null;
        Map<String, List<ModelTemplateLendDetail>> templateDetailMap = null;
        if (CollUtil.isNotEmpty(lendDetailList)) {
            templateDetailMap = lendDetailList.stream().collect(Collectors.groupingBy(ModelTemplateLendDetail::getTemplateDetailId));
            lendDetailMap = lendDetailList.stream().collect(Collectors.groupingBy(i -> i.getLendId() + i.getTemplateDetailId()));
        }
        //获取明细详情
        List<ModelTemplateDetail> modelTemplateDetails = detailBiz.queryList(ModelTemplateDetailQueryDto.builder()
                .templateId(modelTemplate.getId()).build());
        List<ModelTemplateDetailViewDto> viewDtoList = ModelTemplateDetailMapper.INSTANCE.entityList2ViewDtoList(modelTemplateDetails);
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (ModelTemplateDetailViewDto modelTemplateDetailViewDto : viewDtoList) {
                modelTemplateDetailViewDto.setLendNumber(0L);
                modelTemplateDetailViewDto.setReceiveTypeName(ReceiveType.getNameByCode(modelTemplateDetailViewDto.getReceiveType()));
                if (CollUtil.isNotEmpty(templateDetailMap) && templateDetailMap.containsKey(modelTemplateDetailViewDto.getId())) {
                    List<ModelTemplateLendDetail> tmpDetail = templateDetailMap.get(modelTemplateDetailViewDto.getId());
                    modelTemplateDetailViewDto.setLendNumber(tmpDetail.stream().mapToLong(ModelTemplateLendDetail::getLendNumber).sum());
                    // 新增代码：设置累计废弃数量汇总
                    modelTemplateDetailViewDto.setDiscardNumber(tmpDetail.stream()
                            .mapToLong(d -> d.getDiscardNumber() != null ? d.getDiscardNumber() : 0L).sum());
                }
            }
            modelTemplateViewDto.setDetailList(viewDtoList);
        }
        //获取每次领用的记录
        List<ModelTemplateLend> modelTemplateLends = modelTemplateLendBiz.queryList(ModelTemplateLendQueryDto.builder().templateId(modelTemplate.getId())
                .lendType(lendType).build());
        if (CollUtil.isNotEmpty(modelTemplateLends)) {
            List<ModelTemplateLendViewDto> lendViewDtoList = ModelTemplateLendMapper.INSTANCE.entityList2ViewDtoList(modelTemplateLends);
            for (ModelTemplateLendViewDto tmpViewDto : lendViewDtoList) {
                List<ModelTemplateLendDetailViewDto> lendDetailViewList = new ArrayList<>();
                for (ModelTemplateDetailViewDto tmpDetailViewDto : viewDtoList) {
                    ModelTemplateLendDetailViewDto tmpDetailView = new ModelTemplateLendDetailViewDto();
                    tmpDetailView.setId(tmpDetailViewDto.getId());
                    tmpDetailView.setTemplateId(tmpDetailViewDto.getTemplateId());
                    tmpDetailView.setTemplateDetailId(tmpDetailViewDto.getId());
                    tmpDetailView.setLendId(tmpViewDto.getId());
                    tmpDetailView.setReceiveType(tmpDetailViewDto.getReceiveType());
                    tmpDetailView.setReceiveTypeName(ReceiveType.getNameByCode(tmpDetailViewDto.getReceiveType()));
                    tmpDetailView.setPartCode(tmpDetailViewDto.getPartCode());
                    tmpDetailView.setPartName(tmpDetailViewDto.getPartName());
                    tmpDetailView.setMeasure(tmpDetailViewDto.getMeasure());
                    tmpDetailView.setLendNumber(0L);
                    tmpDetailView.setDiscardNumber(0L);
                    if (CollUtil.isNotEmpty(lendDetailMap) && lendDetailMap.containsKey(tmpViewDto.getId() + tmpDetailView.getTemplateDetailId())) {
                        List<ModelTemplateLendDetail> tmpDetail = lendDetailMap.get(tmpViewDto.getId() + tmpDetailView.getTemplateDetailId());
                        tmpDetailView.setLendNumber(tmpDetail.stream().mapToLong(ModelTemplateLendDetail::getLendNumber).sum());
                        // 新增代码：设置该次领用记录的废弃数量
                        tmpDetailView.setDiscardNumber(tmpDetail.stream()
                                .mapToLong(d -> d.getDiscardNumber() != null ? d.getDiscardNumber() : 0L).sum());
                    }
                    lendDetailViewList.add(tmpDetailView);
                }
                tmpViewDto.setLendDetailList(lendDetailViewList);
                tmpViewDto.setLendCount(lendDetailViewList.stream().mapToLong(ModelTemplateLendDetailViewDto::getLendNumber).sum());
            }
            modelTemplateViewDto.setLendList(lendViewDtoList);
        }

        return modelTemplateViewDto;
    }

    /**
     * 模板报表
     *
     * @param queryDto 查询vo
     * @return {@link PageInfo }<{@link ModelTemplateViewDto }>
     */
    @Override
    public PageInfo<ModelTemplateViewDto> queryReportPage(ModelTemplateQueryDto queryDto) {
        initQueryDto(queryDto);
        PageInfo<ModelTemplateViewDto> pageInfo = biz.queryModelTemplatePage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initReportListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 查询报表列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    @Override
    public List<ModelTemplateViewDto> queryReportList(ModelTemplateQueryDto queryDto) {
        initQueryDto(queryDto);
        List<ModelTemplate> modelTemplates = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelTemplates)) {
            return null;
        }
        List<ModelTemplateViewDto> viewDtoList = ModelTemplateMapper.INSTANCE.entityList2ViewDtoList(modelTemplates);
        initReportListResult(viewDtoList);
        return viewDtoList;
    }


    /**
     * 通过主键查询对应数据
     *
     * @param id 身份证件
     * @return {@link ModelTemplateViewDto }
     */
    @Override
    public ModelTemplateViewDto queryById(String id) {
        ModelTemplate modelTemplate = biz.queryById(id);
        ModelTemplateViewDto viewDto = ModelTemplateMapper.INSTANCE.entity2ViewDto(modelTemplate);
        initVoResult(viewDto);
        return viewDto;
    }

    /**
     * 设计/制版完成
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void finishDesignerOrPlateMarking(ModelTemplateAddDto addDto) {
        if (addDto.getDataStatus() == null) {
            throw new CheckedException("数据状态不能为空");
        }
        if (StrUtil.isBlank(addDto.getId())) {
            throw new CheckedException("模板主键不能为空");
        }
        //获取模板任务主表数据
        ModelTemplate modelTemplate = biz.queryById(addDto.getId());
        //处理设计完成数据
        if (TemplateStatusEnum.TO_BE_DESIGNED.getCode().equals(addDto.getDataStatus())) {
            finishDesign(addDto, modelTemplate);
        }
        //处理制版完成数据
        if (TemplateStatusEnum.PLATE_TO_BE_MADE.getCode().equals(addDto.getDataStatus())) {
            finishPlateMarking(addDto, modelTemplate);
        }
    }

    /**
     * 查询模板数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    @Override
    public List<ModelTemplateViewDto> selectJobCount(ModelTemplateQueryDto queryDto) {
        List<Integer> countStatus = Arrays.asList(TemplateStatusEnum.TO_BE_DESIGNED.getCode(),
                TemplateStatusEnum.PLATE_TO_BE_MADE.getCode(), TemplateStatusEnum.WAITING_TO_BE_CLAIMED.getCode(),
                TemplateStatusEnum.COMPLETED.getCode());
        Map<Integer, List<ModelTemplate>> dataStatusMap = getDataCountMap(queryDto);
        return getSelectCount(dataStatusMap, countStatus);
    }

    /**
     * 获取数据统计键值对
     *
     * @param queryDto 查询dto
     * @return {@link Map }<{@link Integer }, {@link List }<{@link ModelTemplate }>>
     */
    private Map<Integer, List<ModelTemplate>> getDataCountMap(ModelTemplateQueryDto queryDto) {
        List<ModelTemplate> modelTemplates = biz.queryList(queryDto);
        Map<Integer, List<ModelTemplate>> dataStatusMap = null;
        if (CollUtil.isNotEmpty(modelTemplates)) {
            dataStatusMap = modelTemplates.stream().collect(Collectors.groupingBy(ModelTemplate::getDataStatus));
        }
        return dataStatusMap;
    }

    /**
     * 查询模板回收数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    @Override
    public List<ModelTemplateViewDto> selectReceiveCount(ModelTemplateQueryDto queryDto) {
        Map<Integer, List<ModelTemplate>> dataStatusMap = getDataCountMap(queryDto);
        if (CollUtil.isEmpty(queryDto.getCountStatusList())){
            List<Integer> countStatus = Arrays.asList(TemplateStatusEnum.COMPLETED.getCode(), TemplateStatusEnum.RECOVERED.getCode());
            queryDto.setCountStatusList(countStatus);
        }
        List<ModelTemplateViewDto> returnList = new ArrayList<>();
        for (TemplateStatusEnum value : TemplateStatusEnum.values()) {
            if (queryDto.getCountStatusList().contains(value.getCode())) {
                    ModelTemplateViewDto viewDto = new ModelTemplateViewDto();
                    viewDto.setDataStatus(value.getCode());
                    viewDto.setDataStatusName("已完成".equals(value.getName()) ? "待回收" : value.getName());
                    // 如果有数据则设置实际数量，否则设置为0
                    if (CollUtil.isNotEmpty(dataStatusMap) && dataStatusMap.containsKey(value.getCode())) {
                        viewDto.setJobCount(dataStatusMap.get(value.getCode()).size());
                    } else {
                        viewDto.setJobCount(0); // 默认为0
                    }
                    returnList.add(viewDto);
                }
        }
        return returnList;
    }

    /**
     * 查询制版申请数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    @Override
    public List<ModelTemplateViewDto> selectPlateApplyCount(ModelTemplateQueryDto queryDto) {
        List<Integer> countStatus = Arrays.asList(TemplateStatusEnum.TO_BE_DESIGNED.getCode(),
                TemplateStatusEnum.PLATE_TO_BE_MADE.getCode());
        List<ModelTemplate> modelTemplates = biz.queryList(queryDto);
        Map<Integer, List<ModelTemplate>> dataStatusMap = null;
        if (CollUtil.isNotEmpty(modelTemplates)) {
            dataStatusMap = modelTemplates.stream().collect(Collectors.groupingBy(ModelTemplate::getDataStatus));
        }
        List<ModelTemplateViewDto> returnList = getSelectCount(dataStatusMap, countStatus);
        //全部
        ModelTemplateViewDto allView = new ModelTemplateViewDto();
        allView.setDataStatusName("全部");
        allView.setJobCount(modelTemplates.size());
        allView.setJobSort(1);
        returnList.add(allView);
        //我的申请
        ModelTemplateViewDto myView = new ModelTemplateViewDto();
        myView.setDataStatusName("我的申请");
        myView.setJobCount(modelTemplates.size());
        myView.setJobSort(returnList.size() + 1);
        returnList.add(myView);
        returnList.sort(Comparator.comparing(ModelTemplateViewDto::getJobSort));
        return returnList;
    }

    @Override
    public List<ModelTemplateViewDto> selectTaPlateApplyCount(ModelTemplateQueryDto queryDto) {
        List<ModelTemplateViewDto> returnList = new ArrayList<>();
        ModelTemplateViewDto allView = new ModelTemplateViewDto();
        allView.setDataStatusName("全部");
        allView.setJobCount(0);
        allView.setJobSort(1);
        returnList.add(allView);
        ModelTemplateViewDto myView = new ModelTemplateViewDto();
        myView.setDataStatusName("我的审核");
        myView.setJobCount(0);
        myView.setJobSort(2);
        returnList.add(myView);
        returnList.sort(Comparator.comparing(ModelTemplateViewDto::getJobSort));
        return returnList;
    }

    /**
     * 查询制版任务数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    @Override
    public List<ModelTemplateViewDto> selectPlateJobCount(ModelTemplateQueryDto queryDto) {
        List<Integer> countStatus = Arrays.asList(TemplateStatusEnum.TO_BE_DESIGNED.getCode(),
                TemplateStatusEnum.PLATE_TO_BE_MADE.getCode());
        Map<Integer, List<ModelTemplate>> dataStatusMap = getDataCountMap(queryDto);
        return getSelectCount(dataStatusMap, countStatus);
    }

    @Override
    public ModelTemplateViewDto viewById(String id) {
        ModelTemplate modelTemplate = biz.queryById(id);
        biz.update(new LambdaUpdateWrapper<ModelTemplate>().set(ModelTemplate::getViewMark, 0)
                .eq(ModelTemplate::getId, modelTemplate.getId()));
        ModelTemplateViewDto viewDto = ModelTemplateMapper.INSTANCE.entity2ViewDto(modelTemplate);
        initVoResult(viewDto);
        return viewDto;
    }

    /**
     * 导出模板报表
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportReportExcel(ModelTemplateQueryDto queryDto, HttpServletResponse response) {
        List<ModelTemplateViewDto> viewDtoList = this.queryReportList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            throw new CheckedException("没有可以导出的数据");
        }
        List<EasyPoiTemplateVo> exportList = ModelTemplateMapper.INSTANCE.viewDtoList2EasyPoiList(viewDtoList);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "模板报表", EasyPoiTemplateVo.class, response);
    }

    /**
     * 删除模板申请主表
     *
     * @param id Id
     * @return {@link Boolean }
     */
    @Override
    public Boolean delete(String id) {
        ModelTemplate modelTemplate = biz.queryById(id);
        if (!TemplateStatusEnum.TO_BE_DESIGNED.getCode().equals(modelTemplate.getDataStatus())) {
            throw new ServiceException("该模板已经设计完成，不允许删除");
        }

        List<ModelTemplateDetail> templateDetails = detailBiz.queryList(ModelTemplateDetailQueryDto.builder().templateId(id).build());
        if (CollUtil.isNotEmpty(templateDetails)) {
            List<String> templateDetailIdList = templateDetails.stream().map(ModelTemplateDetail::getId).toList();
            detailBiz.removeBatchByIds(templateDetailIdList);
        }

        return biz.delete(id);
    }

    /**
     * 拼装数量
     *
     * @param dataStatusMap 数据键值对
     * @param countStatus   计数状态
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    private List<ModelTemplateViewDto> getSelectCount(Map<Integer, List<ModelTemplate>> dataStatusMap, List<Integer> countStatus) {
        List<ModelTemplateViewDto> returnList = new ArrayList<>();
        int jobSort = 2;
        for (TemplateStatusEnum value : TemplateStatusEnum.values()) {
            if (countStatus.contains(value.getCode())) {
                ModelTemplateViewDto viewDto = new ModelTemplateViewDto();
                viewDto.setDataStatus(value.getCode());
                viewDto.setDataStatusName(value.getName());
                if (CollUtil.isNotEmpty(dataStatusMap) && dataStatusMap.containsKey(value.getCode())) {
                    viewDto.setJobCount(dataStatusMap.get(value.getCode()).size());
                } else {
                    viewDto.setJobCount(0);
                }
                viewDto.setJobSort(jobSort);
                jobSort++;
                returnList.add(viewDto);
            }
        }

        return returnList;
    }

    /**
     * 制版完成
     *
     * @param addDto        添加dto
     * @param modelTemplate 模型模板
     */
    private void finishPlateMarking(ModelTemplateAddDto addDto, ModelTemplate modelTemplate) {
        if (CollUtil.isEmpty(addDto.getNoticeIdList())) {
            throw new CheckedException("请选择通知人");
        }
        if (CollUtil.isEmpty(addDto.getPatternMarkerIdList())) {
            throw new CheckedException("请选择制版人");
        }
        if (CollUtil.isEmpty(addDto.getDetailList())) {
            throw new CheckedException("请传递对应的领用明细");
        }
        String tenantId = LoginHelper.getTenantId();
        if (TenantEnum.TONGAN.getCode().equals(tenantId) && !ModelTemplateAuditStatusEnum.APPROVED.getCode().equals(modelTemplate.getAuditStatus())) {
            // 1、同安 需要校验审批状态
            throw new CheckedException("模板需要审批通过后才能进行制版");
        }

        List<ModelTemplateDetailAddDto> checkNullList = addDto.getDetailList().stream().filter(i -> i.getFinishNumber() == null || i.getBoardQuantity() == null).toList();
        if (CollUtil.isNotEmpty(checkNullList)) {
            throw new CheckedException("存在完成数量/板材用量为空的领用明细，请全部维护后重新提交");
        }
        //获取通知人和制版师
        List<String> userIdList = new ArrayList<>(addDto.getNoticeIdList());
        userIdList.addAll(addDto.getPatternMarkerIdList());

        List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
        if (CollUtil.isEmpty(userViewDtoList)) {
            throw new CheckedException("存在通知人/制版师不存在系统内");
        }

        //更新领用明细
        List<ModelTemplateDetail> entityList = ModelTemplateDetailMapper.INSTANCE.addDtoList2Entity(addDto.getDetailList());
        detailBiz.updateBatchById(entityList);

        //设计师和制版的组合id更新
        String patternMarkerId = userViewDtoList.stream().map(AccountUserViewDto::getId)
                .filter(id -> addDto.getPatternMarkerIdList().contains(id)).collect(Collectors.joining(","));

        String designPatternMakerId;
        if (StrUtil.isBlank(modelTemplate.getDesignPatternMakerId())) {
            designPatternMakerId = patternMarkerId;
        } else {
            designPatternMakerId = modelTemplate.getDesignPatternMakerId() + "," + patternMarkerId;
        }

        //更新主表信息
        biz.update(new LambdaUpdateWrapper<ModelTemplate>()
                .set(ModelTemplate::getNoticeId, userViewDtoList.stream().map(AccountUserViewDto::getId).filter(id -> addDto.getNoticeIdList().contains(id)).collect(Collectors.joining(",")))
                .set(ModelTemplate::getNoticeName, userViewDtoList.stream().filter(i -> addDto.getNoticeIdList().contains(i.getId())).map(AccountUserViewDto::getName).collect(Collectors.joining(",")))
                .set(ModelTemplate::getPatternMakerId, patternMarkerId)
                .set(ModelTemplate::getPatternMakerName, userViewDtoList.stream().filter(i -> addDto.getPatternMarkerIdList().contains(i.getId())).map(AccountUserViewDto::getName).collect(Collectors.joining(",")))
                .set(ModelTemplate::getPatternMakeDate, LocalDate.now())
                .set(ModelTemplate::getDataStatus, TemplateStatusEnum.WAITING_TO_BE_CLAIMED.getCode())
                .set(ModelTemplate::getDesignPatternMakerId, designPatternMakerId)
                .eq(ModelTemplate::getId, modelTemplate.getId()));
        //通知对应用户
        MessageAddDto messageAddDto = new MessageAddDto();
        messageAddDto.setMsgType(MsgType.NOTICE.getCode());
        messageAddDto.setTopic("制版完成");
        messageAddDto.setContent("当前有【" + modelTemplate.getModelCode() + "-" + modelTemplate.getStyleClassifyName() + "】申请的【" + TemplateApplyStatusEnum.getNameByCode(modelTemplate.getApplyType()) + "】制版任务已完成，请前往领用。");
        messageAddDto.setChannelList(CollUtil.toList(Channel.STATION_MAIL.getCode()));
        messageAddDto.setRecipientList(userViewDtoList.stream().map(AccountUserViewDto::getId).filter(id -> addDto.getNoticeIdList().contains(id)).toList());
        messageClient.addMessage(messageAddDto);
    }

    /**
     * 设计完成
     *
     * @param addDto        添加dto
     * @param modelTemplate 模型模板
     */
    private void finishDesign(ModelTemplateAddDto addDto, ModelTemplate modelTemplate) {
        if (CollUtil.isEmpty(addDto.getDesignerIdList())) {
            throw new CheckedException("请选择设计师");
        }
        //获取设计师得所有信息
        List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(addDto.getDesignerIdList()).build());
        if (CollUtil.isEmpty(userViewDtoList)) {
            throw new CheckedException("数据库中匹配不到对应设计师，请查验");
        }
        //更新数据
        biz.update(new LambdaUpdateWrapper<ModelTemplate>()
                .set(ModelTemplate::getDesignerId, userViewDtoList.stream().map(AccountUserViewDto::getId).collect(Collectors.joining(",")))
                .set(ModelTemplate::getDesignerName, userViewDtoList.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")))
                .set(ModelTemplate::getDesignDate, LocalDate.now())
                .set(ModelTemplate::getDataStatus, TemplateStatusEnum.PLATE_TO_BE_MADE.getCode())
                .set(ModelTemplate::getDesignPatternMakerId, userViewDtoList.stream().map(AccountUserViewDto::getId).collect(Collectors.joining(",")))
                .eq(ModelTemplate::getId, modelTemplate.getId()));
    }


    /**
     * 初始化对象查询结果
     *
     * @param viewDto 模型模板视图dto
     */
    private void initVoResult(ModelTemplateViewDto viewDto) {
        if (viewDto != null) {
            //待设计加载默认值
            if (TemplateStatusEnum.TO_BE_DESIGNED.getCode().equals(viewDto.getDataStatus()) && StrUtil.isBlank(viewDto.getDesignerId())) {
                viewDto.setDesignerIdList(CollUtil.toList(LoginHelper.getUserId()));
            }
            //待制版默认制版师,默认通知人
            if (TemplateStatusEnum.PLATE_TO_BE_MADE.getCode().equals(viewDto.getDataStatus()) && StrUtil.isBlank(viewDto.getPatternMakerId())) {
                viewDto.setPatternMarkerIdList(CollUtil.toList(LoginHelper.getUserId()));
                viewDto.setNoticeIdList(CollUtil.toList(viewDto.getCreator()));
            }
            //领用明细
            List<ModelTemplateDetail> modelTemplateDetails = detailBiz.queryList(ModelTemplateDetailQueryDto.builder().templateId(viewDto.getId()).build());
            List<ModelTemplateDetailViewDto> detailViewDtos = ModelTemplateDetailMapper.INSTANCE.entityList2ViewDtoList(modelTemplateDetails);
            //查询工艺师
            if (StrUtil.isNotBlank(viewDto.getCraftsmanId())) {
                List<String> craftsmanIdList = Arrays.stream(viewDto.getCraftsmanId().split(",")).collect(Collectors.toList());
                viewDto.setCraftsmanIdList(craftsmanIdList);
            }

            if (StrUtil.isNotBlank(viewDto.getQuarterCode()) && StrUtil.isNotBlank(viewDto.getQuarterName())) {
                viewDto.setQuarterDictionaryDetailName(viewDto.getQuarterName());
                viewDto.setQuarterDictionaryDetailCode(viewDto.getQuarterCode());
            }
            List<ModelTemplateLendDetail> lendDetailList = modelTemplateLendDetailBiz.queryList(ModelTemplateLendDetailQueryDto.builder().templateId(viewDto.getId()).build());
            Map<String, List<ModelTemplateLendDetail>> lendMap = null;
            Map<String, List<ModelTemplateLendDetail>> returnMap = null;
            if (CollUtil.isNotEmpty(lendDetailList)) {
                lendMap = lendDetailList.stream().filter(i -> LendType.LEND.getCode().equals(i.getLendType())).collect(Collectors.groupingBy(ModelTemplateLendDetail::getTemplateDetailId));
                returnMap = lendDetailList.stream().filter(i -> LendType.RETURN.getCode().equals(i.getLendType())).collect(Collectors.groupingBy(ModelTemplateLendDetail::getTemplateDetailId));
            }

            if (viewDto.getApplyType() != null) {
                viewDto.setApplyTypeName(TemplateApplyStatusEnum.getNameByCode(viewDto.getApplyType()));
            }

            // 提取款式主键
            setStageName(viewDto);
            if (CollUtil.isNotEmpty(detailViewDtos)) {
                //查询部件id
//                List<String> partNameList = detailViewDtos.stream().map(ModelTemplateDetailViewDto::getPartName).toList();
//                Map<String, DataComponentViewDto> componentViewDtoMap = new HashMap<>();
//                if (CollUtil.isNotEmpty(partNameList)) {
//                    List<DataComponentViewDto> dataComponentViewDtos = componentClient.queryList(DataComponentQueryDto.builder().nameList(partNameList).build());
//                    componentViewDtoMap = dataComponentViewDtos.stream().collect(Collectors.toMap(DataComponentViewDto::getCode, Function.identity()));
//                }
                // 创建 ReceiveType 枚举排序映射（按照枚举定义顺序）
                Map<String, Integer> receiveTypeOrderMap = Map.of(
                        ReceiveType.MODEL.getCode(), 0,          // 平车模板 - 0
                        ReceiveType.MACHINE_MODEL.getCode(), 1,  // 自动机模板 - 1
                        ReceiveType.PATTERN_MODEL.getCode(), 2,  // 花样机模板 - 2
                        ReceiveType.OTHER_MODEL.getCode(), 3     // 其他模板 - 3
                );

                List<ModelTemplateDetailViewDto> modelTemList = detailViewDtos.stream()
                        .sorted(Comparator.comparing((ModelTemplateDetailViewDto dto) -> receiveTypeOrderMap.getOrDefault(dto.getReceiveType(), Integer.MAX_VALUE))
                                .thenComparing(ModelTemplateDetailViewDto::getCreateTime))
                        .toList();

//                Map<String, DataComponentViewDto> finalComponentViewDtoMap = componentViewDtoMap;
                Map<String, List<ModelTemplateLendDetail>> finalLendMap = lendMap;
                Map<String, List<ModelTemplateLendDetail>> finalReturnMap = returnMap;
                //初始化模板数据
                initModelTemList(modelTemList, finalLendMap, finalReturnMap);

                viewDto.setDetailList(modelTemList);
            }
        }
    }

    /**
     *  提取款式名称
     *
     * @param viewDto 模型模板视图dto
     */
    private void setStageName(ModelTemplateViewDto viewDto) {
        Model model = modelBiz.queryById(viewDto.getModelId());
        if (model != null) {
            if (model.getReproduceTimes() != null) {
                viewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName() + "(复" + model.getReproduceTimes() + ")");
            } else {
                viewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
            }
        }
    }

    private void initModelTemList(List<ModelTemplateDetailViewDto> modelTemList, Map<String, List<ModelTemplateLendDetail>> finalLendMap, Map<String, List<ModelTemplateLendDetail>> finalReturnMap) {
        modelTemList.stream().collect(Collectors.groupingBy(ModelTemplateDetailViewDto::getReceiveType)).forEach((key, valus) -> {
            int size = valus.size();
            for (int i = 0; i < size; i++) {
                ModelTemplateDetailViewDto modelTemplateDetailViewDto = valus.get(i);
                modelTemplateDetailViewDto.setCountSummary(size);
                if (i == 0) {
                    modelTemplateDetailViewDto.setRowSelection_cellConfig(getCellConfig(size));
                    modelTemplateDetailViewDto.setBtnsStatus("0");
                } else {
                    modelTemplateDetailViewDto.setRowSelection_cellConfig(getCellConfig(0));
                    modelTemplateDetailViewDto.setBtnsStatus("1");
                }
                modelTemplateDetailViewDto.setReceiveTypeName(ReceiveType.getNameByCode(modelTemplateDetailViewDto.getReceiveType()));
//                        if (CollUtil.isNotEmpty(finalComponentViewDtoMap) && finalComponentViewDtoMap.containsKey(modelTemplateDetailViewDto.getPartCode())) {
//                            DataComponentViewDto dataComponentViewDto = finalComponentViewDtoMap.get(modelTemplateDetailViewDto.getPartCode());
//                            modelTemplateDetailViewDto.setPartId(dataComponentViewDto.getId());
//                        }
                if (StrUtil.isNotBlank(modelTemplateDetailViewDto.getPartCode())) {
                    modelTemplateDetailViewDto.setPartCodeList(List.of(modelTemplateDetailViewDto.getPartCode().split(",")));
                }
                if (StrUtil.isNotBlank(modelTemplateDetailViewDto.getMeasure())) {
                    List<String> measureList = Arrays.stream(modelTemplateDetailViewDto.getMeasure().split(",")).toList();
                    modelTemplateDetailViewDto.setMeasureList(measureList);
                }
                //出借数量
                handleStockNumber(finalLendMap, modelTemplateDetailViewDto);
                //待归还数量
                handleReturnNumber(finalReturnMap, modelTemplateDetailViewDto);
            }
        });
    }

    private static void handleReturnNumber(Map<String, List<ModelTemplateLendDetail>> finalReturnMap, ModelTemplateDetailViewDto modelTemplateDetailViewDto) {
        if (CollUtil.isNotEmpty(finalReturnMap) && finalReturnMap.containsKey(modelTemplateDetailViewDto.getId())) {
            List<ModelTemplateLendDetail> details = finalReturnMap.get(modelTemplateDetailViewDto.getId());

            // 累计归还数量
            long totalReturned = details.stream()
                    .mapToLong(ModelTemplateLendDetail::getLendNumber)
                    .sum();

            // 累计废弃数量
            long totalDiscarded = details.stream()
                    .mapToLong(d -> d.getDiscardNumber() != null ? d.getDiscardNumber() : 0L)
                    .sum();

            // 待归还数量 = 完成数量 - 累计归还数量 - 累计废弃数量
            long returnableNumber = modelTemplateDetailViewDto.getFinishNumber() - totalReturned - totalDiscarded;
            modelTemplateDetailViewDto.setReturnNumber(returnableNumber);
        } else {
            // 如果没有归还记录，待归还数量等于完成数量
            modelTemplateDetailViewDto.setReturnNumber(modelTemplateDetailViewDto.getFinishNumber());
        }
    }

    private static void handleStockNumber(Map<String, List<ModelTemplateLendDetail>> finalLendMap, ModelTemplateDetailViewDto modelTemplateDetailViewDto) {
        if (CollUtil.isNotEmpty(finalLendMap) && finalLendMap.containsKey(modelTemplateDetailViewDto.getId())) {
            List<ModelTemplateLendDetail> details = finalLendMap.get(modelTemplateDetailViewDto.getId());

            // 累计领用数量
            long totalLent = details.stream()
                    .filter(d -> LendType.LEND.getCode().equals(d.getLendType()))
                    .mapToLong(ModelTemplateLendDetail::getLendNumber)
                    .sum();

            // 累计归还数量
            long totalReturned = details.stream()
                    .filter(d -> LendType.RETURN.getCode().equals(d.getLendType()))
                    .mapToLong(ModelTemplateLendDetail::getLendNumber)
                    .sum();

            // 累计废弃数量
            long totalDiscarded = details.stream()
                    .mapToLong(d -> d.getDiscardNumber() != null ? d.getDiscardNumber() : 0L)
                    .sum();

            // 新库存 = 完成数量 - 累计领用数量 + 累计归还数量
            //       = 完成数量 - 废弃数量
            long newStock = modelTemplateDetailViewDto.getFinishNumber() - totalLent + totalReturned;
            modelTemplateDetailViewDto.setStockNumber(newStock);
        } else {
            // 如果没有出借记录，库存数量等于完成数量
            modelTemplateDetailViewDto.setStockNumber(modelTemplateDetailViewDto.getFinishNumber());
        }
    }

    private cn.hutool.json.JSONObject getCellConfig(Integer rowSpan) {
        cn.hutool.json.JSONObject tmpObj = JSONUtil.createObj();
        tmpObj.set("rowSpan", rowSpan);
        return tmpObj;
    }


    /**
     * 初始化列表查询结果
     *
     * @param list 列表
     */
    private void initReportListResult(List<ModelTemplateViewDto> list) {
        if (CollUtil.isNotEmpty(list)) {

            List<String> templateIdList = list.stream().map(ModelTemplateViewDto::getId).toList();
            Map<String, List<ModelTemplateDetail>> templateDetailMap = null;
            if (CollUtil.isNotEmpty(templateIdList)) {
                List<ModelTemplateDetail> modelTemplateDetails = detailBiz.queryList(ModelTemplateDetailQueryDto.builder().templateIdList(templateIdList).build());
                if (CollUtil.isNotEmpty(modelTemplateDetails)) {
                    templateDetailMap = modelTemplateDetails.stream().collect(Collectors.groupingBy(ModelTemplateDetail::getTemplateId));
                }
            }


            for (ModelTemplateViewDto tmpView : list) {
                tmpView.setApplyTypeName(TemplateApplyStatusEnum.getNameByCode(tmpView.getApplyType()));
                if (CollUtil.isNotEmpty(templateDetailMap) && templateDetailMap.containsKey(tmpView.getId())) {
                    List<ModelTemplateDetail> modelTemplateDetails = templateDetailMap.get(tmpView.getId());
                    tmpView.setModelPartNameStr(modelTemplateDetails.stream().filter(i -> ReceiveType.MODEL.getCode().equals(i.getReceiveType())).map(ModelTemplateDetail::getPartName).collect(Collectors.joining(",")));
                    tmpView.setMachineModelPartNameStr(modelTemplateDetails.stream().filter(i -> ReceiveType.MACHINE_MODEL.getCode().equals(i.getReceiveType())).map(ModelTemplateDetail::getPartName).collect(Collectors.joining(",")));
                    tmpView.setSumNumber(modelTemplateDetails.stream().filter(i -> i.getFinishNumber() != null).mapToLong(ModelTemplateDetail::getFinishNumber).sum());
                    tmpView.setBoardQuantity(modelTemplateDetails.stream().filter(i -> i.getBoardQuantity() != null).mapToLong(ModelTemplateDetail::getBoardQuantity).sum());
                    tmpView.setBoardTonQuantity(tmpView.getBoardQuantity() == null ? BigDecimal.ZERO : NumberUtil.div(new BigDecimal(tmpView.getBoardQuantity()), 320, 2));
                }
            }

        }
    }

    /**
     * 模板申请编辑
     *
     * @param modifyDto 查询vo
     * @return
     */
    @Override
    public Boolean update(ModelTemplateModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getDetailList())) {
            throw new ServiceException("领用明细为空");
        }
        //查询模板主表
        ModelTemplate modelTemplate = biz.queryById(modifyDto.getId());
        //查询款式信息
        Model modelList = modelBiz.queryById(modifyDto.getModelId());
        ModelTemplateModifyDto templateModifyDto = ModelTemplateModifyDto.builder().build();

        //查询工艺师名称
        if (CollUtil.isNotEmpty(modifyDto.getCraftsmanIdList())) {
            List<AccountUserViewDto> accountUserViewDto = accountUserClient.queryList(AccountUserQueryDto.builder()
                    .idList(modifyDto.getCraftsmanIdList()).build());
            if (CollUtil.isNotEmpty(accountUserViewDto)) {
                templateModifyDto.setCraftsmanId(accountUserViewDto.stream().map(AccountUserViewDto::getId).filter(id -> modifyDto.getCraftsmanIdList().contains(id)).collect(Collectors.joining(",")));
                templateModifyDto.setCraftsmanName(accountUserViewDto.stream().filter(f -> modifyDto.getCraftsmanIdList().contains(f.getId())).map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
            } else {
                throw new ServiceException("数据库中匹配不到对应设计师，请查验");
            }
        } else {
            templateModifyDto.setCraftsmanId(null);
            templateModifyDto.setCreateName(null);
        }

        if (!Objects.equals(modelTemplate.getModelId(), modifyDto.getModelId())) {
            //更新操作
            if (modelList != null) {
                templateModifyDto.setId(modifyDto.getId());
                templateModifyDto.setModelId(modifyDto.getModelId());
                templateModifyDto.setModelCode(modelList.getModelCode());
                templateModifyDto.setBrandId(modelList.getBrandId());
                templateModifyDto.setBrandName(modelList.getBrandName());
                templateModifyDto.setStyleClassifyId(modelList.getStyleClassifyId());
                templateModifyDto.setStyleClassifyName(modelList.getStyleClassifyName());
                templateModifyDto.setQuarterCode(modelList.getQuarterDictionaryDetailCode());
                templateModifyDto.setQuarterName(modelList.getQuarterDictionaryDetailName());
                templateModifyDto.setStageCode(modelList.getStageDictionaryDetailCode());
                templateModifyDto.setStageName(modelList.getStageDictionaryDetailName());
                templateModifyDto.setApplyType(modifyDto.getApplyType());
                templateModifyDto.setPlanFinishDate(modifyDto.getPlanFinishDate());
                templateModifyDto.setViewMark(1);
            }
        } else {
            templateModifyDto.setId(modifyDto.getId());
            templateModifyDto.setApplyType(modifyDto.getApplyType());
            templateModifyDto.setPlanFinishDate(modifyDto.getPlanFinishDate());
            templateModifyDto.setViewMark(1);
        }
//        if (!Objects.equals(modelTemplate.getApplyType(), modifyDto.getApplyType())) {
//            //更新操作
//        }

        //demo
        List<String> detailIdList = modifyDto.getDetailList().stream().map(ModelTemplateDetailModifyDto::getId).toList();
        if (CollUtil.isNotEmpty(detailIdList)) {
            List<ModelTemplateDetail> modelTemplateDetails = detailBiz.queryList(ModelTemplateDetailQueryDto.builder().templateId(modifyDto.getId()).build());
            if (CollUtil.isNotEmpty(modelTemplateDetails)) {
                List<ModelTemplateDetail> deleteList = modelTemplateDetails.stream().filter(i -> !detailIdList.contains(i.getId())).toList();
                List<String> deleteIdList = deleteList.stream().map(ModelTemplateDetail::getId).toList();
                detailBiz.removeBatchByIds(deleteIdList);
            }
        }

        //新增
        List<ModelTemplateDetailModifyDto> insertList = modifyDto.getDetailList().stream().filter(i -> StrUtil.isBlank(i.getId())).toList();
        Set<String> partCodeList = new HashSet<>();
        for (ModelTemplateDetailModifyDto modelTemplateDetailModifyDto : modifyDto.getDetailList()) {
            if (CollUtil.isNotEmpty(modelTemplateDetailModifyDto.getPartCodeList())) {
                partCodeList.addAll(modelTemplateDetailModifyDto.getPartCodeList());
            }
        }
        //查询部件名称
        List<DataComponentViewDto> componentViewDtoList = componentClient.queryList(DataComponentQueryDto
                .builder().codeList(new ArrayList<>(partCodeList)).build());
//        Map<String, DataComponentViewDto> componentViewDtoMap = new HashMap<>();
//        if (CollUtil.isNotEmpty(dataComponentViewDto)) {
//            componentViewDtoMap = dataComponentViewDto.stream().collect(Collectors.toMap(DataComponentViewDto::getId, Function.identity()));
//        }

        if (CollUtil.isNotEmpty(insertList)) {
            List<ModelTemplateDetailAddDto> modelTemplateDetailAddDtoList = getDetailAddDtos(modifyDto, insertList, componentViewDtoList);
            detailBiz.batchAdd(modelTemplateDetailAddDtoList);
        }

        //编辑
        List<ModelTemplateDetailModifyDto> updateList = modifyDto.getDetailList().stream().filter(i -> StrUtil.isNotBlank(i.getId())).toList();
        if (CollUtil.isNotEmpty(updateList)) {
            initUpdateData(updateList, componentViewDtoList);
            detailBiz.updateBatchById(ModelTemplateDetailMapper.INSTANCE.modifyDtoList2Entity(updateList));
        }

        return biz.update(templateModifyDto);

    }

    private static void initUpdateData(List<ModelTemplateDetailModifyDto> updateList, List<DataComponentViewDto> componentViewDtoList) {
        for (ModelTemplateDetailModifyDto detailModifyDto : updateList) {
            // partCodeList 为空则跳过该行
            if (CollUtil.isEmpty(detailModifyDto.getPartCodeList())) {
                continue;
            }

            if (CollUtil.isEmpty(detailModifyDto.getMeasureList())) {
                throw new ServiceException("尺码不能为空");
            }
            if (detailModifyDto.getApplyNumber() == null) {
                throw new ServiceException("数量不能为空");
            }
            ModelTemplateDetailModifyDto templateDetailModifyDto = ModelTemplateDetailModifyDto.builder().build();
            templateDetailModifyDto.setId(detailModifyDto.getId());
            templateDetailModifyDto.setReceiveType(templateDetailModifyDto.getReceiveType());
//                if (CollUtil.isNotEmpty(componentViewDtoMap) && componentViewDtoMap.containsKey(detailModifyDto.getPartId())) {
//                    DataComponentViewDto componentViewDto = componentViewDtoMap.get(detailModifyDto.getPartId());
//                    detailModifyDto.setPartName(componentViewDto.getName());
//                    detailModifyDto.setPartCode(componentViewDto.getCode());
//                } else {
//                    throw new ServiceException("部件与数据库不匹配");
//                }
            if (CollUtil.isNotEmpty(componentViewDtoList)) {
                List<DataComponentViewDto> tmpComponentList = componentViewDtoList.stream().filter(i -> detailModifyDto.getPartCodeList().contains(i.getCode())).toList();
                if (CollUtil.isNotEmpty(tmpComponentList)) {
                    detailModifyDto.setPartCode(tmpComponentList.stream().map(DataComponentViewDto::getCode).distinct().collect(Collectors.joining(",")));
                    detailModifyDto.setPartName(tmpComponentList.stream().map(DataComponentViewDto::getName).distinct().collect(Collectors.joining(",")));
                }
            }
            if (CollUtil.isNotEmpty(detailModifyDto.getMeasureList())) {
                detailModifyDto.setMeasure(String.join(",", detailModifyDto.getMeasureList()));
            }
        }
    }

    private List<ModelTemplateDetailAddDto> getDetailAddDtos(ModelTemplateModifyDto modifyDto, List<ModelTemplateDetailModifyDto> insertList, List<DataComponentViewDto> componentViewDtoList) {
        List<ModelTemplateDetailAddDto> modelTemplateDetailAddDtoList = ModelTemplateDetailMapper.INSTANCE.addDtoList2AddDtoList(insertList);
        for (ModelTemplateDetailAddDto dto : modelTemplateDetailAddDtoList) {
            // partCodeList 为空则跳过该行
            if (CollUtil.isEmpty(dto.getPartCodeList())) {
                continue;
            }

            voidance(dto);
            dto.setTemplateId(modifyDto.getId());
//                if (CollUtil.isNotEmpty(componentViewDtoMap) && componentViewDtoMap.containsKey(dto.getPartId())) {
//                    DataComponentViewDto componentViewDto = componentViewDtoMap.get(dto.getPartId());
//                    dto.setPartName(componentViewDto.getName());
//                    dto.setPartCode(componentViewDto.getCode());
//                } else {
//                    throw new ServiceException("部件与数据库不匹配,请检验。");
//                }
            if (CollUtil.isNotEmpty(componentViewDtoList)) {
                List<DataComponentViewDto> tmpComponentList = componentViewDtoList.stream().filter(i -> dto.getPartCodeList().contains(i.getCode())).toList();
                if (CollUtil.isNotEmpty(tmpComponentList)) {
                    dto.setPartCode(tmpComponentList.stream().map(DataComponentViewDto::getCode).distinct().collect(Collectors.joining(",")));
                    dto.setPartName(tmpComponentList.stream().map(DataComponentViewDto::getName).distinct().collect(Collectors.joining(",")));
                }
            }
            if (CollUtil.isNotEmpty(dto.getMeasureList())) {
                dto.setMeasure(String.join(",", dto.getMeasureList()));
            }
        }
        return modelTemplateDetailAddDtoList;
    }

    // ==================== 审核相关方法 ====================

    /**
     * 批量模板申请提交审核
     * 根据计划完成时间自动判断审核流程类型，确保全部成功或全部失败的事务一致性
     *
     * @param templateIds 模板ID列表
     * @return 批量提交结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> batchSubmitAudit(List<String> templateIds) {
        // 1. 参数校验
        if (CollUtil.isEmpty(templateIds)) {
            throw new ServiceException("模板ID列表不能为空");
        }

        log.info("开始批量提交审核，模板数量: {}", templateIds.size());
        long startTime = System.currentTimeMillis();

        try {
            // 2. 加载模板数据并验证
            List<ModelTemplate> templates = loadTemplateData(templateIds);

            // 3. 验证审核配置是否存在
            validateAuditConfigExists();

            // 4. 验证模板状态并准备数据
            AuditDataPreparation auditData = validateTemplatesAndPrepareData(templates);

            // 5. 执行数据库更新
            executeDatabaseUpdate(auditData.templatesToUpdate());

            // 6. 构建返回结果
            return buildSuccessResult(templateIds, auditData.successIds(), startTime);

        } catch (Exception e) {
            log.error("批量提交审核失败，事务将回滚", e);
            throw new ServiceException("批量提交审核失败: " + e.getMessage());
        }
    }

    /**
     * 加载模板数据并验证完整性
     */
    private List<ModelTemplate> loadTemplateData(List<String> templateIds) {
        List<ModelTemplate> templates = biz.queryList(ModelTemplateQueryDto.builder()
                .idList(templateIds)
                .build());

        if (CollUtil.isEmpty(templates)) {
            throw new ServiceException("未查询到任何模板数据");
        }

        // 验证所有模板都存在
        if (templates.size() != templateIds.size()) {
            List<String> foundIds = templates.stream().map(ModelTemplate::getId).toList();
            List<String> missingIds = templateIds.stream()
                    .filter(id -> !foundIds.contains(id))
                    .toList();
            throw new ServiceException(String.format("以下模板数据不存在: %s", String.join(", ", missingIds)));
        }

        return templates;
    }

    /**
     * 加载审核配置
     * 保留此方法用于验证审核流程配置是否存在，实际使用时调用 queryGetFirstStep
     */
    private void validateAuditConfigExists() {
        // 验证正常审核流程配置是否存在
        List<AuditProcessConfigViewDto> normalConfig = auditProcessConfigClient.queryAuditProcessConfigList(
                AuditProcessConfigQueryDto.builder()
                        .processType(AuditProcessConfigEnum.TEMPLATE_REVIEW.getCode())
                        .auditFlag(true)
                        .build());

        // 验证加急审核流程配置是否存在
        List<AuditProcessConfigViewDto> expeditedConfig = auditProcessConfigClient.queryAuditProcessConfigList(
                AuditProcessConfigQueryDto.builder()
                        .processType(AuditProcessConfigEnum.TEMPLATE_EXPEDITED_REVIEW.getCode())
                        .auditFlag(true)
                        .build());

        if (CollUtil.isEmpty(normalConfig)) {
            throw new ServiceException("正常审核流程配置不存在，请先配置");
        }
        if (CollUtil.isEmpty(expeditedConfig)) {
            throw new ServiceException("加急审核流程配置不存在，请先配置");
        }
    }

    /**
     * 验证模板状态并准备审核数据
     */
    private AuditDataPreparation validateTemplatesAndPrepareData(
            List<ModelTemplate> templates) {

        LocalDate currentDate = LocalDate.now();
        LocalDateTime confirmTime = LocalDateTime.now();
        String confirmPerson = LoginHelper.getUserId();
        String confirmPersonName = LoginHelper.getNickname();

        List<ModelTemplate> templatesToUpdate = new ArrayList<>();
        List<MessageAddDto> notificationsToSend = new ArrayList<>();
        List<String> successIds = new ArrayList<>();

        for (ModelTemplate template : templates) {
            // 状态校验
            if (!TemplateStatusEnum.PLATE_TO_BE_MADE.getCode().equals(template.getDataStatus())) {
                throw new ServiceException(String.format("模板[%s-%s]当前数据状态不允许提交审核",
                        template.getApplyNo(), template.getModelCode()));
            }
            if (!ModelTemplateAuditStatusEnum.PENDING.getCode().equals(template.getAuditStatus())) {
                throw new ServiceException(String.format("模板[%s-%s]当前审核状态不允许提交审核",
                        template.getApplyNo(), template.getModelCode()));
            }
            if (!BooleanEnum.NO.getIntCode().equals(template.getAuditSubmitFlag())) {
                throw new ServiceException(String.format("模板[%s-%s]当前提交审核标识不允许提交审核",
                        template.getApplyNo(), template.getModelCode()));
            }

            LocalDate planFinishDate = template.getPlanFinishDate();
            if (planFinishDate == null) {
                throw new ServiceException(String.format("模板[%s-%s]计划完成日期不能为空",
                        template.getApplyNo(), template.getModelCode()));
            }

            // 判断审核流程类型
            long daysBetween = ChronoUnit.DAYS.between(currentDate, planFinishDate);
            String processType = daysBetween > 3 ?
                    AuditProcessConfigEnum.TEMPLATE_REVIEW.getCode() :
                    AuditProcessConfigEnum.TEMPLATE_EXPEDITED_REVIEW.getCode();

            // 使用 queryGetFirstStep 获取当前有效的审核配置
            AuditProcessConfigViewDto processConfigViewDto = auditProcessConfigClient.queryGetFirstStep(
                    AuditProcessConfigQueryDto.builder()
                            .processType(processType)
                            .auditFlag(true)
                            .correlationId(template.getId())
                            .build());

            if (processConfigViewDto == null) {
                throw new ServiceException(String.format("模板[%s-%s]对应的审核流程配置不存在或无效",
                        template.getApplyNo(), template.getModelCode()));
            }

            // 设置审核状态
            template.setConfirmPerson(confirmPerson);
            template.setConfirmPersonName(confirmPersonName);
            template.setConfirmTime(confirmTime);

            template.setAuditProcessType(processType);
            template.setAuditSubmitFlag(BooleanEnum.YES.getIntCode());
            template.setAuditStatus(ModelTemplateAuditStatusEnum.IN_REVIEW.getCode()); // 审核中
            template.setAuditProcessNode(processConfigViewDto.getId());
            template.setAuditPerson(processConfigViewDto.getAppointUserId());
            template.setAuditPersonName(processConfigViewDto.getAppointUserName());

            templatesToUpdate.add(template);
            successIds.add(template.getId());

            // 准备通知消息
            String appointUserId = processConfigViewDto.getAppointUserId();
            if (StringUtils.isNotBlank(appointUserId)) {
                String processTypeName = daysBetween > 3 ? "正常审核" : "加急审核";
                MessageAddDto messageAddDto = createAuditNotificationMessage(
                        template, processConfigViewDto.getAppointUserId(), processTypeName, daysBetween);
                notificationsToSend.add(messageAddDto);
            }
        }

        return new AuditDataPreparation(templatesToUpdate, notificationsToSend, successIds);
    }

    /**
     * 执行数据库更新
     */
    private void executeDatabaseUpdate(List<ModelTemplate> templatesToUpdate) {
        if (!templatesToUpdate.isEmpty()) {
            try {
                biz.updateBatchById(templatesToUpdate);
                log.info("批量更新模板状态成功，更新数量: {}", templatesToUpdate.size());
            } catch (Exception e) {
                log.error("批量更新模板状态失败", e);
                throw new ServiceException("批量更新模板状态失败: " + e.getMessage());
            }
        }
    }

    /**
     * 构建成功结果
     */
    private Map<String, Object> buildSuccessResult(List<String> templateIds, List<String> successIds, long startTime) {
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        Map<String, Object> result = new HashMap<>();
        result.put("totalCount", templateIds.size());
        result.put("successCount", successIds.size());
        result.put("failedCount", 0);
        result.put("successIds", successIds);
        result.put("failedList", new ArrayList<>());
        result.put("duration", duration + "ms");
        result.put("message", String.format("批量提交审核全部成功，成功数量: %d，耗时: %dms", successIds.size(), duration));

        log.info("批量提交审核全部成功，总计: {}, 成功: {}, 耗时: {}ms", templateIds.size(), successIds.size(), duration);

        return result;
    }

    /**
     * 审核数据准备结果
     */
    private record AuditDataPreparation(
            List<ModelTemplate> templatesToUpdate,
            List<MessageAddDto> notificationsToSend,
            List<String> successIds
    ) {}

    /**
     * 创建审核通知消息
     */
    private MessageAddDto createAuditNotificationMessage(ModelTemplate template, String auditUserId,
                                                         String processType, long daysRemaining) {
        MessageAddDto messageAddDto = new MessageAddDto();
        messageAddDto.setTenantId(template.getTenantId());
        messageAddDto.setMsgType(MsgType.NOTICE.getCode());
        messageAddDto.setTopic("模板" + processType + "通知");
        messageAddDto.setContent(String.format(
                "模板申请单【%s】需要您进行%s，当前距离计划完成时间还有[%d]天，请及时处理。",
                template.getApplyNo(),
                processType,
                daysRemaining
        ));
        messageAddDto.setChannelList(CollUtil.toList(
                Channel.STATION_MAIL.getCode(),
                Channel.DING_TALK.getCode()
        ));
        messageAddDto.setRecipientList(CollUtil.toList(auditUserId));
        return messageAddDto;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAuditTemplate(ModelTemplateBatchAuditDto batchAuditDto) {
        List<String> templateIds = new ArrayList<>();
        if (CollUtil.isNotEmpty(batchAuditDto.getTemplateIds())) {
            templateIds.addAll(batchAuditDto.getTemplateIds());
        }
        if (batchAuditDto.getTemplateId() != null) {
            templateIds.add(batchAuditDto.getTemplateId());
        }

        // 1. 参数校验
        if (CollUtil.isEmpty(templateIds)) {
            throw new ServiceException("批量审核参数不能为空，模板ID列表不能为空");
        }

        try {
            // 2. 批量查询模板信息并校验完整性
            List<ModelTemplate> templates = loadAndValidateTemplates(templateIds);

            // 3. 预处理所有审核数据
            List<AuditProcessConfigConfirmAddDto> auditConfirmDtoList = prepareAuditConfirmData(templates, batchAuditDto);

            // 4. 批量调用审核流程系统
            List<AuditProcessConfigConfirmViewDto> nextStepNodeList = executeBatchAuditProcess(auditConfirmDtoList);

            // 5. 批量更新模板状态
            updateTemplateStatuses(templates, nextStepNodeList, auditConfirmDtoList);

            return true;
        } catch (Exception e) {
            log.error("批量审核模板失败，事务将回滚", e);
            throw new ServiceException("批量审核模板失败: " + e.getMessage());
        }
    }

    /**
     * 批量加载模板数据并校验完整性
     */
    private List<ModelTemplate> loadAndValidateTemplates(List<String> templateIds) {
        // 批量查询模板信息
        List<ModelTemplate> templates = biz.listByIds(templateIds);
        if (CollUtil.isEmpty(templates)) {
            throw new ServiceException("未找到任何有效的模板数据");
        }

        // 验证所有模板都存在
        if (CollUtil.isEmpty(templates)) {
            List<String> foundIds = templates.stream().map(ModelTemplate::getId).toList();
            List<String> missingIds = templateIds.stream()
                    .filter(id -> !foundIds.contains(id))
                    .toList();
            throw new ServiceException(String.format("以下模板数据不存在: %s", String.join(", ", missingIds)));
        }

        // 验证模板状态
        for (ModelTemplate template : templates) {
            if (!ModelTemplateAuditStatusEnum.IN_REVIEW.getCode().equals(template.getAuditStatus())) {
                throw new ServiceException(String.format("模板[%s-%s]当前状态不是审核中，无法进行审核操作", template.getApplyNo(), template.getModelCode()));
            }

            if (CharSequenceUtil.isBlank(template.getAuditProcessNode())) {
                throw new ServiceException(String.format("模板[%s-%s]审核节点信息缺失", template.getApplyNo(), template.getModelCode()));
            }
        }

        return templates;
    }

    /**
     * 预处理所有审核确认数据
     */
    private List<AuditProcessConfigConfirmAddDto> prepareAuditConfirmData(
            List<ModelTemplate> templates, ModelTemplateBatchAuditDto batchAuditDto) {

        String currentUserId = LoginHelper.getUserId();
        String currentUser = LoginHelper.getNickname();
        Boolean auditStatus = batchAuditDto.getProcessAuditStatus() == null ? Boolean.TRUE : batchAuditDto.getProcessAuditStatus();

        return templates.stream().map(template ->
                AuditProcessConfigConfirmAddDto.builder()
                        .correlationId(template.getId())
                        .auditProcessConfigId(template.getAuditProcessNode())
                        .processType(template.getAuditProcessType())
                        .model("TEMPLATE")
                        .auditUserId(currentUserId)
                        .auditUserName(currentUser)
                        .memo(batchAuditDto.getAuditMemo())
                        .auditStatus(auditStatus)
                        .build()
        ).toList();
    }

    /**
     * 批量执行审核流程
     */
    private List<AuditProcessConfigConfirmViewDto> executeBatchAuditProcess(List<AuditProcessConfigConfirmAddDto> auditConfirmDtos) {
        List<AuditProcessConfigConfirmViewDto> nextStepNodeList = new ArrayList<>();

        for (AuditProcessConfigConfirmAddDto confirmDto : auditConfirmDtos) {
            try {
                AuditProcessConfigConfirmViewDto nextStepNode = auditProcessConfigConfirmClient.saveGetNexProcessNodes(confirmDto);
                nextStepNodeList.add(nextStepNode);
            } catch (Exception e) {
                log.error("调用审核流程系统失败: correlationId={}, error={}", confirmDto.getCorrelationId(), e.getMessage(), e);
                throw new ServiceException("调用审核流程系统失败: " + e.getMessage());
            }
        }

        return nextStepNodeList;
    }

    /**
     * 批量更新模板状态
     */
    private void updateTemplateStatuses(List<ModelTemplate> templates,
                                        List<AuditProcessConfigConfirmViewDto> nextStepNodeList,
                                        List<AuditProcessConfigConfirmAddDto> auditConfirmDtos) {

        List<ModelTemplate> templatesToUpdate = new ArrayList<>();
        java.time.LocalDateTime now = java.time.LocalDateTime.now();

        for (int i = 0; i < templates.size(); i++) {
            ModelTemplate template = templates.get(i);
            AuditProcessConfigConfirmViewDto nextStepNode = nextStepNodeList.get(i);
            AuditProcessConfigConfirmAddDto confirmDto = auditConfirmDtos.get(i);

            if (ObjectUtil.isNotNull(nextStepNode)) {
                // 更新下一个流程节点
                template.setAuditProcessNode(nextStepNode.getAuditProcessConfigId());
                template.setAuditPerson(nextStepNode.getAuditUserId());
                template.setAuditPersonName(nextStepNode.getAuditUserName());
                template.setAuditStatus(ModelTemplateAuditStatusEnum.IN_REVIEW.getCode());
                templatesToUpdate.add(template);
            } else if (Boolean.TRUE.equals(confirmDto.getAuditStatus())) {
                // 审核通过，更新模板状态
                template.setAuditStatus(ModelTemplateAuditStatusEnum.APPROVED.getCode()); // 审核通过
                template.setAuditTime(now);
                template.setAuditProcessNode("");
                templatesToUpdate.add(template);
            } else if (Boolean.FALSE.equals(confirmDto.getAuditStatus())) {
                template.setAuditStatus(ModelTemplateAuditStatusEnum.REJECTED.getCode());
                template.setAuditTime(now);
                templatesToUpdate.add(template);
            }
        }

        if (!templatesToUpdate.isEmpty()) {
            try {
                boolean updateResult = biz.updateBatchById(templatesToUpdate);
                if (!updateResult) {
                    throw new ServiceException("批量更新模板状态失败");
                }
            } catch (Exception e) {
                log.error("批量更新模板状态失败", e);
                throw new ServiceException("批量更新模板状态失败: " + e.getMessage());
            }
        }
    }


    /**
     * 查询审核进度
     *
     * @param templateId 模板ID
     * @return 审核进度列表
     */
    @Override
    public List<JSONObject> queryAuditProgress(String templateId) {
        // 校验主数据
        if (CharSequenceUtil.isBlank(templateId)) {
            throw new ServiceException("模板主键必填");
        }

        // 查询模板主数据
        ModelTemplate template = biz.queryById(templateId);
        if (template == null) {
            throw new ServiceException("模板数据不存在");
        }


        String queryAuditProcessStr = auditProcessConfigConfirmClient.queryAuditProcessList(
                AuditProcessConfigConfirmQueryDto.builder()
                        .correlationId(template.getId())
                        .processType(template.getAuditProcessType())
                        .createName(template.getConfirmPersonName())
                        .startCreateTime(template.getConfirmTime())
                        .build());

        if (CharSequenceUtil.isBlank(queryAuditProcessStr)) {
            return new ArrayList<>();
        }

        return JSON.parseArray(queryAuditProcessStr, JSONObject.class);
    }

    @Override
    public PageInfo<ModelTemplateViewDto> queryTaModelTemplatePage(ModelTemplateQueryDto queryModelTemplateDto) {

        // 1. 查询处理
        PageInfo<ModelTemplateViewDto> modelTemplateViewDtoPageInfo = queryModelTemplatePage(queryModelTemplateDto);

        // 2. 重新构造同安模板的分页结果
        reBuildTaPageResult(modelTemplateViewDtoPageInfo);

        return modelTemplateViewDtoPageInfo;
    }

    /**
     * 重新构造同安模板的分页结果
     *
     * @param pageInfo 模板分页结果
     */
    private void reBuildTaPageResult(PageInfo<ModelTemplateViewDto> pageInfo) {
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return;
        }
        // 直接在返回前覆盖 btnStatus
        LocalDate currentDate = LocalDate.now();
        for (ModelTemplateViewDto viewDto : pageInfo.getList()) {
            // 获取审核状态名称
            viewDto.setAuditStatusName(ModelTemplateAuditStatusEnum.getNameByCode(viewDto.getAuditStatus()));

            String processType = viewDto.getProcessType();
            if (CharSequenceUtil.isBlank(processType) && ObjectUtil.isNotNull(viewDto.getPlanFinishDate())) {
                long daysBetween = ChronoUnit.DAYS.between(currentDate, viewDto.getPlanFinishDate());
                String newProcessType = daysBetween > 3 ?
                        AuditProcessConfigEnum.TEMPLATE_REVIEW.getCode() :
                        AuditProcessConfigEnum.TEMPLATE_EXPEDITED_REVIEW.getCode();
                // 设置新的审核流程类型
                viewDto.setProcessType(newProcessType);
            }

            Integer dataStatus = viewDto.getDataStatus();
            Integer auditStatus = viewDto.getAuditStatus();
            if (dataStatus == null || auditStatus == null) {
                continue;
            }


            // 同安模板申请记录 数据状态 没有“待设计”
            
            // 按优先级顺序处理，先处理未审核通过的情况，再处理审核通过的情况
            if (!ModelTemplateAuditStatusEnum.APPROVED.getCode().equals(auditStatus)) {
                // 未审核通过
                if (TemplateStatusEnum.PLATE_TO_BE_MADE.getCode().equals(dataStatus)) {
                    // 待制版
                    List<Integer> auditStatusList = List.of(
                        ModelTemplateAuditStatusEnum.PENDING.getCode(),
                        ModelTemplateAuditStatusEnum.REJECTED.getCode()
                    );
                    if (auditStatusList.contains(auditStatus)) {
                        // 待审核 审核驳回 按钮：编辑  审核 删除
                        viewDto.setBtnsStatus("1");
                    } else if (ModelTemplateAuditStatusEnum.IN_REVIEW.getCode().equals(auditStatus)) {
                        // 审核中 按钮：撤回
                        viewDto.setBtnsStatus("2");
                    }
                } else if (TemplateStatusEnum.WAITING_TO_BE_CLAIMED.getCode().equals(dataStatus)
                        || TemplateStatusEnum.COMPLETED.getCode().equals(dataStatus)
                        || TemplateStatusEnum.RECOVERED.getCode().equals(dataStatus)) {
                    // 待领用/已完成/已回收 + 非审核通过状态：异常数据，只读查看
                    viewDto.setBtnsStatus("3");
                }
            } else {
                // 审核通过
                if (TemplateStatusEnum.PLATE_TO_BE_MADE.getCode().equals(dataStatus)) {
                    // 待制版且审核通过 按钮：查看
                    viewDto.setBtnsStatus("3");
                } else if (TemplateStatusEnum.WAITING_TO_BE_CLAIMED.getCode().equals(dataStatus)) {
                    // 待领取 按钮：领用详情
                    viewDto.setBtnsStatus("4");
                } else if (TemplateStatusEnum.COMPLETED.getCode().equals(dataStatus) || TemplateStatusEnum.RECOVERED.getCode().equals(dataStatus)) {
                    // 已完成 已回收
                    viewDto.setBtnsStatus("5");
                }
            }
        }
    }
    

    // ==================== 反审核方法实现 ====================

    /**
     * 审核撤回
     * 将审核中的模板重置为待审核状态，并清空审核相关信息
     *
     * @param templateId 模板ID
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void counterAudit(String templateId) {

        log.info("开始执行模板审核撤回，模板ID: [{}]", templateId);

        // 1. 参数校验
        if (CharSequenceUtil.isBlank(templateId)) {
            throw new ServiceException("模板ID不能为空");
        }

        // 2. 查询模板数据
        ModelTemplate template = biz.queryById(templateId);
        if (template == null) {
            throw new ServiceException("模板数据不存在，模板ID: " + templateId);
        }

        // 3. 验证当前状态
        validateTemplateForCounterAudit(template);

        // 4. 执行审核状态重置
        executeCounterAudit(template);

        // 5. 删除审核流程记录
        deleteAuditProcess(templateId);

        // 6. 更新模板数据
        biz.updateById(template);

        log.info("模板反审核完成，模板ID: [{}], 申请单号: [{}]", templateId, template.getApplyNo());
    }

    /**
     * 验证模板是否可以进行反审核
     *
     * @param template 模板信息
     */
    private void validateTemplateForCounterAudit(ModelTemplate template) {
        // 验证审核状态必须为审核中
        if (!ModelTemplateAuditStatusEnum.IN_REVIEW.getCode().equals(template.getAuditStatus())) {
            throw new ServiceException(String.format("模板[%s-%s]当前审核状态不是审核中，无法进行撤回操作",
                    template.getApplyNo(), template.getModelCode()));
        }

    }

    /**
     * 执行反审核状态重置
     *
     * @param template 模板信息
     */
    private void executeCounterAudit(ModelTemplate template) {
        // 重置审核状态
        template.setAuditStatus(ModelTemplateAuditStatusEnum.PENDING.getCode());
        template.setAuditSubmitFlag(0);

        // 清空审核人信息
        template.setAuditPerson(null);
        template.setAuditPersonName(null);
        template.setAuditTime(null);
        template.setAuditMemo(null);

        // 清空审核流程信息
        template.setAuditProcessType(null);
        template.setAuditProcessNode(null);

        // 注意：数据状态保持不变，不修改 dataStatus 字段

        log.debug("模板反审核状态重置完成，模板ID: [{}]", template.getId());
    }

    /**
     * 删除审核流程记录
     *
     * @param templateId 模板ID
     */
    private void deleteAuditProcess(String templateId) {
        try {
            auditProcessConfigConfirmClient.deleteProcess(templateId);
            log.debug("删除审核流程记录成功，模板ID: [{}]", templateId);
        } catch (Exception e) {
            log.error("删除审核流程记录失败，模板ID: [{}], 错误信息: [{}]", templateId, e.getMessage());
            // 删除流程记录失败也触发事务回滚，确保完全一致性
            throw new ServiceException("删除审核流程记录失败: " + e.getMessage());
        }
    }


    // ==================== 模板报表相关方法实现 ====================

    /**
     * 模板报表查询
     * 按月份和班组统计模板申请、回收、平均克重等关键指标，支持月份跨行合并展示
     *
     * @param queryDto 查询条件
     * @return 报表数据列表
     */
    @Override
    public List<ModelTemplateReportGetVo> queryMonthReportList(ModelTemplateReportQueryDto queryDto) {
        log.debug("开始查询模板报表，查询参数: {}", JSONUtil.toJsonStr(queryDto));

        // 1. 参数校验和默认值处理
        initQueryDto(queryDto);

        // 2. 执行数据库查询
        List<ModelTemplateReportGetVo> dataList = biz.queryTemplateReport(queryDto);

        // 3. 处理跨行合并
        handleCellMerge(dataList);

        log.debug("模板报表查询完成，返回数据条数: {}", dataList.size());
        return dataList;
    }


    /**
     * 初始化查询参数
     */
    private void initQueryDto(ModelTemplateReportQueryDto queryDto) {
        String format = "yyyy-MM-dd";
        LocalDate today = LocalDate.now();
        // 月份第一天
        LocalDate currStartDate = today.withDayOfMonth(1);
        // 月份最后一天
        LocalDate currEndDate = today.with(TemporalAdjusters.lastDayOfMonth());
        // 默认显示当月数据
        if (CollUtil.isEmpty(queryDto.getMonthRangeList()) || queryDto.getMonthRangeList().size() != 2) {
            queryDto.setStartMonth(currStartDate.format(DateTimeFormatter.ofPattern(format)));
            queryDto.setEndMonth(currEndDate.format(DateTimeFormatter.ofPattern(format)));
        } else {
            try {
                String startMonth = queryDto.getMonthRangeList().get(0) + "-01";
                String endMonth = queryDto.getMonthRangeList().get(1) + "-01";

                LocalDate startDate = LocalDate.parse(startMonth, DateTimeFormatter.ofPattern(format)).withDayOfMonth(1);
                LocalDate endDate = LocalDate.parse(endMonth, DateTimeFormatter.ofPattern(format)).with(TemporalAdjusters.lastDayOfMonth());

                queryDto.setStartMonth(startDate.format(DateTimeFormatter.ofPattern(format)));
                queryDto.setEndMonth(endDate.format(DateTimeFormatter.ofPattern(format)));

                long monthsBetween = ChronoUnit.MONTHS.between(startDate.withDayOfMonth(1), endDate.withDayOfMonth(1));
                if (monthsBetween > 12) {
                    log.warn("查询月份范围超过12个月，限制为12个月");
                    // 限制为12个月
                    LocalDate limitedEndDate = startDate.plusMonths(11).with(TemporalAdjusters.lastDayOfMonth());
                    queryDto.setEndMonth(limitedEndDate.format(DateTimeFormatter.ofPattern(format)));
                }
            } catch (Exception e) {
                queryDto.setStartMonth(currStartDate.format(DateTimeFormatter.ofPattern(format)));
                queryDto.setEndMonth(currEndDate.format(DateTimeFormatter.ofPattern(format)));
            }
        }
    }

    /**
     * 处理跨行合并
     */
    private void handleCellMerge(List<ModelTemplateReportGetVo> dataList) {
        if (CollUtil.isEmpty(dataList)) {
            return;
        }

        // 按月份分组
        Map<String, List<ModelTemplateReportGetVo>> monthGroupMap = dataList.stream()
                .collect(Collectors.groupingBy(ModelTemplateReportGetVo::getMonth));

        for (Map.Entry<String, List<ModelTemplateReportGetVo>> monthEntry : monthGroupMap.entrySet()) {
            List<ModelTemplateReportGetVo> monthList = monthEntry.getValue();
            int monthSize = monthList.size();

            // 设置月份跨行合并
            monthList.get(0).setMonthCellConfig(getCellConfig(monthSize));
            for (int i = 1; i < monthSize; i++) {
                monthList.get(i).setMonthCellConfig(getCellConfig(0));
            }

            // 计算月份合计值
            int totalOrderCount = monthList.stream().mapToInt(ModelTemplateReportGetVo::getOrderCount).sum();
            long totalTemplateCount = monthList.stream().mapToLong(ModelTemplateReportGetVo::getTemplateCount).sum();
            long totalReturnCount = monthList.stream().mapToLong(ModelTemplateReportGetVo::getReturnCount).sum();
            double totalAvgWeight = monthList.stream().mapToDouble(ModelTemplateReportGetVo::getAvgWeight).average().orElse(0);
            int totalReturnTimes = monthList.stream().mapToInt(ModelTemplateReportGetVo::getReturnTimes).sum();

            // 设置合计行
            ModelTemplateReportGetVo summaryRow = ModelTemplateReportGetVo.builder()
                    .month(monthEntry.getKey() + " 合计")
                    .teamName("")
                    .orderCount(totalOrderCount)
                    .templateCount(totalTemplateCount)
                    .returnCount(totalReturnCount)
                    .avgWeight(totalAvgWeight)
                    .returnTimes(totalReturnTimes)
                    .monthCellConfig(getCellConfig(1))
                    .teamNameCellConfig(getCellConfig(1))
                    .orderCountCellConfig(getCellConfig(1))
                    .templateCountCellConfig(getCellConfig(1))
                    .returnCountCellConfig(getCellConfig(1))
                    .avgWeightCellConfig(getCellConfig(1))
                    .returnTimesCellConfig(getCellConfig(1))
                    .build();

            monthList.add(summaryRow);
        }
    }

    /**
     * 获取单元格配置
     */
    private Object getCellConfig(int rowSpan) {
        Map<String, Integer> config = new HashMap<>();
        config.put("rowSpan", rowSpan);
        return config;
    }


}

package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountRoleClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.add.ReportRecordCropWorkshopAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.third.vo.input.CropProduceToExamineJobVo;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 类名称: cropProduceToExamineJob
 * <p>
 * 描述: 配套线外生产报工自动审核
 * 创建人: lifuhao
 * 创建人名称: 2025/07/04 16:41:49
 */
@Component
@Slf4j
public class CropProduceToExamineJob {

    @Resource
    private ProductBiweeklyPlanItemClient productBiweeklyPlanItemClient;

    @Resource
    private ReportRecordCropClient recordCropClient;

    @Resource
    private ReportRecordCropWorkshopAuditClient recordCropWorkshopAuditClient;

    @Resource
    private ModelAnalysisProcessClient analysisProcessClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private AccountRoleClient accountRoleClient;

    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;

    /**
     * 线外报工自动审核
     *  {"reduceDays":4}
     * @author lifuhao
     * @date 2025/07/04 16:51:47
     */
    @XxlJob("CropProduceAutomaticReviewJob")
    public void cropProduceAutomaticReviewJob(){
        // 当前日期7.5  -4后是7.1，所在月份就是7月份，查询7月份的7月1号-7月1号期间的记录
        // 当前日期7.6  -4后是7.2，所在月份就是7月份，查询7月份的7月1号-7月2号期间的记录
        // 1.获取当前时间要减少的天数
        String reduceDays = "4";
        JSONObject parseObject = JSON.parseObject(XxlJobHelper.getJobParam());
        if (parseObject != null){
            reduceDays = parseObject.get("reduceDays").toString();
        }
        // 车间配送日期开始
        LocalDate startPlantTime = LocalDate.now().minusDays(Integer.parseInt(reduceDays)).withDayOfMonth(1);
        // 车间配送日期结束
        LocalDate endPlantTime = LocalDate.now().minusDays(Integer.parseInt(reduceDays));

        // 2.查询车间配送计划
        List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder()
                .startPlantTime(startPlantTime)
                .endPlantTime(endPlantTime)
                .build());

        if (CollUtil.isEmpty(biweeklyPlanItemViewDtos)){
            return;
        }

        // 需要审核的数据
        List<CropProduceToExamineJobVo> toExamineJobVos = new ArrayList<>();
        // 需要预警的数据
        List<CropProduceToExamineJobVo> warningList = new ArrayList<>();
        // 3.过滤出需要审核的数据 以及需要预警的数据
        filterToAutoMaticTotal(biweeklyPlanItemViewDtos,warningList, toExamineJobVos);


        List<ReportRecordCropModifyDto> recordCropModifyDtos = new ArrayList<>();
        List<BiweeklyPlanItemModifyDto> biweeklyPlanItemModifyDtos = new ArrayList<>();
        List<ReportRecordCropWorkshopAuditAddDto> recordCropWorkshopAuditAddDtos = new ArrayList<>();
        
        // 4.存在审核数据 开始处理审核逻辑
        // 存在审核数据 开始处理审核逻辑
        if (CollUtil.isNotEmpty(toExamineJobVos)) {
            automaticAuditLogic(toExamineJobVos, recordCropWorkshopAuditAddDtos, recordCropModifyDtos,biweeklyPlanItemModifyDtos);
        }

        // 5.存在预警信息 开始发送预警消息
        List<MessageAddDto> messageList = getMessageAddDtos(warningList);

        // 6.数据入库
        if (CollUtil.isNotEmpty(recordCropModifyDtos)){
            recordCropClient.updateBatchById(recordCropModifyDtos);
        }
        if (CollUtil.isNotEmpty(recordCropWorkshopAuditAddDtos)){
            recordCropWorkshopAuditClient.batchAdd(recordCropWorkshopAuditAddDtos);
        }
        if (CollUtil.isNotEmpty(messageList)){
            messageClient.batchAddMessage(messageList);
        }
        if (CollUtil.isNotEmpty(biweeklyPlanItemModifyDtos)){
            productBiweeklyPlanItemClient.updateBatchById(biweeklyPlanItemModifyDtos);
        }
    }

    /**
     *  获取已经审核完成的数据
     * @param biweeklyPlanItemViewDtos 双周计划项目视图dtos
     * @return {@link Map }<{@link String }, {@link Boolean }>
     * @author lifuhao
     * @date 2025/07/05 15:16:19
     */
    private Map<String, Boolean> getBooleanMap(List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos) {
        List<ReportRecordCropWorkshopAuditViewDto> recordCropWorkshopAudits = recordCropWorkshopAuditClient.queryList(ReportRecordCropWorkshopAuditQueryDto.builder()
                .productBiweeklyPlanItemIdList(biweeklyPlanItemViewDtos.stream().map(BiweeklyPlanItemViewDto::getId).toList())
                .build());
        Map<String, Boolean> booleanMap;
        if (CollUtil.isNotEmpty(recordCropWorkshopAudits)){
            booleanMap = recordCropWorkshopAudits.stream().collect(Collectors.toMap(ReportRecordCropWorkshopAuditViewDto::getProductBiweeklyPlanItemId, ReportRecordCropWorkshopAuditViewDto::getAuditStatus, (k1, k2) -> k1));
        }else {
            booleanMap = new HashMap<>();
        }
        return booleanMap;
    }

    /**
     * 获取工序分析工序信息
     * @param biweeklyPlanItemViewDtos 双周计划项目视图dtos
     * @return {@link Map }<{@link String }, {@link List }<{@link ModelAnalysisProcessViewDto }>>
     * @author lifuhao
     * @date 2025/07/05 15:16:41
     */
    private Map<String, List<ModelAnalysisProcessViewDto>> getProcessCodeGroup(List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos) {
        // 查询工序(校验该工段下所以工序) 按照款+货号分组
        Map<String, List<ModelAnalysisProcessViewDto>> processCodeGroup;
        List<ModelAnalysisProcessViewDto> processViewDtos = analysisProcessClient.queryAudited(ModelAnalysisProcessQueryDto.builder()
                .modelIdList(biweeklyPlanItemViewDtos.stream().map(BiweeklyPlanItemViewDto::getModelId).distinct().toList()).build());
        if (CollUtil.isNotEmpty(processViewDtos)){
            processCodeGroup = processViewDtos.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "-" + g.getArticleNo()));
        }else {
            processCodeGroup = new HashMap<>();
        }
        return processCodeGroup;
    }

    /**
     *  过滤出需要审核的数据 以及需要预警的数据
     * @param biweeklyPlanItemViewDtos 双周计划项目视图dtos
     * @param warningList              警告列表
     * @param toExamineJobVos       录制裁剪视图数据
     * @author lifuhao
     * @date 2025/07/05 14:54:50
     */
    private void filterToAutoMaticTotal(List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos, List<CropProduceToExamineJobVo> warningList, List<CropProduceToExamineJobVo> toExamineJobVos) {

        //查询对应工段已审核数据
        Map<String, Boolean> booleanMap = getBooleanMap(biweeklyPlanItemViewDtos);
        // 查询工序(校验该工段下所以工序) 按照款+货号分组
        Map<String, List<ModelAnalysisProcessViewDto>> processCodeGroup = getProcessCodeGroup(biweeklyPlanItemViewDtos);
        // 查询已报工的顺序号数据
        Map<String, List<ReportRecordCropViewDto>> processNumberMap = getReportRecordCropByProcessNumber(biweeklyPlanItemViewDtos);

        // 获取裁剪顺序号的数量
        Map<String, List<InstructFormCropSortViewDto>> serialNumberMap = getSerialNumberMap(biweeklyPlanItemViewDtos);

        for (BiweeklyPlanItemViewDto f : biweeklyPlanItemViewDtos) {
             // 已经审核过的数据跳过
            if (booleanMap.containsKey(f.getId()) && booleanMap.get(f.getId())){
                continue;
            }
            // 没有报工数据,需要预警提示
            checkAddWarningList(warningList, f, processNumberMap, processCodeGroup);
            // 存在报工数据
            if (processNumberMap.containsKey(f.getModelId() + "-" + f.getSerialNumber()) && processCodeGroup.containsKey(f.getModelId() + "-" + f.getArticleNo())){
                //顺序号报工工序
                List<ReportRecordCropViewDto> reportRecordCropViewDtos = processNumberMap.get(f.getModelId() + "-" + f.getSerialNumber());
                //该货号全部工序
                List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos = processCodeGroup.get(f.getModelId() + "-" + f.getArticleNo());

                // 按照工段再进行分组
                Map<String, List<ReportRecordCropViewDto>> reportRecordCropWorkshopMap = reportRecordCropViewDtos.stream().collect(Collectors.groupingBy(ReportRecordCropViewDto::getWorkshopId));
                Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysisProcessWorkshopMap = modelAnalysisProcessViewDtos.stream().collect(Collectors.groupingBy(ModelAnalysisProcessViewDto::getWorkshop));

                Map<String, List<InstructFormCropSortViewDto>> finalSerialNumberMap = serialNumberMap;
                modelAnalysisProcessWorkshopMap.forEach((workshopId, v) -> {
                    if (reportRecordCropWorkshopMap.containsKey(workshopId)){
                        List<ReportRecordCropViewDto> reportRecordCropViewDtoList = reportRecordCropWorkshopMap.get(workshopId);
                        List<String> reportProcessCodeList = reportRecordCropViewDtoList.stream().map(ReportRecordCropViewDto::getProcessLibCode).filter(StrUtil::isNotBlank).distinct().toList();
                        List<String> processCodeSet = v.stream().map(ModelAnalysisProcessViewDto::getProcessCode).filter(StrUtil::isNotBlank).distinct().toList();
                        //计算工序最小数量
//                        Optional<ReportRecordCropViewDto> min = reportRecordCropViewDtoList.stream().min(Comparator.comparing(ReportRecordCropViewDto::getReportCount));
//                        Optional<ReportRecordCropViewDto> max = reportRecordCropViewDtoList.stream().max(Comparator.comparing(ReportRecordCropViewDto::getReportCount));
                        if (reportProcessCodeList.size() < processCodeSet.size()){
                            //该货号全部工序大于报工工序数量,需要预警提示
                            addWarningList(v.get(0).getWorkshopNo(), f, warningList);
                        }else if (CollUtil.isNotEmpty(reportRecordCropViewDtoList) && reportProcessCodeList.containsAll(processCodeSet)){
                            handAddToExamineJobVo(toExamineJobVos, f, finalSerialNumberMap, reportRecordCropViewDtoList, processCodeSet);
                        }
                    }else {
                        //该车间没有报工数据,需要预警提示
                        addWarningList(v.get(0).getWorkshopNo(), f, warningList);
                    }
                });
            }
        }
    }

    private static void checkAddWarningList(List<CropProduceToExamineJobVo> warningList, BiweeklyPlanItemViewDto f, Map<String, List<ReportRecordCropViewDto>> processNumberMap, Map<String, List<ModelAnalysisProcessViewDto>> processCodeGroup) {
        // 没有报工数据,需要预警提示
        if (!processNumberMap.containsKey(f.getModelId() + "-" + f.getSerialNumber()) && processCodeGroup.containsKey(f.getModelId() + "-" + f.getArticleNo())){
            List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos = processCodeGroup.get(f.getModelId() + "-" + f.getArticleNo());
            if (CollUtil.isNotEmpty(modelAnalysisProcessViewDtos)){
                List<String> workshopNoList = modelAnalysisProcessViewDtos.stream().map(ModelAnalysisProcessViewDto::getWorkshopNo).filter(StrUtil::isNotBlank).toList();
                for (String s : workshopNoList) {
                    addWarningList(s, f, warningList);
                }
            }
        }
    }

    private Map<String, List<InstructFormCropSortViewDto>> getSerialNumberMap(List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos) {
        Map<String, List<InstructFormCropSortViewDto>> serialNumberMap = new HashMap<>();
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder()
                .modelIdList(biweeklyPlanItemViewDtos.stream().map(BiweeklyPlanItemViewDto::getModelId).distinct().toList())
                .articleNoList(biweeklyPlanItemViewDtos.stream().map(BiweeklyPlanItemViewDto::getArticleNo).distinct().toList())
                .serialNumberList(biweeklyPlanItemViewDtos.stream().map(BiweeklyPlanItemViewDto::getSerialNumber).distinct().toList()).build());
        if (CollUtil.isNotEmpty(instructFormCropSortViewDtos)){
            serialNumberMap = instructFormCropSortViewDtos.stream().collect(Collectors.groupingBy(s -> s.getModelId()+"_"+s.getArticleNo()+"_"+s.getSerialNumber()));
        }
        return serialNumberMap;
    }

    private static void handAddToExamineJobVo(List<CropProduceToExamineJobVo> toExamineJobVos, BiweeklyPlanItemViewDto f, Map<String, List<InstructFormCropSortViewDto>> finalSerialNumberMap, List<ReportRecordCropViewDto> reportRecordCropViewDtoList, List<String> processCodeSet) {
        Integer number;
        String key = f.getModelId() + "_" + f.getArticleNo() + "_" + f.getSerialNumber();
        if (finalSerialNumberMap.containsKey(key)){
            List<InstructFormCropSortViewDto> instructFormCropSortViewDtos1 = finalSerialNumberMap.get(key);
            number = instructFormCropSortViewDtos1.stream().mapToInt(InstructFormCropSortViewDto::getQuality).sum();
        } else {
            number = f.getNumber();
        }
        List<String> passProcessCodeList = new ArrayList<>();
        reportRecordCropViewDtoList.stream()
                .collect(Collectors.groupingBy(ReportRecordCropViewDto::getProcessLibCode))
                .forEach((processLibCode, reportRecordCropViewDtoList1) -> {
                    int sum = reportRecordCropViewDtoList1.stream().mapToInt(ReportRecordCropViewDto::getReportCount).sum();
                    if (number == sum){
                        passProcessCodeList.add(processLibCode);
                    }
                });
        ReportRecordCropViewDto reportRecordCropViewDto = reportRecordCropViewDtoList.get(0);
        if (passProcessCodeList.size() >= processCodeSet.size() && new HashSet<>(passProcessCodeList).containsAll(processCodeSet)) {
            // 报工数据与计划数量一致 符合自动审核条件
            CropProduceToExamineJobVo f1 = new CropProduceToExamineJobVo();
            f1.setWorkshopId(reportRecordCropViewDto.getWorkshopId());
            f1.setSerialNumber(reportRecordCropViewDto.getPrintNextId());
            f1.setModelCode(reportRecordCropViewDto.getModelCode());
            f1.setModelId(reportRecordCropViewDto.getModelId());
            toExamineJobVos.add(f1);
        }
    }

    private static void addWarningList(String v, BiweeklyPlanItemViewDto f, List<CropProduceToExamineJobVo> warningList) {
        CropProduceToExamineJobVo f1 = new CropProduceToExamineJobVo();
        f1.setWorkshopNo(v);
        f1.setSerialNumber(f.getSerialNumber());
        f1.setModelCode(f.getModelCode());
        warningList.add(f1);
    }

    /**
     * 自动审核逻辑
     *
     * @param recordCropViewDtos             录制裁剪视图数据
     * @param recordCropWorkshopAuditAddDtos 记录作物车间审核添加数据
     * @param recordCropModifyDtos           记录裁剪修改数据
     * @author lifuhao
     * @date 2025/07/05 14:48:59
     */
    private void automaticAuditLogic(List<CropProduceToExamineJobVo> recordCropViewDtos, List<ReportRecordCropWorkshopAuditAddDto> recordCropWorkshopAuditAddDtos,
                                     List<ReportRecordCropModifyDto> recordCropModifyDtos, List<BiweeklyPlanItemModifyDto> biweeklyPlanItemModifyDtos) {
        // 获取默认审核人
        AccountUserViewDto user;
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().eqWorkNo("admin").build());
        if (CollUtil.isNotEmpty(accountUserViewDtos)) {
            user = accountUserViewDtos.get(0);
        } else {
            user = null;
        }
        Set<String> modelIdSet = new HashSet<>();
        Set<Integer> serialNumberSet = new HashSet<>();
        Set<String> workshopIdSet = new HashSet<>();
        initIdResult(recordCropViewDtos, modelIdSet, serialNumberSet, workshopIdSet);
        List<String> modelIdList = new ArrayList<>(modelIdSet);
        List<Integer> serialNumberList = new ArrayList<>(serialNumberSet);
        List<String> workshopIdList = new ArrayList<>(workshopIdSet);
        boolean b = CollUtil.isNotEmpty(modelIdList) && CollUtil.isNotEmpty(serialNumberList) && CollUtil.isNotEmpty(workshopIdList);
        if (!b) {
            return;
        }

        List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtoList = productBiweeklyPlanItemClient
                .queryList(BiweeklyPlanItemQueryDto.builder().modelIdList(modelIdList).serialNumberList(serialNumberList).build());
        Map<String, BiweeklyPlanItemViewDto> biweeklyPlanItemMap = new HashMap<>();
        if (CollUtil.isNotEmpty(biweeklyPlanItemViewDtoList)) {
            biweeklyPlanItemMap = biweeklyPlanItemViewDtoList.stream().collect(Collectors.
                    toMap(s -> s.getModelId() + "-" + s.getSerialNumber(), Function.identity(), (k1, k2) -> k1));
        }

        // 工作指令单顺序号表
        List<InstructFormCropSortViewDto> cropSortViewDtoList = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto
                .builder().modelIdList(modelIdList).serialNumberList(serialNumberList).build());
        Map<String, InstructFormCropSortViewDto> cropSortMap = new HashMap<>();
        if (CollUtil.isNotEmpty(cropSortViewDtoList)) {
            cropSortMap = cropSortViewDtoList.stream().collect(Collectors.toMap(s -> s.getModelId() + "-" + s.getSerialNumber(), Function.identity()));
        }

        // 查询工序(校验该工段下所以工序) 按照款+货号分组
        Map<String, List<ModelAnalysisProcessViewDto>> processCodeGroup = new HashMap<>();
        List<ModelAnalysisProcessViewDto> processViewDtos = analysisProcessClient.queryAudited(ModelAnalysisProcessQueryDto.builder()
                .modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(processViewDtos)) {
            processCodeGroup = processViewDtos.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getArticleNo() + "-" + s.getWorkshopNo()));
        }

        // 查询配套报工表
        List<ReportRecordCropViewDto> reportRecordCropViewDtos = recordCropClient.queryList(ReportRecordCropQueryDto.builder()
                .workshopIdList(workshopIdList)
                .modelIdList(modelIdList)
                .printNextIdList(serialNumberList)
                .build());
        Map<String, List<ReportRecordCropViewDto>> reportRecordCropWorkshopMap = new HashMap<>();
        if (CollUtil.isNotEmpty(reportRecordCropViewDtos)) {
            reportRecordCropWorkshopMap = reportRecordCropViewDtos.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getPrintNextId() + "-" + s.getWorkshopCode()));
        }

        // 查询配套报工总表数据
        List<ReportRecordCropWorkshopAuditViewDto> workshopAuditViewDtoList = recordCropWorkshopAuditClient.queryList(ReportRecordCropWorkshopAuditQueryDto.builder()
                .modelIdList(modelIdList).serialNumberList(serialNumberList).build());
        Map<String, ReportRecordCropWorkshopAuditViewDto> auditViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(workshopAuditViewDtoList)) {
            auditViewDtoMap = workshopAuditViewDtoList.stream()
                    .collect(Collectors.toMap(s -> s.getModelId() + "-" + s.getSerialNumber() + "-" + s.getWorkshopCode(), Function.identity(), (k1, k2) -> k1));
        }


        Map<String, List<ModelAnalysisProcessViewDto>> finalProcessCodeGroup = processCodeGroup;
        Map<String, InstructFormCropSortViewDto> finalCropSortMap = cropSortMap;
        // 现在逻辑是不跟着双周计划走，直接跟工作指令单走，因为双周计划可能存在对应顺序号还未排进去
        Map<String, BiweeklyPlanItemViewDto> finalBiweeklyPlanItemMap = biweeklyPlanItemMap;
        LocalDate date = LocalDate.now();
        Map<String, ReportRecordCropWorkshopAuditViewDto> finalAuditViewDtoMap = auditViewDtoMap;
        reportRecordCropWorkshopMap.forEach((key, value) -> {
            String[] split = key.split("-");
            String modelIdAndNextKey = split[0] + "-" + split[1];

            InstructFormCropSortViewDto cropSortViewDto = finalCropSortMap.get(modelIdAndNextKey);
            if (cropSortViewDto == null) {
                return;
            }
            List<String> processCodeList = new ArrayList<>();
            String processKey = cropSortViewDto.getModelId() + "-" + cropSortViewDto.getArticleNo() + "-" + split[2];
            if (finalProcessCodeGroup.containsKey(processKey)) {
                List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos = finalProcessCodeGroup.getOrDefault(processKey, new ArrayList<>());
                processCodeList = modelAnalysisProcessViewDtos.stream().map(ModelAnalysisProcessViewDto::getProcessCode).distinct().toList();
            }

            // 齐套的逻辑：1.首先判断工序编码是否跟工序表一致，2.判断工序对应的报工数量是否跟顺序号的数量一直；
            if (reportConditions(value, processCodeList, cropSortViewDto)) {
                return;
            }
            //设置双周顺序号关联工段审核数据 (多冗余一点数据,防止后续查询工段审核报表要用)
            ReportRecordCropWorkshopAuditAddDto workshopAuditAddDto = getCropWorkshopAuditAddDto(biweeklyPlanItemModifyDtos, cropSortViewDto,
                    split, date, finalBiweeklyPlanItemMap, modelIdAndNextKey);
            // 数据兼容
            ReportRecordCropWorkshopAuditViewDto recordCropWorkshopAuditViewDto = finalAuditViewDtoMap.get(key);
            if (recordCropWorkshopAuditViewDto == null) {
                recordCropWorkshopAuditAddDtos.add(workshopAuditAddDto);
            }
            addrecordCropModifyDtoList(recordCropModifyDtos, value, user);
        });
    }

    /**
     *  工段审核数据
     *
     * @param biweeklyPlanItemModifyDtos 双周计划项
     * @param cropSortViewDto 工序表
     * @param split 模型id+顺序号
     * @param date  时间
     * @param finalBiweeklyPlanItemMap 双周计划项
     * @param modelIdAndNextKey 模型id+顺序号
     * @return {@link ReportRecordCropWorkshopAuditAddDto }
     */
    private ReportRecordCropWorkshopAuditAddDto getCropWorkshopAuditAddDto(List<BiweeklyPlanItemModifyDto> biweeklyPlanItemModifyDtos, InstructFormCropSortViewDto cropSortViewDto, String[] split,
                                                                           LocalDate date, Map<String, BiweeklyPlanItemViewDto> finalBiweeklyPlanItemMap, String modelIdAndNextKey) {
        ReportRecordCropWorkshopAuditAddDto workshopAuditAddDto = ReportRecordCropWorkshopAuditAddDto.builder()
                .instructFormCropSortId(cropSortViewDto.getId())
                .modelId(cropSortViewDto.getModelId())
                .modelCode(cropSortViewDto.getModelCode())
                .articleNo(cropSortViewDto.getArticleNo())
                .colour(cropSortViewDto.getColour())
                .serialNumber(cropSortViewDto.getSerialNumber())
                .measures(cropSortViewDto.getMeasures())
                .number(cropSortViewDto.getQuality())
                .workshopCode(split[2])
                .auditStatus(Boolean.TRUE)
                .auditDate(date)
                .tenantId(cropSortViewDto.getTenantId())
                .workshopName(WorkshopCodeEnum.getNameByCode(split[2]))
                .build();
        // 双周计划映射为空没有关系只是一直主键为空的问题，现在是工作指令单对应的顺序号数量为准；
        if (CollUtil.isNotEmpty(finalBiweeklyPlanItemMap) &&
                finalBiweeklyPlanItemMap.containsKey(modelIdAndNextKey)) {
            BiweeklyPlanItemViewDto planItem = finalBiweeklyPlanItemMap.get(modelIdAndNextKey);
            workshopAuditAddDto.setProductBiweeklyPlanItemId(planItem.getId());
            biweeklyPlanItemModifyDtos.add(BiweeklyPlanItemModifyDto.builder().id(planItem.getId())
                    .reportExamineStatus(Boolean.TRUE).build());
        }
        return workshopAuditAddDto;
    }

    /**
     *  修改报工表
     *
     * @param recordCropModifyDtos 修改报工表
     * @param value 报工表
     * @param user 登录用户
     */
    private void addrecordCropModifyDtoList(List<ReportRecordCropModifyDto> recordCropModifyDtos, List<ReportRecordCropViewDto> value, AccountUserViewDto user) {
        for (ReportRecordCropViewDto m : value) {
            if (YieldApproveStatus.APPROVE.getCode().equals(m.getAuditStatus())) {
                continue;
            }
            recordCropModifyDtos.add(ReportRecordCropModifyDto.builder()
                    .id(m.getId())
                    .auditTime(LocalDateTime.now())
                    .auditor(user != null ? user.getId() : "")
                    .auditCount(m.getReportCount())
                    .auditName(user != null ? user.getName() : "")
                    .auditStatus(YieldApproveStatus.APPROVE.getCode())
                    .build());

        }
    }

    /**
     *  报工表条件
     *
     * @param value 报工表
     * @param processCodeList 工序编码
     * @param cropSortViewDto 订单
     * @return boolean
     */
    private boolean reportConditions(List<ReportRecordCropViewDto> value, List<String> processCodeList, InstructFormCropSortViewDto cropSortViewDto) {
        Set<String> requiredProcesses = new HashSet<>(processCodeList);
        Set<String> actualProcesses = new HashSet<>();

        Integer sortViewDtoQuality = cropSortViewDto.getQuality();
        for (ReportRecordCropViewDto cropViewDto : value) {
            if (Objects.equals(sortViewDtoQuality, cropViewDto.getReportCount())) {
                actualProcesses.add(cropViewDto.getProcessLibCode());
            }
        }

        return !actualProcesses.containsAll(requiredProcesses);
    }

    /**
     *  初始化参数
     *
     * @param recordCropViewDtoList 待审核报工表
     * @param modelIdSet 款式ID
     * @param serialNumberSet 顺序号
     * @param workshopIdSet 工段ID
     */
    private void initIdResult(List<CropProduceToExamineJobVo> recordCropViewDtoList, Set<String> modelIdSet, Set<Integer> serialNumberSet, Set<String> workshopIdSet) {
        for (CropProduceToExamineJobVo vo : recordCropViewDtoList) {
            if (StrUtil.isNotBlank(vo.getModelId())) {
                modelIdSet.add(vo.getModelId());
            }
            if (vo.getSerialNumber() != null) {
                serialNumberSet.add(vo.getSerialNumber());
            }
            if (StrUtil.isNotBlank(vo.getWorkshopId())) {
                workshopIdSet.add(vo.getWorkshopId());
            }
        }
    }

    /**
     * 获取消息预警新增数据
     *
     * @param warningList 警告列表
     * @return {@link List }<{@link MessageAddDto }>
     * @author lifuhao
     * @date 2025/07/05 14:47:45
     */
    private List<MessageAddDto> getMessageAddDtos(List<CropProduceToExamineJobVo> warningList) {
        List<MessageAddDto> messageList = new ArrayList<>();
        if (CollUtil.isNotEmpty(warningList)){
            // 获取要发送人员信息
            Map<String, List<AccountUserRoleViewDto>> accountUserRoleMap = getAccountUserRoleMap();
            Map<String, List<CropProduceToExamineJobVo>> biweeklyPlanItemMap = warningList.stream().collect(Collectors.groupingBy(CropProduceToExamineJobVo::getWorkshopNo));
            biweeklyPlanItemMap.forEach((workshopNo, value) -> {
                //  根据工段编号获取对应收件人列表
                List<String> recipientList = getRecipientList(workshopNo, accountUserRoleMap);
                if (CollUtil.isEmpty(recipientList)){
                    return;
                }
                List<String> contentList = new ArrayList<>();
                MessageAddDto message = new MessageAddDto();
                message.setTenantId(TenantEnum.CHANGTING.getCode());
                message.setMsgType(MsgType.WARNING.getCode());
                message.setTopic("配套线外顺序号报工预警");
                message.setStatus(0);
                message.setRecipientList(recipientList);
                message.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode()));
                contentList.add("工段 :"+WorkshopCodeEnum.getNameByCode(workshopNo));
                // 按照款号分组
                Map<String, List<CropProduceToExamineJobVo>> biweeklyPlanItemModelMap = value.stream().collect(Collectors.groupingBy(CropProduceToExamineJobVo::getModelCode));
                biweeklyPlanItemModelMap.forEach((modelCode, v) -> {
                    List<Integer> list = v.stream().map(CropProduceToExamineJobVo::getSerialNumber).distinct().toList();
                    contentList.add("款号:"+modelCode+" 顺序号: "+String.join(",",list.toString()));
                });
                contentList.add("以上顺序号车间已配送但系统未齐套，请检查。");
                message.setContent(StrUtil.join("\n", contentList));
                messageList.add(message);
            });
        }
        return messageList;
    }

    /**
     * 查询已报工的顺序号数据
     *
     * @param biweeklyPlanItemViewDtos 双周计划项目视图dtos
     * @return {@link Map }<{@link String }, {@link List }<{@link ReportRecordCropViewDto }>>
     * @author lifuhao
     * @date 2025/07/05 14:46:39
     */
    private Map<String, List<ReportRecordCropViewDto>> getReportRecordCropByProcessNumber(List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos) {
        ReportRecordCropQueryDto cropQueryDto = ReportRecordCropQueryDto.builder().build();
        cropQueryDto.setSelectColumns(List.of("model_id","print_next_id","process_lib_code","workshop_id","sum(report_count) as report_count"));
        cropQueryDto.setGroupByColumns(List.of("model_id","print_next_id","process_lib_code","workshop_id"));
        cropQueryDto.setModelIdList(biweeklyPlanItemViewDtos.stream().map(BiweeklyPlanItemViewDto::getModelId).distinct().toList());
        cropQueryDto.setPrintNextIdList(biweeklyPlanItemViewDtos.stream().map(BiweeklyPlanItemViewDto::getSerialNumber).distinct().toList());
        cropQueryDto.setSortStatus(Boolean.FALSE);
        List<ReportRecordCropViewDto> reportRecordCrops = recordCropClient.queryList(cropQueryDto);
        //最小工序报工数据(对应工段所对应的所有工序的最小值（模板、充绒、配套）)
        Map<String, List<ReportRecordCropViewDto>> processNumberMap;
        if (CollUtil.isNotEmpty(reportRecordCrops)){
            processNumberMap = reportRecordCrops.stream().collect(Collectors.groupingBy(m -> m.getModelId() + "-" + m.getPrintNextId()));
        }else {
            processNumberMap = new HashMap<>();
        }
        return processNumberMap;
    }

    /**
     * 获取帐户用户角色映射
     *
     * @return {@link Map }<{@link String }, {@link List }<{@link AccountUserRoleViewDto }>>
     * @author lifuhao
     * @date 2025/07/05 14:45:11
     */
    private Map<String, List<AccountUserRoleViewDto>> getAccountUserRoleMap() {
        Map<String, List<AccountUserRoleViewDto>> accountUserRoleMap = new HashMap<>();
        List<AccountRoleViewDto> accountRoleViewDtos = accountRoleClient.queryList(AccountRoleQueryDto.builder().nameList(Arrays.asList(RoleEnum.MBZZ.getName(), RoleEnum.XWZZ.getName(), RoleEnum.YBCRZZ.getName())).build());
        if (CollUtil.isNotEmpty(accountRoleViewDtos)){
            Map<String, String> roleName = accountRoleViewDtos.stream().collect(Collectors.toMap(AccountRoleViewDto::getId, AccountRoleViewDto::getName, (k1, k2) -> k1));
            List<AccountUserRoleViewDto> accountUserRoleViewDtos = accountUserRoleClient.queryList(AccountUserRoleQueryDto.builder().roleIdList(accountRoleViewDtos.stream().map(AccountRoleViewDto::getId).distinct().toList()).build());
            if (CollUtil.isNotEmpty(accountUserRoleViewDtos)){
                for (AccountUserRoleViewDto accountUserRoleViewDto : accountUserRoleViewDtos) {
                    accountUserRoleViewDto.setRoleName(roleName.getOrDefault(accountUserRoleViewDto.getRoleId(), ""));
                }
               accountUserRoleMap = accountUserRoleViewDtos.stream().collect(Collectors.groupingBy(AccountUserRoleViewDto::getRoleName));
            }
        }
        return accountUserRoleMap;
    }

    /**
     * 根据工段编号获取对应收件人列表
     *
     * @param workshopNo              工段编号
     * @param finalAccountUserRoleMap 用户角色键值对
     * @return {@link List }<{@link String }>
     * @author lifuhao
     * @date 2025/07/05 14:42:03
     */
    private static List<String> getRecipientList(String workshopNo, Map<String, List<AccountUserRoleViewDto>> finalAccountUserRoleMap) {
        List<String> userIdList = new ArrayList<>();
        if (WorkshopCodeEnum.MB.getCode().equals(workshopNo)){
            if (finalAccountUserRoleMap.containsKey(RoleEnum.MBZZ.getName())){
                userIdList = finalAccountUserRoleMap.get(RoleEnum.MBZZ.getName()).stream().map(AccountUserRoleViewDto::getUserId).distinct().toList();
            }
        }else if (WorkshopCodeEnum.PTZXW.getCode().equals(workshopNo)){
            if (finalAccountUserRoleMap.containsKey(RoleEnum.XWZZ.getName())){
                userIdList = finalAccountUserRoleMap.get(RoleEnum.XWZZ.getName()).stream().map(AccountUserRoleViewDto::getUserId).distinct().toList();
            }
        }else if (WorkshopCodeEnum.CR.getCode().equals(workshopNo)){
            if (finalAccountUserRoleMap.containsKey(RoleEnum.YBCRZZ.getName())){
                userIdList = finalAccountUserRoleMap.get(RoleEnum.YBCRZZ.getName()).stream().map(AccountUserRoleViewDto::getUserId).distinct().toList();
            }
        }
        return userIdList;
    }
}

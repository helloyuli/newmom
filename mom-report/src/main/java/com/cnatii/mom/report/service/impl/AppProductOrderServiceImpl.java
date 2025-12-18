package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.nacos.common.utils.UuidUtils;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.crop.client.*;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.crop.CraftDictionaryDetailCodeStatus;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.data.WorkshopCodeEnum;
import com.cnatii.mom.common.enums.hanger.Status;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.client.KanbanMaintainDetailClient;
import com.cnatii.mom.common.hanger.client.RankClient;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.report.dto.add.MatchingDaySummaryAddDto;
import com.cnatii.mom.common.report.dto.query.AppProductOrderQueryDto;
import com.cnatii.mom.common.report.dto.query.MatchingDaySummaryQueryDto;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.AppDayProductionDetailViewDto;
import com.cnatii.mom.common.report.dto.view.AppDayProductionViewDto;
import com.cnatii.mom.common.report.dto.view.AppProductOrderViewDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.report.biz.MatchingDaySummaryBiz;
import com.cnatii.mom.report.entity.MatchingDaySummary;
import com.cnatii.mom.report.mapper.MatchingDaySummaryMapper;
import com.cnatii.mom.report.service.AppProductOrderService;
import com.cnatii.mom.report.service.ReceiveLogService;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 在产订单报表   服务实现类
 *
 * @author WangY
 * @date 2024/04/25
 */
@Service
public class AppProductOrderServiceImpl implements AppProductOrderService {
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private CropSupermarketClient cropSupermarketClient;
    @Resource
    private ReportRecordClient reportRecordClient;
    @Resource
    private ReportRecordCropClient reportRecordCropClient;
    @Resource
    private DispatchClient dispatchClient;
    @Resource
    private CropInstructFormClient cropInstructFormClient;
    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;
    @Resource
    private KanbanMaintainDetailClient kanbanMaintainDetailClient;
    @Resource
    private YieldDayClient yieldDayClient;
    @Resource
    private ProductBiweeklyPlanItemClient productBiweeklyPlanItemClient;
    @Resource
    private HangerLineClient hangerLineClient;
    @Resource
    private AccountDeptClient accountDeptClient;
    @Resource
    private RankClient rankClient;
    @Resource
    private ProductMasterPlanClient productMasterPlanClient;
    @Resource
    private InstructFormPrintClient instructFormPrintClient;
    @Resource
    private ProductCropPlanTimesClient cropPlanTimesClient;
    @Resource
    private ReceiveLogService receiveLogService;
    @Resource
    private KanbanMaintainDetailClient kanbanDetailClient;
    @Resource
    private CropDispatchClient cropDispatchClient;
    @Resource
    private ProductModelWorkshopCourseClient modelWorkshopCourseClient;
    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;
    @Resource
    private MatchingDaySummaryBiz matchingDaySummaryBiz;
    @Resource
    private ReportRecordCropWorkshopAuditClient auditClient;
    // 正则表达式匹配中文字符
    public static final Pattern PATTERN = Pattern.compile("[\\u4e00-\\u9fa5]");

    /**
     * 在线订单报表分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link AppProductOrderViewDto}>
     */
    @Override
    public List<AppProductOrderViewDto> queryProductOrderList(AppProductOrderQueryDto queryDto) {
        //todo 先通过限制条件临时解决，后期报表进行优化
        if (StrUtil.isBlank(queryDto.getParamCode())) {
            throw new CheckedException("请输入查询款号或者品名");
        }
        //处理查询条件
        ModelQueryDto param = new ModelQueryDto();
        if (containsChinese(queryDto.getParamCode())) {
            param.setStyleClassifyName(queryDto.getParamCode());
        } else {
            param.setModelCode(queryDto.getParamCode());
        }
        /*
         * 如果存在查询条件，则先去查询款式信息，然后在带入查询进入生产订单的查询去查询，
         * 如果不存在查询条件，则先查询进入生产订单的记录，然后拿到款式主键去反查款式键值对。
         * 这样可以减少feign的调用次数，以及带入主键增加查询效率。
         * */
        //返回对象列表
        List<AppProductOrderViewDto> returnList = new ArrayList<>();
        //1. 取订单数量(根据款式维度汇总)
        Map<String, ModelViewDto> modelMap = new HashMap<>();
        if (StrUtil.isNotBlank(queryDto.getParamCode())) {
            modelMap = getModelMap(param);
        }
        //1. 确定进入生产订单的数量
        CropInstructFormQueryDto productQueryDto = new CropInstructFormQueryDto();
        productQueryDto.setAllocationType(Status.DISABLE.getCode());
        productQueryDto.setStopUseStatus(Boolean.FALSE);
        if (CollUtil.isNotEmpty(modelMap)) {
            productQueryDto.setModelIdList(new ArrayList<>(modelMap.keySet()));
        }
        List<CropInstructFormViewDto> cropInstructFormList = cropInstructFormClient.queryList(productQueryDto);
        List<String> modelIdList;
        if (CollUtil.isNotEmpty(cropInstructFormList)) {

            //查询主身布种
            Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().colourArticleNoList(cropInstructFormList.stream().map(CropInstructFormViewDto::getArticleNo).distinct().toList()).build());
            if (CollUtil.isNotEmpty(modelMap)) {
                modelIdList = new ArrayList<>(modelMap.keySet());
            } else {
                modelIdList = cropInstructFormList.stream().map(CropInstructFormViewDto::getModelId).filter(StrUtil::isNotBlank).distinct().toList();
                modelMap = getModelMap(ModelQueryDto.builder().idList(modelIdList).build());
            }
            //获取配套完成的键值对
            List<String> selectColumns = List.of("model_id", "article_no", "next_id", "model_part_code", "part_code", "number");
            CropSupermarketQueryDto supermarketQueryDto = CropSupermarketQueryDto.builder()
                    .eqDeptCode("G")
                    .sortStatus(Boolean.FALSE)
                    .selectColumns(selectColumns)
                    .groupByColumns(selectColumns)
                    .modelIdList(modelIdList)
                    .build();
            List<CropSupermarketViewDto> supermarketViewDtoList = cropSupermarketClient.queryList(supermarketQueryDto);
            Map<String, List<CropSupermarketViewDto>> supermarketMap = new HashMap<>();
            if (CollUtil.isNotEmpty(supermarketViewDtoList)) {
                supermarketMap = supermarketViewDtoList.stream().filter(i -> articleNoIndexPartCode.getOrDefault(i.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(i.getPartCode())).collect(Collectors.groupingBy(CropSupermarketViewDto::getModelId));
            }
            //获取所有的分包报工，编号报工，配套线外报工,做键值对
            List<ReportRecordViewDto> reportRecordList = reportRecordClient.queryList(ReportRecordQueryDto.builder()
                    .modelIdList(modelIdList).reportTypeList(CollUtil.toList(InspectTypeEnum.BH.getCode(),
                            InspectTypeEnum.CROP_LINE_OUT.getCode())).build());
            Map<String, List<ReportRecordViewDto>> reportRecordMap = new HashMap<>();
            if (CollUtil.isNotEmpty(reportRecordList)) {
                reportRecordMap = reportRecordList.stream().collect(Collectors.groupingBy(i -> i.getModelId() + "-" + i.getReportType()));
            }
            //获取裁片外发，接收的记录，并修改为键值对
            List<CropDispatchViewDto> cropDispatchList = dispatchClient.queryList(CropDispatchQueryDto.builder().craftCodeList(CollUtil.toList("1", "2"))
                    .modelIdList(modelIdList).build());
            Map<String, List<CropDispatchViewDto>> dispatchMap = new HashMap<>();
            if (CollUtil.isNotEmpty(cropDispatchList)) {
                dispatchMap = cropDispatchList.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getModelId));
            }
            for (String modelId : modelIdList) {
                AppProductOrderViewDto tmpVo = new AppProductOrderViewDto();
                //先将回显参数默认赋值为0，防止出现为空的现象
                tmpVo.setOrderNum(0);
                tmpVo.setCropNum(0);
                tmpVo.setCodeNum(0);
                tmpVo.setPrintInNum(0);
                tmpVo.setMatchingOutLineNum(0);
                tmpVo.setTemplateNum(0);
                tmpVo.setFillDownNum(0);
                tmpVo.setSendWorkShopNum(0);
                //赋值款式相关信息
                checkSetModelMap(modelMap, modelId, tmpVo);
                //赋值发送车间的数量以及配套完成数
                checkSetSupermarketMap(supermarketMap, modelId, tmpVo);
                //报工统计数量
                checkSetReportRecordMap(reportRecordMap, modelId, tmpVo);

                //印绣花收发
                checkSetDispatchMap(dispatchMap, modelId, tmpVo);
                returnList.add(tmpVo);
            }
        }

        return returnList;
    }

    private void checkSetModelMap(Map<String, ModelViewDto> modelMap, String modelId, AppProductOrderViewDto tmpVo) {
        if (CollUtil.isNotEmpty(modelMap)) {
            ModelViewDto modelViewDto = modelMap.get(modelId);
            if (modelViewDto != null) {
                tmpVo.setModelCode(modelViewDto.getModelCode());
                tmpVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                tmpVo.setBrandName(modelViewDto.getBrandName());
                tmpVo.setOrderNum(modelViewDto.getOrderSumQuality().intValue());
                tmpVo.setImageList(modelViewDto.getImgUrlList());
            }
        }
    }

    private void checkSetSupermarketMap(Map<String, List<CropSupermarketViewDto>> supermarketMap, String modelId, AppProductOrderViewDto tmpVo) {
        if (CollUtil.isNotEmpty(supermarketMap)) {
            List<CropSupermarketViewDto> tmpSupermarket = supermarketMap.get(modelId);
            if (CollUtil.isNotEmpty(tmpSupermarket)) {
                tmpVo.setMatchingFinishNum(tmpSupermarket.stream().mapToInt(CropSupermarketViewDto::getNumber).sum());
                tmpVo.setSendWorkShopNum(tmpSupermarket.stream().mapToInt(CropSupermarketViewDto::getNumber).sum());
            }
        }
    }

    private void checkSetReportRecordMap(Map<String, List<ReportRecordViewDto>> reportRecordMap, String modelId, AppProductOrderViewDto tmpVo) {
        if (CollUtil.isNotEmpty(reportRecordMap)) {
            //3. 赋值裁剪配套数量统计(分包报工)
            setCropNum(reportRecordMap, modelId, tmpVo);
            //4. 编号配套(编号报工)
            setCodeNum(reportRecordMap, modelId, tmpVo);
            //配套线外报工
            List<ReportRecordViewDto> outLineList = reportRecordMap.get(modelId + "-" + InspectTypeEnum.CROP_LINE_OUT.getCode());
            if (CollUtil.isNotEmpty(outLineList)) {
                //配套线外工段
                setMatchingOutLineNum(tmpVo, outLineList);
                //模板数量
                setTemplateNum(tmpVo, outLineList);
                //充绒数量
                setFillDownNum(tmpVo, outLineList);
            }
        }
    }

    private static void setMatchingOutLineNum(AppProductOrderViewDto tmpVo, List<ReportRecordViewDto> outLineList) {
        Map<String, List<ReportRecordViewDto>> outLineMap = outLineList.stream().filter(i -> WorkshopCodeEnum.PTZXW.getCode().equals(i.getWorkshopCode())).collect(Collectors.groupingBy(ReportRecordViewDto::getProcessLibCode));
        if (CollUtil.isNotEmpty(outLineMap)) {
            outLineMap.forEach((processCode, tmpList) -> {
                int sum = tmpList.stream().mapToInt(ReportRecordViewDto::getReportCount).sum();
                if (tmpVo.getMatchingOutLineNum() == null) {
                    tmpVo.setMatchingOutLineNum(sum);
                } else {
                    if (tmpVo.getMatchingOutLineNum() > sum) {
                        tmpVo.setMatchingOutLineNum(sum);
                    }
                }
            });
        }
    }

    private static void setCodeNum(Map<String, List<ReportRecordViewDto>> reportRecordMap, String modelId, AppProductOrderViewDto tmpVo) {
        List<ReportRecordViewDto> codeList = reportRecordMap.get(modelId + "-" + InspectTypeEnum.BH.getCode());
        if (CollUtil.isNotEmpty(codeList)) {
            tmpVo.setCodeNum(codeList.stream().mapToInt(ReportRecordViewDto::getReportCount).sum());
        }
    }

    private static void setCropNum(Map<String, List<ReportRecordViewDto>> reportRecordMap, String modelId, AppProductOrderViewDto tmpVo) {
        List<ReportRecordViewDto> packageList = reportRecordMap.get(modelId + "-" + InspectTypeEnum.FB.getCode());
        if (CollUtil.isNotEmpty(packageList)) {
            tmpVo.setCropNum(packageList.stream().mapToInt(ReportRecordViewDto::getReportCount).sum());
        }
    }

    private static void setTemplateNum(AppProductOrderViewDto tmpVo, List<ReportRecordViewDto> outLineList) {
        Map<String, List<ReportRecordViewDto>> templateList = outLineList.stream().filter(i -> WorkshopCodeEnum.MB.getCode().equals(i.getWorkshopCode())).collect(Collectors.groupingBy(ReportRecordViewDto::getProcessLibCode));
        if (CollUtil.isNotEmpty(templateList)) {
            templateList.forEach((processCode, tmpList) -> {
                int sum = tmpList.stream().mapToInt(ReportRecordViewDto::getReportCount).sum();
                if (tmpVo.getTemplateNum() == null) {
                    tmpVo.setTemplateNum(sum);
                } else {
                    if (tmpVo.getTemplateNum() > sum) {
                        tmpVo.setTemplateNum(sum);
                    }
                }
            });
        }
    }

    private static void setFillDownNum(AppProductOrderViewDto tmpVo, List<ReportRecordViewDto> outLineList) {
        Map<String, List<ReportRecordViewDto>> fillDownList = outLineList.stream().filter(i -> WorkshopCodeEnum.CR.getCode().equals(i.getWorkshopCode())).collect(Collectors.groupingBy(ReportRecordViewDto::getProcessLibCode));
        if (CollUtil.isNotEmpty(fillDownList)) {
            fillDownList.forEach((processCode, tmpList) -> {
                int sum = tmpList.stream().mapToInt(ReportRecordViewDto::getReportCount).sum();
                if (tmpVo.getFillDownNum() == null) {
                    tmpVo.setFillDownNum(sum);
                } else {
                    if (tmpVo.getFillDownNum() > sum) {
                        tmpVo.setFillDownNum(sum);
                    }
                }
            });
        }
    }

    private void checkSetDispatchMap(Map<String, List<CropDispatchViewDto>> dispatchMap, String modelId, AppProductOrderViewDto tmpVo) {
        if (CollUtil.isNotEmpty(dispatchMap)) {
            List<CropDispatchViewDto> tmpDispatchList = dispatchMap.get(modelId);
            if (CollUtil.isNotEmpty(tmpDispatchList)) {
                tmpVo.setPrintOutNum(tmpDispatchList.stream().mapToInt(CropDispatchViewDto::getDeliveryNumber).sum());
                tmpVo.setPrintInNum(tmpDispatchList.stream().mapToInt(CropDispatchViewDto::getReceiveNumber).sum());
            }
        }
    }

    /**
     * 获取款式的键值对
     *
     * @param param 款式列表查询条件
     * @return {@link Map}<{@link String}, {@link ModelViewDto}>
     */
    private Map<String, ModelViewDto> getModelMap(ModelQueryDto param) {
        List<ModelViewDto> modelList = productModelClient.queryList(param);
        Map<String, ModelViewDto> modelMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelList)) {
            modelMap = modelList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }
        return modelMap;
    }

    /**
     * 日产量报表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link AppDayProductionViewDto}>
     */
    @Override
    public List<AppDayProductionViewDto> queryDayProductionList(AppProductOrderQueryDto queryDto) {
        //校验参数
        checkParam(queryDto);
        // 解析参数
        ObjectNode nodeParam = queryDto.getNodeParam();
        String modelId = nodeParam.get("modelId").asText();
        String dayDate = nodeParam.get("dayDate").asText();
        String deptId = nodeParam.get("deptId").asText();
        ObjectNode detailNode = (ObjectNode) nodeParam.get("detail");
        // 年月日 转换成 LocalDate
        LocalDate endDate = LocalDate.parse(dayDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        // endDate减一天
//        LocalDate startDate = endDate.plusDays(-1);
        //模板/充绒/配套线外产量
        // 查询配套审核表
        List<ReportRecordCropWorkshopAuditViewDto> auditViewDtoList = auditClient.queryList(ReportRecordCropWorkshopAuditQueryDto.
                builder().modelId(modelId).workshopCode(queryDto.getWorkshopCode()).build());
        // 今日齐套数
        // 今日齐套数和工段齐套数
        int totdayNum = 0;
        int workshopOutPut = 0;
        for (ReportRecordCropWorkshopAuditViewDto auditDto : auditViewDtoList) {
            int number = auditDto.getNumber();
            workshopOutPut += number;
            if (endDate.equals(auditDto.getAuditDate())) {
                totdayNum += number;
            }
        }

        List<AppDayProductionViewDto> returnList = new ArrayList<>();
        AppDayProductionViewDto tmpVo = new AppDayProductionViewDto();
        tmpVo.setDeliveryNum(detailNode.get("deliveryQuantity").asInt());
        tmpVo.setYieldDayNum(detailNode.get("sewingCompleted").asInt());
        tmpVo.setTargetNum(detailNode.get("solarScalar").asInt());
        tmpVo.setTotalDeliveryNum(detailNode.has("totalDeliveryQuantity") ? detailNode.get("totalDeliveryQuantity").asInt() : 0);
        tmpVo.setTotalYieldDayNum(detailNode.has("totalSewingCompleted") ? detailNode.get("totalSewingCompleted").asInt() : 0);

//        tmpVo.setThisDayReportCount(thisDayReportCount - yesterdayReportCount);
        tmpVo.setThisDayReportCount(totdayNum);
        if (WorkshopCodeEnum.WFYXH.getCode().equals(queryDto.getWorkshopCode())
                || WorkshopCodeEnum.WFXH.getCode().equals(queryDto.getWorkshopCode())) {
            // 外发印花
            AtomicInteger yhNumber = new AtomicInteger();
            // 外发绣花
            AtomicInteger xhNumber = new AtomicInteger();
            countYxhNumber(endDate, modelId, deptId, yhNumber, xhNumber, queryDto.getWorkshopCode());
            if (WorkshopCodeEnum.WFYXH.getCode().equals(queryDto.getWorkshopCode())) {
                int yhNum = yhNumber.get();
                tmpVo.setWorkshopOutPut(yhNum == 0 ? null : yhNum);
            } else {
                int xhNum = xhNumber.get();
                tmpVo.setWorkshopOutPut(xhNum == 0 ? null : xhNum);
            }
        } else {
            tmpVo.setWorkshopOutPut(workshopOutPut);
        }
        returnList.add(tmpVo);
        //组装合计
//        setSumReturn(returnList);
        return returnList;
    }

    private static void checkParam(AppProductOrderQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getWorkshopCode())) {
            throw new CheckedException("工段不能为空");
        }
        if (queryDto.getNodeParam() == null) {
            throw new CheckedException("参数异常");
        }
    }

    /**
     * 计算印绣花数量
     *
     * @param endDate  结束日期
     * @param modelId  款式
     * @param deptId   部门
     * @param yhNumber 印花
     * @param xhNumber 绣花
     * @author lifuhao
     * @date 2025/05/23 15:02:57
     */
    private void countYxhNumber(LocalDate endDate, String modelId, String deptId, AtomicInteger yhNumber, AtomicInteger xhNumber, String workshopCode) {
        // 双周计划 当前日期之前的数据 用于获取配套wip 和 裁剪wip
        List<Integer> serialNumberList = new ArrayList<>();
        Map<String, List<BiweeklyPlanItemViewDto>> modelAndDeptBiweeklyPlanItemMapBefore = new HashMap<>();
        List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtosBefore = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder()
                .endPlantTime(endDate).modelId(modelId).deptId(deptId).build());
        if (CollUtil.isNotEmpty(biweeklyPlanItemViewDtosBefore)) {
            serialNumberList = biweeklyPlanItemViewDtosBefore.stream().map(BiweeklyPlanItemViewDto::getSerialNumber).distinct().toList();
            modelAndDeptBiweeklyPlanItemMapBefore = biweeklyPlanItemViewDtosBefore.stream().collect(Collectors.groupingBy(s -> s.getDeptId() + "-" + s.getModelId()));
        }

        // 查询印花 绣花的裁片收发数据
        CropDispatchQueryDto dispatchQueryDto = CropDispatchQueryDto.builder()
                .modelId(modelId)
                .craftDictionaryDetailCodeList(Arrays.asList(CraftDictionaryDetailCodeStatus.YH.getValue().toString(), CraftDictionaryDetailCodeStatus.XH.getValue().toString()))
                .nextIdList(serialNumberList).build();
        List<CropDispatchViewDto> dispatchViewDtos = cropDispatchClient.queryList(dispatchQueryDto);
        Map<String, Map<Integer, List<CropDispatchViewDto>>> xhModelIdAndNextIdDispatchGroup = new HashMap<>();
        Map<String, Map<Integer, List<CropDispatchViewDto>>> yhModelIdAndNextIdDispatchGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(dispatchViewDtos)) {
            //过滤绣花数据
            List<CropDispatchViewDto> xhCropDispatchViewDtos = dispatchViewDtos.stream().filter(cropDispatchViewDto -> cropDispatchViewDto.getCraftDictionaryDetailCode().equals(CraftDictionaryDetailCodeStatus.XH.getValue().toString())).toList();
            if (CollUtil.isNotEmpty(xhCropDispatchViewDtos)) {
                xhModelIdAndNextIdDispatchGroup = xhCropDispatchViewDtos.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getModelId, Collectors.groupingBy(CropDispatchViewDto::getNextId)));
            }
            //过滤印花数据
            List<CropDispatchViewDto> yhCropDispatchViewDtos = dispatchViewDtos.stream().filter(cropDispatchViewDto -> cropDispatchViewDto.getCraftDictionaryDetailCode().equals(CraftDictionaryDetailCodeStatus.YH.getValue().toString())).toList();
            if (CollUtil.isNotEmpty(yhCropDispatchViewDtos)) {
                yhModelIdAndNextIdDispatchGroup = yhCropDispatchViewDtos.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getModelId, Collectors.groupingBy(CropDispatchViewDto::getNextId)));
            }
        }
        //印绣花、模板工段下的裁片数据
        List<String> workshipCodeList = List.of(WorkshopCodeEnum.WFYXH.getCode(), WorkshopCodeEnum.WFXH.getCode());
        Map<String, Set<String>> mdoelIShopCodeAndPartIdGroup = new HashMap<>();
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().modelId(modelId).dataWorkshopCodeList(workshipCodeList).status(Boolean.TRUE).build();
        List<ModelWorkshopCourseViewDto> modelWorkshopCourses = modelWorkshopCourseClient.queryList(courseQueryDto);
        if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
            mdoelIShopCodeAndPartIdGroup = modelWorkshopCourses.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "-" + g.getDataWorkshopCode(), Collectors.mapping(ModelWorkshopCourseViewDto::getModelPartId, Collectors.toSet())));
        }
        Map<String, Map<Integer, List<CropDispatchViewDto>>> finalYhModelIdAndNextIdDispatchGroup = yhModelIdAndNextIdDispatchGroup;
        Map<String, Set<String>> finalMdoelIShopCodeAndPartIdGroup = mdoelIShopCodeAndPartIdGroup;
        Map<String, Map<Integer, List<CropDispatchViewDto>>> finalXhModelIdAndNextIdDispatchGroup = xhModelIdAndNextIdDispatchGroup;
        modelAndDeptBiweeklyPlanItemMapBefore.forEach((key, v) -> {
            // 外发印花
            if (finalYhModelIdAndNextIdDispatchGroup.containsKey(modelId) && WorkshopCodeEnum.WFYXH.getCode().equals(workshopCode)) {
                handleYHNumber(modelId, yhNumber, v, finalYhModelIdAndNextIdDispatchGroup, finalMdoelIShopCodeAndPartIdGroup);
            }
            // 外发绣花
            if (finalXhModelIdAndNextIdDispatchGroup.containsKey(modelId) && WorkshopCodeEnum.WFXH.getCode().equals(workshopCode)) {
                handleXHNumber(modelId, xhNumber, v, finalXhModelIdAndNextIdDispatchGroup, finalMdoelIShopCodeAndPartIdGroup);
            }
        });
    }

    private static void handleXHNumber(String modelId, AtomicInteger xhNumber, List<BiweeklyPlanItemViewDto> v, Map<String, Map<Integer, List<CropDispatchViewDto>>> finalXhModelIdAndNextIdDispatchGroup, Map<String, Set<String>> finalMdoelIShopCodeAndPartIdGroup) {
        Map<Integer, List<CropDispatchViewDto>> xhNextIdDispatchGroup = finalXhModelIdAndNextIdDispatchGroup.get(modelId);
        if (xhNextIdDispatchGroup != null) {
            Set<String> partIdSet = finalMdoelIShopCodeAndPartIdGroup.get(modelId + "-" + WorkshopCodeEnum.WFXH.getCode());
            if (CollUtil.isNotEmpty(v)) {
                handleData(xhNumber, v, xhNextIdDispatchGroup, partIdSet);
            }
        }
    }

    private static void handleData(AtomicInteger xhNumber, List<BiweeklyPlanItemViewDto> v, Map<Integer, List<CropDispatchViewDto>> xhNextIdDispatchGroup, Set<String> partIdSet) {
        for (BiweeklyPlanItemViewDto dto : v) {
            //当前顺序号分包过的布种
            List<CropDispatchViewDto> dispatchViewDtoList = xhNextIdDispatchGroup.get(dto.getSerialNumber());
            if (dispatchViewDtoList != null) {
                //过滤需是否符合外发绣花的数据
                List<CropDispatchViewDto> cropDispatchViewDtos = dispatchViewDtoList.stream().filter(dispatchViewDto -> partIdSet.contains(dispatchViewDto.getModelPartId()) && dispatchViewDto.getDeliveryStatus() && dispatchViewDto.getReceiveStatus()).toList();
                if (CollUtil.isNotEmpty(cropDispatchViewDtos) && cropDispatchViewDtos.size() == dispatchViewDtoList.size()) {
                    //如果外发绣花全部已经外发回收回来了，则说明外发绣花完成了
                    xhNumber.addAndGet(dto.getNumber());
                }
            }
        }
    }

    private static void handleYHNumber(String modelId, AtomicInteger yhNumber, List<BiweeklyPlanItemViewDto> v, Map<String, Map<Integer, List<CropDispatchViewDto>>> finalYhModelIdAndNextIdDispatchGroup, Map<String, Set<String>> finalMdoelIShopCodeAndPartIdGroup) {
        Map<Integer, List<CropDispatchViewDto>> yhNextIdDispatchGroup = finalYhModelIdAndNextIdDispatchGroup.get(modelId);
        if (yhNextIdDispatchGroup != null && finalMdoelIShopCodeAndPartIdGroup.containsKey(modelId + "-" + WorkshopCodeEnum.WFYXH.getCode())) {
            Set<String> partIdSet = finalMdoelIShopCodeAndPartIdGroup.get(modelId + "-" + WorkshopCodeEnum.WFYXH.getCode());
            if (CollUtil.isNotEmpty(v) && partIdSet != null) {
                handleData(yhNumber, v, yhNextIdDispatchGroup, partIdSet);
            }
        }
    }

    /**
     * 根据条件查询日产量报表明细
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AppDayProductionDetailViewDto }>
     */
    @Override
    public List<AppDayProductionDetailViewDto> queryDayProductionDetailList(AppProductOrderQueryDto queryDto) {
        LocalDate dayDate = queryDto.getDayDate();
        String strDayDate = LocalDateTimeUtil.format(dayDate, DatePattern.NORM_DATE_PATTERN);
        //返回数据列表
        List<AppDayProductionDetailViewDto> returnList = new ArrayList<>();

        //获取模板各个款的产量
        List<ReportRecordCropViewDto> cropViewDtoList = reportRecordCropClient.querySumCountByDayAndModelCode(ReportRecordCropQueryDto.builder()
                .reportDate(strDayDate).workshopCode(queryDto.getWorkshopCode()).reportType(InspectTypeEnum.CROP_LINE_OUT.getCode()).build());
        //获取款号以及顺序号
        if (CollUtil.isNotEmpty(cropViewDtoList)) {
            List<String> modelCodeList = cropViewDtoList.stream().map(ReportRecordCropViewDto::getModelCode).distinct().toList();
            List<Integer> printNextIdList = cropViewDtoList.stream().map(ReportRecordCropViewDto::getPrintNextId).distinct().toList();
            //查询双周计划
            List<BiweeklyPlanItemViewDto> planList = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder().plantTime(dayDate)
                    .modelCodeList(modelCodeList).serialNumberList(printNextIdList).build());
            Map<String, List<BiweeklyPlanItemViewDto>> hangerLineIdMap = null;
            if (CollUtil.isNotEmpty(planList)) {
                hangerLineIdMap = planList.stream().collect(Collectors.groupingBy(i -> i.getModelCode() + i.getSerialNumber()));
            }
            //写入顺序号
            for (ReportRecordCropViewDto viewDto : cropViewDtoList) {
                if (CollUtil.isNotEmpty(hangerLineIdMap) && hangerLineIdMap.containsKey(viewDto.getModelCode() + viewDto.getPrintNextId())) {
                    List<BiweeklyPlanItemViewDto> tmpPlanItemList = hangerLineIdMap.get(viewDto.getModelCode() + viewDto.getPrintNextId());
                    viewDto.setProductLineId(tmpPlanItemList.get(0).getHangerLineId());
                }
            }
            //获取产线的键值对
            List<HangerLineViewDto> hangerLineViewDtoList = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
            Map<String, String> lineMap = null;
            if (CollUtil.isNotEmpty(hangerLineViewDtoList)) {
                lineMap = hangerLineViewDtoList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, HangerLineViewDto::getLineName));
            }
            //获取车间产量的键值对
            List<YieldDayViewDto> yieldList = yieldDayClient.querySumCountByModelCodeAndLineId(YieldDayQueryDto.builder()
                    .modelCodeList(modelCodeList).dayDate(dayDate).build());
            Map<String, YieldDayViewDto> yieldMap = null;
            if (CollUtil.isNotEmpty(yieldList)) {
                yieldMap = yieldList.stream().collect(Collectors.toMap(i -> i.getLineId() + i.getModelCode(), Function.identity()));
            }
            //获取看板维护的键值对
            Map<String, List<KanbanMaintainDetailViewDto>> kanbanMap = getKanbanMap(modelCodeList, dayDate);
            //写入最后的数据
            Map<String, String> finalLineMap = lineMap;
            Map<String, YieldDayViewDto> finalYieldMap = yieldMap;
            Map<String, List<KanbanMaintainDetailViewDto>> finalKanbanMap = kanbanMap;
            cropViewDtoList.stream().collect(Collectors.groupingBy(i -> i.getProductLineId() + i.getModelCode())).forEach((tmpParam, tmpList) -> {
                AppDayProductionDetailViewDto tmpVo = getAppDayProductionDetailViewDto(tmpParam, tmpList, finalLineMap, finalKanbanMap, finalYieldMap);
                returnList.add(tmpVo);
            });
        }
        return returnList;
    }

    private Map<String, List<KanbanMaintainDetailViewDto>> getKanbanMap(List<String> modelCodeList, LocalDate dayDate) {
        List<KanbanMaintainDetailViewDto> kanbanList = kanbanMaintainDetailClient.queryList(KanbanMaintainDetailQueryDto.builder().modelCodeList(modelCodeList).maintainDate(dayDate).build());
        Map<String, List<KanbanMaintainDetailViewDto>> kanbanMap = null;
        if (CollUtil.isNotEmpty(kanbanList)) {
            kanbanMap = kanbanList.stream().collect(Collectors.groupingBy(i -> i.getLineId() + i.getModelCode()));
        }
        return kanbanMap;
    }

    private static AppDayProductionDetailViewDto getAppDayProductionDetailViewDto(String tmpParam, List<ReportRecordCropViewDto> tmpList, Map<String, String> finalLineMap, Map<String, List<KanbanMaintainDetailViewDto>> finalKanbanMap, Map<String, YieldDayViewDto> finalYieldMap) {
        AppDayProductionDetailViewDto tmpVo = new AppDayProductionDetailViewDto();
        ReportRecordCropViewDto paramVo = tmpList.get(0);
        //组别
        if (CollUtil.isNotEmpty(finalLineMap) && finalLineMap.containsKey(paramVo.getProductLineId())) {
            tmpVo.setLineGroup(finalLineMap.get(paramVo.getProductLineId()));
        }
        //款号
        tmpVo.setModelCode(paramVo.getModelCode());
        //目标数
        tmpVo.setTargetNum(0);
        if (CollUtil.isNotEmpty(finalKanbanMap) && finalKanbanMap.containsKey(tmpParam)) {
            List<KanbanMaintainDetailViewDto> tmpKanbanList = finalKanbanMap.get(tmpParam);
            tmpVo.setTargetNum(tmpKanbanList.stream().mapToInt(i -> i.getDailyTargetQuantity() == null ? 0 : i.getDailyTargetQuantity()).sum());
        }
        //车间产量
        tmpVo.setYieldDayNum(0);
        if (CollUtil.isNotEmpty(finalYieldMap) && finalYieldMap.containsKey(tmpParam)) {
            tmpVo.setYieldDayNum(finalYieldMap.get(tmpParam).getDayNum());
        }
        //模板产量
        tmpVo.setWorkshopOutPut(tmpList.stream().mapToInt(ReportRecordCropViewDto::getReportCount).sum());
        //达成率
        tmpVo.setFinishRate(tmpVo.getTargetNum() == 0 ? BigDecimal.ZERO : NumberUtil.mul(NumberUtil.div(tmpVo.getWorkshopOutPut(), tmpVo.getTargetNum(), 2), 100));
        return tmpVo;
    }

    /**
     * 查询日生产列表新建 (新)
     *
     * @param appProductOrderQueryDto 应用程序产品订单查询dto
     * @return {@link List }<{@link AppDayProductionViewDto }>
     * @author lifuhao
     * @date 2025/05/10 15:54:45
     */
    @Override
    public Boolean queryDayProductionListNew(AppProductOrderQueryDto appProductOrderQueryDto) {

        if (appProductOrderQueryDto.getDayDate() == null) {
            // 日期为空 默认前一天的日期
            appProductOrderQueryDto.setDayDate(LocalDate.now().minusDays(1));
        }

        // 1.查询所有组别
        List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
        if (CollUtil.isEmpty(accountDeptViewDtos)) {
            return false;
        }
        // 过滤掉传统车缝车间 1717896239581278209
        accountDeptViewDtos = accountDeptViewDtos.stream().filter(i -> !"1717896239581278209".equals(i.getParentId())).toList();

        // 2.查询班组对应的产线
        Map<String, String> DeptIdLineIdMap = getDeptAndLineMap();

        // 2.查询所有组别对应的款号
        // 按组别取双周计划当天(包括当天)之后的所有款号和人机排位正在生产的款号的并集。
        Set<String> modelIdSet = new HashSet<>();
        Set<String> deptIdSet = new HashSet<>();
        Map<String, List<BiweeklyPlanItemViewDto>> biweeklyPlanItemViewDtoMap = new HashMap<>();
        Map<String, List<BiweeklyPlanItemViewDto>> modelAndDeptBiweeklyPlanItemMap = new HashMap<>();

        // 双周计划 当前日期之后的数据 展示到页面使用
        List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder().startPlantTime(appProductOrderQueryDto.getDayDate()).build());
        if (CollUtil.isNotEmpty(biweeklyPlanItemViewDtos)) {
            biweeklyPlanItemViewDtoMap = biweeklyPlanItemViewDtos.stream().collect(Collectors.groupingBy(BiweeklyPlanItemViewDto::getDeptId));
            modelIdSet = biweeklyPlanItemViewDtos.stream().map(BiweeklyPlanItemViewDto::getModelId).collect(Collectors.toSet());
            deptIdSet = biweeklyPlanItemViewDtos.stream()
                    .map(BiweeklyPlanItemViewDto::getDeptId)
                    .filter(StrUtil::isNotBlank).collect(Collectors.toSet());
            modelAndDeptBiweeklyPlanItemMap = biweeklyPlanItemViewDtos.stream().collect(Collectors.groupingBy(s -> s.getDeptId() + "-" + s.getModelId()));
        }

        // 人机排位正在生产的款号
        Map<String, List<RankViewDto>> deptAndModelIdRankViewDtoMap = new HashMap<>();
        List<RankViewDto> rankViewDtos = rankClient.queryList(RankQueryDto.builder().status(3).build());
        Map<String, List<RankViewDto>> rankViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(rankViewDtos)) {
            deptAndModelIdRankViewDtoMap = rankViewDtos.stream().collect(Collectors.groupingBy(s -> s.getDeptId() + "-" + s.getModelId()));
            rankViewDtoMap = rankViewDtos.stream().collect(Collectors.groupingBy(RankViewDto::getDeptId));
            rankViewDtos.stream().map(RankViewDto::getModelId).distinct().forEach(modelIdSet::add);
            rankViewDtos.stream().map(RankViewDto::getDeptId).filter(StrUtil::isNotBlank).distinct().forEach(deptIdSet::add);
        }
        // 合并 用于循环计算数据
        for (String s : deptAndModelIdRankViewDtoMap.keySet()) {
            if (!modelAndDeptBiweeklyPlanItemMap.containsKey(s)) {
                modelAndDeptBiweeklyPlanItemMap.put(s, new ArrayList<>());
            }
        }
        // 款式为空 数据异常
        if (CollUtil.isEmpty(modelIdSet)) {
            return false;
        }
        List<String> modelIdList = modelIdSet.stream().toList();
        Map<String, ModelViewDto> modelMap = new HashMap<>();
        // 用于回写款号
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }

        // 配送数
        Map<String, Integer> deliveryQuantityMap = new HashMap<>();
        // 车缝完成数
        Map<String, Integer> sewingCompletedMap = new HashMap<>();
        // 裁剪完成数
        Map<String, Integer> cropCompletedMap = new HashMap<>();
        // 日目标量
        Map<String, Integer> solarScalarMap = new HashMap<>();
        // 车缝WIP
        Map<String, Integer> sewingWipMap = new HashMap<>();
        // 车缝WIP天数
        Map<String, BigDecimal> sewingWipDaysMap = new HashMap<>();
        // 配套WIP
        Map<String, Integer> supportingWipMap = new HashMap<>();
        // 裁剪WIP
        Map<String, Integer> cuttingWipMap = new HashMap<>();
        // 总配送数
        Map<String, Integer> totalDeliveryQuantityMap = new HashMap<>();
        // 总缝制完成数
        Map<String, Integer> totalSewingCompletedMap = new HashMap<>();

        // 车缝WIP数据
        sewingWipCount(appProductOrderQueryDto, modelIdList, DeptIdLineIdMap, sewingWipMap,
                sewingWipDaysMap, supportingWipMap, cuttingWipMap, deliveryQuantityMap, sewingCompletedMap,
                solarScalarMap, cropCompletedMap, deptIdSet.stream().toList(), totalDeliveryQuantityMap, totalSewingCompletedMap);

        // 封装数据
        List<ObjectNode> voList = new ArrayList<>();
        List<MatchingDaySummaryAddDto> addDtoList = new ArrayList<>();
        handleRerurnAdd(appProductOrderQueryDto, accountDeptViewDtos, biweeklyPlanItemViewDtoMap, rankViewDtoMap,
                sewingWipMap, supportingWipMap, cuttingWipMap, sewingWipDaysMap, modelMap, deliveryQuantityMap,
                sewingCompletedMap, cropCompletedMap, solarScalarMap, voList, addDtoList, totalDeliveryQuantityMap, totalSewingCompletedMap);
        // 排序后并返回
        //collectionSorting(voList)

        // 新增或修改配套日产量报表
        addMatchingDaySummary(appProductOrderQueryDto, addDtoList);

        return Boolean.TRUE;
    }

    /**
     * 新增或修改配套日产量报表
     *
     * @param appProductOrderQueryDto
     * @param addDtoList
     */
    private void addMatchingDaySummary(AppProductOrderQueryDto appProductOrderQueryDto, List<MatchingDaySummaryAddDto> addDtoList) {
        // 班组+款+日期 唯一
        if (CollUtil.isNotEmpty(addDtoList)) {
            List<MatchingDaySummary> matchingDaySummaries = matchingDaySummaryBiz.queryList(MatchingDaySummaryQueryDto.builder()
                    .modelIdList(addDtoList.stream().map(MatchingDaySummaryAddDto::getModelId).distinct().toList())
                    .deptIdList(addDtoList.stream().map(MatchingDaySummaryAddDto::getDeptId).distinct().toList())
                    .dayDate(appProductOrderQueryDto.getDayDate()).build());
            Map<String, List<MatchingDaySummary>> matchSummaryMap = new HashMap<>();
            if (CollUtil.isNotEmpty(matchingDaySummaries)) {
                // 存在的则更新报表
                matchSummaryMap = matchingDaySummaries.stream().collect(Collectors.groupingBy(f -> f.getModelId() + "-" + f.getDeptId() + "-" + f.getDayDate()));
            }

            List<MatchingDaySummary> updateDtoArrayList = new ArrayList<>();
            List<MatchingDaySummaryAddDto> addDtoArrayList = new ArrayList<>();
            for (MatchingDaySummaryAddDto matchingDaySummaryAddDto : addDtoList) {
                String key = matchingDaySummaryAddDto.getModelId() + "-" + matchingDaySummaryAddDto.getDeptId() + "-" + matchingDaySummaryAddDto.getDayDate();
                if (matchSummaryMap.containsKey(key)) {
                    MatchingDaySummary matchingDaySummary = matchSummaryMap.get(key).get(0);
                    MatchingDaySummary updateDto = MatchingDaySummaryMapper.INSTANCE.addDto2Entity(matchingDaySummaryAddDto);
                    updateDto.setId(matchingDaySummary.getId());
                    updateDtoArrayList.add(updateDto);
                } else {
                    addDtoArrayList.add(matchingDaySummaryAddDto);
                }
            }

            if (CollUtil.isNotEmpty(updateDtoArrayList)) {
                matchingDaySummaryBiz.updateBatchById(updateDtoArrayList);
            }

            if (CollUtil.isNotEmpty(addDtoArrayList)) {
                matchingDaySummaryBiz.batchAdd(addDtoArrayList);
            }
        }
    }

    @Override
    public List<ObjectNode> queryDayProductionListNewV2(AppProductOrderQueryDto appProductOrderQueryDto) {
        if (appProductOrderQueryDto.getDayDate() == null) {
            // 日期为空 默认前一天的日期
            appProductOrderQueryDto.setDayDate(LocalDate.now().minusDays(1));
        }

        List<MatchingDaySummary> matchingDaySummaries = matchingDaySummaryBiz.queryList(MatchingDaySummaryQueryDto.builder()
                .dayDate(appProductOrderQueryDto.getDayDate()).build());

        if (CollUtil.isEmpty(matchingDaySummaries)) {
            return new ArrayList<>();
        }

        // 排序：    优先级1： 将配送数不为0的按WIP天数从小到大排序，小于等于3天的WIP天数标红
        //         优先级2：将配送数为0的按配套WIP数从小到大排序。
        List<MatchingDaySummary> matchingDaySummaryList = new ArrayList<>();
        List<MatchingDaySummary> daySummariesNotZeroSortList = matchingDaySummaries.stream().filter(f -> f.getDeliveryQuantity() > 0).sorted(Comparator.comparing(MatchingDaySummary::getSewingWipDays)).toList();
        matchingDaySummaryList.addAll(daySummariesNotZeroSortList);
        List<MatchingDaySummary> daySummariesZeroSortList = matchingDaySummaries.stream().filter(f -> f.getDeliveryQuantity() == 0).sorted(Comparator.comparing(MatchingDaySummary::getSupportingWip)).toList();
        matchingDaySummaryList.addAll(daySummariesZeroSortList);

        List<ObjectNode> voList = new ArrayList<>();
        for (MatchingDaySummary matchingDaySummary : matchingDaySummaryList) {
            ObjectNode vo = JsonUtils.createJson();
            vo.put("id", matchingDaySummary.getId());
            vo.put("dayDate", matchingDaySummary.getDayDate().toString());
            vo.put("modelId", matchingDaySummary.getModelId());
            vo.put("deptId", matchingDaySummary.getDeptId());
            vo.put("modelCode", matchingDaySummary.getModelCode());
            vo.put("deptName", matchingDaySummary.getDeptName());
            vo.put("sewingWip", matchingDaySummary.getSewingWip());
            if (matchingDaySummary.getSewingWipDays().compareTo(BigDecimal.ZERO) == 0 && matchingDaySummary.getSewingCompleted() == 0) {
                vo.put("sewingWipDays", "待车缝");
            } else {
                vo.put("sewingWipDays", matchingDaySummary.getSewingWipDays());
            }
            vo.put("supportingWip", matchingDaySummary.getSupportingWip());
            vo.put("cuttingWip", matchingDaySummary.getCuttingWip());
            // 小于等于3天的WIP天数标红
            if (matchingDaySummary.getSewingWipDays().compareTo(new BigDecimal("3")) <= 0) {
                vo.put("sewingWipDays_color", "red");
            }
            // 跳转明细页面使用的字段信息 直接带过去了 因为不需要再次查询
            ObjectNode detailVo = JsonUtils.createJson();
            detailVo.put("deliveryQuantity", matchingDaySummary.getDeliveryQuantity());
            detailVo.put("sewingCompleted", matchingDaySummary.getSewingCompleted());
            detailVo.put("cropCompleted", matchingDaySummary.getCropCompleted());
            detailVo.put("solarScalar", matchingDaySummary.getSolarScalar());
            // 总配套数
            detailVo.put("totalDeliveryQuantity", matchingDaySummary.getTotalDeliveryQuantity());
            // 总车缝数
            detailVo.put("totalSewingCompleted", matchingDaySummary.getTotalSewingCompleted());
            vo.putPOJO("detail", detailVo);
            voList.add(vo);
        }
        return voList;
    }

    private static void handleRerurnAdd(AppProductOrderQueryDto appProductOrderQueryDto, List<AccountDeptViewDto> accountDeptViewDtos,
                                        Map<String, List<BiweeklyPlanItemViewDto>> biweeklyPlanItemViewDtoMap, Map<String, List<RankViewDto>> rankViewDtoMap,
                                        Map<String, Integer> sewingWipMap, Map<String, Integer> supportingWipMap, Map<String, Integer> cuttingWipMap,
                                        Map<String, BigDecimal> sewingWipDaysMap, Map<String, ModelViewDto> modelMap,
                                        Map<String, Integer> deliveryQuantityMap, Map<String, Integer> sewingCompletedMap,
                                        Map<String, Integer> cropCompletedMap, Map<String, Integer> solarScalarMap,
                                        List<ObjectNode> voList, List<MatchingDaySummaryAddDto> addDtoList,
                                        Map<String, Integer> totalDeliveryQuantityMap, Map<String, Integer> totalSewingCompletedMap) {
        for (AccountDeptViewDto accountDeptViewDto : accountDeptViewDtos) {
            Set<String> modelIds = new HashSet<>();
            if (biweeklyPlanItemViewDtoMap.containsKey(accountDeptViewDto.getId())) {
                modelIds = biweeklyPlanItemViewDtoMap.get(accountDeptViewDto.getId()).stream().map(BiweeklyPlanItemViewDto::getModelId).collect(Collectors.toSet());
            }
            if (rankViewDtoMap.containsKey(accountDeptViewDto.getId())) {
                rankViewDtoMap.get(accountDeptViewDto.getId()).stream().map(RankViewDto::getModelId).distinct().forEach(modelIds::add);
            }
            for (String modelId : modelIds) {
                String key = accountDeptViewDto.getId() + "-" + modelId;

                // 数据都为0 则跳过
                if (sewingWipMap.getOrDefault(key, 0) == 0 &&
                        supportingWipMap.getOrDefault(modelId, 0) == 0 &&
                        cuttingWipMap.getOrDefault(modelId, 0) == 0 &&
                        sewingWipDaysMap.getOrDefault(key, BigDecimal.ZERO).equals(BigDecimal.ZERO)) {
                    continue;
                }
                String modelCode = "";
                if (modelMap.containsKey(modelId)) {
                    modelCode = modelMap.get(modelId).getModelCode();
                }
                MatchingDaySummaryAddDto matchingDaySummaryAddDto = new MatchingDaySummaryAddDto();
                matchingDaySummaryAddDto.setDayDate(appProductOrderQueryDto.getDayDate());
                matchingDaySummaryAddDto.setModelId(modelId);
                matchingDaySummaryAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                matchingDaySummaryAddDto.setDeptId(accountDeptViewDto.getId());
                matchingDaySummaryAddDto.setModelCode(modelCode);
                matchingDaySummaryAddDto.setDeptName(accountDeptViewDto.getName());
                matchingDaySummaryAddDto.setSewingWip(sewingWipMap.getOrDefault(key, 0));
                matchingDaySummaryAddDto.setSewingWipDays(sewingWipDaysMap.getOrDefault(key, BigDecimal.ZERO));
                matchingDaySummaryAddDto.setSupportingWip(supportingWipMap.getOrDefault(modelId, 0));
                matchingDaySummaryAddDto.setCuttingWip(cuttingWipMap.getOrDefault(modelId, 0));
                matchingDaySummaryAddDto.setDeliveryQuantity(deliveryQuantityMap.getOrDefault(key, 0));
                matchingDaySummaryAddDto.setTotalDeliveryQuantity(totalDeliveryQuantityMap.getOrDefault(modelId, 0));
                matchingDaySummaryAddDto.setSewingCompleted(sewingCompletedMap.getOrDefault(key, 0));
                matchingDaySummaryAddDto.setTotalSewingCompleted(totalSewingCompletedMap.getOrDefault(modelId, 0));
                matchingDaySummaryAddDto.setCropCompleted(cropCompletedMap.getOrDefault(modelId, 0));
                matchingDaySummaryAddDto.setSolarScalar(solarScalarMap.getOrDefault(key, 0));
                addDtoList.add(matchingDaySummaryAddDto);
            }
        }
    }

    private Map<String, String> getDeptAndLineMap() {
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
        Map<String, String> DeptIdLineIdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(hangerLineViewDtos)) {
            Map<String, List<HangerLineViewDto>> hangerLineViewDtoMap = hangerLineViewDtos.stream().filter(i -> StrUtil.isNotBlank(i.getDeptId())).collect(Collectors.groupingBy(HangerLineViewDto::getDeptId));
            for (String key : hangerLineViewDtoMap.keySet()) {
                String lineId = hangerLineViewDtoMap.get(key).get(0).getId();
                String[] split = key.split(",");
                for (String s : split) {
                    DeptIdLineIdMap.put(s, lineId);
                }
            }
        }
        return DeptIdLineIdMap;
    }

    /**
     * 查询日生产报表新明细
     *
     * @param appProductOrderQueryDto 应用程序产品订单查询dto
     * @return {@link List }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2025/05/13 11:19:22
     */
    @Override
    public List<ObjectNode> queryDayProductionListNewDetail(AppProductOrderQueryDto appProductOrderQueryDto) {
        ObjectNode nodeParam = appProductOrderQueryDto.getNodeParam();
        List<ObjectNode> voList = new ArrayList<>();
        ObjectNode detailVo = JsonUtils.createJson();
        // 点击 车缝WIP列
        detailVo.put("id", UuidUtils.generateUuid());
        detailVo.put("deptName", nodeParam.get("deptName").asText());
        detailVo.put("modelCode", nodeParam.get("modelCode").asText());
        ObjectNode detailNode = (ObjectNode) nodeParam.get("detail");
        detailVo.put("deliveryQuantity", detailNode.get("deliveryQuantity").asText());
        detailVo.put("sewingCompleted", detailNode.get("sewingCompleted").asText());

        // 总配套数
        detailVo.put("totalDeliveryNum", detailNode.has("totalDeliveryNum") ? detailNode.get("totalDeliveryNum").asInt() : 0);
        // 总车缝完成数
        detailVo.put("totalSewingCompleted", detailNode.has("totalSewingCompleted") ? detailNode.get("totalSewingCompleted").asInt() : 0);

        if (appProductOrderQueryDto.getSign() == 0) {
            detailVo.put("sewingWip", nodeParam.get("sewingWip").asText());
            detailVo.put("solarScalar", detailNode.get("solarScalar").asText());
        } else {
            // 点击 配套WIP列
            detailVo.put("cuttingWip", nodeParam.get("cuttingWip").asText());
            detailVo.put("cropCompleted", detailNode.get("cropCompleted").asText());
        }
        voList.add(detailVo);
        return voList;
    }

    /**
     * 计算车缝WIP数据
     *
     * @param appProductOrderQueryDto 查询条件
     * @param modelIdList             款号id列表
     * @param DeptIdLineIdMap         部门关联产线键值对
     * @param sewingWipMap            车缝WIP数据Map
     * @author lifuhao
     * @date 2025/05/12 11:05:11
     */
    private void sewingWipCount(AppProductOrderQueryDto appProductOrderQueryDto, List<String> modelIdList, Map<String, String> DeptIdLineIdMap,
                                Map<String, Integer> sewingWipMap, Map<String, BigDecimal> sewingWipDaysMap, Map<String, Integer> supportingWipMap,
                                Map<String, Integer> cuttingWipMap, Map<String, Integer> deliveryQuantityMap, Map<String, Integer> sewingCompletedMap, Map<String, Integer> solarScalarMap,
                                Map<String, Integer> cropCompletedMap, List<String> deptIdList, Map<String, Integer> totalDeliveryQuantityMap,
                                Map<String, Integer> totalSewingCompletedMap) {

        // 获取看板维护数据
        Map<String, List<KanbanMaintainDetailViewDto>> kanbanMaintainDetailViewDtoMap = new HashMap<>();
        List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtos = kanbanDetailClient.queryList(KanbanMaintainDetailQueryDto.builder().maintainDate(appProductOrderQueryDto.getDayDate())
                .modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(kanbanMaintainDetailViewDtos)) {
            kanbanMaintainDetailViewDtoMap = kanbanMaintainDetailViewDtos.stream().collect(Collectors.groupingBy(s -> s.getLineId() + "-" + s.getModelId()));
        }

        // 获取吊挂领裁日志数据 取当前时间之前的
        Map<String, List<ReceiveLogViewDto>> deptIdReceiveLogMap = new HashMap<>();
        Map<String, Integer> modelIdReceiveLogMap = new HashMap<>();
        getReceiveLogMap(appProductOrderQueryDto, modelIdList, deptIdList, deptIdReceiveLogMap, modelIdReceiveLogMap);

        // 查询款式对应的培训样顺序号数据 裁剪数据计算要过滤掉
        Map<String, InstructFormCropSortViewDto> pxySerialNumberMap = new HashMap<>();
        Map<String, List<InstructFormCropSortViewDto>> cropSerialNumberMap = new HashMap<>();
        List<Integer> serialNumberList = getSerialNumberList(modelIdList, pxySerialNumberMap, cropSerialNumberMap);

        // 车缝完成数: 按组别取该款当天(包括当天)之前的组检数之和
        Map<String, List<YieldDayViewDto>> yieldDayViewDtoMap = new HashMap<>();
        Map<String, Integer> modelYieldDayViewDtoMap = new HashMap<>();
        initYieldDayMap(appProductOrderQueryDto, modelIdList, yieldDayViewDtoMap, modelYieldDayViewDtoMap);

        // 主计划排期表
        List<MasterPlanViewDto> masterPlanViewDos = productMasterPlanClient.queryList(MasterPlanQueryDto.builder()
                .planHaveStatus(1)
                .modelIdList(modelIdList).build());
        Map<String, List<MasterPlanViewDto>> masterPlanViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(masterPlanViewDos)) {
            masterPlanViewDtoMap = masterPlanViewDos.stream().collect(Collectors.groupingBy(s -> s.getHangerLineId() + "-" + s.getModelId()));
        }

        //配套线外工段
        List<String> workshopCodeList = Arrays.asList(WorkshopCodeEnum.PTZXW.getCode(), WorkshopCodeEnum.MB.getCode(), WorkshopCodeEnum.CR.getCode());
        //印绣花、模板工段
        List<String> workshipCodeList = List.of(WorkshopCodeEnum.WFYXH.getCode(), WorkshopCodeEnum.WFXH.getCode(), WorkshopCodeEnum.TH.getCode());
        // 款式工序查询（按照对应的工段来）
        // 查询配套报工审核表
        List<ReportRecordCropWorkshopAuditViewDto> workshopAuditViewDtoList = auditClient.queryList(ReportRecordCropWorkshopAuditQueryDto.builder()
                .modelIdList(modelIdList).workshopCodeList(workshopCodeList).build());
        Map<String, Map<String, Integer>> workshopAuditMap = new HashMap<>();
        if (CollUtil.isNotEmpty(workshopAuditViewDtoList)) {
            workshopAuditMap = workshopAuditViewDtoList.stream().collect(Collectors
                    .groupingBy(ReportRecordCropWorkshopAuditViewDto::getModelId, Collectors.groupingBy(ReportRecordCropWorkshopAuditViewDto::getWorkshopCode,
                            Collectors.summingInt(ReportRecordCropWorkshopAuditViewDto::getNumber))));
        }

        // 查询印花 绣花的裁片收发数据
        // 工艺code集合
        List<String> detailCodeList = Arrays.asList(CraftDictionaryDetailCodeStatus.YH.getValue().toString(), CraftDictionaryDetailCodeStatus.XH.getValue().toString(), CraftDictionaryDetailCodeStatus.TH.getValue().toString());
        CropDispatchQueryDto dispatchQueryDto = CropDispatchQueryDto.builder()
                .modelIdList(modelIdList)
                .craftDictionaryDetailCodeList(detailCodeList)
                .nextIdList(serialNumberList).build();
        List<CropDispatchViewDto> dispatchViewDtos = cropDispatchClient.queryList(dispatchQueryDto);
        Map<String, Map<Integer, List<CropDispatchViewDto>>> modelIdAndNextIdDispatchGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(dispatchViewDtos)) {
            // 按照工艺分组
            modelIdAndNextIdDispatchGroup = dispatchViewDtos.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getCraftDictionaryDetailCode(),
                    Collectors.groupingBy(CropDispatchViewDto::getNextId)));
        }
        Map<String, Set<String>> mdoelIShopCodeAndPartIdGroup = new HashMap<>();
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().modelIdList(modelIdList).dataWorkshopCodeList(workshipCodeList).status(Boolean.TRUE).build();
        List<ModelWorkshopCourseViewDto> modelWorkshopCourses = modelWorkshopCourseClient.queryList(courseQueryDto);
        if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
            mdoelIShopCodeAndPartIdGroup = modelWorkshopCourses.stream().collect(Collectors.groupingBy(g -> g.getModelId() + "-" + g.getDataWorkshopCode(), Collectors.mapping(ModelWorkshopCourseViewDto::getModelPartId, Collectors.toSet())));
        }

        //裁剪,取值:对应顺序号，拉布裁剪记录表中对应顺序号()，全部布种分包完成，则将对应分包数体现在裁剪中，点击裁剪直接跳转到拉布裁剪记录表中，对应款拉布信息
        Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup = getModelIdAndNextIdAndPartCodeGroup(modelIdList);
        //裁剪计划裁次 ----> (这里为什么不查唛架，因为唛架可能新增布种，然后裁剪计划没更新就会有布种的差异)
        Map<String, List<String>> modelIdAndPartCodeListGroup = getModelIdAndPartCodeListGroup(modelIdList);

        Map<String, List<MasterPlanViewDto>> finalMasterPlanViewDtoMap = masterPlanViewDtoMap;
        Map<String, List<KanbanMaintainDetailViewDto>> finalKanbanMaintainDetailViewDtoMap = kanbanMaintainDetailViewDtoMap;
        deptIdReceiveLogMap.forEach((k, v) -> {
            String[] keys = k.split("-");
            String deptId = keys[0];
            String modelId = keys[1];
            String deptModelIdKey = deptId + "-" + modelId;
            // 配送数 -> 这个需求过滤培训样的领裁日志
            int deliveryQuantity = getDeliveryQuantity(v, modelId, pxySerialNumberMap);
            // 车缝完成数 (当天)
            int thisDayNum = 0;
            // 车缝完成数 (当天包含当天之前)
            int thisAndOldDayNum = 0;
            // 主计划目标产量和
            int beforePlanTargetNum = 0;
            // 看板数据日目标数
            int dailyTargetQuantity = 0;
            // 日目标量
            int targetNum = 0;
            // 车缝WIP天数
            if (DeptIdLineIdMap.containsKey(deptId)) {
                String lineId = DeptIdLineIdMap.get(deptId);
                // 看板明细数据
                if (finalKanbanMaintainDetailViewDtoMap.containsKey(lineId + "-" + modelId)) {
                    List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtoList = finalKanbanMaintainDetailViewDtoMap.get(lineId + "-" + modelId);
                    dailyTargetQuantity = kanbanMaintainDetailViewDtoList.get(0).getDailyTargetQuantity();
                }
                // 实际当日产量
                if (yieldDayViewDtoMap.containsKey(lineId + "-" + modelId)) {
                    List<YieldDayViewDto> yieldDayViewDtoList = yieldDayViewDtoMap.get(lineId + "-" + modelId);
                    // 当日产量
                    thisDayNum = yieldDayViewDtoList.stream().filter(s -> appProductOrderQueryDto.getDayDate().equals(s.getDayDate())).map(YieldDayViewDto::getDayNum).reduce(Integer::sum).orElse(0);
                    // 当日和之前的产量
                    thisAndOldDayNum = yieldDayViewDtoList.stream().map(YieldDayViewDto::getDayNum).reduce(Integer::sum).orElse(0);
                }
                // 主计划排期数据
                if (finalMasterPlanViewDtoMap.containsKey(lineId + "-" + modelId)) {
                    beforePlanTargetNum = finalMasterPlanViewDtoMap.get(lineId + "-" + modelId).stream().map(MasterPlanViewDto::getBeforePlanTargetNum).reduce(Integer::sum).orElse(0);
                }
                // 目标量：取主计划该组对应的日目标量、当天实际日产量、数据大屏的日目标数量比较，取值大的。
                targetNum = Math.max(dailyTargetQuantity, Math.max(thisDayNum, beforePlanTargetNum));
            }

            int sewingWip = 0;
            //  车缝WIP: 配送数-车缝完成数。
            if (deliveryQuantity - thisAndOldDayNum > 0) {
                sewingWip = deliveryQuantity - thisAndOldDayNum;
                sewingWipMap.put(deptModelIdKey, sewingWip);
            }
            deliveryQuantityMap.put(deptModelIdKey, deliveryQuantity);
            sewingCompletedMap.put(deptModelIdKey, thisAndOldDayNum);

            // 车缝WIP天数: 车缝WIP/日目标量
            if (targetNum > 0 && sewingWip > 0) {
                BigDecimal sewingWipDays = NumberUtil.div(new BigDecimal(sewingWip), new BigDecimal(targetNum), 1);
                sewingWipDaysMap.put(deptModelIdKey, sewingWipDays);
            }
            solarScalarMap.put(deptModelIdKey, targetNum);
        });

        // 这里循环主要是 计算配套WIP和裁剪WIP
        Map<String, Map<Integer, List<CropDispatchViewDto>>> finalModelIdAndNextIdDispatchGroup = modelIdAndNextIdDispatchGroup;
        Map<String, Set<String>> finalModelIShopCodeAndPartIdGroup = mdoelIShopCodeAndPartIdGroup;
        Map<String, Map<String, Integer>> finalWorkshopAuditMap = workshopAuditMap;
        cropSerialNumberMap.forEach((k, v) -> {
            // 配送数 = 领裁日志
            Integer deliveryQuantity = modelIdReceiveLogMap.getOrDefault(k, 0);
            // 外发印花/外发绣花/烫画 对比之后取最小值
            int wfMinNumber = countYhandXhandThNumber(v, finalModelIdAndNextIdDispatchGroup, k, finalModelIShopCodeAndPartIdGroup, workshipCodeList);
            // 配套线外数量 (配套线外，充绒，模板) 对比之后取最小值
            // 配套工段对应的审核数量
            int ptMinNumber = getPtMinNumber(k, finalWorkshopAuditMap, wfMinNumber);

            // 配套WIP： 配送数 - 配套总完成数(烫画、模板、充绒、配套线外、外发印花、外发绣花这些非0值的完成数取最小值)
            supportingWipMap.put(k, ptMinNumber - deliveryQuantity);
            // 总配套数
            totalDeliveryQuantityMap.put(k, deliveryQuantity);
            // 总缝制完成数
            Integer yieldDay = modelYieldDayViewDtoMap.getOrDefault(k, 0);
            totalSewingCompletedMap.put(k, yieldDay);

            // 裁剪完成数 工作指定单顺序号对应的数量
            int cropNumber = getCropNumber(modelIdAndNextIdAndPartCodeGroup, k,
                    v, modelIdAndPartCodeListGroup);

            // 裁剪WIP：分包完成数- 配送数
            cuttingWipMap.put(k, cropNumber - deliveryQuantity);

            // 裁剪分包完成数
            cropCompletedMap.put(k, cropNumber);
        });
    }

    /**
     * 缝制完成数
     *
     * @param appProductOrderQueryDto 查询参数
     * @param modelIdList             模型ID
     * @param yieldDayViewDtoMap      裁剪完成数
     * @param modelYieldDayViewDtoMap 模型对应的裁剪完成数
     */
    private void initYieldDayMap(AppProductOrderQueryDto appProductOrderQueryDto, List<String> modelIdList, Map<String, List<YieldDayViewDto>> yieldDayViewDtoMap, Map<String, Integer> modelYieldDayViewDtoMap) {
        List<YieldDayViewDto> yieldDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder()
                .selectColumns(Arrays.asList("line_id", "model_id", "sum(day_num) as day_num", "day_date"))
                .endDayDate(appProductOrderQueryDto.getDayDate())
                .modelIdList(modelIdList)
                .eqProcessLibCode("J01")
                .isDateSearch(true)
                .sortStatus(false)
                .groupByColumns(Arrays.asList("line_id", "model_id", "day_date")).build());
        if (CollUtil.isNotEmpty(yieldDayViewDtos)) {
            for (YieldDayViewDto dayViewDto : yieldDayViewDtos) {
                yieldDayViewDtoMap.computeIfAbsent(dayViewDto.getLineId() + "-" + dayViewDto.getModelId(), k -> new ArrayList<>()).add(dayViewDto);
                // 累加产量
                modelYieldDayViewDtoMap.merge(dayViewDto.getModelId(), dayViewDto.getDayNum(), Integer::sum);
            }
        }
    }

    /**
     * 获取裁剪完成数
     *
     * @param appProductOrderQueryDto 查询参数
     * @param modelIdList             模型ID
     * @param deptIdList              部门ID
     * @param deptIdReceiveLogMap     部门领裁日志
     * @param modelIdReceiveLogMap    领裁日志
     */
    private void getReceiveLogMap(AppProductOrderQueryDto appProductOrderQueryDto, List<String> modelIdList, List<String> deptIdList, Map<String, List<ReceiveLogViewDto>> deptIdReceiveLogMap, Map<String, Integer> modelIdReceiveLogMap) {
        List<ReceiveLogViewDto> receiveLogViewDtos = receiveLogService.queryList(ReceiveLogQueryDto.builder()
                .receiveDateEnd(appProductOrderQueryDto.getDayDate())
                .deptIdList(deptIdList)
                .modelIdList(modelIdList)
                .build());
        if (CollUtil.isNotEmpty(receiveLogViewDtos)) {
            for (ReceiveLogViewDto logViewDto : receiveLogViewDtos) {
                String modelId = logViewDto.getModelId();
                if (StrUtil.isBlank(modelId)) {
                    continue;
                }
                deptIdReceiveLogMap.computeIfAbsent(modelId + "-" + logViewDto.getDeptId(), k -> new ArrayList<>()).add(logViewDto);
                modelIdReceiveLogMap.merge(logViewDto.getModelId(), logViewDto.getNum(), Integer::sum);
            }
        }
    }

    /**
     * 获取裁剪完成数
     *
     * @param modelIdList 模型ID
     * @return {@link Map }<{@link String }, {@link Map }<{@link Integer }, {@link Set }<{@link String }>>>
     */
    private Map<String, Map<Integer, Set<String>>> getModelIdAndNextIdAndPartCodeGroup(List<String> modelIdList) {
        Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup = new HashMap<>();
        //查询菲票,菲票只要生成就默认分包
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder()
                .modelIdList(modelIdList)
                .build();
        formPrintQueryDto.setSelectColumns(List.of("model_id", "crop_plan_times_id", "next_id", "part_code"));
        formPrintQueryDto.setGroupByColumns(List.of("model_id", "crop_plan_times_id", "next_id", "part_code"));
        formPrintQueryDto.setSortStatus(Boolean.FALSE);
        List<InstructFormPrintViewDto> formPrintViewDtos = instructFormPrintClient.queryList(formPrintQueryDto);
        if (CollUtil.isNotEmpty(formPrintViewDtos)) {
            //按款+布种分组 --> 再按照顺序号分组
            modelIdAndNextIdAndPartCodeGroup = formPrintViewDtos.stream().collect(Collectors.groupingBy(InstructFormPrintViewDto::getModelId, Collectors.groupingBy(InstructFormPrintViewDto::getNextId, Collectors.mapping(InstructFormPrintViewDto::getPartCode, Collectors.toSet()))));
        }
        return modelIdAndNextIdAndPartCodeGroup;
    }

    /**
     * 获取裁剪完成数
     *
     * @param modelIdList 模型ID
     * @return {@link Map }<{@link String }, {@link List }<{@link String }>>
     */
    private Map<String, List<String>> getModelIdAndPartCodeListGroup(List<String> modelIdList) {
        Map<String, List<String>> modelIdAndPartCodeListGroup = new HashMap<>();
        ProductCropPlanTimesQueryDto planTimesQueryDto = ProductCropPlanTimesQueryDto.builder()
                .selectColumns(List.of("model_id", "article_no", "part_code"))
                .groupByColumns(List.of("model_id", "article_no", "part_code")).modelIdList(modelIdList).build();
        planTimesQueryDto.setSortStatus(Boolean.FALSE);
        List<ProductCropPlanTimesViewDto> planTimesViewDtoList = cropPlanTimesClient.queryList(planTimesQueryDto);
        if (CollUtil.isNotEmpty(planTimesViewDtoList)) {
            //按照款号和布种分组
            modelIdAndPartCodeListGroup = planTimesViewDtoList.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getArticleNo(),
                    Collectors.mapping(ProductCropPlanTimesViewDto::getPartCode, Collectors.toList())));
        }
        return modelIdAndPartCodeListGroup;
    }

    /**
     * 外发印花/外发绣花/烫画 对比之后取最小值
     *
     * @param k                     款式主键
     * @param finalWorkshopAuditMap 工段审核数量
     * @param wfMinNumber           外发印花/外发绣花/烫画数量
     * @return int
     */
    private static int getPtMinNumber(String k, Map<String, Map<String, Integer>> finalWorkshopAuditMap, int wfMinNumber) {
        int ptMinNumber = 0;
        Map<String, Integer> ptMinNumberMap = finalWorkshopAuditMap.get(k);
        if (ptMinNumberMap != null) {
            ptMinNumber = ptMinNumberMap.values().stream().min(Integer::compareTo).orElse(0);
            if (ptMinNumber > wfMinNumber) {
                ptMinNumber = wfMinNumber;
            }
        }
        return ptMinNumber;
    }

    /**
     * 获取裁剪顺序号
     *
     * @param modelIdList         款式主键
     * @param pxySerialNumberMap  培训顺序号
     * @param cropSerialNumberMap 裁剪顺序号
     * @return {@link List }<{@link Integer }>
     */
    private List<Integer> getSerialNumberList(List<String> modelIdList, Map<String, InstructFormCropSortViewDto> pxySerialNumberMap, Map<String, List<InstructFormCropSortViewDto>> cropSerialNumberMap) {
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtoList = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder()
                .modelIdList(modelIdList).trainNextStatus(true).build());
        // 顺序号列表
        List<Integer> serialNumberList = new ArrayList<>();
        if (CollUtil.isNotEmpty(instructFormCropSortViewDtoList)) {
            Set<Integer> serialNumberSet = new HashSet<>();
            for (InstructFormCropSortViewDto item : instructFormCropSortViewDtoList) {
                String modelId = item.getModelId();
                Integer serialNumber = item.getSerialNumber();
                serialNumberSet.add(serialNumber);
                if (item.getTrainNextStatus()) {
                    pxySerialNumberMap.put(modelId + "-" + serialNumber, item);
                } else {
                    cropSerialNumberMap.computeIfAbsent(modelId, k -> new ArrayList<>()).add(item);
                }
            }
            serialNumberList.addAll(serialNumberSet);
        }
        return serialNumberList;
    }

    /**
     * 配送数
     *
     * @param v                  裁剪数据
     * @param modelId            模型ID-款式ID
     * @param pxySerialNumberMap 裁剪数据
     * @return int
     */
    private int getDeliveryQuantity(List<ReceiveLogViewDto> v, String modelId, Map<String, InstructFormCropSortViewDto> pxySerialNumberMap) {
        int deliveryQuantity = 0;
        for (ReceiveLogViewDto logViewDto : v) {
            String modelIdAndNextIdKey = modelId + "-" + logViewDto.getSerialNumber();
            InstructFormCropSortViewDto cropSortViewDto = pxySerialNumberMap.get(modelIdAndNextIdKey);
            if (cropSortViewDto != null) {
                continue;
            }
            deliveryQuantity += logViewDto.getNum();

        }
        return deliveryQuantity;
    }

    /**
     * 裁剪完成数
     *
     * @param finalModelIdAndNextIdAndPartCodeGroup 菲票顺序号与布种
     * @param modelId                               款式ID
     * @param cropSerialNumberList                  裁剪顺序号
     * @param finalModelIdAndPartCodeListGroup      款式ID与裁剪计划
     * @return int
     */
    private static int getCropNumber(Map<String, Map<Integer, Set<String>>> finalModelIdAndNextIdAndPartCodeGroup,
                                     String modelId, List<InstructFormCropSortViewDto> cropSerialNumberList,
                                     Map<String, List<String>> finalModelIdAndPartCodeListGroup) {
        int cropNumber = 0;
        Map<Integer, Set<String>> nextIdAndPartCodeGroup = finalModelIdAndNextIdAndPartCodeGroup.get(modelId);
        if (nextIdAndPartCodeGroup != null) {
            for (InstructFormCropSortViewDto cropSortViewDto : cropSerialNumberList) {
                Set<String> partCodeListFb = nextIdAndPartCodeGroup.get(cropSortViewDto.getSerialNumber());
                if (partCodeListFb != null) {
                    String partCodeKey = modelId + "-" + cropSortViewDto.getArticleNo();
                    if (finalModelIdAndPartCodeListGroup.containsKey(partCodeKey)) {
                        List<String> partCodeList = finalModelIdAndPartCodeListGroup.get(partCodeKey);
                        if (partCodeListFb.size() >= partCodeList.size()) {
                            //如果报工布种大于裁剪计划裁次布种，则全部完成
                            cropNumber += cropSortViewDto.getQuality();
                        }
                    }
                }
            }
        }
        return cropNumber;
    }

    /**
     * 计算外发绣花 外发印花 烫画
     *
     * @param v                                    v
     * @param finalYhModelIdAndNextIdDispatchGroup 工段下的外发数量
     * @param modelId                              款式id
     * @param finalMdoelIShopCodeAndPartIdGroup    工段下的裁片
     * @param workshipCodeList                     工段
     * @author lifuhao
     * @date 2025/05/23 15:24:52
     */
    private static int countYhandXhandThNumber(List<InstructFormCropSortViewDto> v, Map<String, Map<Integer, List<CropDispatchViewDto>>> finalYhModelIdAndNextIdDispatchGroup, String modelId,
                                               Map<String, Set<String>> finalMdoelIShopCodeAndPartIdGroup, List<String> workshipCodeList) {
        List<Integer> numberList = new ArrayList<>();
        for (String workshopCode : workshipCodeList) {
            int thisNumber = getThisNumber(v, finalYhModelIdAndNextIdDispatchGroup, modelId, finalMdoelIShopCodeAndPartIdGroup, workshopCode);
            numberList.add(thisNumber);
        }
        if (CollUtil.isNotEmpty(numberList)) {
            return numberList.stream().filter(i -> i != 0).min(Integer::compareTo).orElse(0);
        } else {
            return 0;
        }
    }

    private static int getThisNumber(List<InstructFormCropSortViewDto> v, Map<String, Map<Integer, List<CropDispatchViewDto>>> finalYhModelIdAndNextIdDispatchGroup, String modelId, Map<String, Set<String>> finalMdoelIShopCodeAndPartIdGroup, String workshopCode) {
        int thisNumber = 0;
        String key = getKey(modelId, workshopCode);
        if (finalYhModelIdAndNextIdDispatchGroup.containsKey(key)) {
            Map<Integer, List<CropDispatchViewDto>> yhNextIdDispatchGroup = finalYhModelIdAndNextIdDispatchGroup.get(key);
            if (yhNextIdDispatchGroup != null && finalMdoelIShopCodeAndPartIdGroup.containsKey(modelId + "-" + workshopCode)) {
                Set<String> partIdSet = finalMdoelIShopCodeAndPartIdGroup.get(modelId + "-" + workshopCode);
                if (CollUtil.isNotEmpty(v) && partIdSet != null) {
                    for (InstructFormCropSortViewDto dto : v) {
                        //当前顺序号分包过的布种
                        List<CropDispatchViewDto> dispatchViewDtoList = yhNextIdDispatchGroup.get(dto.getSerialNumber());
                        if (dispatchViewDtoList != null) {
                            //过滤需是否符合外发印花的数据
                            List<CropDispatchViewDto> cropDispatchViewDtos = dispatchViewDtoList.stream().filter(dispatchViewDto -> partIdSet.contains(dispatchViewDto.getModelPartId()) && dispatchViewDto.getDeliveryStatus() && dispatchViewDto.getReceiveStatus()).toList();
                            if (CollUtil.isNotEmpty(cropDispatchViewDtos) && cropDispatchViewDtos.size() == dispatchViewDtoList.size()) {
                                //如果外发印花全部已经外发回收回来了，则说明外发印花完成了
                                thisNumber += dto.getQuality();
                            }
                        }
                    }
                }
            }
        }
        return thisNumber;
    }

    private static String getKey(String modelId, String workshopCode) {
        String key;
        if (workshopCode.equals(WorkshopCodeEnum.WFXH.getCode())) {
            key = modelId + "-" + CraftDictionaryDetailCodeStatus.XH.getValue().toString();
        } else if (workshopCode.equals(WorkshopCodeEnum.WFYXH.getCode())) {
            key = modelId + "-" + CraftDictionaryDetailCodeStatus.YH.getValue().toString();
        } else {
            key = modelId + "-" + CraftDictionaryDetailCodeStatus.TH.getValue().toString();
        }
        return key;
    }

    /**
     * 校验入参是否存在中文
     *
     * @param paramStr 参数str
     * @return {@link Boolean}
     */
    private Boolean containsChinese(String paramStr) {

        Matcher matcher = PATTERN.matcher(paramStr);
        // 如果找到匹配项，则返回true，否则返回false
        return matcher.find();
    }

    /**
     * 获取主身布种代码
     *
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return productModelColourGroupClient.queryArticleNoIndexPartCode(queryDto);
    }
}

package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.CropDispatchClient;
import com.cnatii.mom.common.crop.client.CropSupermarketClient;
import com.cnatii.mom.common.crop.client.InstructFormPrintClient;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.hanger.OverhaulType;
import com.cnatii.mom.common.enums.product.AnalysisArticleStatus;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.client.*;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.report.dto.query.AssessedEfficiencyQueryDto;
import com.cnatii.mom.common.report.dto.query.HangerReceiveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.report.biz.AssessedEfficiencyBiz;
import com.cnatii.mom.report.biz.HangerReceiveSummaryBiz;
import com.cnatii.mom.report.biz.ReceiveLogBiz;
import com.cnatii.mom.report.entity.AssessedEfficiency;
import com.cnatii.mom.report.entity.ReceiveLog;
import com.cnatii.mom.report.service.SummaryReportService;
import com.cnatii.mom.report.vo.export.LineFinishByDayReportExportVo;
import com.cnatii.mom.report.vo.output.*;
import com.cnatii.mom.report.vo.query.ReportCommonQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Arrays.stream;

/**
 * @program: mom_git
 * @description: 汇总报表
 * @author: sxm
 * @create: 2024-04-24 15:45
 **/
@Slf4j
@Service
public class SummaryReportServiceImpl implements SummaryReportService {
    @Resource
    YieldDayClient yieldDayClient;
    @Resource
    HangerLineClient hangerLineClient;

    @Resource
    ModelAnalysisProcessClient analysisProcessClient;
    @Resource
    KanbanMaintainClient maintainClient;
    @Resource
    KanbanMaintainDetailClient maintainDetailClient;
    @Resource
    ProductModelClient modelClient;
    @Resource
    DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    OrderDetailsClient orderDetailsClient;
    @Resource
    CropDispatchClient dispatchClient;
    @Resource
    ProductCalendarSettingDeptClient calendarSettingDeptClient;
    @Resource
    KanbanMaintainDetailClient kanbanMaintainDetailClient;

    @Resource
    private ProductBiweeklyPlanItemClient productBiweeklyPlanItemClient;

    @Resource
    private ModelAnalysisArticleStatusClient modelAnalysisArticleStatusClient;

    @Resource
    private OverhaulClient overhaulClient;

    @Resource
    private AssessedEfficiencyBiz assessedEfficiencyBiz;

    @Resource
    private HangerLineDeptClient hangerLineDeptClient;

    @Resource
    ModelAnalysisProcessClient processClient;

    @Resource
    private RankClient rankClient;

    @Resource
    private HangerReceiveSummaryBiz hangerReceiveSummaryBiz;

    @Resource
    private ProductModelColourGroupClient colourGroupClient;

    @Resource
    private ReceiveLogBiz receiveLogBiz;

    @Resource
    private CropSupermarketClient supermarketClient;

    @Resource
    private ModelAnalysisClient modelAnalysisClient;

    @Resource
    private ModelAnalysisProcessClient modelAnalysisProcessClient;

    @Resource
    private AccountDeptClient accountDeptClient;

    @Resource
    private ProductModelSizeClient modelSizeClient;

    @Resource
    private DataSizeClient dataSizeClient;

    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;

    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;

    @Resource
    private InstructFormPrintClient instructFormPrintClient;

    /**
     * @Description: 求效率
     * @Author: sxm
     * @Date: 2024/4/7 11:07
     */
//    private static BigDecimal computeTodayEfficiencyOld(LocalDate day, Integer yieldQuantity, Integer targetQuantity) {
//        // 工作时间
//        LocalTime startTime = LocalTime.of(7, 30);
//        LocalTime endTime = LocalTime.of(21, 30);
//        // 一天工作时间的分钟数
//        Number minutesDifferencePlanned = ChronoUnit.MINUTES.between(startTime, endTime);
//        // 计划每分钟应该生产数量
//        BigDecimal minutesPlannedNum = NumberUtil.div(targetQuantity, minutesDifferencePlanned, 2);
//        // 今日工作分钟
//        Number minutesDifference;
//        // 如果是今日 则需要判断当前时间
//        if (day.equals(LocalDate.now())) {
//            // 1.计算当前时间是否在7:30-21:30范围内
//            LocalTime currentTime = LocalTime.now();
//            // 如果当前时间小于7:30直接返回0
//            if (!currentTime.isAfter(startTime)) {
//                return BigDecimal.ZERO;
//            }
//            // 如果当前时间在21:30之后默认当前时间为21：30
//            if (!currentTime.isBefore(endTime)) {
//                currentTime = endTime;
//            }
//            // 计算当前时间距离7:30相差多少分钟
//            minutesDifference = ChronoUnit.MINUTES.between(startTime, currentTime);
//        } else {
//            // 不是今日 则查看正常开始到结束的分钟数
//            minutesDifference = minutesDifferencePlanned;
//        }
//
//        // 距离当前时间计划总数
//        BigDecimal currentPlannedNum = NumberUtil.mul(minutesPlannedNum, minutesDifference);
//        if (currentPlannedNum.compareTo(BigDecimal.ZERO) == 0) {
//            return BigDecimal.ZERO;
//        }
//        // 4.计算效率实际产量除以距离当前时间计划总数
//        BigDecimal todayEfficiency = NumberUtil.div(yieldQuantity, currentPlannedNum, 2);
//        // 5.返回今日效率
//        return NumberUtil.mul(todayEfficiency, 100);
//    }

    /**
     * @Description: 求效率
     * @Author: sxm
     * @Date: 2024/4/7 11:07
     */
    private BigDecimal computeTodayEfficiency(LocalDate day, String lineId, BigDecimal SAH,
                                              Integer realityYield, Integer efficiencyPeopleNum,
                                              Map<String, List<CalendarSettingDeptViewDto>> calendarMap) {
        // 默认一天工作时间的分钟数 11个小时
//        Number minutesDifferencePlanned = 11 * 60;
//        LocalTime startTime = LocalTime.of(8, 0);
//        LocalTime endTime = LocalTime.of(21, 10);
        Integer workTime = 11;
        if (CollUtil.isNotEmpty(calendarMap) && calendarMap.containsKey(lineId)) {
            List<CalendarSettingDeptViewDto> tmpCalendarList = calendarMap.get(lineId).stream().filter(i -> i.getSolarCalendarTime().equals(day)).toList();
            if (CollUtil.isNotEmpty(tmpCalendarList)) {
                List<CalendarSettingDeptViewDto> afterSortCalendarList = tmpCalendarList.stream().filter(i -> i.getWorkTime() != null).sorted(Comparator.comparing(CalendarSettingDeptViewDto::getWorkTime).reversed()).toList();
                if (CollUtil.isNotEmpty(afterSortCalendarList)) {
//                    minutesDifferencePlanned = afterSortCalendarList.get(0).getWorkTime() * 60;
//                    startTime = afterSortCalendarList.get(0).getWorkStartTime();
//                    endTime = afterSortCalendarList.get(0).getWorkEndTime();
                    workTime = afterSortCalendarList.get(0).getWorkTime();
                }
            }
        }

        // 今日工作分钟
//        Number minutesDifference;
//        // 如果是今日 则需要判断当前时间
//        if (day.equals(LocalDate.now())) {
//            // 1.计算当前时间是否在上班范围内
//            LocalTime currentTime = LocalTime.now();
//            // 如果当前时间小于上班时间直接返回0
//            if (!currentTime.isAfter(startTime)) {
//                return BigDecimal.ZERO;
//            }
//            // 如果当前时间在下班之后默认当前时间为下班
//            if (!currentTime.isBefore(endTime)) {
//                currentTime = endTime;
//            }
//            // 计算当前时间距离上班相差多少分钟
//            minutesDifference = ChronoUnit.MINUTES.between(startTime, currentTime);
//        } else {
//            // 不是今日 则查看正常开始到结束的分钟数
//            minutesDifference = minutesDifferencePlanned.intValue() - 130;
//        }
        // 单件用时（分钟）
//        BigDecimal pieceMinute = NumberUtil.mul(SAH, 60);
        // 产量*SAH
        BigDecimal total = NumberUtil.mul(realityYield, SAH);
        // 人数*上班时间
        BigDecimal peopleWorkMinTotal = NumberUtil.mul(efficiencyPeopleNum, workTime);
        // 返回效率
        return peopleWorkMinTotal.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : NumberUtil.div(total, peopleWorkMinTotal, 2);
    }

    /**
     * @Description: 周各组完成情况报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Override
    public JSONArray lineFinishByWeekReport(ReportCommonQueryVo vo) {
        // AT01-AT16的产线id
        List<String> lineIdList = getLineIdList(vo);
        List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        lineList = lineList.stream().sorted(Comparator.comparing(HangerLineViewDto::getLineName)).collect(Collectors.toList());
        // 上表数据
        List<LineFinishByWeekReportGetVo> topTable = getLineFinishByWeekData(vo, lineList);
        // 下表数据
//        List<LineFinishByWeekReportGetVo> downTable = getTotal(topTable);
        // 渲染报表
        return initLineFinishByWeekReport(lineList, lineIdList, topTable, null);
    }

    /**
     * @Description: 班组日产量效率报表
     * @Author: sxm
     * @Date: 2024/4/25 10:43
     */
    @Override
    public JSONArray lineFinishByDayReport(ReportCommonQueryVo vo) {
        // 计算上表数据
        List<LineFinishByDayReportGetVo> topList = getLineFinishByDayReportTop(vo);
        if (CollUtil.isEmpty(topList)) {
            throw new ServiceException("该天没有生产数据");
        }
        // 通过上表计算下表
        List<LineFinishByDayReportGetVo> downList = getLineFinishByDayReportDown(topList);
        // 渲染班组日产量效率报表
        return initLineFinishByDayReport(topList, downList);
    }

    /**
     * @Description: 款班组生产进度报表--主报表
     * @Author: sxm|
     * @Date: 2024/4/19 10:43
     */
    @Override
    public List<ModelReportGetVo> modelProductionScheduleMainReport(ReportCommonQueryVo queryVo) {
        if (CollUtil.isEmpty(queryVo.getQuarterDictionaryDetailCodeList()) && CollUtil.isEmpty(queryVo.getBrandIdList()) &&
                StrUtil.isBlank(queryVo.getModelCode())) {
            throw new CheckedException("查询条件不能都为空");
        }

        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉  一选 头版,首样,二选 销样 大货样衣等等
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        List<ModelViewDto> modelList = modelClient.queryList(ModelQueryDto.builder()
                .modelCode(queryVo.getModelCode())
                .quarterDictionaryDetailCodeList(queryVo.getQuarterDictionaryDetailCodeList())
                .brandIdList(queryVo.getBrandIdList())
                .notStageDictionaryDetailCodeList(dictCodeList).build());
        if (CollUtil.isEmpty(modelList)) {
            return null;
        }
        //款式主键列表
        List<String> modelIdList = modelList.stream().map(ModelViewDto::getId).distinct().toList();
        //订单键值对
        List<OrderDetailsViewDto> orderDetailList = orderDetailsClient.queryList(OrderDetailsQueryDto.builder().styleIdList(modelIdList).build());
        Map<String, List<OrderDetailsViewDto>> orderDetailMap = null;
        if (CollUtil.isNotEmpty(orderDetailList)) {
            orderDetailMap = orderDetailList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getStyleId));
        }
        //产线列表
        List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
        //产量键值对
        List<YieldDayViewDto> yieldList = yieldDayClient.querySumCountByModelIdAndLineId(YieldDayQueryDto.builder().modelIdList(modelIdList)
                .eqProcessLibCode(DefaultProcess.GROUP_CHECK.getCode()).build());
        Map<String, List<YieldDayViewDto>> yieldMap = null;
        if (CollUtil.isNotEmpty(yieldList)) {
            yieldMap = yieldList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getModelId));
        }
        //返回数据的列表
        List<ModelReportGetVo> resultList = new ArrayList<>();
        for (ModelViewDto modelViewDto : modelList) {
            ModelReportGetVo resultVo = new ModelReportGetVo();
            resultVo.setModelCode(modelViewDto.getModelCode());
            resultVo.setModelId(modelViewDto.getId());
            resultVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            resultVo.setBrandName(modelViewDto.getBrandName());
            resultVo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
            resultVo.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
            // 颜色与订单数量
            long orderNum = 0;
            if (CollUtil.isNotEmpty(orderDetailMap) && orderDetailMap.containsKey(modelViewDto.getId())) {
                List<OrderDetailsViewDto> orderDetailsViewDtoList = orderDetailMap.get(modelViewDto.getId());
                String colorJoin = orderDetailsViewDtoList.stream().map(OrderDetailsViewDto::getColour).distinct().collect(Collectors.joining("/"));
                orderNum = orderDetailsViewDtoList.stream().filter(i -> i.getNumber() != null).mapToLong(OrderDetailsViewDto::getNumber).sum();
                resultVo.setColourDetails(colorJoin);
            }
            resultVo.setOrderNum(orderNum);
            // 查询该款式生产信息
            int j01YieldSum = 0;
            String lineJoin = "";
            if (CollUtil.isNotEmpty(yieldMap) && yieldMap.containsKey(modelViewDto.getId())) {
                List<YieldDayViewDto> tmpYieldList = yieldMap.get(modelViewDto.getId());
                //生产的产线主键
                List<String> existLineIdList = tmpYieldList.stream().map(YieldDayViewDto::getLineId).distinct().toList();
                if (CollUtil.isNotEmpty(lineList)) {
                    lineJoin = lineList.stream().filter(i -> existLineIdList.contains(i.getId())).map(HangerLineViewDto::getLineName).collect(Collectors.joining("/"));
                }
                j01YieldSum = tmpYieldList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            } else {
                // 关联不到组别的 就是老厂的 老厂的不展示 直接跳过
                continue;
            }
            resultVo.setProductionLines(lineJoin);
            resultVo.setYieldNum(j01YieldSum);
            resultVo.setYieldDifference(j01YieldSum - orderNum);
            resultList.add(resultVo);
        }
        return resultList;
    }

    /**
     * @Description: 款班组生产进度报表->订单信息报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Override
    public JSONArray modelProductionScheduleOrderReport(String modelId) {
        List<OrderDetailsViewDto> orderDetailsViewDtoList = orderDetailsClient.queryList(OrderDetailsQueryDto.builder().eqStyleId(modelId).build());
        if (CollUtil.isEmpty(orderDetailsViewDtoList)) {
            throw new ServiceException("该款号无订单信息");
        }
        // 产量信息 按货号+尺码分组
        Map<String, List<YieldDayViewDto>> yieldByArticleNoAndSizeMap = new HashMap<>();
        List<YieldDayViewDto> yieldDayList = yieldDayClient.queryDayNumBySize(YieldDayQueryDto.builder()
                .modelId(modelId).build());
        if (CollUtil.isNotEmpty(yieldDayList)) {
            yieldByArticleNoAndSizeMap = yieldDayList.stream().collect(Collectors.groupingBy(item -> item.getArticleNo() + item.getMeasures()));
        }
        //领裁
        List<String> articleNoList = orderDetailsViewDtoList.stream().map(OrderDetailsViewDto::getArticleNo).distinct().toList();
        List<ReceiveLog> receiveLogs = receiveLogBiz.querySumBySize(ReceiveLogQueryDto.builder()
                .articleNoList(articleNoList).build());
        Map<String, Integer> receiveLogMap = null;
        if (CollUtil.isNotEmpty(receiveLogs)) {
            receiveLogMap = receiveLogs.stream().collect(Collectors.toMap(i -> i.getArticleNo() + i.getSize(), ReceiveLog::getNum));
        }
        //裁片超市入库数
        List<CropSupermarketViewDto> supermarketViewDtoList = supermarketClient.queryList(CropSupermarketQueryDto.builder().modelId(modelId).build());
        Map<String, List<CropSupermarketViewDto>> supermarketMap = null;
        if (CollUtil.isNotEmpty(supermarketViewDtoList)) {
            supermarketMap = supermarketViewDtoList.stream().collect(Collectors.groupingBy(i -> i.getArticleNo() + i.getMeasures()));
        }

        // 货号尺码 裁剪完成数据汇总map key:货号 value: <尺码,裁剪完成数>
        Map<String, Map<String, Integer>> articleNoAndSizeNumberMap = getArticleNoAndSizeNumberMap(modelId);


        // 根据款式主键获取尺码正序排序
        List<String> sizeSort = getSizeSort(modelId);
        // 按货号分组
        Map<String, List<OrderDetailsViewDto>> orderByArticleNoMap = orderDetailsViewDtoList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getArticleNo));

        JSONArray result = new JSONArray();
        handleReturnResult(yieldByArticleNoAndSizeMap, supermarketMap, receiveLogMap,
                orderByArticleNoMap, yieldDayList, supermarketViewDtoList, receiveLogs,
                result, sizeSort, articleNoAndSizeNumberMap);
        return result;
    }

    /**
     * 获取货号+尺码裁剪完成数量
     *
     * @param modelId
     * @return
     */
    private Map<String, Map<String, Integer>> getArticleNoAndSizeNumberMap(String modelId) {
        Map<String, Map<String, Integer>> articleNoAndSizeNumberMap = new HashMap<>();

        // 工作指令单裁剪顺序信息
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortClient
                .queryList(InstructFormCropSortQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isNotEmpty(instructFormCropSortViewDtos)) {
            List<String> sortIdList = instructFormCropSortViewDtos.stream().map(InstructFormCropSortViewDto::getId).distinct().toList();
            List<BiweeklyPlanItemViewDto> biweeklyPlanItemViewDtos = productBiweeklyPlanItemClient
                    .queryList(BiweeklyPlanItemQueryDto.builder().instructFormCropSortIdList(sortIdList).build());

            // 查询关联双周计划信息表
            Map<String, List<BiweeklyPlanItemViewDto>> biweeklyPlanItemMap = new HashMap<>();
            if (CollUtil.isNotEmpty(biweeklyPlanItemViewDtos)) {
                biweeklyPlanItemMap = biweeklyPlanItemViewDtos.stream().collect(Collectors.groupingBy(BiweeklyPlanItemViewDto::getInstructFormCropSortId));
            }

            // 查询裁剪计划裁次数据
            ProductCropPlanTimesQueryDto planTimesQueryDto = ProductCropPlanTimesQueryDto.builder()
                    .selectColumns(List.of("model_id", "article_no", "part_code"))
                    .groupByColumns(List.of("model_id", "article_no", "part_code"))
                    .modelId(modelId).build();
            planTimesQueryDto.setSortStatus(Boolean.FALSE);
            List<ProductCropPlanTimesViewDto> cropPlanTimes = productCropPlanTimesClient.queryList(planTimesQueryDto);
            // 按照款号和布种分组
            Map<String, List<String>> modelIdAndPartCodeListGroup = cropPlanTimes.stream()
                    .collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getArticleNo(),
                            Collectors.mapping(ProductCropPlanTimesViewDto::getPartCode, Collectors.toList())));

            //裁剪,取值:对应顺序号，拉布裁剪记录表中对应顺序号()，全部布种分包完成，则将对应分包数体现在裁剪中，点击裁剪直接跳转到拉布裁剪记录表中，对应款拉布信息
            Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup = new HashMap<>();
            //查询菲票,菲票只要生成就默认分包
            InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder()
                    .modelId(modelId)
                    .build();
            formPrintQueryDto.setSelectColumns(List.of("model_id", "crop_plan_times_id", "next_id", "part_code"));
            formPrintQueryDto.setGroupByColumns(List.of("model_id", "crop_plan_times_id", "next_id", "part_code"));
            formPrintQueryDto.setSortStatus(Boolean.FALSE);
            List<InstructFormPrintViewDto> formPrintViewDtos = instructFormPrintClient.queryList(formPrintQueryDto);
            if (CollUtil.isNotEmpty(formPrintViewDtos)) {
                //按款+布种分组 --> 再按照顺序号分组
                modelIdAndNextIdAndPartCodeGroup = formPrintViewDtos.stream()
                        .collect(Collectors.groupingBy(InstructFormPrintViewDto::getModelId,
                                Collectors.groupingBy(InstructFormPrintViewDto::getNextId,
                                        Collectors.mapping(InstructFormPrintViewDto::getPartCode, Collectors.toSet()))));
            }

            // 按照货号分组遍历
            Map<String, List<InstructFormCropSortViewDto>> articleNoSortMap = instructFormCropSortViewDtos.stream()
                    .collect(Collectors.groupingBy(InstructFormCropSortViewDto::getArticleNo));

            for (String articleNo : articleNoSortMap.keySet()) {
                Map<String, Integer> sizeNumberMap = new HashMap<>();
                List<InstructFormCropSortViewDto> instructFormCropSortViewDtoList = articleNoSortMap.get(articleNo);
                for (InstructFormCropSortViewDto f : instructFormCropSortViewDtoList) {
                    List<String> partCodeList = new ArrayList<>();
                    if (!modelIdAndPartCodeListGroup.containsKey(f.getModelId() + "-" + f.getArticleNo())) {
                        continue;
                    }
                    if (!biweeklyPlanItemMap.containsKey(f.getId())) {
                        continue;
                    }
                    if (!modelIdAndNextIdAndPartCodeGroup.containsKey(f.getModelId())) {
                        continue;
                    }
                    Map<Integer, Set<String>> nextIdAndPartCodeGroup = modelIdAndNextIdAndPartCodeGroup.get(f.getModelId());
                    //当前顺序号分包过的布种
                    Set<String> partCodeListFb = nextIdAndPartCodeGroup.get(f.getSerialNumber());
                    BiweeklyPlanItemViewDto biweeklyPlanItemViewDto = biweeklyPlanItemMap.get(f.getId()).get(0);
                    //款式布种
                    partCodeList = modelIdAndPartCodeListGroup.get(f.getModelId() + "-" + f.getArticleNo()).stream().distinct().toList();
                    if (partCodeListFb != null) {
                        if (partCodeList != null && partCodeListFb.size() >= partCodeList.size()) {
                            //如果报工布种大于裁剪计划裁次布种，则全部完成
                            sizeNumberMap.merge(biweeklyPlanItemViewDto.getMeasures(), biweeklyPlanItemViewDto.getNumber(), Integer::sum);
                        }
                    }

                }
                articleNoAndSizeNumberMap.put(articleNo, sizeNumberMap);
            }
        }
        return articleNoAndSizeNumberMap;
    }

    private static void handleReturnResult(Map<String, List<YieldDayViewDto>> yieldByArticleNoAndSizeMap,
                                           Map<String, List<CropSupermarketViewDto>> supermarketMap,
                                           Map<String, Integer> receiveLogMap,
                                           Map<String, List<OrderDetailsViewDto>> orderByArticleNoMap,
                                           List<YieldDayViewDto> yieldDayList,
                                           List<CropSupermarketViewDto> supermarketViewDtoList,
                                           List<ReceiveLog> receiveLogs,
                                           JSONArray result, List<String> sizeSort,
                                           Map<String, Map<String, Integer>> articleNoAndSizeNumberMap) {
        Map<String, List<YieldDayViewDto>> finalYieldByArticleNoAndSizeMap = yieldByArticleNoAndSizeMap;
        Map<String, List<CropSupermarketViewDto>> finalSupermarketMap = supermarketMap;
        Map<String, Integer> finalReceiveLogMap = receiveLogMap;
        orderByArticleNoMap.forEach((articleNo, byArticleNoList) -> {
            OrderDetailsViewDto orderDetailsViewDto = byArticleNoList.get(0);
            JSONObject one = new JSONObject();
            one.put("title", orderDetailsViewDto.getArticleNo() + "/" + orderDetailsViewDto.getColour());
            one.put("id", UUID.randomUUID());


            // 按尺码分组
            Map<String, List<OrderDetailsViewDto>> orderBySizeMap = byArticleNoList.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getMeasures));

            // 按尺码分组  排序后
            Map<String, List<OrderDetailsViewDto>> sortedOrderBySizeMap = new LinkedHashMap<>();
            if (CollUtil.isNotEmpty(sizeSort)) {
                for (String s : sizeSort) {
                    if (orderBySizeMap.containsKey(s)) {
                        sortedOrderBySizeMap.put(s, orderBySizeMap.get(s));
                    }
                }
            } else {
                sortedOrderBySizeMap = orderBySizeMap;
            }


            // 尺码
            JSONArray sizeColumns = new JSONArray();
            JSONObject sizeJb = new JSONObject();
            sizeJb.put("title", "尺码");
            sizeJb.put("dataIndex", "size");
            sizeJb.put("editable", false);
            sizeColumns.add(sizeJb);
            // dataSource
            JSONArray dataSource = new JSONArray();
            // 订单数量
            JSONObject oneJb = new JSONObject();
            JSONArray columnOne = new JSONArray();
            oneJb.put("size", "订单数量");
            oneJb.put("column", columnOne);
            // 该货号订单数量
            long orderSum = byArticleNoList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum();
            oneJb.put("total", orderSum);
//            dataSource.add(oneJb);
            // 生产数量
            JSONObject twoJb = new JSONObject();
            JSONArray columnTwo = new JSONArray();
            twoJb.put("size", "生产数量");
            twoJb.put("column", columnTwo);
            // 该货号生产数量
            int yieldSum = 0;
            if (CollUtil.isNotEmpty(yieldDayList)) {
                // 该货号生产信息
                List<YieldDayViewDto> thisArticleNoYieldList = yieldDayList.stream().filter(item -> articleNo.equals(item.getArticleNo())).toList();
                yieldSum = thisArticleNoYieldList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            }
            twoJb.put("total", yieldSum);
//            dataSource.add(twoJb);
            // 差异数
            JSONObject threeJb = new JSONObject();
            JSONArray columnThree = new JSONArray();
            threeJb.put("size", "差异数");
            threeJb.put("column", columnThree);
            threeJb.put("total", yieldSum - orderSum);
//            dataSource.add(threeJb);

            //配套裁片数
            JSONObject fourJb = new JSONObject();
            JSONArray columnFour = new JSONArray();
            fourJb.put("size", "配套裁片数");
            fourJb.put("column", columnFour);
            int cropNumber = 0;
//            if (CollUtil.isNotEmpty(supermarketViewDtoList)) {
//                cropNumber = supermarketViewDtoList.stream().filter(item -> articleNo.equals(item.getArticleNo()) && item.getNumber() != null).mapToInt(CropSupermarketViewDto::getNumber).sum();
//            }
            Map<String, Integer> sizeNumberMap = new HashMap<>();
            if (articleNoAndSizeNumberMap.containsKey(articleNo)) {
                sizeNumberMap = articleNoAndSizeNumberMap.get(articleNo);
                cropNumber = sizeNumberMap.values().stream().mapToInt(Integer::intValue).sum();
            }
            fourJb.put("total", cropNumber);
//            dataSource.add(fourJb);
            //车间领裁数
            JSONObject fiveJb = new JSONObject();
            JSONArray columnFive = new JSONArray();
            fiveJb.put("size", "车间领裁数");
            fiveJb.put("column", columnFive);
            int receiveNum = 0;
            if (CollUtil.isNotEmpty(receiveLogs)) {
                receiveNum = receiveLogs.stream().filter(item -> articleNo.equals(item.getArticleNo())).mapToInt(ReceiveLog::getNum).sum();
            }

            fiveJb.put("total", receiveNum);
//            dataSource.add(fiveJb);
            //吊挂上裁数
            JSONObject sixJb = new JSONObject();
            JSONArray columnSix = new JSONArray();
            sixJb.put("size", "吊挂上裁数");
            sixJb.put("column", columnSix);
            int pushNum = 0;
            if (CollUtil.isNotEmpty(yieldDayList)) {
                pushNum = yieldDayList.stream().filter(item -> articleNo.equals(item.getArticleNo())).mapToInt(YieldDayViewDto::getLinePush).sum();
            }
            sixJb.put("total", pushNum);

            dataSource.add(oneJb);
            dataSource.add(fourJb);
            dataSource.add(fiveJb);
            dataSource.add(sixJb);
            dataSource.add(twoJb);
            dataSource.add(threeJb);

            handleColumnFour(articleNo, sortedOrderBySizeMap, sizeColumns, columnOne, finalYieldByArticleNoAndSizeMap,
                    columnTwo, columnThree, finalSupermarketMap, columnFour,
                    finalReceiveLogMap, columnSix, columnFive, sizeNumberMap);
            //新增合计的表头
            JSONObject totalJb = new JSONObject();
            totalJb.put("title", "合计");
            totalJb.put("dataIndex", "total");
            totalJb.put("editable", false);
            sizeColumns.add(totalJb);

            one.put("columns", sizeColumns);
            one.put("dataSource", dataSource);
            result.add(one);
        });
    }

    private static void handleColumnFour(String articleNo, Map<String, List<OrderDetailsViewDto>> orderBySizeMap,
                                         JSONArray sizeColumns, JSONArray columnOne,
                                         Map<String, List<YieldDayViewDto>> finalYieldByArticleNoAndSizeMap,
                                         JSONArray columnTwo, JSONArray columnThree, Map<String, List<CropSupermarketViewDto>> finalSupermarketMap,
                                         JSONArray columnFour, Map<String, Integer> finalReceiveLogMap,
                                         JSONArray columnSix, JSONArray columnFive, Map<String, Integer> sizeNumberMap) {
        orderBySizeMap.forEach((size, bySizeList) -> {
            // 表头
            JSONObject jb = new JSONObject();
            jb.put("title", size);
            jb.put("dataIndex", size);
            jb.put("editable", false);
            sizeColumns.add(jb);

            // 订单数量
            JSONObject columnOneJb = new JSONObject();
            columnOneJb.put("measures", size);
            long orderBySizeSum = bySizeList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum();
            columnOneJb.put("count", orderBySizeSum);
            columnOne.add(columnOneJb);

            // 生产数量
            JSONObject columnTwoJb = new JSONObject();
            columnTwoJb.put("measures", size);
            int sum = 0;
            if (finalYieldByArticleNoAndSizeMap.containsKey(articleNo + size)) {
                sum = finalYieldByArticleNoAndSizeMap.get(articleNo + size).stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            }
            columnTwoJb.put("count", sum);
            columnTwo.add(columnTwoJb);

            // 差异数
            JSONObject columnThreeJb = new JSONObject();
            columnThreeJb.put("measures", size);
            columnThreeJb.put("count", sum - orderBySizeSum);
            columnThree.add(columnThreeJb);

            //配套裁片数
            JSONObject columnFourJb = new JSONObject();
            columnFourJb.put("measures", size);
            int tmpCropSum = 0;
//            if (CollUtil.isNotEmpty(finalSupermarketMap) && finalSupermarketMap.containsKey(articleNo + size)) {
//                tmpCropSum = finalSupermarketMap.get(articleNo + size).stream().mapToInt(CropSupermarketViewDto::getNumber).sum();
//            }
            if (CollUtil.isNotEmpty(sizeNumberMap) && sizeNumberMap.containsKey(size)) {
                tmpCropSum = sizeNumberMap.get(size);
            }
            columnFourJb.put("count", tmpCropSum);
            columnFour.add(columnFourJb);

            //领裁数
            JSONObject columnFiveJb = new JSONObject();
            columnFiveJb.put("measures", size);
            int tmpReceiveSum = 0;
            if (CollUtil.isNotEmpty(finalReceiveLogMap) && finalReceiveLogMap.containsKey(articleNo + size)) {
                tmpReceiveSum = finalReceiveLogMap.get(articleNo + size);
            }
            columnFiveJb.put("count", tmpReceiveSum);
            columnFive.add(columnFiveJb);

            //上裁
            JSONObject columnSixJb = new JSONObject();
            columnSixJb.put("measures", size);
            int tmpPushNum = 0;
            if (CollUtil.isNotEmpty(finalYieldByArticleNoAndSizeMap) && finalYieldByArticleNoAndSizeMap.containsKey(articleNo + size)) {
                tmpPushNum = finalYieldByArticleNoAndSizeMap.get(articleNo + size).stream().mapToInt(YieldDayViewDto::getLinePush).sum();
            }
            columnSixJb.put("count", tmpPushNum);
            columnSix.add(columnSixJb);
        });
    }


    /**
     * 按照尺码顺序 排序右侧设置顺序
     *
     * @param measures
     * @param targetList
     */
//    private static void setListOrder(List<String> measures, List<InstructFormCropInfo> targetList) {
//        if (CollUtil.isEmpty(targetList) || CollUtil.isEmpty(measures)) {
//            return;
//        }
//        // 按照 list 里的 name 来排序 targetList
//        Collections.sort(targetList, ((o1, o2) -> {
//            int io1 = measures.indexOf(o1.getMeasures());
//            int io2 = measures.indexOf(o2.getMeasures());
//            if (io1 != -1) {
//                io1 = targetList.size() - io1;
//            }
//            if (io2 != -1) {
//                io2 = targetList.size() - io2;
//            }
//            return io2 - io1;
//        }));
//    }


    /**
     * 根据款式主键获取尺码正序排序
     *
     * @param modelId
     */
    public List<String> getSizeSort(String modelId) {
        ModelSizeQueryDto queryDto = ModelSizeQueryDto.builder().modelId(modelId).build();
        queryDto.setSortColumn("+sort");
        ModelSizeViewDto modelSize = modelSizeClient.queryByModel(ModelSizeQueryDto.builder().modelId(modelId).build());
        if (ObjectUtil.isEmpty(modelSize)) {
            return new ArrayList<>();
        }

        DataSizeQueryDto sizeQueryDto = DataSizeQueryDto.builder().build();
        sizeQueryDto.setSortColumn("+sort");
        sizeQueryDto.setSizeType(modelSize.getSizeDictionaryDetailCode());
        List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(sizeQueryDto);

        if (CollectionUtil.isEmpty(dataSizeViewDtoList)) {
            return new ArrayList<>();
        }

        List<String> size = dataSizeViewDtoList.stream().map(DataSizeViewDto::getName).collect(Collectors.toList());
        if (CollectionUtil.isEmpty(size)) {
            return new ArrayList<>();
        }
        return size.stream().distinct().collect(Collectors.toList());
    }

    /**
     * @Description: 款班组生产进度报表->生产完成信息报表表头
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Override
    public JSONObject modelProductionScheduleHeader(ReportCommonQueryVo vo) {
        // 组装生产参数
        YieldDayQueryDto queryDto = initYieldParam(vo);
        List<YieldDayViewDto> yieldDayList = yieldDayClient.queryList(queryDto);
        if (CollUtil.isEmpty(yieldDayList)) {
            throw new ServiceException("该货号没有产量信息");
        }
        // 按尺码分组 渲染表头
        List<String> sizeList = yieldDayList.stream().map(YieldDayViewDto::getMeasures).distinct().toList();

        JSONObject one = new JSONObject();
        one.put("title", "尺码/日期/班组");
        one.put("dataIndex", "dateTime");
        one.put("colSpan", 2);

        JSONObject two = new JSONObject();
        two.put("title", "");
        two.put("dataIndex", "line");
        two.put("colSpan", 0);

        JSONArray columns = new JSONArray();
        columns.add(one);
        columns.add(two);

        for (String size : sizeList) {
            JSONObject jb = new JSONObject();
            jb.put("title", size);
            jb.put("dataIndex", size);
            columns.add(jb);
        }

        JSONObject tableConfig = new JSONObject();
        tableConfig.put("isHideOperation", true);
        tableConfig.put("isHidePagination", true);
        tableConfig.put("columns", columns);

        JSONObject result = new JSONObject();
        result.put("tableConfig", tableConfig);
        return result;
    }

    /**
     * @Description: 款班组生产进度报表->生产完成信息报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Override
    public JSONArray modelProductionScheduleReport(ReportCommonQueryVo vo) {
        // 组装生产参数
        YieldDayQueryDto queryDto = initYieldParam(vo);
        List<YieldDayViewDto> yieldDayList = yieldDayClient.queryList(queryDto);
        if (CollUtil.isEmpty(yieldDayList)) {
            throw new ServiceException("该货号没有产量信息");
        }
        // 先按组升序 再按时间升序
        yieldDayList.sort(Comparator.comparing(YieldDayViewDto::getLineName).thenComparing(YieldDayViewDto::getDayDate));
        // 按日期+班组分组
        Map<String, List<YieldDayViewDto>> yieldMap = yieldDayList.stream().collect(Collectors.groupingBy(item -> item.getDayDate() + item.getLineId()));
        // 按日期+班组+尺码分组
        Map<String, List<YieldDayViewDto>> bySizemap = yieldDayList.stream().collect(Collectors.groupingBy(item -> item.getDayDate() + item.getLineId() + item.getMeasures()));
        Map<String, Integer> sizeToDayNumMap = new HashMap<>();
        bySizemap.forEach((key, list) -> {
            int sum = list.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            sizeToDayNumMap.put(key, sum);
        });
        // 按尺码分组 获得表头
        List<String> sizeList = yieldDayList.stream().map(YieldDayViewDto::getMeasures).distinct().toList();

        // 一列的合计
        Map<String, Integer> totalMap = new HashMap<>();

        JSONArray dataSource = new JSONArray();
        yieldMap.forEach((key, list) -> {
            YieldDayViewDto model = list.get(0);
            JSONObject jb = new JSONObject();
            jb.put("id", UUID.randomUUID());
            jb.put("line", model.getLineName());
            jb.put("dateTime", model.getDayDate().format(DateTimeFormatter.ofPattern("M月d日")));
            // 一行的合计
            int sum = 0;
            for (String size : sizeList) {
                if (sizeToDayNumMap.containsKey(key + size)) {
                    // 该尺码产量
                    int num = sizeToDayNumMap.get(key + size);
                    // 列合计
                    totalMap.put(size, num + totalMap.getOrDefault(size, 0));
                    // 行合计
                    sum += num;
                    jb.put(size, num);
                } else {
                    jb.put(size, "");
                }
            }
            jb.put("total", sum);
            dataSource.add(jb);
        });
        // 计算合计
        JSONObject size_cellConfig = new JSONObject();
        size_cellConfig.put("rowSpan", 1);
        size_cellConfig.put("colSpan", 2);
        JSONObject dataTime_cellConfig = new JSONObject();
        dataTime_cellConfig.put("rowSpan", 1);
        dataTime_cellConfig.put("colSpan", 0);

        JSONObject totalJb = new JSONObject();
        totalJb.put("id", UUID.randomUUID());
        totalJb.put("line", "合计");
        totalJb.put("line_cellConfig", size_cellConfig);
        totalJb.put("dateTime_cellConfig", dataTime_cellConfig);
        totalJb.put("dataTime", "");
        for (String size : sizeList) {
            totalJb.put(size, totalMap.get(size));
        }
        totalJb.put("total", totalMap.values().stream().mapToInt(Integer::intValue).sum());
        dataSource.add(totalJb);
        return dataSource;
    }

    /**
     * @Description: 季度订单生产进度表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Override
    public JSONArray quarterOrderProductionScheduleReport(ReportCommonQueryVo vo) {
        List<ModelViewDto> modelList = modelClient.queryAllModelList(ModelQueryDto.builder()
                .quarterDictionaryDetailCodeList(vo.getQuarterDictionaryDetailCodeList()).brandIdList(vo.getBrandIdList()).build());
        if (CollUtil.isEmpty(modelList)) {
            return null;
        }
        // 数据
        List<QuarterOrderProductionScheduleReportGetVo> list = getQuarterOrderProductionScheduleReportTop(modelList);
        if (CollUtil.isEmpty(list)) {
            return null;
        }
        // 渲染报表
        JSONArray jsonArray = initQuarterOrderProductionScheduleReport(list);
        return jsonArray;
    }

    /**
     * 季度订单生产进度表 app特殊处理
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject appQuarterOrderProductionScheduleReport(ReportCommonQueryVo vo) {

        String quarterCode = vo.getQuarterDictionaryDetailCodeList().get(0);
        //缓存
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + "SummaryReportServiceImpl.appQuarterOrderProductionScheduleReport" + ":" + quarterCode + "-" + vo.getBrandName();
        boolean existsObject = RedisUtils.isExistsObject(redisKey);
        if (existsObject) {
            return RedisUtils.getCacheObject(redisKey);
        }


        List<ModelViewDto> modelList = modelClient.queryAllModelList(ModelQueryDto.builder().quarterDictionaryDetailCode(quarterCode).eqBrandName(vo.getBrandName()).build());
        if (CollUtil.isEmpty(modelList)) {
            return null;
        }
        // 数据
        List<QuarterOrderProductionScheduleReportGetVo> list = getQuarterOrderProductionScheduleReportTop(modelList);
        if (CollUtil.isEmpty(list)) {
            return null;
        }
        // app渲染报表
        JSONObject jsonObject = appInitQuarterOrderProductionScheduleReport(list);

        RedisUtils.setCacheObject(redisKey, jsonObject);
        //设置缓存过期时间 设置6个小时
        RedisUtils.expire(redisKey, 1000L * 60L * 60L * 6L);

        return jsonObject;
    }

    @Override
    public void exportDayReportList(ReportCommonQueryVo vo, HttpServletResponse response) {

        List<LineFinishByDayReportGetVo> lineFinishByDayReportTop = getLineFinishByDayReportTop(vo);

        List<LineFinishByDayReportExportVo> exporotList = new ArrayList<>();
        for (LineFinishByDayReportGetVo lineFinishByDayReportGetVo : lineFinishByDayReportTop) {
            LineFinishByDayReportExportVo exportVo = new LineFinishByDayReportExportVo();
            BeanUtils.copyProperties(lineFinishByDayReportGetVo, exportVo);
            exporotList.add(exportVo);
        }

        // 合计列
        LineFinishByDayReportExportVo totalVo = new LineFinishByDayReportExportVo();
        totalVo.setLineName("合计");
        totalVo.setSupposedPeopleNum(lineFinishByDayReportTop.stream().filter(s -> s.getSupposedPeopleNum() != null)
                .mapToInt(LineFinishByDayReportGetVo::getSupposedPeopleNum).sum());
        totalVo.setAttendancePeopleNum(lineFinishByDayReportTop.stream().filter(s -> s.getAttendancePeopleNum() != null)
                .mapToInt(LineFinishByDayReportGetVo::getAttendancePeopleNum).sum());
        totalVo.setEfficiencyPeopleNum(lineFinishByDayReportTop.stream().filter(s -> s.getEfficiencyPeopleNum() != null)
                .mapToInt(LineFinishByDayReportGetVo::getEfficiencyPeopleNum).sum());
        totalVo.setWorkTimeSAH(lineFinishByDayReportTop.stream().filter(s -> s.getWorkTimeSAH() != null)
                .mapToInt(LineFinishByDayReportGetVo::getWorkTimeSAH).sum());
        totalVo.setPlanEfficiency(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getPlanEfficiency)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setPlanYield(lineFinishByDayReportTop.stream().filter(s -> s.getPlanYield() != null)
                .mapToInt(LineFinishByDayReportGetVo::getPlanYield).sum());
        totalVo.setRealityEfficiency(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getRealityEfficiency)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setRealityYield(lineFinishByDayReportTop.stream().filter(s -> s.getRealityYield() != null)
                .mapToInt(LineFinishByDayReportGetVo::getRealityYield).sum());
        totalVo.setYieldDifference(lineFinishByDayReportTop.stream().filter(s -> s.getYieldDifference() != null)
                .mapToInt(LineFinishByDayReportGetVo::getYieldDifference).sum());
        totalVo.setYieldByUnit(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getYieldByUnit)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setPrice(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getPrice)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setTotalYieldPrice(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getTotalYieldPrice)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setAvgWage(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getAvgWage)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setFinishRate(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getFinishRate)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setPlanNum(lineFinishByDayReportTop.stream().filter(s -> s.getPlanNum() != null)
                .mapToInt(LineFinishByDayReportGetVo::getPlanNum).sum());
        totalVo.setPlanDifference(lineFinishByDayReportTop.stream().filter(s -> s.getPlanDifference() != null)
                .mapToInt(LineFinishByDayReportGetVo::getPlanDifference).sum());
        totalVo.setPersonalYieldPrice(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getPersonalYieldPrice)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setWip(lineFinishByDayReportTop.stream().filter(s -> s.getWip() != null)
                .mapToInt(LineFinishByDayReportGetVo::getWip).sum());
        totalVo.setWipDays(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getWipDays)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setAvgWageTotal(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getAvgWageTotal)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setReworkRate(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getReworkRate)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setFinishRateScore(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getFinishRateScore)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setEfficiencyScore(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getEfficiencyScore)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setQualityScore(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getQualityScore)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        totalVo.setAttendanceRate(lineFinishByDayReportTop.stream().map(LineFinishByDayReportGetVo::getAttendanceRate)
                .filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add));
        exporotList.add(totalVo);
        ExcelUtil.exportExcel(exporotList, vo.getDate() + "日产量导出", LineFinishByDayReportExportVo.class, response);

    }


    /**
     * @Description: 车间月产值报表课室组别筛选条件
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Override
    public JSONArray classRoomProductionSearch() {
        List<String> allLineIdList = ClassRoom.getAllLineId();
        List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(allLineIdList).build());
        lineList = lineList.stream().sorted(Comparator.comparing(HangerLineViewDto::getLineName)).collect(Collectors.toList());

        JSONArray one = new JSONArray();
        for (ClassRoom classRoom : ClassRoom.values()) {
            JSONObject classJb = new JSONObject();
            classJb.put("classRoom", classRoom.getName());
            classJb.put("classCode", classRoom.getCode());
            one.add(classJb);

            JSONArray two = new JSONArray();
            List<HangerLineViewDto> thisLine = lineList.stream().filter(item -> classRoom.getLineIdList().contains(item.getId())).toList();
            for (HangerLineViewDto line : thisLine) {
                JSONObject lineJb = new JSONObject();
                lineJb.put("lineId", line.getId());
                lineJb.put("lineName", line.getLineName());
                two.add(lineJb);
            }
            classJb.put("list", two);
        }
        return one;
    }

    /**
     * 通过课室代码获取的对应的产线列表
     *
     * @param vo vo
     * @return {@link JSONArray }
     */
    @Override
    public JSONArray queryLineByClassRoom(ReportCommonQueryVo vo) {
        if (CollUtil.isEmpty(vo.getClassRoomCodeList())) {
            throw new CheckedException("课室代码列表不能为空");
        }
        JSONArray returnArray = new JSONArray();
        List<String> lineIdListByCodeList = ClassRoom.getLineIdListByCodeList(vo.getClassRoomCodeList());
        if (CollUtil.isEmpty(lineIdListByCodeList)) {
            return null;
        }
        List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(lineIdListByCodeList).build());
        if (CollUtil.isNotEmpty(lineList)) {
            for (HangerLineViewDto hangerLineViewDto : lineList) {
                JSONObject tmpObj = new JSONObject();
                tmpObj.put("lineId", hangerLineViewDto.getId());
                tmpObj.put("lineName", hangerLineViewDto.getLineName());
                returnArray.add(tmpObj);
            }
        }
        return returnArray;
    }

    /**
     * 通过课室代码获取的对应的部门列表
     *
     * @param vo vo
     * @return {@link JSONArray }
     */
    @Override
    public JSONArray queryDeptByClassRoom(ReportCommonQueryVo vo) {
        if (CollUtil.isEmpty(vo.getClassRoomCodeList())) {
            throw new CheckedException("课室代码列表不能为空");
        }
        JSONArray returnArray = new JSONArray();
        List<String> lineIdListByCodeList = ClassRoom.getLineIdListByCodeList(vo.getClassRoomCodeList());
        if (CollUtil.isEmpty(lineIdListByCodeList)) {
            return null;
        }

        Map<String, List<AccountDeptViewDto>> accountDeptMap = new HashMap<>();
        List<AccountDeptViewDto> accountDeptViewDtoList = accountDeptClient.getAll(AccountDeptQueryDto.builder().build());
        if (CollUtil.isNotEmpty(accountDeptViewDtoList)) {
            accountDeptMap = accountDeptViewDtoList.stream().collect(Collectors.groupingBy(AccountDeptViewDto::getId));
        }

        List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(lineIdListByCodeList).build());
        if (CollUtil.isNotEmpty(lineList)) {
            for (HangerLineViewDto hangerLineViewDto : lineList.stream().sorted(Comparator.comparing(HangerLineViewDto::getLineCode)).toList()) {

                if (StrUtil.isNotBlank(hangerLineViewDto.getDeptId())) {
                    String[] split = hangerLineViewDto.getDeptId().split(",");
                    for (String deptId : split) {
                        if (accountDeptMap.containsKey(deptId)) {
                            JSONObject tmpObj = new JSONObject();
                            tmpObj.put("deptId", deptId);
                            tmpObj.put("deptName", accountDeptMap.get(deptId).get(0).getName());
                            returnArray.add(tmpObj);
                        }
                    }
                }
            }
        }
        return returnArray;
    }

    @Override
    public ObjectNode modelAchievingRateReport(ReportCommonQueryVo vo) {
        if (CollUtil.isEmpty(vo.getWeeksDateList())) {
            throw new ServiceException("请选择日期区间");
        }
        RateReportParamMap result = getRateReportParamMap(vo);
        if (result == null) {
            return null;
        }

        //合计
        int totalOrder = 0;
        int plannedDailySum = 0;
        int weeklyTarget = 0;
        int weeklyProduction = 0;
        int weeklyUnderproduction = 0;
        int cumulativeTargetNumber = 0;
        int cumulativeOutput = 0;
        int cumulativeUnderproduction = 0;
        BigDecimal reducedTotal = BigDecimal.ZERO;

        //计划日产量和计划目标量
        for (Map.Entry<String, List<YieldDayViewDto>> yieldDayListEntry : result.yieldDayModelIdMap().entrySet()) {
            ObjectNode nodes = JsonUtils.createJson();
            List<YieldDayViewDto> yieldDayvalue = yieldDayListEntry.getValue();
            String modelkey = yieldDayListEntry.getKey();
            if (result.modelViewDtoMap().containsKey(modelkey)) {
                ModelViewDto modelViewDto = result.modelViewDtoMap().get(modelkey);
                nodes.put("modelCode", modelViewDto.getModelCode());
                nodes.put("quarterDictionaryDetailCode", modelViewDto.getQuarterDictionaryDetailName());
                nodes.put("styleClassifyName", modelViewDto.getStyleClassifyName());
            } else {
                continue;
            }
            long orderNum = getOrderNum(result, nodes, modelkey);
            int todayPlanneed = getTodayPlanneed(result, nodes, modelkey);

            //周计划目标量
            int plannedTargetQuantity = getPlannedTargetQuantity(result, modelkey);

            //上线天数
            int onlineDays = 0;
            Map<String, List<YieldDayViewDto>> linecollectMap = new HashMap<>();
            //然后将产线分组计算上线日期
            if (result.modelyieldDay().containsKey(modelkey)) {
                linecollectMap = result.modelyieldDay().get(modelkey).stream().collect(Collectors.groupingBy(YieldDayViewDto::getLineName));
            }
            //累计订单产量
            int orderOutPut = 0;
            if (CollUtil.isNotEmpty(linecollectMap)) {
                for (Map.Entry<String, List<YieldDayViewDto>> linecollectEntry : linecollectMap.entrySet()) {
                    //开始时间和结束时间的天差
                    List<YieldDayViewDto> linecollectEntryValue = linecollectEntry.getValue();
                    LocalDate minDate = null;
                    LocalDate maxDate = null;
                    if (CollUtil.isNotEmpty(linecollectEntryValue)) {
                        minDate = linecollectEntryValue.stream().map(YieldDayViewDto::getDayDate).distinct()
                                .min(LocalDate::compareTo).orElse(null);
                        maxDate = linecollectEntryValue.stream().map(YieldDayViewDto::getDayDate).distinct()
                                .max(LocalDate::compareTo).orElse(null);

                        //订单的累计产量
                        int OrderTotalsum = linecollectEntryValue.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
                        orderOutPut += OrderTotalsum;
                    }

                    onlineDays = getOnlineDays(onlineDays, minDate, maxDate);
                }
            }

            //生产班组
            List<String> lineNameOutPut = new ArrayList<>();
            //本周实际产量
            int actualOutput = getActualOutput(yieldDayvalue, lineNameOutPut);

            //周欠产量
            int underProduction = actualOutput - plannedTargetQuantity;
            int OderGoalsum = 0;
            if (result.KanbanModelTotalMap().containsKey(modelkey)) {
                //订单累计计划目标量
                OderGoalsum = result.KanbanModelTotalMap().get(modelkey).stream()
                        .mapToInt(KanbanMaintainDetailViewDto::getDailyTargetQuantity).reduce(Integer::sum).orElse(0);
            }
            //累计欠产量
            int totalUnderProduction = orderOutPut - OderGoalsum;

            //折合天数
            BigDecimal convertInto = BigDecimal.ZERO;
            if (totalUnderProduction > 0 && OderGoalsum > 0) {
                convertInto = new BigDecimal(totalUnderProduction).divide(new BigDecimal(OderGoalsum), 2, RoundingMode.HALF_UP);
            }

            //开始数据填充
            nodes.put("onlineDays", onlineDays);
            setLineNameOutPut(nodes, lineNameOutPut);
            nodes.put("plannedTargetQuantity", plannedTargetQuantity);
            nodes.put("actualOutput", actualOutput);
            nodes.put("underProduction", underProduction);
            nodes.put("OderGoalsum", OderGoalsum);
            nodes.put("orderOutPut", orderOutPut);
            nodes.put("totalUnderProduction", totalUnderProduction);
            nodes.put("convertInto", convertInto);
            result.resultJa().add(nodes);

            totalOrder += (int) orderNum;
            plannedDailySum += todayPlanneed;
            weeklyTarget += plannedTargetQuantity;
            weeklyProduction += actualOutput;
            weeklyUnderproduction += underProduction;
            cumulativeTargetNumber += OderGoalsum;
            cumulativeOutput += orderOutPut;
            cumulativeUnderproduction += totalUnderProduction;
            reducedTotal = reducedTotal.add(convertInto);
        }
        //合计
        ObjectNode amount = JsonUtils.createJson();
        ObjectNode colSpan = JsonUtils.createJson();
        ObjectNode colSpan1 = JsonUtils.createJson();
        colSpan.put("colSpan", 3);
        colSpan1.put("colSpan", 0);

        amount.put("quarterDictionaryDetailCode", "合计");
        amount.putPOJO("quarterDictionaryDetailCode_cellConfig", colSpan);
        amount.put("modelCode", 1);
        amount.putPOJO("modelCode_cellConfig", colSpan1);
        amount.put("styleClassifyName", 1);
        amount.putPOJO("styleClassifyName_cellConfig", colSpan1);
        amount.put("orderNum", totalOrder);
        amount.put("planneedNum", plannedDailySum);
        amount.put("plannedTargetQuantity", weeklyTarget);
        amount.put("actualOutput", weeklyProduction);
        amount.put("underProduction", weeklyUnderproduction);
        amount.put("OderGoalsum", cumulativeTargetNumber);
        amount.put("orderOutPut", cumulativeOutput);
        amount.put("totalUnderProduction", cumulativeUnderproduction);
        amount.put("convertInto", reducedTotal);

        ObjectNode jsonNodes = JsonUtils.createJson();

        jsonNodes.putPOJO("data", result.resultJa());
        jsonNodes.putPOJO("footerTotal", amount);
        return jsonNodes;
    }

    private BigDecimal getConvertInto(Integer standTime) {
        BigDecimal convertInto = BigDecimal.ZERO;
        if (standTime != null && standTime > 0) {
            convertInto = new BigDecimal(10).divide(new BigDecimal(standTime), 2, RoundingMode.HALF_UP);
        }
        return convertInto;
    }

    private void setLineNameOutPut(ObjectNode nodes, List<String> lineNameOutPut) {
        if (CollUtil.isNotEmpty(lineNameOutPut)) {
            nodes.put("lineNameOutPut", lineNameOutPut.stream().collect(Collectors.joining("/")));
        } else {
            nodes.put("lineNameOutPut", "");
        }
    }

    private int getOnlineDays(int onlineDays, LocalDate minDate, LocalDate maxDate) {
        if (minDate != null && maxDate != null) {
            long equation = ChronoUnit.DAYS.between(minDate, maxDate);
            int daysDifference = (int) equation + 1;
            onlineDays += daysDifference;
        }
        return onlineDays;
    }

    private long getOrderNum(RateReportParamMap result, ObjectNode nodes, String modelkey) {
        long orderNum = 0L;
        if (result.orderDetailsMap().containsKey(modelkey)) {
            orderNum = result.orderDetailsMap().get(modelkey).stream()
                    .filter(s -> s.getNumber() != null)
                    .mapToLong(OrderDetailsViewDto::getNumber)
                    .sum();
            nodes.put("orderNum", orderNum);
        } else {
            nodes.put("orderNum", "0");
        }
        return orderNum;
    }

    private int getActualOutput(List<YieldDayViewDto> yieldDayvalue, List<String> lineNameOutPut) {
        int actualOutput = 0;
        if (CollUtil.isNotEmpty(yieldDayvalue)) {
            Map<String, List<YieldDayViewDto>> lineNamecollect = yieldDayvalue.stream()
                    .filter(i -> !(i.getLineName().contains("AT19") || i.getLineName().contains("AT20")))
                    .collect(Collectors.groupingBy(YieldDayViewDto::getLineName));
            if (CollUtil.isNotEmpty(lineNamecollect)) {
                for (Map.Entry<String, List<YieldDayViewDto>> lineListEntry : lineNamecollect.entrySet()) {
                    List<YieldDayViewDto> linevalue = lineListEntry.getValue();
                    int lineNameOutPutsum = linevalue.stream().mapToInt(YieldDayViewDto::getDayNum).reduce(Integer::sum).orElse(0);
                    lineNameOutPut.add(lineListEntry.getKey());
                    //本周计划实际完成数量
                    actualOutput += lineNameOutPutsum;
                }
            }
        }
        return actualOutput;
    }

    private int getPlannedTargetQuantity(RateReportParamMap result, String modelkey) {
        int plannedTargetQuantity = 0;

        Map<String, List<KanbanMaintainDetailViewDto>> lineIdMap = new HashMap<>();
        if (result.kanbanModelMap().containsKey(modelkey)) {
            List<KanbanMaintainDetailViewDto> maintainDetailViewDtos = result.kanbanModelMap().get(modelkey);
            if (CollUtil.isNotEmpty(maintainDetailViewDtos)) {
                lineIdMap = maintainDetailViewDtos.stream().filter(i -> !(i.getLineName().contains("AT19") || i.getLineName().contains("AT20")))
                        .collect(Collectors.groupingBy(KanbanMaintainDetailViewDto::getLineId));
            }
        }

        if (CollUtil.isNotEmpty(lineIdMap)) {
            for (Map.Entry<String, List<KanbanMaintainDetailViewDto>> listEntry : lineIdMap.entrySet()) {
                List<KanbanMaintainDetailViewDto> kanbanlineValue = listEntry.getValue();
                //周计划数
                int plannedsum = kanbanlineValue.stream().map(KanbanMaintainDetailViewDto::getDailyTargetQuantity)
                        .filter(Objects::nonNull).reduce(Integer::sum).orElse(0);
                plannedTargetQuantity += plannedsum;
            }
        }
        return plannedTargetQuantity;
    }

    private int getTodayPlanneed(RateReportParamMap result, ObjectNode nodes, String modelkey) {
        int todayPlanneed = 0;
        if (CollUtil.isNotEmpty(result.todayKanbanMap()) && result.todayKanbanMap().containsKey(modelkey)) {
            List<KanbanMaintainDetailViewDto> maintainDetailViewDtos = result.todayKanbanMap().get(modelkey);
            if (CollUtil.isNotEmpty(maintainDetailViewDtos)) {
                //当天的目标产量
                todayPlanneed = maintainDetailViewDtos.stream().mapToInt(KanbanMaintainDetailViewDto::getDailyTargetQuantity).reduce(Integer::sum).orElse(0);
                nodes.put("planneedNum", todayPlanneed);
            }

        } else {
            nodes.put("planneedNum", todayPlanneed);
        }
        return todayPlanneed;
    }

    private RateReportParamMap getRateReportParamMap(ReportCommonQueryVo vo) {
        //拆分开始时间致结束时间
        List<String> weekDateList = vo.getWeeksDateList();
        List<String> weekSection = stream(weekDateList.get(2).split(",")).toList();
        LocalDate startDateTime = LocalDateTimeUtil.parseDate(weekSection.get(0));
        LocalDate endDateTime = LocalDateTimeUtil.parseDate(weekSection.get(1));

        //查询款式信息
        List<YieldDayViewDto> yieldDayViewDtoList = yieldDayClient.queryList(YieldDayQueryDto.builder()
                .modelCode(vo.getModelCode()).processLibCode(DefaultProcess.GROUP_CHECK.getCode()).lineId(vo.getLineId())
                .startDayDate(startDateTime).endDayDate(endDateTime).build());
        if (CollUtil.isEmpty(yieldDayViewDtoList)) {
            return null;
        }

        JSONArray resultJa = new JSONArray();
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        Map<String, List<OrderDetailsViewDto>> orderDetailsMap = new HashMap<>();
        List<String> modelIdList = yieldDayViewDtoList.stream().map(YieldDayViewDto::getModelId).distinct().toList();
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<ModelViewDto> modelViewDtoList = modelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelViewDtoList)) {
                //将款式信息进行分组
                modelViewDtoMap = modelViewDtoList.stream()
                        .collect(Collectors.toMap(ModelViewDto::getModelId, Function.identity()));
            }

            //订单数量
            List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsClient
                    .queryList(OrderDetailsQueryDto.builder().styleIdList(modelIdList).build());

            if (CollUtil.isNotEmpty(orderDetailsViewDtos)) {
                orderDetailsMap = orderDetailsViewDtos.stream()
                        .collect(Collectors.groupingBy(OrderDetailsViewDto::getStyleId));
            }
        }

        //报工数据按照款式id进行分组
        Map<String, List<YieldDayViewDto>> yieldDayModelIdMap = yieldDayViewDtoList.stream()
                .collect(Collectors.groupingBy(YieldDayViewDto::getModelId));

        //根据款式id查询看板维护计划目标量
        List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtos = kanbanMaintainDetailClient
                .queryList(KanbanMaintainDetailQueryDto.builder().modelIdList(modelIdList).build());

        Map<String, List<KanbanMaintainDetailViewDto>> kanbanModelMap = new HashMap<>();
        Map<String, List<KanbanMaintainDetailViewDto>> KanbanModelTotalMap = new HashMap<>();
        Map<String, List<KanbanMaintainDetailViewDto>> todayKanbanMap = new HashMap<>();
        if (CollUtil.isNotEmpty(kanbanMaintainDetailViewDtos)) {
            //找出查询时间段的计划目标量
            List<KanbanMaintainDetailViewDto> kanbantimeDate = kanbanMaintainDetailViewDtos.stream()
                    .filter(dto -> (dto.getMaintainDate().isAfter(startDateTime) || dto.getMaintainDate().isEqual(startDateTime))
                            && (dto.getMaintainDate().isBefore(endDateTime) || dto.getMaintainDate().isEqual(endDateTime))).toList();

            if (CollUtil.isNotEmpty(kanbantimeDate)) {
                //以周维度进行看板数据分组
                kanbanModelMap = kanbantimeDate.stream()
                        .collect(Collectors.groupingBy(KanbanMaintainDetailViewDto::getModelId));
            }

            //以订单维护进行看板数据分组
            KanbanModelTotalMap = kanbanMaintainDetailViewDtos.stream()
                    .collect(Collectors.groupingBy(KanbanMaintainDetailViewDto::getModelId));

            //找出当天的计划目的产量
            List<KanbanMaintainDetailViewDto> todayKanbanList = kanbanMaintainDetailViewDtos.stream().filter(i -> i.getMaintainDate().isEqual(LocalDate.now())).toList();
            if (CollUtil.isNotEmpty(todayKanbanList)) {
                todayKanbanMap = todayKanbanList.stream().collect(Collectors.groupingBy(KanbanMaintainDetailViewDto::getModelId));
            }

        }

        //再查询以订单维度的报工数据
        Map<String, List<YieldDayViewDto>> modelyieldDay = new HashMap<>();
        List<YieldDayViewDto> yieldDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder()
                .isDateSearch(Boolean.FALSE).modelIdList(modelIdList).processLibCode(DefaultProcess.GROUP_CHECK.getCode()).build());
        if (CollUtil.isNotEmpty(yieldDayViewDtos)) {
            modelyieldDay = yieldDayViewDtos.stream()
                    .collect(Collectors.groupingBy(YieldDayViewDto::getModelId));
        }
        return new RateReportParamMap(resultJa, modelViewDtoMap, orderDetailsMap, yieldDayModelIdMap, kanbanModelMap, KanbanModelTotalMap, todayKanbanMap, modelyieldDay);
    }

    private record RateReportParamMap(JSONArray resultJa, Map<String, ModelViewDto> modelViewDtoMap,
                                      Map<String, List<OrderDetailsViewDto>> orderDetailsMap,
                                      Map<String, List<YieldDayViewDto>> yieldDayModelIdMap,
                                      Map<String, List<KanbanMaintainDetailViewDto>> kanbanModelMap,
                                      Map<String, List<KanbanMaintainDetailViewDto>> KanbanModelTotalMap,
                                      Map<String, List<KanbanMaintainDetailViewDto>> todayKanbanMap,
                                      Map<String, List<YieldDayViewDto>> modelyieldDay) {
    }

    /**
     * @Description: 车间月产值报表
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Override
    public JSONArray classRoomProductionReport(ReportCommonQueryVo vo) {
        YieldDayQueryDto queryDto = initQueryParam(vo);
        // 计算数据
        List<ClassRoomProductionReportGetVo> list = getClassRoomProduction(queryDto);
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("无数据");
        }
        // 组装报表数据
        return initClassRoomProductionReport(list);
    }

    private JSONArray initClassRoomProductionReport(List<ClassRoomProductionReportGetVo> list) {
        JSONArray resultJa = new JSONArray();
        // 组装表头
        initClassRoomProductionHeader(resultJa);
        // 排序
//        list.sort(Comparator.comparing(ClassRoomProductionReportGetVo::getClassRoom).thenComparing(ClassRoomProductionReportGetVo::getLineName));
        List<String> sortLineNameList = list.stream().sorted(Comparator.comparing(ClassRoomProductionReportGetVo::getLineSort)).map(ClassRoomProductionReportGetVo::getLineName).distinct().toList();
        // 组装数据
        Map<String, List<ClassRoomProductionReportGetVo>> groupByLineMap = list.stream()
                .collect(Collectors.groupingBy(ClassRoomProductionReportGetVo::getLineName));
        // 合计数据
        int workDaySum = 0;
        int supposedPeopleNumSum = 0;
        int attendancePeopleNumSum = 0;
        int efficiencyPeopleNumSum = 0;
        int workTimeSum = 0;
        int totalWorkTimeSum = 0;
        int dayPlanYieldSum = 0;
        int dayRealityYieldSum = 0;
        BigDecimal dayFinishRateSum = BigDecimal.ZERO;
        BigDecimal dayYieldTimeSAHSum = BigDecimal.ZERO;
        BigDecimal dayRealityEfficiencySum = BigDecimal.ZERO;
        int monthPlanYieldSum = 0;
        int monthRealityYieldSum = 0;
        BigDecimal monthFinishRateSum = BigDecimal.ZERO;
        int monthYieldTimeSAHSum = 0;
        BigDecimal monthRealityEfficiencySum = BigDecimal.ZERO;
        int allotmentQuantitySum = 0;
        int totalRealityYieldSum = 0;
        int dayDeliverySum = 0;
        int totalDeliverySum = 0;
        int wipSum = 0;
        BigDecimal wipDayNumSum = BigDecimal.ZERO;

        // 达成率除数
        int finishDiv = 0;
        int efficiencyDiv = 0;
        if (CollUtil.isNotEmpty(sortLineNameList)) {
            for (String lineName : sortLineNameList) {
                if (CollUtil.isNotEmpty(groupByLineMap) && groupByLineMap.containsKey(lineName)) {
                    List<ClassRoomProductionReportGetVo> voList = groupByLineMap.get(lineName);
//                List<ClassRoomProductionReportGetVo> voList = groupByLineMap.get(key);
                    ClassRoomProductionReportGetVo classRoomProductionReportGetVo = voList.get(0);
                    // 按月的维度  只取其中一个就行
                    monthFinishRateSum = monthFinishRateSum.add(classRoomProductionReportGetVo.getMonthFinishRate());
                    monthYieldTimeSAHSum += classRoomProductionReportGetVo.getMonthYieldTimeSAH();
                    monthRealityEfficiencySum = monthRealityEfficiencySum.add(classRoomProductionReportGetVo.getMonthRealityEfficiency());
                    for (int i = 0; i < voList.size(); i++) {
                        ClassRoomProductionReportGetVo vo = voList.get(i);
                        JSONArray jsonArray = new JSONArray();
                        jsonArray.add(initJb(vo.getClassRoom()));
                        jsonArray.add(initJb(vo.getLineName()));
                        jsonArray.add(initJb(vo.getModelCode()));

                        jsonArray.add(initJb(vo.getWorkDay()));
                        if (i == 0) {
                            jsonArray.add(initJb(vo.getSupposedPeopleNum(), null, voList.size()));
                            jsonArray.add(initJb(vo.getAttendancePeopleNum(), null, voList.size()));
                            jsonArray.add(initJb(vo.getEfficiencyPeopleNum(), null, voList.size()));
                            jsonArray.add(initJb(vo.getWorkTime(), null, voList.size()));
                            jsonArray.add(initJb(vo.getTotalWorkTime(), null, voList.size()));
                        }

                        jsonArray.add(initJb(vo.getDayPlanYield()));
                        jsonArray.add(initJb(vo.getDayRealityYield()));
                        jsonArray.add(initJb(vo.getDayFinishRate() + "%"));
                        jsonArray.add(initJb(vo.getProductSah()));
                        jsonArray.add(initJb(vo.getDayRealityEfficiency() + "%"));
                        jsonArray.add(initJb(vo.getMonthPlanYield()));
                        jsonArray.add(initJb(vo.getMonthRealityYield()));
                        if (i == 0) {
                            jsonArray.add(initJb(vo.getMonthFinishRate() + "%", null, voList.size()));
                            jsonArray.add(initJb(vo.getMonthYieldTimeSAH(), null, voList.size()));
                            jsonArray.add(initJb(vo.getMonthRealityEfficiency() + "%", null, voList.size()));
                        }
                        jsonArray.add(initJb(vo.getAllotmentQuantity()));
                        jsonArray.add(initJb(vo.getTotalRealityYield()));
                        jsonArray.add(initJb(vo.getDayDelivery()));
                        jsonArray.add(initJb(vo.getTotalDelivery()));
                        jsonArray.add(initJb(vo.getWip()));
                        jsonArray.add(initJb(vo.getWipDayNum()));
                        resultJa.add(jsonArray);

                        workDaySum += vo.getWorkDay();
                        supposedPeopleNumSum += vo.getSupposedPeopleNum();
                        attendancePeopleNumSum += vo.getAttendancePeopleNum();
                        efficiencyPeopleNumSum += vo.getEfficiencyPeopleNum();
                        workTimeSum += vo.getWorkTime();
                        totalWorkTimeSum += vo.getTotalWorkTime();
                        dayPlanYieldSum += vo.getDayPlanYield();
                        dayRealityYieldSum += vo.getDayRealityYield();
                        dayFinishRateSum = dayFinishRateSum.add(vo.getDayFinishRate());
                        dayYieldTimeSAHSum = dayYieldTimeSAHSum.add(vo.getProductSah());
                        dayRealityEfficiencySum = dayRealityEfficiencySum.add(vo.getDayRealityEfficiency());
                        monthPlanYieldSum += vo.getMonthPlanYield();
                        monthRealityYieldSum += vo.getMonthRealityYield();
                        allotmentQuantitySum += vo.getAllotmentQuantity();
                        totalRealityYieldSum += vo.getTotalRealityYield();
                        dayDeliverySum += vo.getDayDelivery();
                        totalDeliverySum += vo.getTotalDelivery();
                        wipSum += vo.getWip();
                        wipDayNumSum = wipDayNumSum.add(vo.getWipDayNum());

                        // 除数
                        if (vo.getDayFinishRate().compareTo(BigDecimal.ZERO) > 0) {
                            finishDiv++;
                        }
                        if (vo.getDayRealityEfficiency().compareTo(BigDecimal.ZERO) > 0) {
                            efficiencyDiv++;
                        }
                    }
                }
            }
        }
//        for (String key : groupByLineMap.keySet()) {
//            List<ClassRoomProductionReportGetVo> voList = groupByLineMap.get(key);
//            ClassRoomProductionReportGetVo classRoomProductionReportGetVo = voList.get(0);
//            // 按月的维度  只取其中一个就行
//            monthFinishRateSum = monthFinishRateSum.add(classRoomProductionReportGetVo.getMonthFinishRate());
//            monthYieldTimeSAHSum += classRoomProductionReportGetVo.getMonthYieldTimeSAH();
//            monthRealityEfficiencySum = monthRealityEfficiencySum.add(classRoomProductionReportGetVo.getMonthRealityEfficiency());
//            for (int i = 0; i < voList.size(); i++) {
//                ClassRoomProductionReportGetVo vo = voList.get(i);
//                JSONArray jsonArray = new JSONArray();
//                jsonArray.add(initJb(vo.getClassRoom()));
//                jsonArray.add(initJb(vo.getLineName()));
//                jsonArray.add(initJb(vo.getModelCode()));
//
//                jsonArray.add(initJb(vo.getWorkDay()));
//                if (i == 0) {
//                    jsonArray.add(initJb(vo.getSupposedPeopleNum(), null, voList.size()));
//                    jsonArray.add(initJb(vo.getAttendancePeopleNum(), null, voList.size()));
//                    jsonArray.add(initJb(vo.getEfficiencyPeopleNum(), null, voList.size()));
//                    jsonArray.add(initJb(vo.getWorkTime(), null, voList.size()));
//                    jsonArray.add(initJb(vo.getTotalWorkTime(), null, voList.size()));
//                }
//
//                jsonArray.add(initJb(vo.getDayPlanYield()));
//                jsonArray.add(initJb(vo.getDayRealityYield()));
//                jsonArray.add(initJb(vo.getDayFinishRate() + "%"));
//                jsonArray.add(initJb(vo.getDayYieldTimeSAH()));
//                jsonArray.add(initJb(vo.getDayRealityEfficiency() + "%"));
//                jsonArray.add(initJb(vo.getMonthPlanYield()));
//                jsonArray.add(initJb(vo.getMonthRealityYield()));
//                if (i == 0) {
//                    jsonArray.add(initJb(vo.getMonthFinishRate() + "%", null, voList.size()));
//                    jsonArray.add(initJb(vo.getMonthYieldTimeSAH(), null, voList.size()));
//                    jsonArray.add(initJb(vo.getMonthRealityEfficiency() + "%", null, voList.size()));
//                }
//                jsonArray.add(initJb(vo.getAllotmentQuantity()));
//                jsonArray.add(initJb(vo.getTotalRealityYield()));
//                jsonArray.add(initJb(vo.getDayDelivery()));
//                jsonArray.add(initJb(vo.getTotalDelivery()));
//                jsonArray.add(initJb(vo.getWip()));
//                jsonArray.add(initJb(vo.getWipDayNum()));
//                resultJa.add(jsonArray);
//
//                workDaySum += vo.getWorkDay();
//                supposedPeopleNumSum += vo.getSupposedPeopleNum();
//                attendancePeopleNumSum += vo.getAttendancePeopleNum();
//                efficiencyPeopleNumSum += vo.getEfficiencyPeopleNum();
//                workTimeSum += vo.getWorkTime();
//                totalWorkTimeSum += vo.getTotalWorkTime();
//                dayPlanYieldSum += vo.getDayPlanYield();
//                dayRealityYieldSum += vo.getDayRealityYield();
//                dayFinishRateSum = dayFinishRateSum.add(vo.getDayFinishRate());
//                dayYieldTimeSAHSum += vo.getDayYieldTimeSAH();
//                dayRealityEfficiencySum = dayRealityEfficiencySum.add(vo.getDayRealityEfficiency());
//                monthPlanYieldSum += vo.getMonthPlanYield();
//                monthRealityYieldSum += vo.getMonthRealityYield();
//                allotmentQuantitySum += vo.getAllotmentQuantity();
//                totalRealityYieldSum += vo.getTotalRealityYield();
//                dayDeliverySum += vo.getDayDelivery();
//                totalDeliverySum += vo.getTotalDelivery();
//                wipSum += vo.getWip();
//                wipDayNumSum = wipDayNumSum.add(vo.getWipDayNum());
//
//                // 除数
//                if (vo.getDayFinishRate().compareTo(BigDecimal.ZERO) > 0) {
//                    finishDiv++;
//                }
//                if (vo.getDayRealityEfficiency().compareTo(BigDecimal.ZERO) > 0) {
//                    efficiencyDiv++;
//                }
//            }
//        }

        // sb合计
        JSONArray totalJa = new JSONArray();
        totalJa.add(initJb("合计", 3, null));
        totalJa.add(initJb(workDaySum));
        totalJa.add(initJb(supposedPeopleNumSum));
        totalJa.add(initJb(attendancePeopleNumSum));
        totalJa.add(initJb(efficiencyPeopleNumSum));
        totalJa.add(initJb(workTimeSum));
        totalJa.add(initJb(totalWorkTimeSum));
        totalJa.add(initJb(dayPlanYieldSum));
        totalJa.add(initJb(dayRealityYieldSum));
        totalJa.add(initJb(finishDiv == 0 ? 0 : NumberUtil.div(dayFinishRateSum, finishDiv, 2) + "%"));
        totalJa.add(initJb(dayYieldTimeSAHSum));
        totalJa.add(initJb(efficiencyDiv == 0 ? 0 : NumberUtil.div(dayRealityEfficiencySum, efficiencyDiv, 2) + "%"));
        totalJa.add(initJb(monthPlanYieldSum));
        totalJa.add(initJb(monthRealityYieldSum));
        totalJa.add(initJb(NumberUtil.div(monthFinishRateSum, groupByLineMap.keySet().size(), 2) + "%"));
        totalJa.add(initJb(monthYieldTimeSAHSum));
        totalJa.add(initJb(NumberUtil.div(monthRealityEfficiencySum, groupByLineMap.keySet().size(), 2) + "%"));
        totalJa.add(initJb(allotmentQuantitySum));
        totalJa.add(initJb(totalRealityYieldSum));
        totalJa.add(initJb(dayDeliverySum));
        totalJa.add(initJb(totalDeliverySum));
        totalJa.add(initJb(wipSum));
        totalJa.add(initJb(wipDayNumSum));
        resultJa.add(totalJa);
        return resultJa;
    }

    /**
     * @Description: 车间月产值报表表头
     * @Author: sxm
     * @Date: 2024/4/29 17:04
     */
    private void initClassRoomProductionHeader(JSONArray resultJa) {
        JSONArray oneHeadJa = new JSONArray();
        oneHeadJa.add(initJb("课室", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("组别", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("款号", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("上线天数", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("应到人数", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("出勤人数", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("计效率人数", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("上班小时", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("上班总工时", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("当日", 5, null, "min-width:100px"));
        oneHeadJa.add(initJb("当月", 5, null, "min-width:100px"));
        oneHeadJa.add(initJb("分配数", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("累计完成数", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("当日领裁片", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("累计领裁片", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("WIP", null, 2, "min-width:100px"));
        oneHeadJa.add(initJb("WIP天数", null, 2, "min-width:100px"));
        resultJa.add(oneHeadJa);

        JSONArray twoHeadJa = new JSONArray();
        twoHeadJa.add(initJb("目标数", 100));
        twoHeadJa.add(initJb("完成产量", 100));
        twoHeadJa.add(initJb("达成率", 100));
        twoHeadJa.add(initJb("产出总SAH", 100));
        twoHeadJa.add(initJb("效率", 100));
        twoHeadJa.add(initJb("目标数", 100));
        twoHeadJa.add(initJb("完成产量", 100));
        twoHeadJa.add(initJb("达成率", 100));
        twoHeadJa.add(initJb("产出总SAH", 100));
        twoHeadJa.add(initJb("效率", 100));
        resultJa.add(twoHeadJa);
    }

    /**
     * 初始化查询参数
     *
     * @param vo vo
     * @return {@link YieldDayQueryDto }
     */
    private YieldDayQueryDto initQueryParam(ReportCommonQueryVo vo) {
        YieldDayQueryDto queryDto = new YieldDayQueryDto();
        List<String> lineIdList = ClassRoom.getAllLineId();
        if (CollUtil.isNotEmpty(vo.getClassRoomCodeList())) {
            lineIdList = ClassRoom.getLineIdListByCodeList(vo.getClassRoomCodeList());
        }
        if (CollUtil.isNotEmpty(vo.getLineIdList())) {
            lineIdList = vo.getLineIdList();
        }
        queryDto.setLineIdList(lineIdList);
        if (StrUtil.isNotBlank(vo.getModelCode())) {
            queryDto.setEqModelCode(vo.getModelCode());
        }
        queryDto.setProcessLibCode(DefaultProcess.GROUP_CHECK.getCode());
        if (StrUtil.isNotBlank(vo.getMonthDate())) {
            queryDto.setDayDate(LocalDateTimeUtil.parseDate(vo.getMonthDate(), "yyyy-MM"));
        }
        return queryDto;
    }

    private List<ClassRoomProductionReportGetVo> getClassRoomProduction(YieldDayQueryDto queryDto) {
        //每个月一号无数据
        if (queryDto.getDayDate() == null && LocalDate.now().getDayOfMonth() == 1) {
            return null;
        }
        LocalDate now = getDate(queryDto);
        LocalDate endDay;
        LocalDate startDay;
        if (queryDto.getDayDate() != null && !queryDto.getDayDate().getMonth().equals(LocalDate.now().getMonth())) {
            startDay = queryDto.getDayDate().with(TemporalAdjusters.firstDayOfMonth());
            endDay = queryDto.getDayDate().with(TemporalAdjusters.lastDayOfMonth());
        } else {
            startDay = now.with(TemporalAdjusters.firstDayOfMonth());
            endDay = LocalDate.now().minusDays(1);
        }
        // 昨天
//        LocalDate yesterday = now.minusDays(1);
        LocalDateTime yesterdayStart = LocalDateTimeUtil.beginOfDay(now.atTime(LocalTime.now()));
        LocalDateTime yesterdayEnd = LocalDateTimeUtil.endOfDay(now.atTime(LocalTime.now()));

        List<YieldDayViewDto> yieldDayList = yieldDayClient.queryDayNumAndModelByDay(queryDto.setStartDayDate(startDay)
                .setEndDayDate(endDay).setEqProcessLibCode("J01"));
        if (CollUtil.isEmpty(yieldDayList)) {
            throw new ServiceException("无数据");
        }
        //Map<String, List<BiweeklyPlanItemViewDto>> planMap = getPlanMap(queryDto, yieldDayList, startDay, endDay);

        // 累计产量
        queryDto.setStartDayDate(null);
        queryDto.setEndDayDate(null);
        List<YieldDayViewDto> allYieldDayList = yieldDayClient.queryDayNumAndModelByDay(queryDto);
        Map<String, List<YieldDayViewDto>> allMaintainMap = allYieldDayList.stream().collect(Collectors.groupingBy(item -> item.getLineId() + item.getModelCode()));
        // 产量信息
        Map<String, List<YieldDayViewDto>> yieldMap = yieldDayList.stream().collect(Collectors.groupingBy(item -> item.getLineId() + item.getModelCode()));
        // 产量按月分组 用于获取当月达成率 与 当月效率
        Map<Integer, List<YieldDayViewDto>> groupByMonthYieldMap = yieldDayList.stream().collect(Collectors.groupingBy(item -> item.getDayDate().getMonthValue()));

        List<String> modelIdList = yieldDayList.stream().map(YieldDayViewDto::getModelId).distinct().collect(Collectors.toList());
        Map<String, List<YieldDayViewDto>> completeYieldMap = getYieldMap(modelIdList);
        // 累计领裁片 (已外发的裁片)
        Map<String, List<CropDispatchViewDto>> dispatchMap = getDispatchMap(modelIdList);
        // 各组昨天出勤人数
        Map<String, List<KanbanMaintainViewDto>> maintainMap = getMaintainMap(queryDto, startDay, endDay);

        Map<String, List<HangerLineViewDto>> hangerLineDeptMap = new HashMap<>();
        List<String> deptIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(queryDto.getLineIdList()).build());
            if (CollUtil.isNotEmpty(hangerLineViewDtos)) {
                hangerLineDeptMap = hangerLineViewDtos.stream().collect(Collectors.groupingBy(HangerLineViewDto::getDeptId));
                deptIdList = hangerLineViewDtos.stream().map(HangerLineViewDto::getDeptId).distinct().toList();
            }
        }
        Map<String, List<CalendarSettingDeptViewDto>> calendarMap = getCalendarMap(queryDto, deptIdList, hangerLineDeptMap);


        // 计划产量
        Map<String, List<KanbanMaintainDetailViewDto>> maintainDetailMap = new HashMap<>();
        // 本月该组的计划产量
        Map<Integer, List<KanbanMaintainDetailViewDto>> thisMonthMaintainDetailMap = new HashMap<>();
        List<KanbanMaintainDetailViewDto> maintainDetailList = maintainDetailClient.queryList(KanbanMaintainDetailQueryDto.builder()
                .lineId(queryDto.getLineId()).lineIdList(queryDto.getLineIdList()).modelCode(queryDto.getEqModelCode())
                .startMaintainDate(startDay).endMaintainDate(endDay).build());
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            maintainDetailMap = maintainDetailList.stream().collect(Collectors.groupingBy(item -> item.getLineId() + item.getModelCode()));
            thisMonthMaintainDetailMap = maintainDetailList.stream().collect(Collectors.groupingBy(item -> item.getMaintainDate().getMonthValue()));
        }
        // 计划分配数  因为是累计 这里全查
        Map<String, List<KanbanMaintainDetailViewDto>> allMaintainDetailMap = getDetailMap(KanbanMaintainDetailQueryDto.builder()
                .lineId(queryDto.getLineId()).lineIdList(queryDto.getLineIdList())
                .modelCode(queryDto.getEqModelCode()).build());
        //获取所有的货号
        //List<ModelColourGroupViewDto> colourGroupViewDtoList = colourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
//        List<String> articleNoList = new ArrayList<>();
//        Map<String, String> modelMap = null;
//        if (CollUtil.isNotEmpty(colourGroupViewDtoList)) {
//            modelMap = colourGroupViewDtoList.stream().collect(Collectors.toMap(ModelColourGroupViewDto::getColourArticleNo, ModelColourGroupViewDto::getModelId));
//            articleNoList = colourGroupViewDtoList.stream().map(ModelColourGroupViewDto::getColourArticleNo).distinct().toList();
//        }
        //取领裁数
        //Map<String, List<HangerReceiveSummaryViewDto>> receiveMap = getReceiveMap(articleNoList, modelMap);
        //取产线键值对
        Map<String, HangerLineViewDto> lineMap = getLineViewDtoMap(queryDto);
        // 整合数据
        List<ClassRoomProductionReportGetVo> result = new ArrayList<>();
        Map<String, List<KanbanMaintainDetailViewDto>> finalMaintainDetailMap = maintainDetailMap;
        Map<Integer, List<KanbanMaintainDetailViewDto>> finalThisMonthMaintainDetailMap = thisMonthMaintainDetailMap;
//        Map<String, List<BiweeklyPlanItemViewDto>> finalPlanMap = planMap;
        //        Map<String, List<HangerReceiveSummaryViewDto>> finalReceiveMap = receiveMap;
        yieldMap.forEach((key, list) -> {
            YieldDayViewDto yieldDayViewDto = list.get(0);
            ClassRoomProductionReportGetVo vo = new ClassRoomProductionReportGetVo();
            vo.setClassRoom(ClassRoom.getClassRoomByLineId(yieldDayViewDto.getLineId()));
            setLineData(lineMap, yieldDayViewDto, vo);
            vo.setModelCode(yieldDayViewDto.getModelCode());
            // 上线天数  对应班组/款第一件出成品日期（J01）到当日（已生产天数累加）
            vo.setWorkDay(getWorkDay(allMaintainMap, yieldDayViewDto));
            vo.setWorkTime(11);
            vo.setSupposedPeopleNum(0);
            vo.setAttendancePeopleNum(0);
            vo.setEfficiencyPeopleNum(0);
            // 应到人数
//            vo.setSupposedPeopleNum(CollUtil.isEmpty(thisLineUserList) ? 0 : thisLineUserList.size());
            setSupposedPeopleNum(maintainMap, yieldDayViewDto, vo);
            setWorkTime(calendarMap, yieldDayViewDto, vo);

            // 上班总工时=记效率人数*工时
            vo.setTotalWorkTime(vo.getEfficiencyPeopleNum() * vo.getWorkTime());

            // 当日目标数 = 当日目标产量
            int planYield = 0;
            BigDecimal sah = BigDecimal.ZERO;
            List<KanbanMaintainDetailViewDto> thisMaintainDetailList = finalMaintainDetailMap.get(key);
            if (CollUtil.isNotEmpty(thisMaintainDetailList)) {
                planYield = thisMaintainDetailList.stream().filter(item -> item.getMaintainDate().equals(now) && item.getDailyTargetQuantity() != null)
                        .mapToInt(KanbanMaintainDetailViewDto::getDailyTargetQuantity).sum();
                sah = thisMaintainDetailList.stream().filter(i -> i.getMaintainDate().equals(now) && i.getPieceMinute() != null)
                        .map(KanbanMaintainDetailViewDto::getPieceMinute).reduce(BigDecimal.ZERO, BigDecimal::add);
            }
            vo.setDayPlanYield(planYield);
            vo.setSah(sah);
            // 当日产量
            int realityYield = list.stream().filter(item -> item.getDayDate().equals(now)).mapToInt(YieldDayViewDto::getDayNum).sum();
            vo.setDayRealityYield(realityYield);
            // 当日达成率
            vo.setDayFinishRate(getRate(realityYield, planYield, 4));
            // 当日产生总SAH  性能问题 暂时无法计算
//            int daySah = 0;
//            if (CollUtil.isNotEmpty(thisMaintainDetailList)) {
//                daySah = thisMaintainDetailList.stream().filter(item -> item.getMaintainDate().equals(finalNow) && item.getPieceMinute() != null)
//                        .map(KanbanMaintainDetailViewDto::getPieceMinute).reduce(BigDecimal.ZERO, BigDecimal::add).intValue();
//            }
            vo.setProductSah(NumberUtil.mul(sah, realityYield));
            // 当日效率
//            BigDecimal dayRealityEfficiency = getConvertInto(vo.getAttendancePeopleNum() != 0, NumberUtil.div(NumberUtil.mul(vo.getDayRealityYield(), vo.getDayYieldTimeSAH()), NumberUtil.mul(vo.getAttendancePeopleNum(), vo.getWorkTime()), 4));
            BigDecimal dayRealityEfficiency = getBigDecimal(vo);
            vo.setDayRealityEfficiency(dayRealityEfficiency);

            // 当月目标数 = 当月目标产量合计  (如果昨天是上个月的月末,不属于本月，需要排除)
            int monthPlanYield = getMonthPlanYield(thisMaintainDetailList, yieldDayViewDto);
            vo.setMonthPlanYield(monthPlanYield);
            // 当月产量 (如果昨天是上个月的月末,不属于本月，需要排除)
//            if (finalNow.getMonthValue() != finalNow.getMonthValue()) {
//                list = list.stream().filter(item -> !item.getDayDate().equals(finalNow)).collect(Collectors.toList());
//            }
//            int monthRealityYield = list.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
//            vo.setMonthRealityYield(monthRealityYield);
            // 本月该组的产量
            int thisMonthSum = getThisMonthSum(groupByMonthYieldMap, now, yieldDayViewDto);
            vo.setMonthRealityYield(thisMonthSum);

            // 当月计划数
            int thisMonthPlanSum = getThisMonthPlanSum(finalThisMonthMaintainDetailMap, now, yieldDayViewDto);
            // 当月达成率 (当月该组的所有产量/目标数)
            vo.setMonthFinishRate(getRate(thisMonthSum, thisMonthPlanSum, 4));
            // 当月产生总SAH  性能问题 暂时无法计算
            int monthSah = getMonthSah(thisMaintainDetailList, vo);
            vo.setMonthYieldTimeSAH(monthSah);
            // 当月效率 由于计算复杂 考虑查询性能 目前先填充达成率
//            BigDecimal monthRealityEfficiency = getConvertInto(vo.getAttendancePeopleNum() != 0, NumberUtil.div(NumberUtil.mul(vo.getMonthRealityYield(), vo.getMonthYieldTimeSAH()), NumberUtil.mul(vo.getAttendancePeopleNum(), vo.getWorkTime()), 4));
            BigDecimal monthRealityEfficiency = getMonthRealityEfficiency(maintainMap, yieldDayViewDto);
            vo.setMonthRealityEfficiency(NumberUtil.mul(NumberUtil.div(monthSah, monthRealityEfficiency, 4, RoundingMode.HALF_UP), 100));
            // 分配数
            vo.setAllotmentQuantity(getAllotmentQuantity(key, allMaintainDetailMap));
            // 累计完成
            vo.setTotalRealityYield(getTotalRealityYield(key, vo, completeYieldMap));
            // 累计领裁片
            handleDelivery(dispatchMap, yieldDayViewDto, vo, yesterdayStart, yesterdayEnd);
            vo.setWip(vo.getAllotmentQuantity() - vo.getTotalRealityYield());
            vo.setWipDayNum(vo.getDayRealityYield() == 0 ? BigDecimal.ZERO : NumberUtil.div(vo.getWip(), vo.getDayRealityYield(), 2));
            result.add(vo);
        });
        return result;
    }

    private static void setWorkTime(Map<String, List<CalendarSettingDeptViewDto>> calendarMap, YieldDayViewDto yieldDayViewDto, ClassRoomProductionReportGetVo vo) {
        if (calendarMap.containsKey(yieldDayViewDto.getLineId())) {
            List<CalendarSettingDeptViewDto> calendarSettingDeptViewDtos = calendarMap.get(yieldDayViewDto.getLineId()).stream().sorted(Comparator.comparing(CalendarSettingDeptViewDto::getSolarCalendarTime, Comparator.reverseOrder())).toList();
            vo.setWorkTime(calendarSettingDeptViewDtos.get(0).getWorkTime());
        }
    }

    private static void setSupposedPeopleNum(Map<String, List<KanbanMaintainViewDto>> maintainMap, YieldDayViewDto yieldDayViewDto, ClassRoomProductionReportGetVo vo) {
        if (CollUtil.isNotEmpty(maintainMap) && maintainMap.containsKey(yieldDayViewDto.getLineId())) {
            List<KanbanMaintainViewDto> tmpKanBanList = maintainMap.get(yieldDayViewDto.getLineId());
            KanbanMaintainViewDto tmpKanBan = tmpKanBanList.stream().min(Comparator.comparing(KanbanMaintainViewDto::getMaintainDate))
                    .orElse(null);
            if (tmpKanBan != null) {
                vo.setSupposedPeopleNum(tmpKanBan.getAttendance());
                vo.setAttendancePeopleNum(tmpKanBan.getAttendance());
                vo.setEfficiencyPeopleNum(tmpKanBan.getAttendance());
//                    vo.setWorkTime(Duration.between(tmpKanBan.getWorkStartTime(), tmpKanBan.getWorkEndTime()).toHoursPart());
            }
        }
    }

    private static void setLineData(Map<String, HangerLineViewDto> lineMap, YieldDayViewDto yieldDayViewDto, ClassRoomProductionReportGetVo vo) {
        if (CollUtil.isNotEmpty(lineMap) && lineMap.containsKey(yieldDayViewDto.getLineId())) {
            HangerLineViewDto tmpHangerLine = lineMap.get(yieldDayViewDto.getLineId());
            vo.setLineName(tmpHangerLine.getLineName());
            vo.setLineSort(tmpHangerLine.getSortNum());
        }
    }

    private static BigDecimal getBigDecimal(ClassRoomProductionReportGetVo vo) {
        BigDecimal dayRealityEfficiency = BigDecimal.ZERO;
        if (vo.getTotalWorkTime() != 0) {
            dayRealityEfficiency = NumberUtil.mul(NumberUtil.div(vo.getProductSah(), vo.getTotalWorkTime(), 4, RoundingMode.HALF_UP), 100);
        }
        return dayRealityEfficiency;
    }

    private static Integer getTotalRealityYield(String key, ClassRoomProductionReportGetVo vo, Map<String, List<YieldDayViewDto>> completeYieldMap) {

        if (completeYieldMap.containsKey(key)) {
            int sum = completeYieldMap.get(key).stream()
                    .mapToInt(YieldDayViewDto::getDayNum).sum();
            return sum;
        }
        return 0;
    }

    private static Integer getAllotmentQuantity(String key, Map<String, List<KanbanMaintainDetailViewDto>> allMaintainDetailMap) {
        if (allMaintainDetailMap.containsKey(key)) {
            KanbanMaintainDetailViewDto k = allMaintainDetailMap.get(key).stream()
                    .sorted(Comparator.comparing(KanbanMaintainDetailViewDto::getMaintainDate, Comparator.reverseOrder()))
                    .findFirst().orElse(null);
            if (k != null) {
                return k.getAllotmentQuantity();
            }
        }
        return 0;
    }

    private static int getThisMonthPlanSum(Map<Integer, List<KanbanMaintainDetailViewDto>> finalThisMonthMaintainDetailMap, LocalDate now, YieldDayViewDto yieldDayViewDto) {
        int thisMonthPlanSum = 0;
        if (finalThisMonthMaintainDetailMap.containsKey(now.getMonthValue())) {
            List<KanbanMaintainDetailViewDto> thisMonthMaintainList = finalThisMonthMaintainDetailMap.get(now.getMonthValue());
            List<KanbanMaintainDetailViewDto> thisMonthAndLineMaintainList = thisMonthMaintainList.stream().filter(item -> item.getLineId().equals(yieldDayViewDto.getLineId()) && item.getModelCode().equals(yieldDayViewDto.getModelCode())).collect(Collectors.toList()); // 本月改组计划数据
            if (CollUtil.isNotEmpty(thisMonthAndLineMaintainList)) {
                thisMonthPlanSum = thisMonthAndLineMaintainList.stream().mapToInt(KanbanMaintainDetailViewDto::getDailyTargetQuantity).sum();
            }
        }
        return thisMonthPlanSum;
    }

    private static int getThisMonthSum(Map<Integer, List<YieldDayViewDto>> groupByMonthYieldMap, LocalDate now, YieldDayViewDto yieldDayViewDto) {
        int thisMonthSum = 0;
        if (groupByMonthYieldMap.containsKey(now.getMonthValue())) {
            List<YieldDayViewDto> thisMonthYieldList = groupByMonthYieldMap.get(now.getMonthValue()); // 本月数据
            List<YieldDayViewDto> thisMonthAndLineYieldList = thisMonthYieldList.stream().filter(item -> item.getLineId().equals(yieldDayViewDto.getLineId()) && item.getModelCode().equals(yieldDayViewDto.getModelCode())).collect(Collectors.toList()); // 本月改组数据
            if (CollUtil.isNotEmpty(thisMonthAndLineYieldList)) {
                thisMonthSum = thisMonthAndLineYieldList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            }
        }
        return thisMonthSum;
    }

    private static int getMonthPlanYield(List<KanbanMaintainDetailViewDto> thisMaintainDetailList, YieldDayViewDto yieldDayViewDto) {
        int monthPlanYield = 0;
//            if (CollUtil.isNotEmpty(finalPlanMap) && finalPlanMap.containsKey(key)) {
//                monthPlanYield = finalPlanMap.get(key).stream().mapToInt(BiweeklyPlanItemViewDto::getNumber).sum();
//            }
        if (CollUtil.isNotEmpty(thisMaintainDetailList)) {
            monthPlanYield = thisMaintainDetailList.stream().filter(i -> i.getModelCode().equals(yieldDayViewDto.getModelCode())).mapToInt(KanbanMaintainDetailViewDto::getDailyTargetQuantity).sum();
        }
        return monthPlanYield;
    }

    private static long getWorkDay(Map<String, List<YieldDayViewDto>> allMaintainMap, YieldDayViewDto yieldDayViewDto) {

        if (CollUtil.isNotEmpty(allMaintainMap) && allMaintainMap.containsKey(yieldDayViewDto.getLineId() + yieldDayViewDto.getModelCode())) {
            List<YieldDayViewDto> tmpYieldDay = allMaintainMap.get(yieldDayViewDto.getLineId() + yieldDayViewDto.getModelCode());
            YieldDayViewDto min = tmpYieldDay.stream().min(Comparator.comparing(YieldDayViewDto::getDayDate)).orElse(null);
            if (min != null) {
                LocalDate minDate = min.getDayDate();
                // 判断当前日期和DayDate日期相差多少天
                long totalDays = ChronoUnit.DAYS.between(minDate, LocalDate.now());

                // 获取不包括周日的日期数量
                long count = Stream.iterate(minDate, date -> date.plusDays(1))
                        .limit(totalDays + 1) // +1 以包含当前日期
                        .filter(date -> date.getDayOfWeek().getValue() != 7) // 过滤出不是周日的日期
                        .count();
                // 排除当前天的
                return count - 1;
            }
        }
        return 0;
    }

    private Map<String, HangerLineViewDto> getLineViewDtoMap(YieldDayQueryDto queryDto) {
        List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(queryDto.getLineIdList()).build());
        Map<String, HangerLineViewDto> lineMap = null;
        if (CollUtil.isNotEmpty(lineList)) {
            lineMap = lineList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, Function.identity()));
        }
        return lineMap;
    }

    private static BigDecimal getMonthRealityEfficiency(Map<String, List<KanbanMaintainViewDto>> maintainMap, YieldDayViewDto yieldDayViewDto) {
        BigDecimal monthRealityEfficiency = BigDecimal.ZERO;
        if (CollUtil.isNotEmpty(maintainMap) && maintainMap.containsKey(yieldDayViewDto.getLineId())) {
            List<KanbanMaintainViewDto> tmpKanBanList = maintainMap.get(yieldDayViewDto.getLineId());
            long sumWorkTime = tmpKanBanList.stream().filter(i -> !ObjectUtil.equal(i.getMaintainDate().getDayOfWeek(), DayOfWeek.SUNDAY))
                    .mapToLong(i -> Duration.between(i.getWorkStartTime(), i.getWorkEndTime()).toHours() * i.getAttendance()).sum();
            monthRealityEfficiency = new BigDecimal(sumWorkTime);
        }
        return monthRealityEfficiency;
    }

    private static int getMonthSah(List<KanbanMaintainDetailViewDto> thisMaintainDetailList, ClassRoomProductionReportGetVo vo) {
        int monthSah = 0;
        if (CollUtil.isNotEmpty(thisMaintainDetailList)) {
            thisMaintainDetailList.sort(Comparator.comparing(KanbanMaintainDetailViewDto::getMaintainDate).reversed());
            KanbanMaintainDetailViewDto tmpKanbanDetail = thisMaintainDetailList.get(0);
            if (tmpKanbanDetail.getPieceMinute() != null) {
                monthSah = NumberUtil.mul(vo.getMonthRealityYield(), tmpKanbanDetail.getPieceMinute()).intValue();
            }
        }
        return monthSah;
    }

    private static void handleDelivery(Map<String, List<CropDispatchViewDto>> dispatchMap, YieldDayViewDto yieldDayViewDto, ClassRoomProductionReportGetVo vo, LocalDateTime yesterdayStart, LocalDateTime yesterdayEnd) {
        List<CropDispatchViewDto> dispatchList = dispatchMap.get(yieldDayViewDto.getModelId());
        if (CollUtil.isNotEmpty(dispatchList)) {
            int sum = dispatchList.stream().mapToInt(CropDispatchViewDto::getDeliveryNumber).sum();
            vo.setTotalDelivery(sum);
            // 当日领裁片
            int sumToday = dispatchList.stream().filter(item -> item.getDeliveryTime().equals(yesterdayStart)
                            && item.getDeliveryTime().isBefore(yesterdayEnd))
                    .mapToInt(CropDispatchViewDto::getDeliveryNumber).sum();
            vo.setDayDelivery(sumToday);
        } else {
            vo.setTotalDelivery(0);
            vo.setDayDelivery(0);
        }
    }

    private Map<String, List<HangerReceiveSummaryViewDto>> getReceiveMap(List<String> articleNoList, Map<String, String> modelMap) {
        Map<String, List<HangerReceiveSummaryViewDto>> receiveMap = null;
        List<HangerReceiveSummaryViewDto> receiveSumList = hangerReceiveSummaryBiz.queryList(HangerReceiveSummaryQueryDto.builder().articleNoList(articleNoList).build());
        if (CollUtil.isNotEmpty(receiveSumList)) {
            for (HangerReceiveSummaryViewDto tmpSum : receiveSumList) {
                if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(tmpSum.getArticleNo())) {
                    tmpSum.setModelId(modelMap.get(tmpSum.getArticleNo()));
                }
            }
            receiveMap = receiveSumList.stream().filter(i -> StrUtil.isNotBlank(i.getModelId())).collect(Collectors.groupingBy(i -> i.getLineId() + i.getModelId()));
        }
        return receiveMap;
    }

    private Map<String, List<KanbanMaintainDetailViewDto>> getDetailMap(KanbanMaintainDetailQueryDto queryDto) {
        Map<String, List<KanbanMaintainDetailViewDto>> allMaintainDetailMap = new HashMap<>();
        List<KanbanMaintainDetailViewDto> allMaintainDetailList = maintainDetailClient.queryList(queryDto);
        if (CollUtil.isNotEmpty(allMaintainDetailList)) {
            allMaintainDetailMap = allMaintainDetailList.stream().collect(Collectors.groupingBy(item -> item.getLineId() + item.getModelCode()));
        }
        return allMaintainDetailMap;
    }

    private Map<String, List<CalendarSettingDeptViewDto>> getCalendarMap(YieldDayQueryDto queryDto, List<String> deptIdList, Map<String, List<HangerLineViewDto>> hangerLineDeptMap) {
        Map<String, List<CalendarSettingDeptViewDto>> calendarMap = new HashMap<>();
        LocalDate startDate = queryDto.getDayDate().withDayOfMonth(1);
        LocalDate endDate = queryDto.getDayDate().with(TemporalAdjusters.lastDayOfMonth());
        List<CalendarSettingDeptViewDto> calendarList = calendarSettingDeptClient.queryList(CalendarSettingDeptQueryDto.builder().accountDeptIdList(deptIdList)
                .startSolarCalendarTime(startDate).endSolarCalendarTime(endDate).build());
        if (CollUtil.isNotEmpty(calendarList)) {
            for (CalendarSettingDeptViewDto calendarSettingDeptViewDto : calendarList) {
                if (CollUtil.isNotEmpty(hangerLineDeptMap) && hangerLineDeptMap.containsKey(calendarSettingDeptViewDto.getAccountDeptId())) {
                    calendarSettingDeptViewDto.setLineId(hangerLineDeptMap.get(calendarSettingDeptViewDto.getAccountDeptId()).get(0).getId());
                }
            }
            calendarMap = calendarList.stream().filter(i -> StrUtil.isNotBlank(i.getLineId())).collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getLineId));
        }
        return calendarMap;
    }

    private Map<String, List<KanbanMaintainViewDto>> getMaintainMap(YieldDayQueryDto queryDto, LocalDate startDay, LocalDate endDay) {
        Map<String, List<KanbanMaintainViewDto>> maintainMap = new HashMap<>();
        List<KanbanMaintainViewDto> maintainList = maintainClient.queryList(KanbanMaintainQueryDto.builder()
                .lineId(queryDto.getLineId()).lineIdList(queryDto.getLineIdList()).startMaintainDate(startDay).endMaintainDate(endDay).build());
        if (CollUtil.isNotEmpty(maintainList)) {
            maintainMap = maintainList.stream().collect(Collectors.groupingBy(KanbanMaintainViewDto::getLineId));
        }
        return maintainMap;
    }

    private Map<String, List<CropDispatchViewDto>> getDispatchMap(List<String> modelIdList) {
        Map<String, List<CropDispatchViewDto>> dispatchMap = new HashMap<>();
        List<CropDispatchViewDto> dispatchViewDtoList = dispatchClient.queryList(CropDispatchQueryDto.builder().modelIdList(modelIdList).deliveryStatus(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(dispatchViewDtoList)) {
            dispatchMap = dispatchViewDtoList.stream().collect(Collectors.groupingBy(CropDispatchViewDto::getModelId));
        }
        return dispatchMap;
    }

    private Map<String, List<YieldDayViewDto>> getYieldMap(List<String> modelIdList) {
        List<YieldDayViewDto> yieldList = yieldDayClient.querySumCountByModelCodeAndLineId(YieldDayQueryDto.builder().modelIdList(modelIdList)
                .eqProcessLibCode(DefaultProcess.GROUP_CHECK.getCode()).build());
        Map<String, List<YieldDayViewDto>> completeYieldMap = new HashMap<>();
        if (CollUtil.isNotEmpty(yieldList)) {
            completeYieldMap = yieldList.stream().collect(Collectors.groupingBy(s -> s.getLineId() + s.getModelCode()));
        }
        return completeYieldMap;
    }

    private Map<String, List<BiweeklyPlanItemViewDto>> getPlanMap(YieldDayQueryDto queryDto, List<YieldDayViewDto> yieldDayList, LocalDate startDay, LocalDate endDay) {
        List<String> modelCodeList = yieldDayList.stream().map(YieldDayViewDto::getModelCode).distinct().toList();
        //取计划产量
        List<BiweeklyPlanItemViewDto> planNumList = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder().startPlantTime(startDay)
                .endPlantTime(endDay).hangerLineIdList(queryDto.getLineIdList()).modelCodeList(modelCodeList).build());
        Map<String, List<BiweeklyPlanItemViewDto>> planMap = new HashMap<>();
        if (CollUtil.isNotEmpty(planNumList)) {
            planMap = planNumList.stream().collect(Collectors.groupingBy(i -> i.getHangerLineId() + i.getModelCode()));
        }
        return planMap;
    }

    private static LocalDate getDate(YieldDayQueryDto queryDto) {
        LocalDate now = LocalDate.now();
        if (queryDto.getDayDate() != null && !queryDto.getDayDate().getMonth().equals(LocalDate.now().getMonth())) {
            now = queryDto.getDayDate().with(TemporalAdjusters.lastDayOfMonth());
        } else {
            now = now.minusDays(1);
        }
        // now 为周日，需要减一天
        if (now.getDayOfWeek() == DayOfWeek.SUNDAY) {
            now = now.minusDays(1);
        }
        return now;
    }

    /**
     * 季度汇总 app渲染报表
     *
     * @param list
     * @return
     */
    private JSONObject appInitQuarterOrderProductionScheduleReport(List<QuarterOrderProductionScheduleReportGetVo> list) {
        JSONArray result = new JSONArray();
        // 上表
        JSONArray tableDataJa1 = new JSONArray();
        JSONObject tableDataJb1 = new JSONObject();
        JSONArray body1 = new JSONArray();
        // 组装表头
        JSONArray headJa = initQuarterOrderTableHead(true);
        body1.add(headJa);
        // 上表合计的数据
        Long orderNumSum = 0L;
        Integer j01FinishNumSum = 0;
        BigDecimal j01FinishRateSum = BigDecimal.ZERO;
        Integer j02FinishNumSum = 0;
        BigDecimal j02FinishRateSum = BigDecimal.ZERO;

        // 柱状图合计的数据
        Integer modelCountSum = 0;
        Integer onLineModelCountSum = 0;
        Integer unLineModelCountSum = 0;


        //订单总览-列表
        JSONArray jsonArray = new JSONArray();
        JSONArray histogramObjArray = new JSONArray();
        JSONArray pieChartObjArray = new JSONArray();
        for (QuarterOrderProductionScheduleReportGetVo model : list) {

            //订单列表
            JSONObject jb = new JSONObject();
            jb.put("brandName", model.getBrandName());
            jb.put("orderNumSum", model.getOrderNum());
            jb.put("j01FinishNumSum", model.getJ01FinishNum());
            jb.put("j01FinishRateEfficiency", model.getJ01FinishRate());
            jb.put("j02FinishNumSum", model.getJ02FinishNum());
            jb.put("j02FinishNumEfficiency", model.getJ02FinishRate());
            jsonArray.add(jb);

            //柱状图
            JSONObject histogramObj = new JSONObject();
            histogramObj.put("brandName", model.getBrandName());
            histogramObj.put("modelCount", model.getModelCount());
            histogramObj.put("onLineModelCount", model.getOnLineModelCount());
            histogramObj.put("unLineModelCount", model.getUnLineModelCount());
            histogramObjArray.add(histogramObj);

            //饼状图
            JSONObject pieChartObj = new JSONObject();
            pieChartObj.put("brandName", model.getBrandName());
            pieChartObj.put("orderNumSum", model.getOrderNum());
            pieChartObj.put("j01FinishRateEfficiency", model.getJ01FinishRate());
            pieChartObj.put("j02FinishNumEfficiency", model.getJ02FinishRate());
            pieChartObjArray.add(pieChartObj);

            // 列表合计
            orderNumSum += model.getOrderNum();
            j01FinishNumSum += model.getJ01FinishNum();
            j01FinishRateSum = j01FinishRateSum.add(model.getJ01FinishRate());
            j02FinishNumSum += model.getJ02FinishNum();
            j02FinishRateSum = j02FinishRateSum.add(model.getJ02FinishRate());

            //柱状图合计
            modelCountSum += model.getModelCount();
            onLineModelCountSum += model.getOnLineModelCount();
            unLineModelCountSum += model.getUnLineModelCount();

        }
        // 订单列表合计
        JSONObject jb = new JSONObject();
        jb.put("brandName", "合计");
        jb.put("orderNumSum", orderNumSum);
        jb.put("j01FinishNumSum", j01FinishNumSum);
        BigDecimal j01FinishRateEfficiency = NumberUtil.div(j01FinishRateSum, list.size(), 2);
        jb.put("j01FinishRateEfficiency", j01FinishRateEfficiency);
        jb.put("j02FinishNumSum", j02FinishNumSum);
        BigDecimal j02FinishNumEfficiency = NumberUtil.div(j02FinishRateSum, list.size(), 2);
        jb.put("j02FinishNumEfficiency", j02FinishNumEfficiency);
        jsonArray.add(jb);


        //返回数据
        JSONObject returnObj = new JSONObject();
        //订单列表
        returnObj.put("tableData", jsonArray);
        //柱状图
        returnObj.put("histogramObj", histogramObjArray);
        //饼状图
        returnObj.put("pieChartObj", pieChartObjArray);
        //订单总览-接单款总数
        returnObj.put("modelCountSum", modelCountSum);
        //订单总览-总结完成数
        returnObj.put("onLineModelCountSum", onLineModelCountSum);
        //订单总览-待上线总数
        returnObj.put("unLineModelCountSum", unLineModelCountSum);
        //订单总览-订单数
        returnObj.put("orderNumSum", orderNumSum);
        //订单总览-缝制完成数
        returnObj.put("j01FinishNumSum", j01FinishNumSum);
        //订单总览-总检完成数
        returnObj.put("j02FinishNumSum", j02FinishNumSum);
        //订单总览-缝制完成比率
        returnObj.put("j01FinishRateEfficiency", j01FinishRateEfficiency);
        //订单总览-总检完成比率
        returnObj.put("j02FinishNumEfficiency", j02FinishNumEfficiency);

        return returnObj;
    }

    private JSONArray initQuarterOrderProductionScheduleReport(List<QuarterOrderProductionScheduleReportGetVo> list) {


        JSONArray result = new JSONArray();
        // 上表
        JSONArray tableDataJa1 = new JSONArray();
        JSONObject tableDataJb1 = new JSONObject();
        JSONArray body1 = new JSONArray();
        // 组装表头
        JSONArray headJa = initQuarterOrderTableHead(true);
        body1.add(headJa);
        // 上表合计的数据
        Long orderNumSum = 0L;
        Integer j01FinishNumSum = 0;
        BigDecimal j01FinishRateSum = BigDecimal.ZERO;
        Integer j02FinishNumSum = 0;
        BigDecimal j02FinishRateSum = BigDecimal.ZERO;
        Integer packFinishNumSum = 0;
        BigDecimal packFinishRateSum = BigDecimal.ZERO;
        Integer verifyPackFinishNumSum = 0;
        BigDecimal verifyPackFinishRateSum = BigDecimal.ZERO;
        Integer hdJ02FinishNumSum = 0;
        BigDecimal hdJ02FinishRateSum = BigDecimal.ZERO;

        for (QuarterOrderProductionScheduleReportGetVo model : list) {
            JSONArray jsonArray = new JSONArray();
            jsonArray.add(initJb(model.getQuarter()));
            jsonArray.add(initJb(model.getBrandName()));
            jsonArray.add(initJb(model.getOrderNum()));
            jsonArray.add(initJb(model.getJ01FinishNum()));
            jsonArray.add(initJb(model.getJ01FinishRate() + "%"));
            jsonArray.add(initJb(model.getJ02FinishNum()));
            jsonArray.add(initJb(model.getJ02FinishRate() + "%"));
            jsonArray.add(initJb(model.getPackFinishNum()));
            jsonArray.add(initJb(model.getPackFinishRate() + "%"));
            jsonArray.add(initJb(model.getVerifyPackFinishNum()));
            jsonArray.add(initJb(model.getVerifyPackFinishRate() + "%"));
            jsonArray.add(initJb(model.getHdJ02FinishNum()));
            jsonArray.add(initJb(model.getHdJ02FinishRate() + "%"));
            body1.add(jsonArray);

            // 上表合计
            orderNumSum += model.getOrderNum();
            j01FinishNumSum += model.getJ01FinishNum();
            j01FinishRateSum = j01FinishRateSum.add(model.getJ01FinishRate());
            j02FinishNumSum += model.getJ02FinishNum();
            j02FinishRateSum = j02FinishRateSum.add(model.getJ02FinishRate());
            packFinishNumSum += model.getPackFinishNum();
            packFinishRateSum = packFinishRateSum.add(model.getPackFinishRate());
            verifyPackFinishNumSum += model.getVerifyPackFinishNum();
            verifyPackFinishRateSum = verifyPackFinishRateSum.add(model.getVerifyPackFinishRate());
            hdJ02FinishNumSum += model.getHdJ02FinishNum();
            hdJ02FinishRateSum = hdJ02FinishRateSum.add(model.getHdJ02FinishRate());
        }
        // 上表合计
        JSONArray heJi = new JSONArray();
        JSONObject colJb = initJb("合计");
        colJb.put("colspan", 2);
        heJi.add(colJb);
        heJi.add(initJb(orderNumSum));
        heJi.add(initJb(j01FinishNumSum));
        heJi.add(initJb(NumberUtil.div(j01FinishRateSum, list.size(), 2) + "%"));
        heJi.add(initJb(j02FinishNumSum));
        heJi.add(initJb(NumberUtil.div(j02FinishRateSum, list.size(), 2) + "%"));
        heJi.add(initJb(packFinishNumSum));
        heJi.add(initJb(NumberUtil.div(packFinishRateSum, list.size(), 2) + "%"));
        heJi.add(initJb(verifyPackFinishNumSum));
        heJi.add(initJb(NumberUtil.div(verifyPackFinishRateSum, list.size(), 2) + "%"));
        heJi.add(initJb(hdJ02FinishNumSum));
        heJi.add(initJb(NumberUtil.div(hdJ02FinishRateSum, list.size(), 2) + "%"));
        body1.add(heJi);

        tableDataJb1.put("type", "excel");
        tableDataJb1.put("body", body1);
        tableDataJa1.add(tableDataJb1);

        JSONObject one = new JSONObject();
        one.put("type", "table");
        one.put("title", "");
        one.put("tableData", tableDataJa1);
        result.add(one);

        // 下表
        JSONArray tableDataJa2 = new JSONArray();
        JSONObject tableDataJb2 = new JSONObject();
        JSONArray body2 = new JSONArray();
        // 组装表头
        JSONArray downHeadJa = initQuarterOrderTableHead(false);
        body2.add(downHeadJa);
        // 下表合计的数据
        Integer modelCountSum = 0;
        Integer onLineModelCountSum = 0;
        Integer unLineModelCountSum = 0;

        for (QuarterOrderProductionScheduleReportGetVo model : list) {
            JSONArray jsonArray = new JSONArray();
            jsonArray.add(initJb(model.getQuarter()));
            jsonArray.add(initJb(model.getBrandName()));
            jsonArray.add(initJb(model.getModelCount()));
            jsonArray.add(initJb(model.getOnLineModelCount()));
            jsonArray.add(initJb(model.getUnLineModelCount()));
            body2.add(jsonArray);

            // 下表合计
            modelCountSum += model.getModelCount();
            onLineModelCountSum += model.getOnLineModelCount();
            unLineModelCountSum += model.getUnLineModelCount();
        }
        // 下表合计
        JSONArray downHeJi = new JSONArray();
        JSONObject downColJb = initJb("合计");
        downColJb.put("colspan", 2);
        downHeJi.add(downColJb);
        downHeJi.add(initJb(modelCountSum));
        downHeJi.add(initJb(onLineModelCountSum));
        downHeJi.add(initJb(unLineModelCountSum));
        body2.add(downHeJi);

        tableDataJb2.put("type", "excel");
        tableDataJb2.put("body", body2);
        tableDataJa2.add(tableDataJb2);

        JSONObject two = new JSONObject();
        two.put("type", "table");
        two.put("title", "");
        two.put("tableData", tableDataJa2);
        result.add(two);
        return result;
    }

    private JSONArray initQuarterOrderTableHead(boolean isTopTable) {
        JSONArray headJa = new JSONArray();
        headJa.add(initJb("季度"));
        headJa.add(initJb("品牌"));
        if (isTopTable) {
            headJa.add(initJb("订单数"));
            headJa.add(initJb("车缝完成数"));
            headJa.add(initJb("车缝完成比例"));
            headJa.add(initJb("总检完成数"));
            headJa.add(initJb("总检完成比例"));
            headJa.add(initJb("包装完成数"));
            headJa.add(initJb("包装完成比例"));
            headJa.add(initJb("验箱完成数"));
            headJa.add(initJb("验箱完成比例"));
            headJa.add(initJb("后道库存"));
            headJa.add(initJb("后道库存完成比例"));
        } else {
            headJa.add(initJb("接单款数"));
            headJa.add(initJb("已上线款数"));
            headJa.add(initJb("待上线款数"));
        }
        return headJa;
    }

    private List<QuarterOrderProductionScheduleReportGetVo> getQuarterOrderProductionScheduleReportTop(List<ModelViewDto> modelList) {
        // 品牌分组
        Map<String, List<ModelViewDto>> groupByBrandMap = modelList.stream().collect(Collectors.groupingBy(f -> f.getBrandId() + f.getQuarterDictionaryDetailCode()));
        List<String> modelIdList = modelList.stream().map(ModelViewDto::getId).collect(Collectors.toList());
        // 查订单
        List<OrderDetailsViewDto> orderDetailsViewDtoList = orderDetailsClient.queryList(OrderDetailsQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("style_id", "sum(number) as number")).groupByColumns(List.of("style_id")).styleIdList(modelIdList).build());
        // 查生产
        List<YieldDayViewDto> yieldDayViewDtoList = yieldDayClient.queryList(YieldDayQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("model_id", "model_code", "line_id", "process_lib_code", "sum(day_num) as day_num", "day_date"))
                .groupByColumns(List.of("model_id", "model_code", "line_id", "day_date", "process_lib_code")).isDateSearch(false).modelIdList(modelIdList).build());
        //查人机排位表
        List<RankViewDto> rankViewDtoList = rankClient.queryList(RankQueryDto.builder().modelIdList(modelIdList).build());

        List<QuarterOrderProductionScheduleReportGetVo> voList = new ArrayList<>();
        groupByBrandMap.forEach((brandId, list) -> {
            // 该品牌下的款式主键集合
            List<String> thisBrandModelIdList = list.stream().map(ModelViewDto::getId).collect(Collectors.toList());
            // 订单数
            long orderNum = 0;
            // 接单款数
            int modelCount = 0;
            if (CollUtil.isNotEmpty(orderDetailsViewDtoList)) {
                List<OrderDetailsViewDto> thisModelToOrderList = orderDetailsViewDtoList.stream().filter(item -> thisBrandModelIdList.contains(item.getStyleId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisModelToOrderList)) {
                    orderNum = thisModelToOrderList.stream().mapToLong(OrderDetailsViewDto::getNumber).sum();
                    modelCount = thisModelToOrderList.stream().map(OrderDetailsViewDto::getStyleId).distinct().collect(Collectors.toList()).size();
                }
            }
            // 组检数
            int j01Num = 0;
            // 总检数
            int j02Num = 0;
            // 已上线款数
            int onLineModelCount = 0;
            if (CollUtil.isNotEmpty(yieldDayViewDtoList)) {
                List<YieldDayViewDto> thisModelToYieldList = yieldDayViewDtoList.stream().filter(item -> thisBrandModelIdList.contains(item.getModelId())).collect(Collectors.toList());
                if (CollUtil.isNotEmpty(thisModelToYieldList)) {
                    j01Num = thisModelToYieldList.stream().filter(item -> "J01".equals(item.getProcessLibCode())).mapToInt(YieldDayViewDto::getDayNum).sum();
                    j02Num = thisModelToYieldList.stream().filter(item -> "J02".equals(item.getProcessLibCode())).mapToInt(YieldDayViewDto::getDayNum).sum();
                }
            }

            if (CollUtil.isNotEmpty(rankViewDtoList)) {
                List<RankViewDto> thisToLinelist = rankViewDtoList.stream().filter(item -> thisBrandModelIdList.contains(item.getModelId())).toList();
                if (CollUtil.isNotEmpty(thisToLinelist)) {
                    onLineModelCount = thisToLinelist.stream().map(RankViewDto::getModelId).distinct().toList().size();
                }

            }

            ModelViewDto modelViewDto = list.get(0);
            QuarterOrderProductionScheduleReportGetVo vo = new QuarterOrderProductionScheduleReportGetVo();
            vo.setQuarter(modelViewDto.getQuarterDictionaryDetailCode());
            vo.setBrandName(modelViewDto.getBrandName());
            vo.setOrderNum(orderNum);
            vo.setJ01FinishNum(j01Num);
            vo.setJ01FinishRate(getRate(j01Num, orderNum, 4));
            vo.setJ02FinishNum(j02Num);
            vo.setJ02FinishRate(getRate(j02Num, orderNum, 4));
            vo.setPackFinishNum(0);
            vo.setPackFinishRate(BigDecimal.ZERO);
            vo.setVerifyPackFinishNum(0);
            vo.setVerifyPackFinishRate(BigDecimal.ZERO);
            vo.setHdJ02FinishNum(j01Num);
            vo.setHdJ02FinishRate(vo.getJ01FinishRate());
            // 分析数据
            vo.setModelCount(modelCount);
            vo.setOnLineModelCount(onLineModelCount);
            vo.setUnLineModelCount(modelCount - onLineModelCount);
            voList.add(vo);
        });

        List<QuarterOrderProductionScheduleReportGetVo> quarterOrderProductionList = new ArrayList<>();
        if (CollUtil.isNotEmpty(voList)) {
            quarterOrderProductionList = voList.stream()
                    .sorted(Comparator.comparing(QuarterOrderProductionScheduleReportGetVo::getQuarter, Comparator.nullsLast(Comparator.naturalOrder()))).toList();
        }
        return quarterOrderProductionList;
    }


    private BigDecimal getRate(Number v1, Number v2, Integer scale) {
        if (v2.intValue() == 0) {
            return BigDecimal.valueOf(100);
        }
        BigDecimal div = NumberUtil.div(v1, v2, scale);
        BigDecimal mul = NumberUtil.mul(div, 100).setScale(0, RoundingMode.HALF_UP);
        return mul;
    }

    /**
     * @Description: 生产参数组装
     * @Author: sxm
     * @Date: 2024/4/26 15:52
     */
    private YieldDayQueryDto initYieldParam(ReportCommonQueryVo vo) {
        YieldDayQueryDto queryDto = new YieldDayQueryDto();
        queryDto.setModelId(vo.getModelId());
        queryDto.setArticleNo(vo.getArticleNo());
        queryDto.setLineId(vo.getLineId());
        queryDto.setEqMeasures(vo.getMeasure());
        // 组检产量信息
        queryDto.setEqProcessLibCode("J01");
        // 时间
        if (CollUtil.isNotEmpty(vo.getDateList())) {
            queryDto.setStartDayDate(vo.getDateList().get(0));
            queryDto.setEndDayDate(vo.getDateList().get(1));
        } else {
            queryDto.setIsDateSearch(false);
        }
        return queryDto;
    }

    /**
     * @Description: 款班组生产进度报表->生产完成信息报表货号的查询条件
     * @Author: sxm
     * @Date: 2024/4/19 10:43
     */
    @Override
    public JSONArray modelProductionScheduleOrderSearch(String getModelId) {
        List<OrderDetailsViewDto> orderDetailsViewDtoList = orderDetailsClient.queryList(OrderDetailsQueryDto.builder().eqStyleId(getModelId).build());
        if (CollUtil.isEmpty(orderDetailsViewDtoList)) {
            throw new ServiceException("该款号没有订单信息");
        }
        List<String> articleNoList = orderDetailsViewDtoList.stream().map(OrderDetailsViewDto::getArticleNo).distinct().collect(Collectors.toList());
        JSONArray jsonArray = new JSONArray();
        for (String articleNo : articleNoList) {
            JSONObject jb = new JSONObject();
            jb.put("children", null);
            jb.put("code", articleNo);
            jb.put("name", articleNo);
            jsonArray.add(jb);
        }
        return jsonArray;
    }

    /**
     * @Description: 渲染周各组完成情况报表
     * @Author: sxm
     * @Date: 2024/4/25 17:37
     */
    private JSONArray initLineFinishByWeekReport(List<HangerLineViewDto> lineList, List<String> lineIdList, List<LineFinishByWeekReportGetVo> topTable, List<LineFinishByWeekReportGetVo> downTable) {
        Map<String, LineFinishByWeekReportGetVo> lineMap = topTable.stream().collect(Collectors.toMap(LineFinishByWeekReportGetVo::getLineId, Function.identity()));
//        Map<Integer, LineFinishByWeekReportGetVo> classRoomMap = downTable.stream().collect(Collectors.toMap(LineFinishByWeekReportGetVo::getClassRoomCode, Function.identity()));

        JSONArray result = new JSONArray();
        // 上表
        JSONArray tableDataJa1 = new JSONArray();
        JSONObject tableDataJb1 = new JSONObject();
        JSONArray body1 = new JSONArray();
        // 组装表头
        JSONArray headJa = initWeekTableHead(false);
        body1.add(headJa);

        List<HangerLineViewDto> hangerLineViewDtoList = lineList.stream().filter(item -> StrUtil.isNotBlank(item.getDepartmentCodeName())).toList();
        if (CollUtil.isNotEmpty(hangerLineViewDtoList)) {

            // 根据科室分组
            Map<String, List<HangerLineViewDto>> hangerlineMap = hangerLineViewDtoList.stream().collect(Collectors.groupingBy(HangerLineViewDto::getDepartmentCodeName));

            for (String key : hangerlineMap.keySet()) {
                // 下表合计的数据
                Integer lastYieldSum = 0;
                Integer thisYieldSum = 0;
                Integer yieldSumDifference = 0;

                BigDecimal lastWeekEfficiency = BigDecimal.ZERO;
                BigDecimal thisWeekEfficiency = BigDecimal.ZERO;
                BigDecimal weekEfficiencyDifference = BigDecimal.ZERO;

                BigDecimal lastWeekProduction = BigDecimal.ZERO;
                BigDecimal thisWeekProduction = BigDecimal.ZERO;
                BigDecimal weekProductionDifference = BigDecimal.ZERO;

                BigDecimal lastWeekWage = BigDecimal.ZERO;
                BigDecimal thisWeekWage = BigDecimal.ZERO;
                BigDecimal weekWageDifference = BigDecimal.ZERO;

                BigDecimal thisWeekYieldEfficiency = BigDecimal.ZERO;

                List<HangerLineViewDto> hangerLineViewDtos = hangerlineMap.get(key);
                int i = 0;
                for (HangerLineViewDto line : hangerLineViewDtos) {
                    JSONArray jsonArray = new JSONArray();
                    if (i == 0) {
                        jsonArray.add(initJb(line.getDepartmentCodeName(), null, hangerLineViewDtos.size()));
                        i++;
                    }
                    jsonArray.add(initJb(line.getLineName()));
                    LineFinishByWeekReportGetVo vo = lineMap.get(line.getId());
                    jsonArray.add(initJb(vo.getLastWeekYield()));
                    jsonArray.add(initJb(vo.getThisWeekYield()));
                    jsonArray.add(initJb(vo.getYieldDifference()));

                    jsonArray.add(initJb(vo.getLastWeekEfficiency() + "%"));
                    jsonArray.add(initJb(vo.getThisWeekEfficiency() + "%"));
                    jsonArray.add(initJb(vo.getEfficiencyDifference() + "%"));

                    jsonArray.add(initJb(vo.getLastWeekProduction()));
                    jsonArray.add(initJb(vo.getThisWeekProduction()));
                    jsonArray.add(initJb(vo.getProductionDifference()));

                    jsonArray.add(initJb(vo.getLastWeekWage()));
                    jsonArray.add(initJb(vo.getThisWeekWage()));
                    jsonArray.add(initJb(vo.getWageDifference()));
                    jsonArray.add(initJb(vo.getThisWeekYieldEfficiency() + "%"));
                    body1.add(jsonArray);

                    // 上表合计
                    lastYieldSum += vo.getLastWeekYield();
                    thisYieldSum += vo.getThisWeekYield();
                    yieldSumDifference += vo.getYieldDifference();

                    lastWeekEfficiency = lastWeekEfficiency.add(vo.getLastWeekEfficiency());
                    thisWeekEfficiency = thisWeekEfficiency.add(vo.getThisWeekEfficiency());
                    weekEfficiencyDifference = weekEfficiencyDifference.add(vo.getEfficiencyDifference());

                    lastWeekProduction = lastWeekProduction.add(vo.getLastWeekProduction());
                    thisWeekProduction = thisWeekProduction.add(vo.getThisWeekProduction());
                    weekProductionDifference = weekProductionDifference.add(vo.getProductionDifference());

                    lastWeekWage = lastWeekWage.add(vo.getLastWeekWage());
                    thisWeekWage = thisWeekWage.add(vo.getThisWeekWage());
                    weekWageDifference = weekWageDifference.add(vo.getWageDifference());

                    thisWeekYieldEfficiency = thisWeekYieldEfficiency.add(vo.getThisWeekYieldEfficiency());
                }
                // 上表合计
                JSONArray heJi = new JSONArray();
                heJi.add(initJb("合计"));
                heJi.add(initJb(""));
                heJi.add(initJb(lastYieldSum));
                heJi.add(initJb(thisYieldSum));
                heJi.add(initJb(yieldSumDifference));
                heJi.add(initJb(lastWeekEfficiency + "%"));
                heJi.add(initJb(thisWeekEfficiency + "%"));
                heJi.add(initJb(weekEfficiencyDifference + "%"));

                heJi.add(initJb(lastWeekProduction));
                heJi.add(initJb(thisWeekProduction));
                heJi.add(initJb(weekProductionDifference));
                heJi.add(initJb(lastWeekWage));
                heJi.add(initJb(thisWeekWage));
                heJi.add(initJb(weekWageDifference));
                heJi.add(initJb(thisWeekYieldEfficiency + "%"));
                body1.add(heJi);
            }
        }


        tableDataJb1.put("type", "excel");
        tableDataJb1.put("body", body1);
        tableDataJa1.add(tableDataJb1);

        JSONObject one = new JSONObject();
        one.put("type", "table");
        one.put("title", "");
        one.put("tableData", tableDataJa1);
        result.add(one);

        return result;
    }

    /**
     * @param isTopTable 上表
     * @Description: 组装表头
     * @Author: sxm
     * @Date: 2024/4/19 10:50
     */
    private JSONArray initWeekTableHead(Boolean isTopTable) {
        JSONArray headJa = new JSONArray();
        if (isTopTable) {
            headJa.add(initJb("组别"));
        } else {
            headJa.add(initJb("课室"));
            headJa.add(initJb("组别"));
        }
        headJa.add(initJb("上周产量"));
        headJa.add(initJb("本周产量"));
        headJa.add(initJb("产量同比上周"));
        headJa.add(initJb("上周生产效率"));
        headJa.add(initJb("本周生产效率"));
        headJa.add(initJb("效率同比上周"));
        headJa.add(initJb("上周人均产值"));
        headJa.add(initJb("本周人均产值"));
        headJa.add(initJb("产值同比上周"));
        headJa.add(initJb("上周平均工资"));
        headJa.add(initJb("本周平均工资"));
        headJa.add(initJb("平均工资同比上周"));
        headJa.add(initJb("本周产量效率"));
        return headJa;
    }

    /**
     * @param isTopTable 上表
     * @Description: 组装表头
     * @Author: sxm
     * @Date: 2024/4/19 10:50
     */
    private JSONArray initDayTableHead(Boolean isTopTable) {
        JSONArray headJa = new JSONArray();
        if (isTopTable) {
            headJa.add(initJb("班组", 100));
            headJa.add(initJb("款号", 100));
            headJa.add(initJb("品牌", 100));
            headJa.add(initJb("品名", 100));
            headJa.add(initJb("类别", 100));
            headJa.add(initJb("季度", 100));
            headJa.add(initJb("应到人数", 100));
            headJa.add(initJb("实到人数", 100));
            headJa.add(initJb("计效率人员", 100));
            headJa.add(initJb("上班时间", 100));
            headJa.add(initJb("上班总工时SAH", 100));
            headJa.add(initJb("上线天数", 100));
            headJa.add(initJb("SAH", 100));
            headJa.add(initJb("核定效率", 100));
            headJa.add(initJb("核定产能", 100));
            headJa.add(initJb("实际效率", 100));
            headJa.add(initJb("实际产能", 100));
            headJa.add(initJb("完成情况", 100));
            headJa.add(initJb("台产", 100));
            headJa.add(initJb("单价", 100));
            headJa.add(initJb("总产值", 100));
            headJa.add(initJb("平均工资", 100));
            headJa.add(initJb("达成率", 100));
            headJa.add(initJb("计划目标量", 100));
            headJa.add(initJb("计划差异", 100));
            headJa.add(initJb("负责CI", 100));
            headJa.add(initJb("产出工时", 100));
            headJa.add(initJb("税前加工费", 100));
            headJa.add(initJb("个人产值", 100));
            headJa.add(initJb("在制品WIP", 100));
            headJa.add(initJb("WIP结存天数", 100));
            headJa.add(initJb("累计平均工资", 100));
            headJa.add(initJb("返工率", 100));
            headJa.add(initJb("本月平均效率", 100));
            headJa.add(initJb("达成率得分", 100));
            headJa.add(initJb("效率得分", 100));
            headJa.add(initJb("品质得分", 100));
            headJa.add(initJb("出勤率", 100));

        } else {
            headJa.add(initJb("课室", 100));
            headJa.add(initJb("效率", 100));
            headJa.add(initJb("产量", 100));
            headJa.add(initJb("应到人数", 100));
            headJa.add(initJb("实到人数", 100));
            headJa.add(initJb("记效率人数", 100));
            headJa.add(initJb("平均工资", 100));
            headJa.add(initJb("科室上班总工时SAH", 100));
            headJa.add(initJb("科室核定效率", 100));
            headJa.add(initJb("科室核定产能", 100));
            headJa.add(initJb("科室实际效率", 100));
            headJa.add(initJb("科室台产", 100));
            headJa.add(initJb("科室达成率", 100));
            headJa.add(initJb("科室计划目标量", 100));
            headJa.add(initJb("科室计划差异", 100));
            headJa.add(initJb("科室个人产值", 100));
            headJa.add(initJb("科室在制品WIP", 100));
            headJa.add(initJb("科室WIP结存天数", 100));
            headJa.add(initJb("科室累计平均工资", 100));
            headJa.add(initJb("科室返工率", 100));
            headJa.add(initJb("科室本月平均效率", 100));
            headJa.add(initJb("科室达成率得分", 100));
            headJa.add(initJb("科室效率得分", 100));
            headJa.add(initJb("科室品质得分", 100));
            headJa.add(initJb("科室出勤率", 100));
            headJa.add(initJb("科室排名", 100));
        }
        return headJa;
    }

    private JSONObject initJb(Object object) {
        JSONObject jb = new JSONObject();
        jb.put("text", object);
        return jb;
    }

    private JSONObject initJb(Object object, Integer width) {
        JSONObject jb = new JSONObject();
        jb.put("text", object);
        jb.put("style", "min-width:" + width + "px");
        return jb;
    }

    private JSONObject initJb(Object object, Integer colspan, Integer rowspan) {
        JSONObject jb = new JSONObject();
        jb.put("text", object);
        if (colspan != null) {
            jb.put("colspan", colspan);
        }
        if (rowspan != null) {
            jb.put("rowspan", rowspan);
        }
        return jb;
    }

    private JSONObject initJb(Object object, Integer colspan, Integer rowspan, String style) {
        JSONObject jb = new JSONObject();
        jb.put("text", object);
        if (colspan != null) {
            jb.put("colspan", colspan);
        }
        if (rowspan != null) {
            jb.put("rowspan", rowspan);
        }
        if (style != null) {
            jb.put("style", style);
        }
        return jb;
    }

    /**
     * @Description: 周各组完成情况按课室汇总
     * @Author: sxm
     * @Date: 2024/4/24 17:15
     */
    private List<LineFinishByWeekReportGetVo> getTotal(List<LineFinishByWeekReportGetVo> lineFinishByWeekDataList) {
        List<LineFinishByWeekReportGetVo> result = new ArrayList<>();
        for (ClassRoom classRoom : ClassRoom.values()) {
            List<String> lineIdList = classRoom.getLineIdList();
            List<LineFinishByWeekReportGetVo> byThisClassRoomList = lineFinishByWeekDataList.stream().filter(item -> lineIdList.contains(item.getLineId())).collect(Collectors.toList());
            int lastWeekSum = 0;
            int thisWeekSum = 0;

            BigDecimal lastWeekEfficiency = BigDecimal.ZERO;
            BigDecimal thisWeekEfficiency = BigDecimal.ZERO;

            BigDecimal lastWeekProduction = BigDecimal.ZERO;
            BigDecimal thisWeekProduction = BigDecimal.ZERO;

            BigDecimal lastWeekWage = BigDecimal.ZERO;
            BigDecimal thisWeekWage = BigDecimal.ZERO;

            BigDecimal thisWeekYieldEfficiency = BigDecimal.ZERO;
            // 上周产量
            for (LineFinishByWeekReportGetVo vo : byThisClassRoomList) {
                lastWeekSum += vo.getLastWeekYield();
                thisWeekSum += vo.getThisWeekYield();

                lastWeekEfficiency = lastWeekEfficiency.add(vo.getLastWeekEfficiency());
                thisWeekEfficiency = thisWeekEfficiency.add(vo.getThisWeekEfficiency());

                lastWeekProduction = lastWeekProduction.add(vo.getLastWeekProduction());
                thisWeekProduction = thisWeekProduction.add(vo.getThisWeekProduction());

                lastWeekWage = lastWeekWage.add(vo.getLastWeekWage());
                thisWeekWage = thisWeekWage.add(vo.getThisWeekWage());

                thisWeekYieldEfficiency = thisWeekYieldEfficiency.add(vo.getThisWeekYieldEfficiency());
            }

            LineFinishByWeekReportGetVo model = new LineFinishByWeekReportGetVo();
            model.setClassRoomCode(classRoom.getCode());
            model.setClassRoom(classRoom.getName());
            model.setLastWeekYield(lastWeekSum);
            model.setThisWeekYield(thisWeekSum);
            model.setYieldDifference(thisWeekSum - lastWeekSum);

            model.setLastWeekEfficiency(NumberUtil.div(lastWeekEfficiency, lineIdList.size(), 2));
            model.setThisWeekEfficiency(NumberUtil.div(thisWeekEfficiency, lineIdList.size(), 2));
            model.setEfficiencyDifference(model.getThisWeekEfficiency().subtract(model.getLastWeekEfficiency()));

            model.setLastWeekProduction(NumberUtil.div(lastWeekProduction, lineIdList.size(), 2));
            model.setThisWeekProduction(NumberUtil.div(thisWeekProduction, lineIdList.size(), 2));
            model.setProductionDifference(model.getThisWeekProduction().subtract(model.getLastWeekProduction()));

            model.setLastWeekWage(NumberUtil.div(lastWeekWage, lineIdList.size(), 2));
            model.setThisWeekWage(NumberUtil.div(thisWeekWage, lineIdList.size(), 2));
            model.setWageDifference(model.getThisWeekWage().subtract(model.getLastWeekWage()));

            model.setThisWeekYieldEfficiency(NumberUtil.div(thisWeekYieldEfficiency, lineIdList.size(), 2));
            result.add(model);
        }
        return result;
    }

    /**
     * @Description: 周各组完成情况
     * @Author: sxm
     * @Date: 2024/4/24 16:22
     */
    private List<LineFinishByWeekReportGetVo> getLineFinishByWeekData(ReportCommonQueryVo vo, List<HangerLineViewDto> lineList) {
        List<LineFinishByWeekReportGetVo> result = new ArrayList<>();
        if (CollUtil.isEmpty(vo.getWeeksDateList())) {
            return Collections.emptyList();
        }
        WeekDataParamMap weekDataResult = getWeekDataParamMap(vo, lineList);

        for (HangerLineViewDto line : lineList) {
//            int lastWeekSum = 0;
//            int thisWeekSum = 0;
//            BigDecimal lastWeekEfficiency = BigDecimal.ZERO;
//            BigDecimal thisWeekEfficiency = BigDecimal.ZERO;
//            BigDecimal lastWeekProduction = BigDecimal.ZERO;
//            BigDecimal thisWeekProduction = BigDecimal.ZERO;
//            BigDecimal lastWeekWage = BigDecimal.ZERO;
//            BigDecimal thisWeekWage = BigDecimal.ZERO;
//            BigDecimal thisWeekYieldEfficiency = BigDecimal.ZERO;

            LineFinishByWeekReportGetVo model = new LineFinishByWeekReportGetVo();

            model.setLastWeekYield(0);
            model.setThisWeekYield(0);

            model.setLastWeekProduction(BigDecimal.ZERO);
            model.setLastWeekWage(BigDecimal.ZERO);

            model.setLastWeekEfficiency(BigDecimal.ZERO);
            model.setThisWeekEfficiency(BigDecimal.ZERO);

            model.setThisWeekProduction(BigDecimal.ZERO);
            model.setThisWeekWage(BigDecimal.ZERO);

            model.setThisWeekYieldEfficiency(BigDecimal.ZERO);

            model.setLineId(line.getId());
            model.setLineName(line.getLineName());

            setProductionAndWage(weekDataResult, line, model);

            // 上周效率    改成 上周平均效率==（产量*SAH）/（出勤人数*出勤时间*出勤天数）
            setLastWeekYieldAndEfficiency(weekDataResult, line, model);

            setThisWeekProductionAndWage(weekDataResult, line, model);
            // 本周效率相关
            setThisEfficiency(weekDataResult, line, model);

            model.setYieldDifference(model.getThisWeekYield() - model.getLastWeekYield());
            model.setEfficiencyDifference(model.getThisWeekEfficiency().subtract(model.getLastWeekEfficiency()));
            model.setProductionDifference(model.getThisWeekProduction().subtract(model.getLastWeekProduction()));
            model.setWageDifference(model.getThisWeekWage().subtract(model.getLastWeekWage()));

            result.add(model);
        }
        return result;
    }


    private WeekDataParamMap getWeekDataParamMap(ReportCommonQueryVo vo, List<HangerLineViewDto> lineList) {
        String[] weekDateList = vo.getWeeksDateList().get(2).split(",");
        LocalDate thisWeekStart = LocalDate.parse(weekDateList[0], DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate thisWeekEnd = LocalDate.parse(weekDateList[1], DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate lastWeekStart = thisWeekStart.plusDays(-7);
        LocalDate lastWeekEnd = thisWeekEnd.plusDays(-7);

        // AT01-AT16的产线id
        List<String> lineIdList = getLineIdList(vo);
        // 上周的所有产量信息
        Map<String, List<YieldDayViewDto>> lastAllYieldMap = new HashMap<>();
        // 上周的组检信息
        Map<String, List<YieldDayViewDto>> lastJ01YieldMap = new HashMap<>();
        Map<String, BigDecimal> lastProcessPriceMap = new HashMap<>();
        List<String> lastArticleNoList = new ArrayList<>();
        List<String> lastModelIdList = new ArrayList<>();
        List<YieldDayViewDto> lastWeekYieldDayList = yieldDayClient.queryList(YieldDayQueryDto.builder().lineIdList(lineIdList).startDayDate(lastWeekStart).endDayDate(lastWeekEnd).build());
        if (CollUtil.isNotEmpty(lastWeekYieldDayList)) {
            lastAllYieldMap = lastWeekYieldDayList.stream().collect(Collectors.groupingBy(item -> item.getLineId()));
            List<YieldDayViewDto> J01YieldList = lastWeekYieldDayList.stream().filter(item -> "J01".equals(item.getProcessLibCode())).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(J01YieldList)) {
                lastJ01YieldMap = J01YieldList.stream().collect(Collectors.groupingBy(item -> item.getLineId()));
                lastArticleNoList = J01YieldList.stream().map(YieldDayViewDto::getArticleNo).distinct().collect(Collectors.toList());
                lastModelIdList = J01YieldList.stream().map(YieldDayViewDto::getModelId).distinct().collect(Collectors.toList());
            }
            lastProcessPriceMap = getProcessPrice(lastWeekYieldDayList);
        }

        // 本周的产量信息
        Map<String, List<YieldDayViewDto>> thisAllYieldMap = new HashMap<>();
        // 上周的组检信息
        Map<String, List<YieldDayViewDto>> thisJ01YieldMap = new HashMap<>();
        Map<String, BigDecimal> thisProcessPriceMap = new HashMap<>();
        List<String> thisArticleNoList = new ArrayList<>();
        List<String> thisModelIdList = new ArrayList<>();
        List<YieldDayViewDto> thisWeekYieldDayList = yieldDayClient.queryList(YieldDayQueryDto.builder().lineIdList(lineIdList).startDayDate(thisWeekStart).endDayDate(thisWeekEnd).build());
        if (CollUtil.isNotEmpty(thisWeekYieldDayList)) {
            thisAllYieldMap = thisWeekYieldDayList.stream().collect(Collectors.groupingBy(item -> item.getLineId()));
            List<YieldDayViewDto> J01YieldList = thisWeekYieldDayList.stream().filter(item -> "J01".equals(item.getProcessLibCode())).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(J01YieldList)) {
                thisJ01YieldMap = J01YieldList.stream().collect(Collectors.groupingBy(item -> item.getLineId()));
                thisArticleNoList = J01YieldList.stream().map(YieldDayViewDto::getArticleNo).distinct().collect(Collectors.toList());
                thisModelIdList = J01YieldList.stream().map(YieldDayViewDto::getModelId).distinct().collect(Collectors.toList());
            }
            thisProcessPriceMap = getProcessPrice(thisWeekYieldDayList);
        }


        List<String> deptIdList = lineList.stream().map(HangerLineViewDto::getDeptId).distinct().collect(Collectors.toList());

        // 默认一天工作时间的分钟数 11个小时  上周工作时间
        Map<String, List<CalendarSettingDeptViewDto>> lastcalendarSettingDeptViewDtoMap = getLastcalendarSettingDeptViewDtoMap(lastWeekStart, deptIdList);

        // 本周工作时间
        Map<String, List<CalendarSettingDeptViewDto>> thiscalendarSettingDeptViewDtoMap = getLastcalendarSettingDeptViewDtoMap(thisWeekStart, deptIdList);

        // 上周出勤人数
        Map<String, List<KanbanMaintainViewDto>> lastMaintainMap = new HashMap<>();
        List<KanbanMaintainViewDto> lastMaintainList = maintainClient.queryList(KanbanMaintainQueryDto.builder().lineIdList(lineIdList).startMaintainDate(lastWeekStart).endMaintainDate(lastWeekEnd).build());
        if (CollUtil.isNotEmpty(lastMaintainList)) {
            lastMaintainMap = lastMaintainList.stream().collect(Collectors.groupingBy(item -> item.getLineId()));
        }
        // 本周出勤人数
        Map<String, List<KanbanMaintainViewDto>> thisMaintainMap = new HashMap<>();
        List<KanbanMaintainViewDto> thisMaintainList = maintainClient.queryList(KanbanMaintainQueryDto.builder().lineIdList(lineIdList).startMaintainDate(thisWeekStart).endMaintainDate(thisWeekEnd).build());
        if (CollUtil.isNotEmpty(thisMaintainList)) {
            thisMaintainMap = thisMaintainList.stream().collect(Collectors.groupingBy(item -> item.getLineId()));
        }

        // 上周人均产值
        Map<String, List<BigDecimal>> lastPerCapitaWageMap = new HashMap<>();
        if (CollUtil.isNotEmpty(lastArticleNoList) && CollUtil.isNotEmpty(lastModelIdList)) {
            List<ModelAnalysisArticleStatusViewDto> lastModelAnalysisArticleStatusViewDtos = modelAnalysisArticleStatusClient
                    .queryList(ModelAnalysisArticleStatusQueryDto.builder().articleNoList(lastArticleNoList).build());
            lastPerCapitaWageMap = perCapitaWage(lastJ01YieldMap, lastModelIdList, lastMaintainMap, lastModelAnalysisArticleStatusViewDtos);
        }


        // 本周人均产值
        Map<String, List<BigDecimal>> thisPerCapitaWageMap = new HashMap<>();
        if (CollUtil.isNotEmpty(thisArticleNoList) && CollUtil.isNotEmpty(thisModelIdList)) {
            List<ModelAnalysisArticleStatusViewDto> thisModelAnalysisArticleStatusViewDtos = modelAnalysisArticleStatusClient
                    .queryList(ModelAnalysisArticleStatusQueryDto.builder().articleNoList(thisArticleNoList).build());
            thisPerCapitaWageMap = perCapitaWage(thisJ01YieldMap, thisModelIdList, thisMaintainMap, thisModelAnalysisArticleStatusViewDtos);
        }

        // 上周产量目标
        Map<String, List<KanbanMaintainDetailViewDto>> lastMaintainDetailMap = new HashMap<>();
        List<KanbanMaintainDetailViewDto> lastMaintainDetailList = maintainDetailClient.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(lastWeekStart).endMaintainDate(lastWeekEnd).build());
        if (CollUtil.isNotEmpty(lastMaintainDetailList)) {
            lastMaintainDetailMap = lastMaintainDetailList.stream().collect(Collectors.groupingBy(item -> item.getLineId()));
        }
        // 本周产量目标
        Map<String, List<KanbanMaintainDetailViewDto>> thisMaintainDetailMap = new HashMap<>();
        List<KanbanMaintainDetailViewDto> thisMaintainDetailList = maintainDetailClient.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(thisWeekStart).endMaintainDate(thisWeekEnd).build());
        if (CollUtil.isNotEmpty(thisMaintainDetailList)) {
            thisMaintainDetailMap = thisMaintainDetailList.stream().collect(Collectors.groupingBy(item -> item.getLineId()));
        }
        WeekDataParamMap weekDataResult = new WeekDataParamMap(lastAllYieldMap, lastJ01YieldMap, lastProcessPriceMap, thisAllYieldMap, thisJ01YieldMap, thisProcessPriceMap, lastcalendarSettingDeptViewDtoMap, thiscalendarSettingDeptViewDtoMap, lastMaintainMap, thisMaintainMap, lastPerCapitaWageMap, thisPerCapitaWageMap, lastMaintainDetailMap, thisMaintainDetailMap);
        return weekDataResult;
    }

    private Map<String, List<CalendarSettingDeptViewDto>> getLastcalendarSettingDeptViewDtoMap(LocalDate lastWeekStart, List<String> deptIdList) {
        List<CalendarSettingDeptViewDto> lastcalendarSettingDeptViewDtos = calendarSettingDeptClient.queryList(CalendarSettingDeptQueryDto.builder().accountDeptIdList(deptIdList).solarCalendarTime(lastWeekStart).build());
        Map<String, List<CalendarSettingDeptViewDto>> lastcalendarSettingDeptViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(lastcalendarSettingDeptViewDtos)) {
            lastcalendarSettingDeptViewDtoMap = lastcalendarSettingDeptViewDtos.stream().collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getAccountDeptId));
        }
        return lastcalendarSettingDeptViewDtoMap;
    }

    private List<String> getLineIdList(ReportCommonQueryVo vo) {
        List<String> lineIdList = new ArrayList<>();
        if (StrUtil.isNotBlank(vo.getLineId())) {
            lineIdList.add(vo.getLineId());
        } else {
            lineIdList = ClassRoom.getAllLineId();
        }
        return lineIdList;
    }

    private record WeekDataParamMap(Map<String, List<YieldDayViewDto>> lastAllYieldMap,
                                    Map<String, List<YieldDayViewDto>> lastJ01YieldMap,
                                    Map<String, BigDecimal> lastProcessPriceMap,
                                    Map<String, List<YieldDayViewDto>> thisAllYieldMap,
                                    Map<String, List<YieldDayViewDto>> thisJ01YieldMap,
                                    Map<String, BigDecimal> thisProcessPriceMap,
                                    Map<String, List<CalendarSettingDeptViewDto>> lastcalendarSettingDeptViewDtoMap,
                                    Map<String, List<CalendarSettingDeptViewDto>> thiscalendarSettingDeptViewDtoMap,
                                    Map<String, List<KanbanMaintainViewDto>> lastMaintainMap,
                                    Map<String, List<KanbanMaintainViewDto>> thisMaintainMap,
                                    Map<String, List<BigDecimal>> lastPerCapitaWageMap,
                                    Map<String, List<BigDecimal>> thisPerCapitaWageMap,
                                    Map<String, List<KanbanMaintainDetailViewDto>> lastMaintainDetailMap,
                                    Map<String, List<KanbanMaintainDetailViewDto>> thisMaintainDetailMap) {
    }

    /**
     * 人均工资
     *
     * @param thisJ01YieldMap                    这张j01产量图
     * @param thisModelIdList                    此型号id列表
     * @param maintainMap                        维护地图
     * @param modelAnalysisArticleStatusViewDtos 模型分析文章状态视图dtos
     * @return {@link Map }<{@link String },{@link List }<{@link BigDecimal }>>
     * @author lifuhao
     * @date 2024/08/26 13:58:22
     */
    private Map<String, List<BigDecimal>> perCapitaWage(Map<String, List<YieldDayViewDto>> thisJ01YieldMap, List<String> thisModelIdList,
                                                        Map<String, List<KanbanMaintainViewDto>> maintainMap, List<ModelAnalysisArticleStatusViewDto> modelAnalysisArticleStatusViewDtos) {
        Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysisProcessViewDtoMap = getProcessViewDtoMap(thisModelIdList);
        Map<String, List<ModelAnalysisArticleStatusViewDto>> modelAnalysisStatusMap = getModelAnalysisStatusMap(modelAnalysisArticleStatusViewDtos);
        Map<String, List<BigDecimal>> perCapitaWageMap = new HashMap<>();
        // 根据上周生产的货号信息 去拿到 工价创建货号状态表里面的加工费,  人均产值=税前加工费*台产
        thisJ01YieldMap.forEach((k, v) -> {
            //计效率人数
            BigDecimal attendance = getAttendance(maintainMap, k);
            List<String> ArticleNoList = v.stream().map(YieldDayViewDto::getArticleNo).distinct().toList();
            BigDecimal perCapitaSum = BigDecimal.ZERO;
            BigDecimal perCapitaWagesSum = BigDecimal.ZERO;
            for (String articleNo : ArticleNoList) {
                if (modelAnalysisStatusMap.containsKey(articleNo)) {
                    ModelAnalysisArticleStatusViewDto modelAnalysisArticleStatusViewDto = modelAnalysisStatusMap.get(articleNo).get(0);
                    //人均产值逻辑
                    perCapitaSum = getPerCapitaSum(articleNo, modelAnalysisProcessViewDtoMap, modelAnalysisArticleStatusViewDto, perCapitaSum);
                    // 人均工资的逻辑  人均工资 =（生产单价*实际产能）/（计效率人数*出勤天数）
                    perCapitaWagesSum = getPerCapitaWagesSum(v, articleNo, modelAnalysisArticleStatusViewDto, perCapitaWagesSum);
                }
            }
            // 生产多个货号的话 取平均值 人均产值合计/货号数量
            BigDecimal average = BigDecimal.ZERO;
            if (perCapitaSum.compareTo(BigDecimal.ZERO) > 0 && !ArticleNoList.isEmpty()) {
                average = perCapitaSum.divide(new BigDecimal(ArticleNoList.size()), 2, RoundingMode.HALF_UP);
            }

            // 生产多个货号的话 取平均值 生产单价*实际产能 合计/货号数量
            BigDecimal averageWagesEnd = getWagesEnd(perCapitaWagesSum, ArticleNoList, attendance);
            List<BigDecimal> list = new ArrayList<>();
            list.add(average);
            list.add(averageWagesEnd);
            perCapitaWageMap.put(k, list);
        });

        return perCapitaWageMap;
    }

    private static BigDecimal getPerCapitaWagesSum(List<YieldDayViewDto> v, String articleNo, ModelAnalysisArticleStatusViewDto modelAnalysisArticleStatusViewDto, BigDecimal perCapitaWagesSum) {
        //生产单价
        BigDecimal laborCosts = modelAnalysisArticleStatusViewDto.getLaborCosts();
        //实际产能
        int realityYield = v.stream().filter(s -> s.getArticleNo().equals(articleNo)).mapToInt(YieldDayViewDto::getDayNum).sum();

        if (laborCosts.compareTo(BigDecimal.ZERO) > 0 && realityYield > 0) {
            perCapitaWagesSum = perCapitaWagesSum.add(laborCosts.multiply(new BigDecimal(realityYield)).setScale(2, RoundingMode.HALF_UP));
        }
        return perCapitaWagesSum;
    }

    private BigDecimal getPerCapitaSum(String articleNo, Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysisProcessViewDtoMap, ModelAnalysisArticleStatusViewDto modelAnalysisArticleStatusViewDto, BigDecimal perCapitaSum) {
        if (modelAnalysisProcessViewDtoMap.containsKey(articleNo + "-" + modelAnalysisArticleStatusViewDto.getAnalysisId())) {
            List<ModelAnalysisProcessViewDto> processViewDtoList = modelAnalysisProcessViewDtoMap
                    .get(articleNo + "-" + modelAnalysisArticleStatusViewDto.getAnalysisId());
            if (CollUtil.isNotEmpty(processViewDtoList)) {
                // 缝制工时合计
                Integer standTime = processViewDtoList.stream().map(ModelAnalysisProcessViewDto::getStandTime)
                        .filter(Objects::nonNull)
                        .reduce(Integer::sum)
                        .orElse(0);
                // 台产=10/车缝工时
                BigDecimal targetCount = getConvertInto(standTime);
                // 税前加工费
                BigDecimal laborCosts = modelAnalysisArticleStatusViewDto.getLaborCosts();
                // 人均产值=税前加工费*台产
                if (laborCosts != null && targetCount.compareTo(BigDecimal.ZERO) > 0 && laborCosts.compareTo(BigDecimal.ZERO) > 0) {
                    BigDecimal wage = laborCosts.multiply(targetCount).setScale(2, RoundingMode.HALF_UP);
                    perCapitaSum = perCapitaSum.add(wage);
                }
            }
        }
        return perCapitaSum;
    }

    private static Map<String, List<ModelAnalysisArticleStatusViewDto>> getModelAnalysisStatusMap(List<ModelAnalysisArticleStatusViewDto> modelAnalysisArticleStatusViewDtos) {
        Map<String, List<ModelAnalysisArticleStatusViewDto>> modelAnalysisStatusMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelAnalysisArticleStatusViewDtos)) {
            modelAnalysisStatusMap = modelAnalysisArticleStatusViewDtos.stream().collect(Collectors.groupingBy(ModelAnalysisArticleStatusViewDto::getArticleNo));
        }
        return modelAnalysisStatusMap;
    }

    private Map<String, List<ModelAnalysisProcessViewDto>> getProcessViewDtoMap(List<String> thisModelIdList) {
        Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysisProcessViewDtoMap = new HashMap<>();
        List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos = processClient.queryList(thisModelIdList);
        if (CollUtil.isNotEmpty(modelAnalysisProcessViewDtos)) {
            modelAnalysisProcessViewDtoMap = modelAnalysisProcessViewDtos.stream().filter(item -> "吊挂".equals(item.getWorkshopName())).collect(Collectors.groupingBy(item -> item.getArticleNo() + "-" + item.getAnalysisId()));
        }
        return modelAnalysisProcessViewDtoMap;
    }

    private static BigDecimal getAttendance(Map<String, List<KanbanMaintainViewDto>> maintainMap, String k) {
        BigDecimal attendance = BigDecimal.ZERO;
        if (maintainMap.containsKey(k)) {
            List<KanbanMaintainViewDto> kanbanMaintainViewDtos = maintainMap.get(k);
            List<KanbanMaintainViewDto> kanbanMaintainViewDtoList = kanbanMaintainViewDtos.stream().sorted(Comparator.comparing(KanbanMaintainViewDto::getMaintainDate, Comparator.reverseOrder())).collect(Collectors.toList());
            attendance = attendance.add(new BigDecimal(kanbanMaintainViewDtoList.get(0).getAttendance()));
        }
        return attendance;
    }

    private static BigDecimal getWagesEnd(BigDecimal perCapitaWagesSum, List<String> ArticleNoList, BigDecimal attendance) {
        BigDecimal averageWages = BigDecimal.ZERO;
        if (perCapitaWagesSum.compareTo(BigDecimal.ZERO) > 0 && !ArticleNoList.isEmpty()) {
            averageWages = perCapitaWagesSum.divide(new BigDecimal(ArticleNoList.size()), 2, RoundingMode.HALF_UP);
        }
        BigDecimal averageWagesEnd = BigDecimal.ZERO;
        if (averageWages.compareTo(BigDecimal.ZERO) > 0 && attendance.compareTo(BigDecimal.ZERO) > 0) {
            averageWagesEnd = averageWages.divide(attendance.multiply(new BigDecimal(6)), 2, RoundingMode.HALF_UP);
        }
        return averageWagesEnd;
    }

    /**
     * @Description: 渲染班组日产量效率报表
     * @Author: sxm
     * @Date: 2024/4/25 17:38
     */
    private JSONArray initLineFinishByDayReport(List<LineFinishByDayReportGetVo> topList, List<LineFinishByDayReportGetVo> downList) {
        JSONArray result = new JSONArray();
        // 上表
        JSONArray tableDataJa1 = new JSONArray();
        JSONObject tableDataJb1 = new JSONObject();
        JSONArray body1 = new JSONArray();
        // 组装表头
        body1.add(initDayTableHead(true));
        // 应到人数合计
        Integer supposedPeopleNumSum = 0;
        // 实到人数合计
        Integer attendancePeopleNumSum = 0;
        // 计效率人数合计
        Integer efficiencyPeopleNumSum = 0;
        // 核定产能合计
        Integer planYieldSum = 0;
        // 实际产能合计
        Integer realityYieldSum = 0;
        // 完成情况合计
        Integer yieldDifferenceSum = 0;
        // 单价合计
        BigDecimal priceSum = BigDecimal.ZERO;
        // 总产值合计
        BigDecimal totalYieldPriceSum = BigDecimal.ZERO;
        // 平均工资合计
        BigDecimal avgWageSum = BigDecimal.ZERO;
        // SAH值
        Integer workTimeSah = 0;
        //核定效率
        BigDecimal planEfficiency = BigDecimal.ZERO;
        //实际效率
        BigDecimal realityEfficiency = BigDecimal.ZERO;
        //台产
        BigDecimal yieldByUnit = BigDecimal.ZERO;
        //达成率
        BigDecimal finishRate = BigDecimal.ZERO;
        //计划目标量
        Integer planNum = 0;
        //计划差异
        Integer planDifference = 0;
        //个人产值
        BigDecimal personalYieldPrice = BigDecimal.ZERO;
        //wip
        Integer wip = 0;
        //wip结存天数
        BigDecimal wipDays = BigDecimal.ZERO;
        //累计平均工资
        BigDecimal avgWageTotal = BigDecimal.ZERO;
        //返工率
        BigDecimal reworkRate = BigDecimal.ZERO;
        //本月平均效率
        BigDecimal avgEfficiency = BigDecimal.ZERO;
        //达成率得分
        BigDecimal finishRateScore = BigDecimal.ZERO;
        //效率得分
        BigDecimal efficiencyScore = BigDecimal.ZERO;
        //品质得分
        BigDecimal qualityScore = BigDecimal.ZERO;
        //出勤率
        BigDecimal attendanceRate = BigDecimal.ZERO;
//        List<String> sortLineList = topList.stream().sorted(Comparator.comparing(LineFinishByDayReportGetVo::getLineSort)).map(LineFinishByDayReportGetVo::getLineId).distinct().toList();
        List<String> sortLineList = topList.stream().sorted(Comparator.comparing(LineFinishByDayReportGetVo::getLineSort)).filter(s -> StrUtil.isNotBlank(s.getDeptId())).map(LineFinishByDayReportGetVo::getDeptId).distinct().toList();
        // 组装产线的数据
//        Map<String, List<LineFinishByDayReportGetVo>> collect = topList.stream().collect(Collectors.groupingBy(LineFinishByDayReportGetVo::getLineId));
        Map<String, List<LineFinishByDayReportGetVo>> collect = topList.stream().collect(Collectors.groupingBy(LineFinishByDayReportGetVo::getDeptId));
        for (String lineId : sortLineList) {
            List<LineFinishByDayReportGetVo> tmpList = collect.get(lineId);
            for (int i = 0; i < tmpList.size(); i++) {
                JSONArray jsonArray = new JSONArray();
                if (tmpList.size() > 1) {
                    if (i == 0) {
//                        jsonArray.add(initJb(tmpList.get(i).getLineName(), null, tmpList.size()));
                        jsonArray.add(initJb(tmpList.get(i).getDeptName(), null, tmpList.size()));
                    }
                } else {
//                    jsonArray.add(initJb(tmpList.get(i).getLineName()));
                    jsonArray.add(initJb(tmpList.get(i).getDeptName()));
                }
                jsonArray.add(initJb(tmpList.get(i).getModelCode()));
                jsonArray.add(initJb(tmpList.get(i).getBrandName()));
                jsonArray.add(initJb(tmpList.get(i).getStyleClassifyName()));
                jsonArray.add(initJb(tmpList.get(i).getKnitWovenDictionaryDetailName()));
                jsonArray.add(initJb(tmpList.get(i).getQuarterDictionaryDetailName()));
                jsonArray.add(initJb(tmpList.get(i).getSupposedPeopleNum()));
                jsonArray.add(initJb(tmpList.get(i).getAttendancePeopleNum()));
                jsonArray.add(initJb(tmpList.get(i).getEfficiencyPeopleNum()));
                if (tmpList.size() > 1) {
                    if (i == 0) {
//                        jsonArray.add(initJb(tmpList.get(i).getSupposedPeopleNum(),null, tmpList.size()));
//                        jsonArray.add(initJb(tmpList.get(i).getAttendancePeopleNum(),null, tmpList.size()));
//                        jsonArray.add(initJb(tmpList.get(i).getEfficiencyPeopleNum(),null, tmpList.size()));
                        jsonArray.add(initJb(tmpList.get(i).getWorkTime(), null, tmpList.size()));
                        jsonArray.add(initJb(tmpList.get(i).getWorkTimeSAH(), null, tmpList.size()));
                    }
                } else {
//                    jsonArray.add(initJb(tmpList.get(i).getSupposedPeopleNum()));
//                    jsonArray.add(initJb(tmpList.get(i).getAttendancePeopleNum()));
//                    jsonArray.add(initJb(tmpList.get(i).getEfficiencyPeopleNum()));
                    jsonArray.add(initJb(tmpList.get(i).getWorkTime()));
                    jsonArray.add(initJb(tmpList.get(i).getWorkTimeSAH()));
                }
                jsonArray.add(initJb(tmpList.get(i).getWorkDay()));
                jsonArray.add(initJb(tmpList.get(i).getSAH()));
                jsonArray.add(initJb(tmpList.get(i).getPlanEfficiency() + "%"));
                jsonArray.add(initJb(tmpList.get(i).getPlanYield()));
                jsonArray.add(initJb(tmpList.get(i).getRealityEfficiency() + "%"));
                jsonArray.add(initJb(tmpList.get(i).getRealityYield()));
                jsonArray.add(initJb(tmpList.get(i).getYieldDifference()));
//                if (tmpList.size() > 1) {
//                    if (i == 0) {
//                        jsonArray.add(initJb(tmpList.get(i).getYieldByUnit(), null, tmpList.size()));
//                    }
//                } else {
//                    jsonArray.add(initJb(tmpList.get(i).getYieldByUnit()));
//                }
                jsonArray.add(initJb(tmpList.get(i).getYieldByUnit()));
                jsonArray.add(initJb(tmpList.get(i).getPrice()));
                jsonArray.add(initJb(tmpList.get(i).getTotalYieldPrice()));
                jsonArray.add(initJb(tmpList.get(i).getAvgWage()));
                jsonArray.add(initJb(tmpList.get(i).getFinishRate() + "%"));
                jsonArray.add(initJb(tmpList.get(i).getPlanNum()));
                jsonArray.add(initJb(tmpList.get(i).getPlanDifference()));
                jsonArray.add(initJb(tmpList.get(i).getResponsibleCi()));
                jsonArray.add(initJb(tmpList.get(i).getOutputTime()));
                jsonArray.add(initJb(tmpList.get(i).getPreTaxProcessingFee()));
                jsonArray.add(initJb(tmpList.get(i).getPersonalYieldPrice()));
                jsonArray.add(initJb(tmpList.get(i).getWip()));
                jsonArray.add(initJb(tmpList.get(i).getWipDays()));
                jsonArray.add(initJb(tmpList.get(i).getAvgWageTotal()));
                jsonArray.add(initJb(tmpList.get(i).getReworkRate() + "%"));
                jsonArray.add(initJb(tmpList.get(i).getAvgEfficiency() + "%"));
                jsonArray.add(initJb(tmpList.get(i).getFinishRateScore()));
                jsonArray.add(initJb(tmpList.get(i).getEfficiencyScore()));
                jsonArray.add(initJb(tmpList.get(i).getQualityScore()));
                jsonArray.add(initJb(tmpList.get(i).getAttendanceRate()));
                body1.add(jsonArray);

                // 上表合计
                supposedPeopleNumSum += tmpList.get(i).getSupposedPeopleNum();
                attendancePeopleNumSum += tmpList.get(i).getAttendancePeopleNum();
                efficiencyPeopleNumSum += tmpList.get(i).getEfficiencyPeopleNum();
                planYieldSum += tmpList.get(i).getPlanYield();
                realityYieldSum += tmpList.get(i).getRealityYield();
                yieldDifferenceSum += tmpList.get(i).getYieldDifference();
                totalYieldPriceSum = totalYieldPriceSum.add(tmpList.get(i).getTotalYieldPrice());
                avgWageSum = avgWageSum.add(tmpList.get(i).getAvgWage());
                workTimeSah = workTimeSah + tmpList.get(i).getWorkTimeSAH();
                planEfficiency = planEfficiency.add(tmpList.get(i).getPlanEfficiency());
                realityEfficiency = realityEfficiency.add(tmpList.get(i).getRealityEfficiency());
                if (i == 0) {
                    yieldByUnit = yieldByUnit.add(tmpList.get(i).getYieldByUnit());
                }
                finishRate = finishRate.add(tmpList.get(i).getFinishRate());
                planNum = planNum + tmpList.get(i).getPlanNum();
                planDifference = planDifference + tmpList.get(i).getPlanDifference();
                personalYieldPrice = personalYieldPrice.add(tmpList.get(i).getPersonalYieldPrice());
                wip = wip + tmpList.get(i).getWip();
                wipDays = wipDays.add(tmpList.get(i).getWipDays());
                if (tmpList.get(i).getAvgWageTotal() != null) {
                    avgWageTotal = avgWageTotal.add(tmpList.get(i).getAvgWageTotal());
                }
                reworkRate = reworkRate.add(tmpList.get(i).getReworkRate());
                if (tmpList.get(i).getAvgEfficiency() != null) {
                    avgEfficiency = avgEfficiency.add(tmpList.get(i).getAvgEfficiency());
                }
                finishRateScore = finishRateScore.add(tmpList.get(i).getFinishRateScore());
                efficiencyScore = efficiencyScore.add(tmpList.get(i).getEfficiencyScore());
                qualityScore = qualityScore.add(tmpList.get(i).getQualityScore());
                attendanceRate = attendanceRate.add(tmpList.get(i).getAttendanceRate());
                priceSum = priceSum.add(tmpList.get(i).getPrice());
            }
        }
//        for (Map.Entry<String, List<LineFinishByDayReportGetVo>> entry : collect.entrySet()){
//            List<LineFinishByDayReportGetVo> tmpList = entry.getValue();
//            for (int i = 0; i < tmpList.size(); i++) {
//                JSONArray jsonArray = new JSONArray();
//                if (tmpList.size() > 1) {
//                    if (i == 0) {
//                        jsonArray.add(initJb(tmpList.get(i).getLineName(),null,tmpList.size()));
//                    }
//                }else {
//                    jsonArray.add(initJb(tmpList.get(i).getLineName()));
//                }
//                jsonArray.add(initJb(tmpList.get(i).getModelCode()));
//                jsonArray.add(initJb(tmpList.get(i).getBrandName()));
//                jsonArray.add(initJb(tmpList.get(i).getStyleClassifyName()));
//                jsonArray.add(initJb(tmpList.get(i).getKnitWovenDictionaryDetailName()));
//                jsonArray.add(initJb(tmpList.get(i).getQuarterDictionaryDetailName()));
//                jsonArray.add(initJb(tmpList.get(i).getSupposedPeopleNum()));
//                jsonArray.add(initJb(tmpList.get(i).getAttendancePeopleNum()));
//                jsonArray.add(initJb(tmpList.get(i).getEfficiencyPeopleNum()));
//                jsonArray.add(initJb(tmpList.get(i).getWorkTime()));
//                jsonArray.add(initJb(tmpList.get(i).getWorkTimeSAH()));
//                jsonArray.add(initJb(tmpList.get(i).getWorkDay()));
//                jsonArray.add(initJb(tmpList.get(i).getSAH()));
//                jsonArray.add(initJb(tmpList.get(i).getPlanEfficiency() + "%"));
//                jsonArray.add(initJb(tmpList.get(i).getPlanYield()));
//                jsonArray.add(initJb(tmpList.get(i).getRealityEfficiency() + "%"));
//                jsonArray.add(initJb(tmpList.get(i).getRealityYield()));
//                jsonArray.add(initJb(tmpList.get(i).getYieldDifference()));
//                if (tmpList.size() > 1) {
//                    if (i == 0) {
//                        jsonArray.add(initJb(tmpList.get(i).getYieldByUnit(),null,tmpList.size()));
//                    }
//                }else {
//                    jsonArray.add(initJb(tmpList.get(i).getYieldByUnit()));
//                }
////            jsonArray.add(initJb(vo.getPrice()));
////            jsonArray.add(initJb(vo.getTotalYieldPrice()));
//                jsonArray.add(initJb(tmpList.get(i).getAvgWage()));
//                jsonArray.add(initJb(tmpList.get(i).getFinishRate() + "%"));
//                jsonArray.add(initJb(tmpList.get(i).getPlanNum()));
//                jsonArray.add(initJb(tmpList.get(i).getPlanDifference()));
//                jsonArray.add(initJb(tmpList.get(i).getResponsibleCi()));
//                jsonArray.add(initJb(tmpList.get(i).getOutputTime()));
//                jsonArray.add(initJb(tmpList.get(i).getPreTaxProcessingFee()));
//                jsonArray.add(initJb(tmpList.get(i).getPersonalYieldPrice()));
//                jsonArray.add(initJb(tmpList.get(i).getWip()));
//                jsonArray.add(initJb(tmpList.get(i).getWipDays()));
//                jsonArray.add(initJb(tmpList.get(i).getAvgWageTotal()));
//                jsonArray.add(initJb(tmpList.get(i).getReworkRate() + "%"));
//                jsonArray.add(initJb(tmpList.get(i).getAvgEfficiency()+ "%"));
//                jsonArray.add(initJb(tmpList.get(i).getFinishRateScore()));
//                jsonArray.add(initJb(tmpList.get(i).getEfficiencyScore()));
//                jsonArray.add(initJb(tmpList.get(i).getQualityScore()));
//                jsonArray.add(initJb(tmpList.get(i).getAttendanceRate()));
//                body1.add(jsonArray);
//
//                // 上表合计
//                supposedPeopleNumSum += tmpList.get(i).getSupposedPeopleNum();
//                attendancePeopleNumSum += tmpList.get(i).getAttendancePeopleNum();
//                efficiencyPeopleNumSum += tmpList.get(i).getEfficiencyPeopleNum();
//                planYieldSum += tmpList.get(i).getPlanYield();
//                realityYieldSum += tmpList.get(i).getRealityYield();
//                yieldDifferenceSum += tmpList.get(i).getYieldDifference();
//                totalYieldPriceSum = totalYieldPriceSum.add(tmpList.get(i).getTotalYieldPrice());
//                avgWageSum = avgWageSum.add(tmpList.get(i).getAvgWage());
//                workTimeSah = workTimeSah + tmpList.get(i).getWorkTimeSAH();
//                planEfficiency = planEfficiency.add(tmpList.get(i).getPlanEfficiency());
//                realityEfficiency = realityEfficiency.add(tmpList.get(i).getRealityEfficiency());
//                if (i == 0) {
//                    yieldByUnit = yieldByUnit.add(tmpList.get(i).getYieldByUnit());
//                }
//                finishRate = finishRate.add(tmpList.get(i).getFinishRate());
//                planNum = planNum + tmpList.get(i).getPlanNum();
//                planDifference = planDifference + tmpList.get(i).getPlanDifference();
//                personalYieldPrice = personalYieldPrice.add(tmpList.get(i).getPersonalYieldPrice());
//                wip = wip + tmpList.get(i).getWip();
//                wipDays = wipDays.add(tmpList.get(i).getWipDays());
//                if (tmpList.get(i).getAvgWageTotal() != null) {
//                    avgWageTotal = avgWageTotal.add(tmpList.get(i).getAvgWageTotal());
//                }
//                reworkRate = reworkRate.add(tmpList.get(i).getReworkRate());
//                if (tmpList.get(i).getAvgEfficiency() != null) {
//                    avgEfficiency = avgEfficiency.add(tmpList.get(i).getAvgEfficiency());
//                }
//                finishRateScore = finishRateScore.add(tmpList.get(i).getFinishRateScore());
//                efficiencyScore = efficiencyScore.add(tmpList.get(i).getEfficiencyScore());
//                qualityScore = qualityScore.add(tmpList.get(i).getQualityScore());
//                attendanceRate = attendanceRate.add(tmpList.get(i).getAttendanceRate());
//            }
//        }

        // 上表合计
        JSONArray heJi = new JSONArray();
        heJi.add(initJb("合计"));
        heJi.add(initJb(""));
        heJi.add(initJb(""));
        heJi.add(initJb(""));
        heJi.add(initJb(""));
        heJi.add(initJb(""));
        //应到人数
        heJi.add(initJb(supposedPeopleNumSum));
        //实到人数
        heJi.add(initJb(attendancePeopleNumSum));
        //记效率人员
        heJi.add(initJb(efficiencyPeopleNumSum));
        //上班时间
        heJi.add(initJb(""));
        //上班SAH
        heJi.add(initJb(workTimeSah));
        //上线天数
        heJi.add(initJb(""));
        //SAH
        heJi.add(initJb(""));
        //核定效率
        heJi.add(initJb(NumberUtil.div(planEfficiency, topList.size(), 2)));
        //核定产能
        heJi.add(initJb(planYieldSum));
        //实际效率
        heJi.add(initJb(NumberUtil.div(realityEfficiency, topList.size(), 2)));
        //实际产能
        heJi.add(initJb(realityYieldSum));
        //完成情况
        heJi.add(initJb(yieldDifferenceSum));
        //台产
        heJi.add(initJb(NumberUtil.div(yieldByUnit, topList.size(), 2)));
        //单价
        heJi.add(initJb(priceSum));
        //总产值
        heJi.add(initJb(totalYieldPriceSum));
        //平均工资
        heJi.add(initJb(NumberUtil.div(avgWageSum, topList.size(), 2)));
        //达成率
        heJi.add(initJb(NumberUtil.div(finishRate, topList.size(), 2) + "%"));
        //计划目标量
        heJi.add(initJb(planNum));
        //计划差异
        heJi.add(initJb(planDifference));
        //负责CI
        heJi.add(initJb(""));
        //产出工时
        heJi.add(initJb(""));
        //税前加工费
        heJi.add(initJb(""));
        //个人产值
        heJi.add(initJb(NumberUtil.div(personalYieldPrice, topList.size(), 2)));
        //wip
        heJi.add(initJb(wip));
        //wip结存天数
        heJi.add(initJb(NumberUtil.div(wipDays, topList.size(), 2)));
        //累计平均工资
        heJi.add(initJb(NumberUtil.div(avgWageTotal, topList.size(), 2)));
        //返工率
        heJi.add(initJb(NumberUtil.div(reworkRate, topList.size(), 2) + "%"));
        //本月平均效率
        heJi.add(initJb(NumberUtil.div(avgEfficiency, topList.size(), 2)) + "%");
        //达成率得分
        heJi.add(initJb(NumberUtil.div(finishRateScore, topList.size(), 2)));
        //效率得分
        heJi.add(initJb(NumberUtil.div(efficiencyScore, topList.size(), 2)));
        //品质得分
        heJi.add(initJb(NumberUtil.div(qualityScore, topList.size(), 2)));
        //出勤率
        heJi.add(initJb(NumberUtil.div(attendanceRate, topList.size(), 2)));
        body1.add(heJi);

        tableDataJb1.put("type", "excel");
        tableDataJb1.put("body", body1);
        tableDataJa1.add(tableDataJb1);

        JSONObject one = new JSONObject();
        one.put("type", "table");
        one.put("title", "");
        one.put("tableData", tableDataJa1);
        result.add(one);


        // 下表
        JSONArray tableDataJa2 = new JSONArray();
        JSONObject tableDataJb2 = new JSONObject();
        JSONArray body2 = new JSONArray();
        // 组装表头
        body2.add(initDayTableHead(false));
        // 效率合计
        BigDecimal efficiencySum = BigDecimal.ZERO;
        // 产量合计
        Integer yieldSum = 0;
        //科室应到人数
        Integer totalSupposedPeopleNum = 0;
        //科室实到人数
        Integer totalAttendancePeopleNum = 0;
        // 人数合计
        Integer peopleNumSum = 0;
        // 平均工资合计
        BigDecimal wageSum = BigDecimal.ZERO;
        //科室上班总工时SAH
        Integer totalWorkTimeSAH = 0;
        //科室核定效率
        BigDecimal totalPlanEfficiency = BigDecimal.ZERO;
        //科室核定产能
        Integer totalPlanYield = 0;
        //科室实际效率
        BigDecimal totalRealityEfficiency = BigDecimal.ZERO;
        //科室台产
        BigDecimal totalYieldByUnit = BigDecimal.ZERO;
        //科室达成率
        BigDecimal totalFinishRate = BigDecimal.ZERO;
        //科室计划目标量
        Integer totalPlanNum = 0;
        //科室计划差异
        Integer totalPlanDifference = 0;
        //科室个人产值
        BigDecimal totalPersonalYieldPrice = BigDecimal.ZERO;
        //科室在制品WIP
        Integer totalWip = 0;
        //科室WIP结存天数
        BigDecimal totalWipDays = BigDecimal.ZERO;
        //科室累计平均工资
        BigDecimal totalAvgWageTotal = BigDecimal.ZERO;
        //科室返工率
        BigDecimal totalReworkRate = BigDecimal.ZERO;
        //科室本月平均效率
        BigDecimal totalAvgEfficiency = BigDecimal.ZERO;
        //科室达成率得分
        BigDecimal totalFinishRateScore = BigDecimal.ZERO;
        //科室效率得分
        BigDecimal totalEfficiencyScore = BigDecimal.ZERO;
        //科室品质得分
        BigDecimal totalQualityScore = BigDecimal.ZERO;
        //科室出勤率
        BigDecimal totalAttendanceRate = BigDecimal.ZERO;
        // 组装下表的数据
        for (LineFinishByDayReportGetVo vo : downList) {
            JSONArray jsonArray = new JSONArray();
            jsonArray.add(initJb(vo.getClassRoom()));
            jsonArray.add(initJb(vo.getEfficiency() + "%"));
            jsonArray.add(initJb(vo.getYield()));
            jsonArray.add(initJb(vo.getTotalSupposedPeopleNum()));
            jsonArray.add(initJb(vo.getTotalAttendancePeopleNum()));
            jsonArray.add(initJb(vo.getPeopleNum()));
            jsonArray.add(initJb(vo.getWage()));
            jsonArray.add(initJb(vo.getTotalWorkTimeSAH()));
            jsonArray.add(initJb(vo.getTotalPlanEfficiency()));
            jsonArray.add(initJb(vo.getTotalPlanYield()));
            jsonArray.add(initJb(vo.getTotalRealityEfficiency()));
            jsonArray.add(initJb(vo.getTotalYieldByUnit()));
            jsonArray.add(initJb(vo.getTotalFinishRate()));
            jsonArray.add(initJb(vo.getTotalPlanNum()));
            jsonArray.add(initJb(vo.getTotalPlanDifference()));
            jsonArray.add(initJb(vo.getTotalPersonalYieldPrice()));
            jsonArray.add(initJb(vo.getTotalWip()));
            jsonArray.add(initJb(vo.getTotalWipDays()));
            jsonArray.add(initJb(vo.getTotalAvgWageTotal()));
            jsonArray.add(initJb(vo.getTotalReworkRate() + "%"));
            jsonArray.add(initJb(vo.getTotalAvgEfficiency() + "%"));
            jsonArray.add(initJb(vo.getTotalFinishRateScore()));
            jsonArray.add(initJb(vo.getTotalEfficiencyScore()));
            jsonArray.add(initJb(vo.getTotalQualityScore()));
            jsonArray.add(initJb(vo.getTotalAttendanceRate()));
            jsonArray.add(initJb(vo.getClassRoomRank()));
            body2.add(jsonArray);
            efficiencySum = efficiencySum.add(vo.getEfficiency());
            yieldSum += vo.getYield();
            totalSupposedPeopleNum += vo.getTotalSupposedPeopleNum();
            totalAttendancePeopleNum += vo.getTotalAttendancePeopleNum();
            peopleNumSum += vo.getPeopleNum();
            wageSum = wageSum.add(vo.getWage());
            totalWorkTimeSAH += vo.getTotalWorkTimeSAH();
            totalPlanEfficiency = totalPlanEfficiency.add(vo.getTotalPlanEfficiency());
            totalPlanYield += vo.getTotalPlanYield();
            totalRealityEfficiency = totalRealityEfficiency.add(vo.getTotalRealityEfficiency());
            totalYieldByUnit = totalYieldByUnit.add(vo.getTotalYieldByUnit());
            totalFinishRate = totalFinishRate.add(vo.getTotalFinishRate());
            totalPlanNum += vo.getTotalPlanNum();
            totalPlanDifference += vo.getTotalPlanDifference();
            totalPersonalYieldPrice = totalPersonalYieldPrice.add(vo.getTotalPersonalYieldPrice());
            totalWip += vo.getTotalWip();
            totalWipDays = totalWipDays.add(vo.getTotalWipDays());
            totalAvgWageTotal = totalAvgWageTotal.add(vo.getTotalAvgWageTotal());
            totalReworkRate = totalReworkRate.add(vo.getTotalReworkRate());
            totalAvgEfficiency = totalAvgEfficiency.add(vo.getTotalAvgEfficiency());
            totalFinishRateScore = totalFinishRateScore.add(vo.getTotalFinishRateScore());
            totalEfficiencyScore = totalEfficiencyScore.add(vo.getTotalEfficiencyScore());
            totalQualityScore = totalQualityScore.add(vo.getTotalQualityScore());
            totalAttendanceRate = totalAttendanceRate.add(vo.getTotalAttendanceRate());
        }
        // 下表合计
        JSONArray heJi2 = new JSONArray();
        heJi2.add(initJb("合计"));
        heJi2.add(initJb(NumberUtil.div(efficiencySum, downList.size(), 2) + "%"));
        heJi2.add(initJb(yieldSum));
        heJi2.add(initJb(totalSupposedPeopleNum));
        heJi2.add(initJb(totalAttendancePeopleNum));
        heJi2.add(initJb(peopleNumSum));
        heJi2.add(initJb(NumberUtil.div(wageSum, downList.size(), 2)));
        heJi2.add(initJb(totalWorkTimeSAH));
        heJi2.add(initJb(NumberUtil.div(totalPlanEfficiency, downList.size(), 2)));
        heJi2.add(initJb(totalPlanYield));
        heJi2.add(initJb(NumberUtil.div(totalRealityEfficiency, downList.size(), 2)));
        heJi2.add(initJb(NumberUtil.div(totalYieldByUnit, downList.size(), 2)));
        heJi2.add(initJb(NumberUtil.div(totalFinishRate, downList.size(), 2)));
        heJi2.add(initJb(totalPlanNum));
        heJi2.add(initJb(totalPlanDifference));
        heJi2.add(initJb(totalPersonalYieldPrice));
        heJi2.add(initJb(totalWip));
        heJi2.add(initJb(totalWipDays));
        heJi2.add(initJb(totalAvgWageTotal));
        heJi2.add(initJb(totalReworkRate + "%"));
        heJi2.add(initJb(totalAvgEfficiency + "%"));
        heJi2.add(initJb(totalFinishRateScore));
        heJi2.add(initJb(totalEfficiencyScore));
        heJi2.add(initJb(totalQualityScore));
        heJi2.add(initJb(totalAttendanceRate));
        heJi2.add("");
        body2.add(heJi2);

        tableDataJb2.put("type", "excel");
        tableDataJb2.put("body", body2);
        tableDataJa2.add(tableDataJb2);

        JSONObject two = new JSONObject();
        two.put("type", "table");
        two.put("title", "");
        two.put("tableData", tableDataJa2);
        result.add(two);
        return result;
    }

    /**
     * @Description: 班组日产量效率报表下表
     * @Author: sxm
     * @Date: 2024/4/25 17:04
     */
    public List<LineFinishByDayReportGetVo> getLineFinishByDayReportDown(List<LineFinishByDayReportGetVo> lineFinishByDayReportTop) {
        List<LineFinishByDayReportGetVo> downList = new ArrayList<>();
        for (ClassRoom classRoom : ClassRoom.values()) {
            List<LineFinishByDayReportGetVo> thisClassRoomList = lineFinishByDayReportTop.stream().filter(item -> classRoom.getLineIdListByCode(classRoom.getCode()).contains(item.getLineId())).collect(Collectors.toList());
            if (CollUtil.isEmpty(thisClassRoomList)) {
                continue;
            }
            LineFinishByDayReportGetVo vo = new LineFinishByDayReportGetVo();
            vo.setClassRoom(classRoom.getName());
            // 该课室当天生产的班组数量
            int lineSize = thisClassRoomList.size();
            // 科室实际效率
            BigDecimal efficiencySum = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getRealityEfficiency).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setEfficiency(NumberUtil.div(efficiencySum, lineSize, 2, RoundingMode.HALF_UP));
            // 产量
            int yieldSum = thisClassRoomList.stream().mapToInt(LineFinishByDayReportGetVo::getRealityYield).sum();
            vo.setYield(yieldSum);
            //科室应到人数
            vo.setTotalSupposedPeopleNum(thisClassRoomList.stream().mapToInt(LineFinishByDayReportGetVo::getSupposedPeopleNum).sum());
            //科室实到人数
            vo.setTotalAttendancePeopleNum(thisClassRoomList.stream().mapToInt(LineFinishByDayReportGetVo::getAttendancePeopleNum).sum());
            //科室记效率人数
            int efficiencyPeopleNumSum = thisClassRoomList.stream().mapToInt(LineFinishByDayReportGetVo::getEfficiencyPeopleNum).sum();
            vo.setPeopleNum(efficiencyPeopleNumSum);
            //科室上班总工时SAH
            vo.setTotalWorkTimeSAH(thisClassRoomList.stream().mapToInt(LineFinishByDayReportGetVo::getWorkTimeSAH).sum());
            //科室平均工资
            BigDecimal wageAvgSum = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getAvgWage).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setWage(NumberUtil.div(wageAvgSum, lineSize, 2));
            //科室核定效率
            BigDecimal sumPlanEfficiency = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getPlanEfficiency).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalPlanEfficiency(NumberUtil.div(sumPlanEfficiency, thisClassRoomList.size(), 2));
            //科室核定产能
            vo.setTotalPlanYield(thisClassRoomList.stream().mapToInt(LineFinishByDayReportGetVo::getPlanYield).sum());
            //科室实际产能
            BigDecimal sumRealityEfficiency = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getRealityEfficiency).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalRealityEfficiency(NumberUtil.div(sumRealityEfficiency, thisClassRoomList.size(), 2));
            //科室台产
            BigDecimal sumYieldByUnit = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getYieldByUnit).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalYieldByUnit(NumberUtil.div(sumYieldByUnit, thisClassRoomList.size(), 2));
            //科室达成率
            BigDecimal sumFinishRate = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getFinishRate).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalFinishRate(NumberUtil.div(sumFinishRate, thisClassRoomList.size(), 2));
            //科室计划目标量
            vo.setTotalPlanNum(thisClassRoomList.stream().mapToInt(LineFinishByDayReportGetVo::getPlanNum).sum());
            //科室计划差异
            vo.setTotalPlanDifference(thisClassRoomList.stream().mapToInt(LineFinishByDayReportGetVo::getPlanDifference).sum());
            //科室个人产值
            BigDecimal sumPersonalYieldPrice = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getPersonalYieldPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalPersonalYieldPrice(NumberUtil.div(sumPersonalYieldPrice, thisClassRoomList.size(), 2));
            //科室在制品WIP
            vo.setTotalWip(thisClassRoomList.stream().mapToInt(LineFinishByDayReportGetVo::getWip).sum());
            //科室WIP结存天数
            BigDecimal sumWipDays = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getWipDays).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalWipDays(NumberUtil.div(sumWipDays, thisClassRoomList.size(), 2));
            //科室累计平均工资
            BigDecimal sumAvgWageTotal = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getAvgWageTotal).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalAvgWageTotal(NumberUtil.div(sumAvgWageTotal, thisClassRoomList.size(), 2));
            //科室返工率
            BigDecimal sumReworkRate = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getReworkRate).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalReworkRate(NumberUtil.div(sumReworkRate, thisClassRoomList.size(), 2));
            //科室本月平均效率
            BigDecimal sumAvgEfficiency = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getAvgEfficiency).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalAvgEfficiency(NumberUtil.mul(NumberUtil.div(sumAvgEfficiency, thisClassRoomList.size(), 2), 100).setScale(0, RoundingMode.HALF_UP));
            //科室达成率得分
            BigDecimal sumFinishRateScore = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getFinishRateScore).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalFinishRateScore(NumberUtil.div(sumFinishRateScore, thisClassRoomList.size(), 2));
            //科室效率得分
            BigDecimal sumEfficiencyScore = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getEfficiencyScore).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalEfficiencyScore(NumberUtil.div(NumberUtil.div(sumEfficiencyScore, thisClassRoomList.size(), 2), 100, 0, RoundingMode.HALF_UP));
            //科室品质得分
            BigDecimal sumQualityScore = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getQualityScore).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalQualityScore(NumberUtil.div(sumQualityScore, thisClassRoomList.size(), 2));
            //科室出勤率
            BigDecimal sumAttendanceRate = thisClassRoomList.stream().map(LineFinishByDayReportGetVo::getAttendanceRate).reduce(BigDecimal.ZERO, BigDecimal::add);
            vo.setTotalAttendanceRate(NumberUtil.div(sumAttendanceRate, thisClassRoomList.size(), 2));

            vo.setClassRoomRankCalculate(vo.getTotalEfficiencyScore().compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : NumberUtil.div(vo.getTotalQualityScore(), vo.getTotalEfficiencyScore(), 2));
            downList.add(vo);
        }
        int i = 1;
        for (LineFinishByDayReportGetVo vo : downList.stream().sorted(Comparator.comparing(LineFinishByDayReportGetVo::getClassRoomRankCalculate).reversed()).toList()) {
            vo.setClassRoomRank(i);
            i++;
        }
        return downList;
    }

    @Resource
    private HangerStationClient stationClient;

    /**
     * @Description: 班组日产量效率报表上表
     * @Author: sxm
     * @Date: 2024/4/25 17:04
     */
    public List<LineFinishByDayReportGetVo> getLineFinishByDayReportTop(ReportCommonQueryVo queryVo) {
        // 日产量报表改为按照部门维度展示，这里是处理部门查询条件的逻辑
        List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.queryListByLineId(AccountDeptQueryDto.builder().build());
        processingDept(queryVo, accountDeptViewDtos);
        Map<String, AccountDeptViewDto> accountDeptViewDtoMap = accountDeptViewDtos.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity()));
        // AT01-AT16的产线id
        List<String> lineIdList = ClassRoom.getAllLineId();
        List<YieldDayViewDto> allYieldDayList = getYieldDayViewDtos(queryVo, lineIdList);
        // 按班组+款号分组
        Map<String, List<YieldDayViewDto>> allYieldMap = allYieldDayList.stream().collect(Collectors.groupingBy(item -> item.getRankLineId() + item.getModelCode()));
        ParamMap reportTopResult = getParamMap(queryVo, allYieldDayList, lineIdList);
        List<LineFinishByDayReportGetVo> result;

        Map<String, List<YieldDayViewDto>> daysOnlineYieldDayMap = getDaysOnlineYieldDayMap(queryVo, allYieldDayList, lineIdList);

        allYieldMap.forEach((key, list) -> {
            YieldDayViewDto yieldDayViewDto = list.get(0);
            LineFinishByDayReportGetVo vo = new LineFinishByDayReportGetVo();
            assembleDayReportGetVo(queryVo, reportTopResult, key, list, yieldDayViewDto, vo, daysOnlineYieldDayMap, accountDeptViewDtoMap);
            reportTopResult.finalResult().add(vo);
        });
        result = reportTopResult.result().stream().filter(i -> i.getRealityYield() != 0 && StrUtil.isNotBlank(i.getDeptId()) && queryVo.getDeptIdList().contains(i.getDeptId())).sorted(Comparator.comparing(LineFinishByDayReportGetVo::getLineSort)).collect(Collectors.toList());
        return result;
    }

    private void processingDept(ReportCommonQueryVo queryVo, List<AccountDeptViewDto> accountDeptViewDtos) {
        // 1.查询所有组别
        if (CollUtil.isEmpty(accountDeptViewDtos)) {
            throw new CheckedException("获取部门信息失败");
        }
        // 过滤掉传统车缝车间 1717896239581278209
        accountDeptViewDtos = accountDeptViewDtos.stream().filter(i -> !"1717896239581278209".equals(i.getParentId())).toList();
//        Map<String, AccountDeptViewDto> accountDeptViewDtoMap = accountDeptViewDtos.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity()));
        if (CollUtil.isEmpty(queryVo.getDeptIdList())) {
            queryVo.setDeptIdList(accountDeptViewDtos.stream().map(AccountDeptViewDto::getId).toList());
        }

        Set<String> lineIdSet = new HashSet<>();
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
        Map<String, String> deptIdLineIdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(hangerLineViewDtos)) {
            Map<String, List<HangerLineViewDto>> hangerLineViewDtoMap = hangerLineViewDtos.stream().filter(i -> StrUtil.isNotBlank(i.getDeptId())).collect(Collectors.groupingBy(HangerLineViewDto::getDeptId));
            for (String key : hangerLineViewDtoMap.keySet()) {
                String lineId = hangerLineViewDtoMap.get(key).get(0).getId();
                String[] split = key.split(",");
                for (String s : split) {
                    deptIdLineIdMap.put(s, lineId);
                    if (queryVo.getDeptIdList().contains(s)) {
                        lineIdSet.add(lineId);
                    }
                }
            }
        }
        queryVo.setLineIdList(lineIdSet.stream().toList());
    }

    private Map<String, List<YieldDayViewDto>> getDaysOnlineYieldDayMap(ReportCommonQueryVo queryVo, List<YieldDayViewDto> allYieldDayList, List<String> lineIdList) {
        //取最大上线时间和最小的上线时间
        List<String> modelCodeList = allYieldDayList.stream().map(YieldDayViewDto::getModelCode).distinct().toList();
        List<YieldDayViewDto> uploadTimeList = yieldDayClient.queryUploadDayList(YieldDayQueryDto.builder().rankLineIdList(lineIdList)
                .modelCodeList(modelCodeList).endDayDate(queryVo.getDate()).build());
        Map<String, List<YieldDayViewDto>> daysOnlineYieldDayMap = new HashMap<>();
        if (CollUtil.isNotEmpty(uploadTimeList)) {
            // 取最小上线时间
            LocalDate minDayDate = uploadTimeList.stream().min(Comparator.comparing(YieldDayViewDto::getMinDayDate)).get().getMinDayDate();
            List<YieldDayViewDto> yieldDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder().selectColumns(List.of("line_id", "model_code", "SUM(day_num) as day_num", "day_date"))
                    .groupByColumns(List.of("line_id", "model_code", "day_date")).lineIdList(lineIdList).processLibCode("J01").startDayDate(minDayDate).endDayDate(queryVo.getDate()).isDateSearch(Boolean.FALSE).sortStatus(Boolean.FALSE).build());
            if (CollUtil.isNotEmpty(yieldDayViewDtos)) {
                daysOnlineYieldDayMap = yieldDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getLineId));
            }
        }


        return daysOnlineYieldDayMap;
    }

    private void assembleDayReportGetVo(ReportCommonQueryVo queryVo, ParamMap reportTopResult, String key, List<YieldDayViewDto> list, YieldDayViewDto yieldDayViewDto, LineFinishByDayReportGetVo vo, Map<String, List<YieldDayViewDto>> daysOnlineYieldDayMap, Map<String, AccountDeptViewDto> accountDeptViewDtoMap) {
        String deptId = getDeptId(reportTopResult, yieldDayViewDto, vo);
        // 记效率人数
        int efficiencyPeopleNum = getEfficiencyPeopleNum(reportTopResult, yieldDayViewDto, vo);

        // 为空 默认展示当前产线关联的一个班组
        if (StrUtil.isNotBlank(deptId) && StrUtil.isBlank(vo.getDeptId())) {
            String id = deptId.split(",")[0];
            if (accountDeptViewDtoMap.containsKey(id)) {
                AccountDeptViewDto accountDeptViewDto = accountDeptViewDtoMap.get(id);
                vo.setDeptId(accountDeptViewDto.getId());
                vo.setDeptName(accountDeptViewDto.getName());
            }
        }


//        vo.setDeptName(yieldDayViewDto.getDeptName());
//        vo.setDeptId(yieldDayViewDto.getDeptId());
        vo.setModelCode(yieldDayViewDto.getModelCode());
            /* 由该产线人员  现在替换成看板维护的出勤人数
            List<AccountUserViewDto> thisLineUserList = lineTouserMap.get(yieldDayViewDto.getLineId());
            vo.setSupposedPeopleNum(CollUtil.isEmpty(thisLineUserList) ? 0 : thisLineUserList.size());*/
        // 实到人数=出勤人数
//        List<KanbanMaintainViewDto> thisKanbanList = reportTopResult.finalMaintainMap().get(yieldDayViewDto.getRankLineId());
        // 记效率人数
//        int efficiencyPeopleNum = 0;
//        if (CollUtil.isNotEmpty(thisKanbanList)) {
//            int sum = thisKanbanList.stream().mapToInt(KanbanMaintainViewDto::getAttendance).sum();
//            int arrivePersonnel = thisKanbanList.stream().mapToInt(KanbanMaintainViewDto::getArrivePersonnel).sum();
//            int efficiencyPersonnel = thisKanbanList.stream().mapToInt(KanbanMaintainViewDto::getEfficiencyPersonnel).sum();
//            int actualArrivalsPersonnel = thisKanbanList.stream().mapToInt(KanbanMaintainViewDto::getActualArrivalsPersonnel).sum();
//            if (arrivePersonnel > 0) {
//                vo.setSupposedPeopleNum(arrivePersonnel);
//            } else {
//                vo.setSupposedPeopleNum(sum);
//            }
//            if (efficiencyPersonnel > 0) {
//                vo.setEfficiencyPeopleNum(efficiencyPersonnel);
//                efficiencyPeopleNum = efficiencyPersonnel;
//            } else {
//                vo.setEfficiencyPeopleNum(sum);
//                efficiencyPeopleNum = sum;
//            }
//            if (actualArrivalsPersonnel > 0) {
//                vo.setAttendancePeopleNum(actualArrivalsPersonnel);
//            } else {
//                vo.setAttendancePeopleNum(sum);
//            }
//        } else {
//            vo.setSupposedPeopleNum(0);
//            vo.setEfficiencyPeopleNum(0);
//            vo.setAttendancePeopleNum(0);
//        }
//        Map<String, List<YieldDayViewDto>> yieldByUserMap = list.stream().collect(Collectors.groupingBy(YieldDayViewDto::getUserId));

        // 实到人数
//            vo.setAttendancePeopleNum(efficiencyPeopleNum);
        // 工作时长
        setWorkTime(reportTopResult, yieldDayViewDto, vo, queryVo);

        // 上班总工时=记效率人数*工时
        vo.setWorkTimeSAH(efficiencyPeopleNum * vo.getWorkTime());
        // 上线天数  对应班组/款第一件出成品日期（J01）到当日（已生产天数累加）
//            List<YieldDayViewDto> thisLineAndModelYieldList = yieldDayClient.queryList(YieldDayQueryDto.builder().lineId(yieldDayViewDto.getRankLineId()).eqModelCode(yieldDayViewDto.getModelCode())
//                    .endDayDate(queryVo.getDate()).eqProcessLibCode("J01").build());
        setWorkDay(reportTopResult, key, vo, yieldDayViewDto, daysOnlineYieldDayMap);
        // 核定产能 = 当日目标产量
        getThisMaintainDetailSetReportGetVo(reportTopResult, key, vo);
        // 核定效率
        setPlanEfficiency(reportTopResult, yieldDayViewDto, vo);
        // 实际产能
        setRealityYield(list, vo);
        // 实际效率
        BigDecimal realityEfficiency = computeTodayEfficiency(queryVo.getDate(), yieldDayViewDto.getRankLineId(),
                vo.getSAH(), vo.getRealityYield(), efficiencyPeopleNum, reportTopResult.finalCalendarMap());
        vo.setRealityEfficiency(NumberUtil.mul(realityEfficiency, 100).setScale(0, RoundingMode.HALF_UP));
        // 完成情况
        vo.setYieldDifference(vo.getRealityYield() - vo.getPlanYield());
        // 台产
//            vo.setYieldByUnit(efficiencyPeopleNum == 0 ? BigDecimal.ZERO : NumberUtil.div(BigDecimal.valueOf(vo.getRealityYield()), efficiencyPeopleNum, 2));
        setYieldByUnit(reportTopResult, yieldDayViewDto, vo);
        // 单价 （此报表是以款为维度，如果这里是以货号的维度可以计算出来 工序分析里是货号的维度；所以这里看这个款式该组做的是不是只有一个货号）
        setPrice(list, yieldDayViewDto, reportTopResult, vo);
        // 总产值
//        BigDecimal totalYieldPrice = getTotalYieldPrice(yieldDayViewDto,vo);
        //总产值：单价*实际产能
        BigDecimal totalYieldPrice = NumberUtil.mul(vo.getPrice(), vo.getRealityYield());
        vo.setTotalYieldPrice(totalYieldPrice);
        // 平均工资=总产值/记效率人数
        vo.setAvgWage(efficiencyPeopleNum == 0 ? BigDecimal.ZERO : NumberUtil.div(totalYieldPrice, efficiencyPeopleNum, 2));
        // 达成率
        vo.setFinishRate(getRate(vo.getRealityYield(), vo.getPlanYield(), 2));
        // 计划目标量
        Integer planNum = 0;
        // 实际产量
        Integer dayNum = list.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
        if (CollUtil.isNotEmpty(reportTopResult.localPlanMap()) && reportTopResult.localPlanMap().containsKey(key)) {
            planNum = reportTopResult.localPlanMap().get(key);
        }
        vo.setPlanNum(planNum);
        // 计划差异
        vo.setPlanDifference(planNum - dayNum);
        // 负责CI
        setResponsibleCi(reportTopResult, yieldDayViewDto, vo);
        //产出工时
        vo.setOutputTime(NumberUtil.mul(vo.getSAH(), new BigDecimal(dayNum)).setScale(1, RoundingMode.HALF_UP));
        //税前加工费
        setPreTaxProcessingFee(reportTopResult, yieldDayViewDto, vo);
        //如果数据维护有问题，则不会算出税前加工费，则税前加工费重新赋值
        if (vo.getPreTaxProcessingFee() == null) {
            vo.setPreTaxProcessingFee(BigDecimal.ZERO);
        }
        //个人产值(税前加工费 * 台产)
        vo.setPersonalYieldPrice(vo.getPreTaxProcessingFee().multiply(vo.getYieldByUnit()));
        //在制品WIP
        setWip(reportTopResult, yieldDayViewDto, vo);
        //WIP结存天数
        vo.setWipDays(Objects.equals(dayNum, 0) ? BigDecimal.ZERO : NumberUtil.div(vo.getWip(), dayNum, 1, RoundingMode.HALF_UP));
        //累计平均工资
        setAvgWageTotal(reportTopResult, key, vo);
        //返工率
        //根据单件流分组，获取返工数
        setReworkRate(reportTopResult, key, vo, dayNum);
        //本月平均效率
        if (CollUtil.isNotEmpty(reportTopResult.avgRealityEfficiencyMap()) && reportTopResult.avgRealityEfficiencyMap().containsKey(key)) {
            vo.setAvgEfficiency(NumberUtil.mul(reportTopResult.avgRealityEfficiencyMap().get(key), 100));
        }
        //达成率得分
        vo.setFinishRateScore(vo.getFinishRate());
        //效率得分 = 实际效率/85%*100
        vo.setEfficiencyScore(vo.getRealityEfficiency().divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP)
                .divide(new BigDecimal("0.85"), 4, RoundingMode.HALF_UP).multiply(new BigDecimal("100")).setScale(0, RoundingMode.HALF_UP));
        //品质得分 = 0.05 - 返工率 * 10*100
        vo.setQualityScore(NumberUtil.mul(NumberUtil.mul(NumberUtil.sub(new BigDecimal("0.05"), vo.getReworkRate().divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP)), new BigDecimal("10")), new BigDecimal("100")));
        //出勤率款式设置
        modelSetting(reportTopResult, yieldDayViewDto, vo);
    }

    private static int getEfficiencyPeopleNum(ParamMap reportTopResult, YieldDayViewDto yieldDayViewDto, LineFinishByDayReportGetVo vo) {
        int efficiencyPeopleNum = 0;
        Map<String, List<KanbanMaintainDetailViewDto>> finalMaintainDetailMap = reportTopResult.finalMaintainDetailMap;
        if (finalMaintainDetailMap.containsKey(yieldDayViewDto.getRankLineId() + yieldDayViewDto.getModelCode())) {
            KanbanMaintainDetailViewDto kanbanMaintainDetailViewDto = finalMaintainDetailMap.get(yieldDayViewDto.getRankLineId() + yieldDayViewDto.getModelCode()).get(0);
            vo.setDeptId(kanbanMaintainDetailViewDto.getDeptId());
            vo.setDeptName(kanbanMaintainDetailViewDto.getDeptName());
            Integer attendance = kanbanMaintainDetailViewDto.getAttendance();
            Integer arrivePersonnel = kanbanMaintainDetailViewDto.getArrivePersonnel();
            Integer efficiencyPersonnel = kanbanMaintainDetailViewDto.getEfficiencyPersonnel();
            Integer actualArrivalsPersonnel = kanbanMaintainDetailViewDto.getActualArrivalsPersonnel();
            vo.setAttendancePeopleNum(actualArrivalsPersonnel == 0 ? attendance : actualArrivalsPersonnel);
            vo.setEfficiencyPeopleNum(efficiencyPersonnel == 0 ? attendance : efficiencyPersonnel);
            vo.setSupposedPeopleNum(arrivePersonnel == 0 ? attendance : arrivePersonnel);
            efficiencyPeopleNum = vo.getEfficiencyPeopleNum();
        } else {
            vo.setSupposedPeopleNum(0);
            vo.setEfficiencyPeopleNum(0);
            vo.setAttendancePeopleNum(0);
        }
        return efficiencyPeopleNum;
    }

    private static String getDeptId(ParamMap reportTopResult, YieldDayViewDto yieldDayViewDto, LineFinishByDayReportGetVo vo) {
        String deptId = "";
        vo.setLineId(yieldDayViewDto.getRankLineId());
        if (CollUtil.isNotEmpty(reportTopResult.finalHangerLineMap) && reportTopResult.finalHangerLineMap.containsKey(yieldDayViewDto.getRankLineId())) {
            HangerLineViewDto hangerLineViewDto = reportTopResult.finalHangerLineMap.get(yieldDayViewDto.getRankLineId());
            vo.setLineName(hangerLineViewDto.getLineName());
            vo.setLineSort(hangerLineViewDto.getSortNum());
            deptId = hangerLineViewDto.getDeptId();
        }
        return deptId;
    }

    private void setResponsibleCi(ParamMap reportTopResult, YieldDayViewDto yieldDayViewDto, LineFinishByDayReportGetVo vo) {
        if (CollUtil.isNotEmpty(reportTopResult.finalHangerLineMap()) && reportTopResult.finalHangerLineMap().containsKey(yieldDayViewDto.getRankLineId())) {
            HangerLineViewDto hangerLineViewDto = reportTopResult.finalHangerLineMap().get(yieldDayViewDto.getRankLineId());
            vo.setResponsibleCi(hangerLineViewDto.getSectionCiName());
        }
    }

    private void setWip(ParamMap reportTopResult, YieldDayViewDto yieldDayViewDto, LineFinishByDayReportGetVo vo) {
        vo.setWip(0);
        if (CollUtil.isNotEmpty(reportTopResult.stationMap()) && reportTopResult.stationMap().containsKey(yieldDayViewDto.getRankLineId())) {
            List<HangerStationViewDto> tmpStationList = reportTopResult.stationMap().get(yieldDayViewDto.getRankLineId());
            vo.setWip(tmpStationList.stream().filter(i -> i.getCurrentVolume() != null).mapToInt(HangerStationViewDto::getCurrentVolume).sum());
        }
    }

    private void setAvgWageTotal(ParamMap reportTopResult, String key, LineFinishByDayReportGetVo vo) {
        if (CollUtil.isNotEmpty(reportTopResult.avgWageMap()) && reportTopResult.avgWageMap().containsKey(key)) {
            vo.setAvgWageTotal(reportTopResult.avgWageMap().get(key));
        }
    }

    private void setReworkRate(ParamMap reportTopResult, String key, LineFinishByDayReportGetVo vo, Integer dayNum) {
        Integer repairNum = 0;
        if (CollUtil.isNotEmpty(reportTopResult.overHualMap()) && reportTopResult.overHualMap().containsKey(key)) {
            List<OverhaulViewDto> tmpOverhaulList = reportTopResult.overHualMap().get(key);
            Map<String, List<OverhaulViewDto>> singleFlowMap = tmpOverhaulList.stream().collect(Collectors.groupingBy(OverhaulViewDto::getSingleFlowId));
            repairNum = singleFlowMap.keySet().size();
        }
        if (dayNum == 0) {
            vo.setReworkRate(BigDecimal.ZERO);
        } else {
            // 返工率 = 返工件数/总件数*100
            vo.setReworkRate(NumberUtil.mul(NumberUtil.div(repairNum, dayNum, 2), 100));
        }
    }

    private void setPreTaxProcessingFee(ParamMap reportTopResult, YieldDayViewDto yieldDayViewDto, LineFinishByDayReportGetVo vo) {
        if (CollUtil.isNotEmpty(reportTopResult.articleMap()) && reportTopResult.articleMap().containsKey(yieldDayViewDto.getModelId())) {
            List<ModelAnalysisArticleStatusViewDto> tmpArticleList = reportTopResult.articleMap().get(yieldDayViewDto.getModelId());
            List<BigDecimal> checkList = tmpArticleList.stream().map(ModelAnalysisArticleStatusViewDto::getLaborCosts).filter(Objects::nonNull).toList();
            if (CollUtil.isNotEmpty(checkList)) {
                BigDecimal reduce = checkList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
                vo.setPreTaxProcessingFee(reduce.divide(new BigDecimal(checkList.size()), 2, RoundingMode.HALF_UP));
            }
        }
    }

    private void setYieldByUnit(ParamMap reportTopResult, YieldDayViewDto yieldDayViewDto, LineFinishByDayReportGetVo vo) {
        if (CollUtil.isNotEmpty(reportTopResult.yieldByUnitMap()) && reportTopResult.yieldByUnitMap().containsKey(yieldDayViewDto.getRankLineId())) {
            vo.setYieldByUnit(reportTopResult.yieldByUnitMap().get(yieldDayViewDto.getRankLineId()));
        }
    }

    private void setPrice(List<YieldDayViewDto> list, YieldDayViewDto yieldDayViewDto, ParamMap reportTopResult, LineFinishByDayReportGetVo vo) {
//        Map<String, List<YieldDayViewDto>> groupByArticleNoMap = list.stream().collect(Collectors.groupingBy(YieldDayViewDto::getArticleNo));
//        if (groupByArticleNoMap.keySet().size() > 1) {
//            vo.setPrice(null);
//        } else {
//            vo.setPrice(getModelPrice(yieldDayViewDto.getModelId(), yieldDayViewDto.getArticleNo()));
//        }
        Map<String, List<ModelAnalysisViewDto>> modelAnalysisMap = reportTopResult.modelAnalysisMap();
        Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysisProcessMap = reportTopResult.modelAnalysisProcessMap();
        if (modelAnalysisMap.containsKey(yieldDayViewDto.getModelId())) {
            // 过滤数据状态为已完成
            List<ModelAnalysisViewDto> modelAnalysisViewDtos = modelAnalysisMap.get(yieldDayViewDto.getModelId());
            List<ModelAnalysisViewDto> filterModelAnalysisViewDtos = modelAnalysisViewDtos
                    .stream().filter(s -> AnalysisArticleStatus.CREATED_UPLOADED.getCode().equals(s.getArticleStatus())).toList();
            if (CollUtil.isNotEmpty(filterModelAnalysisViewDtos)) {
                List<BigDecimal> wagesList = new ArrayList<>();
                filterModelAnalysisViewDtos.stream().collect(Collectors.groupingBy(s -> s.getId() + "-" + s.getArticleNo())).forEach((k, v) -> {
                    if (modelAnalysisProcessMap.containsKey(k)) {
                        BigDecimal wages = modelAnalysisProcessMap.get(k)
                                .stream()
                                .filter(i -> DisableFlag.ABLE.getCode().equals(i.getDisableFlag()))
                                .map(ModelAnalysisProcessViewDto::getWages)
                                .filter(Objects::nonNull)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);
                        wagesList.add(wages);
                    }
                });
                if (CollUtil.isNotEmpty(wagesList)) {
                    BigDecimal maxWages = wagesList.stream().max(BigDecimal::compareTo).get();
                    vo.setPrice(maxWages);
                }
            } else {
                // 取车缝预估工价 取最大值
                BigDecimal estimateWages = modelAnalysisViewDtos.stream().max(Comparator.comparing(ModelAnalysisViewDto::getEstimateWages)).get().getEstimateWages();
                vo.setPrice(estimateWages);
            }
        }

    }

    private void setRealityYield(List<YieldDayViewDto> list, LineFinishByDayReportGetVo vo) {
        if (CollUtil.isNotEmpty(list)) {
            int realityYield = list.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            vo.setRealityYield(realityYield);
        } else {
            vo.setRealityYield(0);
        }
    }

    private void setPlanEfficiency(ParamMap reportTopResult, YieldDayViewDto yieldDayViewDto, LineFinishByDayReportGetVo vo) {
        // 核定效率 = 核定产能*SAH/计效率人数/上班时间
        if (vo.getPlanYield() > 0 && vo.getSAH().compareTo(BigDecimal.ZERO) > 0
                && vo.getEfficiencyPeopleNum() > 0 && vo.getWorkTime() > 0) {
            BigDecimal efficiency = new BigDecimal(vo.getPlanYield()).multiply(vo.getSAH())
                    .divide(new BigDecimal(vo.getEfficiencyPeopleNum()), 2, RoundingMode.HALF_UP)
                    .divide(new BigDecimal(vo.getWorkTime()), 2, RoundingMode.HALF_UP);
            vo.setPlanEfficiency(efficiency.multiply(BigDecimal.valueOf(100)).setScale(0, RoundingMode.HALF_UP));
        } else {
            vo.setPlanEfficiency(new BigDecimal("0"));
        }

//        if (CollUtil.isNotEmpty(reportTopResult.finalAssessedEfficiencyMap()) && reportTopResult.finalAssessedEfficiencyMap().containsKey(yieldDayViewDto.getModelCode())) {
//            vo.setPlanEfficiency(reportTopResult.finalAssessedEfficiencyMap().get(yieldDayViewDto.getModelCode()));
//        } else {
//            vo.setPlanEfficiency(new BigDecimal("100"));
//        }
    }

    private void setWorkTime(ParamMap reportTopResult, YieldDayViewDto yieldDayViewDto,
                             LineFinishByDayReportGetVo vo, ReportCommonQueryVo queryVo) {
        vo.setWorkTime(11);

        if (CollUtil.isNotEmpty(reportTopResult.finalCalendarMap()) && reportTopResult.finalCalendarMap().containsKey(yieldDayViewDto.getRankLineId())) {
            List<CalendarSettingDeptViewDto> calendarSettingDeptViewDtoList = reportTopResult.finalCalendarMap().get(yieldDayViewDto.getRankLineId());
            int maxWorkTime = calendarSettingDeptViewDtoList.stream().filter(i -> i.getWorkTime() != null &&
                            i.getSolarCalendarTime().equals(queryVo.getDate()))
                    .mapToInt(CalendarSettingDeptViewDto::getWorkTime).max().orElse(0);
            if (maxWorkTime > 0) {
                vo.setWorkTime(maxWorkTime);
            }
        }
    }

    private void setWorkDay(ParamMap reportTopResult, String key, LineFinishByDayReportGetVo vo, YieldDayViewDto yieldDayViewDto, Map<String, List<YieldDayViewDto>> daysOnlineYieldDayMap) {
        vo.setWorkDay(0L);
        if (CollUtil.isNotEmpty(reportTopResult.finalUploadTimeMap()) && reportTopResult.finalUploadTimeMap().containsKey(key)) {
//            LocalDate min = reportTopResult.finalUploadTimeMap().get(key).getMinDayDate();

            Integer daysOnline = 0;
            if (daysOnlineYieldDayMap.containsKey(yieldDayViewDto.getRankLineId())) {
                List<YieldDayViewDto> yieldDayViewDtos = daysOnlineYieldDayMap.get(yieldDayViewDto.getRankLineId());
                Map<LocalDate, List<YieldDayViewDto>> yieldDayViewDtoMap = yieldDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate));
                for (LocalDate localDate : yieldDayViewDtoMap.keySet()) {
                    List<YieldDayViewDto> yieldDayViewDtoList = yieldDayViewDtoMap.get(localDate);
                    // 过滤出产量最高的 上线天数+1  因为一个产线当天做多个款，业务要求只取产量最高的 才记上线天数
                    yieldDayViewDtoList.sort(Comparator.comparingInt(YieldDayViewDto::getDayNum).reversed());
                    if (yieldDayViewDtoList.get(0).getModelCode().equals(yieldDayViewDto.getModelCode())) {
                        daysOnline++;
                    }
                }
            }

//            LocalDate max = reportTopResult.finalUploadTimeMap().get(key).getMaxDayDate();
            // 判断当前日期和DayDate日期相差多少天
//            long totalDays = ChronoUnit.DAYS.between(min, queryVo.getDate());

            // 获取不包括周日的日期数量
//            long daysOnline = Stream.iterate(min, date -> date.plusDays(1))
//                    .limit(totalDays + 1) // +1 以包含当前日期
//                    .filter(date -> date.getDayOfWeek().getValue() != 7) // 过滤出不是周日的日期
//                    .count();

            vo.setWorkDay(Long.valueOf(daysOnline));
        }
    }

    private void getThisMaintainDetailSetReportGetVo(ParamMap reportTopResult, String key, LineFinishByDayReportGetVo vo) {
        List<KanbanMaintainDetailViewDto> thisMaintainDetailList = reportTopResult.finalMaintainDetailMap().get(key);
        if (CollUtil.isNotEmpty(thisMaintainDetailList)) {
            int planYield = thisMaintainDetailList.stream().mapToInt(KanbanMaintainDetailViewDto::getDailyTargetQuantity).sum();
            vo.setPlanYield(planYield);
            // 单件产品标准工时
            BigDecimal tmpPieceMinute = thisMaintainDetailList.get(0).getPieceMinute();
            vo.setSAH(Objects.requireNonNullElse(tmpPieceMinute, BigDecimal.ZERO));
        } else {
            vo.setPlanYield(0);
            // 单件产品标准工时
            vo.setSAH(BigDecimal.ZERO);
        }
    }

    private BigDecimal getTotalYieldPrice(ParamMap reportTopResult, Map<String, List<YieldDayViewDto>> yieldByUserMap) {
        BigDecimal totalYieldPrice = BigDecimal.ZERO;
        for (String userId : yieldByUserMap.keySet()) {
            List<YieldDayViewDto> yieldByUserList = yieldByUserMap.get(userId);
            for (YieldDayViewDto item : yieldByUserList) {
                String key = item.getModelId() + item.getArticleNo() + item.getProcessLibId();
                BigDecimal processPrice = BigDecimal.ZERO;
                if (CollUtil.isNotEmpty(reportTopResult.finalProcessPriceMap()) && reportTopResult.finalProcessPriceMap().containsKey(key)) {
                    processPrice = reportTopResult.finalProcessPriceMap().get(key);
                }
                BigDecimal mul = NumberUtil.mul(item.getDayNum(), processPrice);
                totalYieldPrice = NumberUtil.add(totalYieldPrice, mul);
            }
        }
        return totalYieldPrice;
    }

    private void modelSetting(ParamMap reportTopResult, YieldDayViewDto yieldDayViewDto, LineFinishByDayReportGetVo vo) {
        ModelViewDto modelViewDto = null;
        if (vo.getSupposedPeopleNum() > 0 && vo.getAttendancePeopleNum() > 0) {
            vo.setAttendanceRate(NumberUtil.mul(NumberUtil.div(vo.getAttendancePeopleNum(), vo.getSupposedPeopleNum(), 4), 100));
        } else {
            vo.setAttendanceRate(BigDecimal.ZERO);
        }
        if (CollUtil.isNotEmpty(reportTopResult.modelCodeMap()) && reportTopResult.modelCodeMap().containsKey(yieldDayViewDto.getModelCode())) {
            List<ModelViewDto> tmpModelCodeList = reportTopResult.modelCodeMap().get(yieldDayViewDto.getModelCode());
            tmpModelCodeList = tmpModelCodeList.stream().sorted(Comparator.comparing(ModelViewDto::getCreateTime).reversed()).toList();
            if (CollUtil.isNotEmpty(tmpModelCodeList)) {
                modelViewDto = tmpModelCodeList.stream().findFirst().orElse(null);
            }
        }
        if (modelViewDto != null) {
            //品牌
            vo.setBrandName(modelViewDto.getBrandName());
            //品名
            vo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            //类别
            vo.setKnitWovenDictionaryDetailName(modelViewDto.getKnitWovenDictionaryDetailName());
            //季度
            vo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
        }
    }

    private ParamMap getParamMap(ReportCommonQueryVo queryVo, List<YieldDayViewDto> allYieldDayList, List<String> lineIdList) {
        List<String> modelCodeList = allYieldDayList.stream().map(YieldDayViewDto::getModelCode).distinct().toList();
        Map<String, List<ModelViewDto>> modelCodeMap = getModelCodeMap(modelCodeList);
        //取站位信息
        List<HangerStationViewDto> stationList = stationClient.queryList(HangerStationQueryDto.builder()
                .selectColumns(Arrays.asList("line_id", "SUM(current_volume) AS current_volume")).lineIdList(lineIdList)
                .groupByColumns(Arrays.asList("line_id")).build());
        Map<String, List<HangerStationViewDto>> stationMap = new HashMap<>();
        if (CollUtil.isNotEmpty(stationList)) {
            stationMap.putAll(stationList.stream().collect(Collectors.groupingBy(HangerStationViewDto::getLineId)));
        }
        //取最大上线时间和最小的上线时间
        List<YieldDayViewDto> uploadTimeList = yieldDayClient.queryUploadDayList(YieldDayQueryDto.builder().lineIdList(lineIdList)
                .modelCodeList(modelCodeList).endDayDate(queryVo.getDate()).build());
        Map<String, YieldDayViewDto> uploadTimeMap = new HashMap<>();
        if (CollUtil.isNotEmpty(uploadTimeList)) {
            uploadTimeMap = uploadTimeList.stream().collect(Collectors.toMap(i -> i.getRankLineId() + i.getModelCode(), Function.identity()));
        }
        //核定效率
        List<AssessedEfficiency> assessedEfficiencies = assessedEfficiencyBiz.queryList(AssessedEfficiencyQueryDto.builder().modelCodeList(modelCodeList).build());
        Map<String, BigDecimal> assessedEfficiencyMap = new HashMap<>();
        if (CollUtil.isNotEmpty(assessedEfficiencies)) {
            assessedEfficiencyMap = assessedEfficiencies.stream().collect(Collectors.toMap(AssessedEfficiency::getModelCode, AssessedEfficiency::getRate));
        }
        //产线键值对
        Map<String, HangerLineViewDto> hangerLineMap = new HashMap<>();
        Map<String, List<CalendarSettingDeptViewDto>> calendarMap = new HashMap<>();
        List<HangerLineViewDto> hangerList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());

        LocalDate startDate = queryVo.getDate().withDayOfMonth(1);
        LocalDate endDate = queryVo.getDate().with(TemporalAdjusters.lastDayOfMonth());
        if (CollUtil.isNotEmpty(hangerList)) {
            hangerLineMap = hangerList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, Function.identity()));
            calendarMap = getCalendarMap(lineIdList, calendarMap, startDate, endDate);
        }
        // 各组出勤人数
        Map<String, List<KanbanMaintainViewDto>> maintainMap = new HashMap<>();
        List<KanbanMaintainViewDto> maintainList = maintainClient.queryList(KanbanMaintainQueryDto.builder().lineIdList(lineIdList)
                .startMaintainDate(queryVo.getDate()).endMaintainDate(queryVo.getDate()).build());
        if (CollUtil.isNotEmpty(maintainList)) {
            maintainMap = maintainList.stream().collect(Collectors.groupingBy(KanbanMaintainViewDto::getLineId));
        }
        // 计划产量
        Map<String, List<KanbanMaintainDetailViewDto>> maintainDetailMap = getDetailMap(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList)
                .maintainDate(queryVo.getDate()).build());
        // 工价信息
        Map<String, BigDecimal> processPriceMap = new HashMap<>();
        if (CollUtil.isNotEmpty(allYieldDayList)) {
            processPriceMap = getProcessPrice(allYieldDayList);
        }
        //计划目标量键值对
        Map<String, Integer> localPlanMap = getLocalPlanMap();
        //税前加工费进行中
        List<String> modelIdList = allYieldDayList.stream().map(YieldDayViewDto::getModelId).distinct().toList();
        Map<String, List<ModelAnalysisArticleStatusViewDto>> articleMap = getArticleMap(modelIdList);

        //查询瑕疵数量
        List<OverhaulViewDto> overhaulViewDtoList = overhaulClient.queryList(OverhaulQueryDto.builder().lineIdList(lineIdList)
                .startCreateTime(LocalDateTimeUtil.beginOfDay(queryVo.getDate().atTime(LocalTime.now())))
                .endCreateTime(LocalDateTimeUtil.endOfDay(queryVo.getDate().atTime(LocalTime.now()))).overhaulType(OverhaulType.REPAIR.getCode()).build());
        Map<String, List<OverhaulViewDto>> overHualMap = getOverHualMap(overhaulViewDtoList);

        //累计平均工资

        List<YieldDayViewDto> yieldDayViewDtoList = yieldDayClient.queryAvgDayNumHasUser(YieldDayQueryDto.builder().rankLineIdList(lineIdList)
                .modelCodeList(modelCodeList).dayDates(CollUtil.toList(LocalDateTimeUtil.format(startDate, "yyyy-MM-dd"),
                        LocalDateTimeUtil.format(endDate, "yyyy-MM-dd"))).build());


        // 累计计划产量
        Map<String, List<KanbanMaintainDetailViewDto>> sumMaintainDetailMap = getDetailMap(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList)
                .maintainDateList(CollUtil.toList(startDate, endDate)).build());
        Map<String, BigDecimal> avgWageMap = new HashMap<>();
        Map<String, BigDecimal> avgRealityEfficiencyMap = new HashMap<>();
        // 累计工价信息
        Map<String, BigDecimal> monthProcessPriceMap = new HashMap<>();
        if (CollUtil.isNotEmpty(yieldDayViewDtoList)) {
            monthProcessPriceMap = getProcessPrice(yieldDayViewDtoList);

            setAvgWageAndAvgRealityEfficiencyMap(yieldDayViewDtoList, monthProcessPriceMap, sumMaintainDetailMap, avgWageMap, avgRealityEfficiencyMap, calendarMap, maintainMap);
        }

        // 获取工价创建里的工价信息
        Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysisProcessMap = new HashMap<>();
        Map<String, List<ModelAnalysisViewDto>> modelAnalysisMap = new HashMap<>();
        handleProcessMap(modelIdList, modelAnalysisMap, modelAnalysisProcessMap);

        List<LineFinishByDayReportGetVo> result = new ArrayList<>();
        Map<String, List<KanbanMaintainViewDto>> finalMaintainMap = maintainMap;
        Map<String, List<KanbanMaintainDetailViewDto>> finalMaintainDetailMap = maintainDetailMap;
        Map<String, BigDecimal> finalProcessPriceMap = processPriceMap;
        //        Map<String, List<KanbanMaintainDetailViewDto>> finalAllMaintainDetailMap = allMaintainDetailMap;
//        Map<String, List<YieldDayViewDto>> finalAllMaintainMap = allMaintainMap;
        Map<String, BigDecimal> finalAssessedEfficiencyMap = assessedEfficiencyMap;
        Map<String, HangerLineViewDto> finalHangerLineMap = hangerLineMap;
        Map<String, List<CalendarSettingDeptViewDto>> finalCalendarMap = calendarMap;
        Map<String, YieldDayViewDto> finalUploadTimeMap = uploadTimeMap;

        //根据产线分组
        Map<String, BigDecimal> yieldByUnitMap = getYieldByUnitMap(allYieldDayList, finalMaintainMap);
        return new ParamMap(modelCodeMap, stationMap, localPlanMap, articleMap, overHualMap, avgWageMap,
                avgRealityEfficiencyMap, result, finalMaintainMap, finalMaintainDetailMap, finalProcessPriceMap, result,
                finalAssessedEfficiencyMap, finalHangerLineMap, finalCalendarMap, finalUploadTimeMap, yieldByUnitMap,
                modelAnalysisProcessMap, modelAnalysisMap);
    }

    private Map<String, Integer> getLocalPlanMap() {
        Map<String, Integer> localPlanMap;
        List<BiweeklyPlanItemViewDto> localPlanList = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder().plantTime(LocalDate.now()).build());
        if (CollUtil.isNotEmpty(localPlanList)) {
            localPlanMap = localPlanList.stream().collect(Collectors.groupingBy(item -> item.getHangerLineId() + item.getModelCode(), Collectors.summingInt(BiweeklyPlanItemViewDto::getNumber)));
        } else {
            localPlanMap = new HashMap<>();
        }
        return localPlanMap;
    }

    private static Map<String, List<OverhaulViewDto>> getOverHualMap(List<OverhaulViewDto> overhaulViewDtoList) {
        Map<String, List<OverhaulViewDto>> overHualMap;
        if (CollUtil.isNotEmpty(overhaulViewDtoList)) {
            overHualMap = overhaulViewDtoList.stream().collect(Collectors.groupingBy(item -> item.getLineId() + item.getModelCode()));
        } else {
            overHualMap = new HashMap<>();
        }
        return overHualMap;
    }

    private void handleProcessMap(List<String> modelIdList, Map<String, List<ModelAnalysisViewDto>> modelAnalysisMap, Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysisProcessMap) {
        List<ModelAnalysisViewDto> modelAnalysisViewDtos = modelAnalysisClient.queryList(ModelAnalysisQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelAnalysisViewDtos)) {
            Map<String, List<ModelAnalysisViewDto>> map1 = modelAnalysisViewDtos.stream().collect(Collectors.groupingBy(ModelAnalysisViewDto::getModelId));
            modelAnalysisMap.putAll(map1);
            //工序列表键值对
            List<String> analysisIdList = modelAnalysisViewDtos.stream().map(ModelAnalysisViewDto::getId).distinct().toList();
            if (CollUtil.isNotEmpty(analysisIdList)) {
                List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos = modelAnalysisProcessClient.queryListDto(ModelAnalysisProcessQueryDto.builder().analysisIdList(analysisIdList).build());
                if (CollUtil.isNotEmpty(modelAnalysisProcessViewDtos)) {
                    Map<String, List<ModelAnalysisProcessViewDto>> map2 = modelAnalysisProcessViewDtos.stream().collect(Collectors.groupingBy(i -> i.getAnalysisId() + "-" + i.getArticleNo()));
                    modelAnalysisProcessMap.putAll(map2);
                }
            }
        }
    }

    private void setAvgWageAndAvgRealityEfficiencyMap(List<YieldDayViewDto> yieldDayViewDtoList,
                                                      Map<String, BigDecimal> monthProcessPriceMap,
                                                      Map<String, List<KanbanMaintainDetailViewDto>> sumMaintainDetailMap,
                                                      Map<String, BigDecimal> avgWageMap,
                                                      Map<String, BigDecimal> avgRealityEfficiencyMap,
                                                      Map<String, List<CalendarSettingDeptViewDto>> calendarMap,
                                                      Map<String, List<KanbanMaintainViewDto>> everyDaysKanbanMap) {
        yieldDayViewDtoList.stream().collect(Collectors.groupingBy(item -> item.getLineId() + item.getModelCode())).forEach((key, tmpList) -> {
            List<BigDecimal> sumWage = new ArrayList<>();
            List<BigDecimal> avgRealityEfficiency = new ArrayList<>();
            String tmpLineId = tmpList.get(0).getLineId();
            Map<LocalDate, List<KanbanMaintainDetailViewDto>> tmpMaintainDateMap;
            if (CollUtil.isNotEmpty(sumMaintainDetailMap) && sumMaintainDetailMap.containsKey(key)) {
                List<KanbanMaintainDetailViewDto> tmpKanBanDetail = sumMaintainDetailMap.get(key);
                if (CollUtil.isNotEmpty(tmpKanBanDetail)) {
                    tmpMaintainDateMap = tmpKanBanDetail.stream().collect(Collectors.groupingBy(KanbanMaintainDetailViewDto::getMaintainDate));
                } else {
                    tmpMaintainDateMap = new HashMap<>();
                }
            } else {
                tmpMaintainDateMap = new HashMap<>();
            }
            tmpList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate)).forEach((tmpDayDate, tmpEveryDayList) -> {
                //平均工资 = 总产值/记效率人数
                //记效率人数
                Map<String, List<YieldDayViewDto>> yieldByUserMap = tmpEveryDayList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getUserId));
                int efficiencyPeopleNum = yieldByUserMap.keySet().size();
                if (CollUtil.isNotEmpty(everyDaysKanbanMap) && everyDaysKanbanMap.containsKey(tmpLineId)) {
                    KanbanMaintainViewDto kanbanMaintainViewDto = everyDaysKanbanMap.get(tmpLineId).stream().filter(i -> i.getMaintainDate().equals(tmpDayDate)).findFirst().orElse(null);
                    if (kanbanMaintainViewDto != null) {
                        efficiencyPeopleNum = kanbanMaintainViewDto.getAttendance();
                    }
                }
                // 总产值
                BigDecimal totalYieldPrice = getTotalYieldPrice(monthProcessPriceMap, yieldByUserMap);
                BigDecimal standTimeHasFloat = efficiencyPeopleNum == 0 ? BigDecimal.ZERO : NumberUtil.div(totalYieldPrice, efficiencyPeopleNum, 2);
                sumWage.add(standTimeHasFloat);
                //本月平均效率
                //SAH值
                BigDecimal tmpSAH = BigDecimal.ZERO;
                //实际产能
                int tmpRealityYield = tmpEveryDayList.stream().filter(i -> i.getDayNumGroupCheck() != null).mapToInt(YieldDayViewDto::getDayNumGroupCheck).sum();
                if (CollUtil.isNotEmpty(tmpMaintainDateMap) && tmpMaintainDateMap.containsKey(tmpDayDate)) {
                    tmpSAH = tmpMaintainDateMap.get(tmpDayDate).get(0).getPieceMinute();
                }
                //实际产能
//                    List<YieldDayViewDto> tmpRealProductList = tmpEveryDayList.stream().filter(i -> DefaultProcess.GROUP_CHECK.getCode().equals(i.getProcessLibCode())).toList();
//                    if (CollUtil.isNotEmpty(tmpRealProductList)) {
//                        tmpRealityYield = tmpRealProductList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
//                    }
                // 实际效率
                BigDecimal realityEfficiency = computeTodayEfficiency(tmpDayDate, tmpLineId, tmpSAH, tmpRealityYield, efficiencyPeopleNum, calendarMap);
                avgRealityEfficiency.add(realityEfficiency);
            });
            if (CollUtil.isNotEmpty(sumWage)) {
                avgWageMap.put(key, sumWage.stream().reduce(BigDecimal.ZERO, BigDecimal::add));
            }
            if (CollUtil.isNotEmpty(avgRealityEfficiency)) {
                avgRealityEfficiencyMap.put(key, avgRealityEfficiency.stream().reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(avgRealityEfficiency.size()), 2, RoundingMode.HALF_UP));
            }
        });
    }

    private static BigDecimal getTotalYieldPrice(Map<String, BigDecimal> monthProcessPriceMap, Map<String, List<YieldDayViewDto>> yieldByUserMap) {
        BigDecimal totalYieldPrice = BigDecimal.ZERO;
        for (String userId : yieldByUserMap.keySet()) {
            List<YieldDayViewDto> yieldByUserList = yieldByUserMap.get(userId);
            for (YieldDayViewDto item : yieldByUserList) {
                BigDecimal processPrice = BigDecimal.ZERO;
                String itemKey = item.getModelId() + item.getArticleNo() + item.getProcessLibId();
                if (CollUtil.isNotEmpty(monthProcessPriceMap) && monthProcessPriceMap.containsKey(itemKey)) {
                    processPrice = monthProcessPriceMap.get(itemKey);
                }
                BigDecimal mul = NumberUtil.mul(item.getDayNum(), processPrice);
                totalYieldPrice = NumberUtil.add(totalYieldPrice, mul);
            }
        }
        return totalYieldPrice;
    }

    private Map<String, List<ModelAnalysisArticleStatusViewDto>> getArticleMap(List<String> modelIdList) {
        Map<String, List<ModelAnalysisArticleStatusViewDto>> articleMap;
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<ModelAnalysisArticleStatusViewDto> articleList = modelAnalysisArticleStatusClient.queryList(ModelAnalysisArticleStatusQueryDto.builder()
                    .modelIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(articleList)) {
                articleMap = articleList.stream().collect(Collectors.groupingBy(ModelAnalysisArticleStatusViewDto::getModelId));
            } else {
                articleMap = new HashMap<>();
            }
        } else {
            articleMap = new HashMap<>();
        }
        return articleMap;
    }

    private Map<String, List<CalendarSettingDeptViewDto>> getCalendarMap(List<String> lineIdList,
                                                                         Map<String, List<CalendarSettingDeptViewDto>> calendarMap,
                                                                         LocalDate startDate, LocalDate endDate) {
        List<LineDeptViewDto> lineDeptViewDtoList = hangerLineDeptClient.queryList(LineDeptQueryDto.builder().hangerLineIdList(lineIdList).build());
        Map<String, String> deptMap;
        if (CollUtil.isNotEmpty(lineDeptViewDtoList)) {
            deptMap = lineDeptViewDtoList.stream().collect(Collectors.toMap(LineDeptViewDto::getDeptId, LineDeptViewDto::getHangerLineId));
            List<String> deptIdList = lineDeptViewDtoList.stream().map(LineDeptViewDto::getDeptId).filter(StrUtil::isNotBlank).distinct().toList();
            List<CalendarSettingDeptViewDto> calendarList = calendarSettingDeptClient.queryList(CalendarSettingDeptQueryDto.builder().accountDeptIdList(deptIdList)
                    .startSolarCalendarTime(startDate).endSolarCalendarTime(endDate).build());
            if (CollUtil.isNotEmpty(calendarList)) {
                for (CalendarSettingDeptViewDto calendarSettingDeptViewDto : calendarList) {
                    if (CollUtil.isNotEmpty(deptMap) && deptMap.containsKey(calendarSettingDeptViewDto.getAccountDeptId())) {
                        calendarSettingDeptViewDto.setLineId(deptMap.get(calendarSettingDeptViewDto.getAccountDeptId()));
                    }
                }
                calendarMap = calendarList.stream().filter(i -> StrUtil.isNotBlank(i.getLineId())).collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getLineId));
            }
        }
        return calendarMap;
    }

    private Map<String, List<ModelViewDto>> getModelCodeMap(List<String> modelCodeList) {
        Map<String, List<ModelViewDto>> modelCodeMap;
        if (CollUtil.isNotEmpty(modelCodeList)) {
            List<ModelViewDto> modelList = modelClient.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).build());
            if (CollUtil.isNotEmpty(modelList)) {
                modelCodeMap = modelList.stream().collect(Collectors.groupingBy(ModelViewDto::getModelCode));
            } else {
                modelCodeMap = new HashMap<>();
            }
        } else {
            modelCodeMap = new HashMap<>();
        }
        return modelCodeMap;
    }

    private Map<String, BigDecimal> getYieldByUnitMap(List<YieldDayViewDto> allYieldDayList, Map<String, List<KanbanMaintainViewDto>> finalMaintainMap) {
        Map<String, BigDecimal> yieldByUnitMap = new HashMap<>();
        allYieldDayList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getRankLineId)).forEach((rankLineId, tmpList) -> {
            //记效率人数
            int efficiencyPeopleNum = 0;
            int realityYield = 0;
            if (CollUtil.isNotEmpty(finalMaintainMap) && finalMaintainMap.containsKey(rankLineId)) {
                List<KanbanMaintainViewDto> thisKanbanList = finalMaintainMap.get(rankLineId);
                efficiencyPeopleNum = thisKanbanList.stream().mapToInt(KanbanMaintainViewDto::getAttendance).sum();
            }
            //当前产线实际产能
            List<YieldDayViewDto> J01YieldList = tmpList.stream().filter(item -> DefaultProcess.GROUP_CHECK.getCode().equals(item.getProcessLibCode())).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(J01YieldList)) {
                realityYield = J01YieldList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            }
            //计算产线台产
            BigDecimal yieldByUnit = efficiencyPeopleNum == 0 ? BigDecimal.ZERO : NumberUtil.div(BigDecimal.valueOf(realityYield), efficiencyPeopleNum, 2);
            yieldByUnitMap.put(rankLineId, yieldByUnit);
        });
        return yieldByUnitMap;
    }

    private record ParamMap(Map<String, List<ModelViewDto>> modelCodeMap,
                            Map<String, List<HangerStationViewDto>> stationMap, Map<String, Integer> localPlanMap,
                            Map<String, List<ModelAnalysisArticleStatusViewDto>> articleMap,
                            Map<String, List<OverhaulViewDto>> overHualMap, Map<String, BigDecimal> avgWageMap,
                            Map<String, BigDecimal> avgRealityEfficiencyMap, List<LineFinishByDayReportGetVo> result,
                            Map<String, List<KanbanMaintainViewDto>> finalMaintainMap,
                            Map<String, List<KanbanMaintainDetailViewDto>> finalMaintainDetailMap,
                            Map<String, BigDecimal> finalProcessPriceMap, List<LineFinishByDayReportGetVo> finalResult,
                            Map<String, BigDecimal> finalAssessedEfficiencyMap,
                            Map<String, HangerLineViewDto> finalHangerLineMap,
                            Map<String, List<CalendarSettingDeptViewDto>> finalCalendarMap,
                            Map<String, YieldDayViewDto> finalUploadTimeMap,
                            Map<String, BigDecimal> yieldByUnitMap,
                            Map<String, List<ModelAnalysisProcessViewDto>> modelAnalysisProcessMap,
                            Map<String, List<ModelAnalysisViewDto>> modelAnalysisMap) {
    }

    private List<YieldDayViewDto> getYieldDayViewDtos(ReportCommonQueryVo queryVo, List<String> lineIdList) {
        if (queryVo.getClassRoomCode() != null && StrUtil.isNotBlank(queryVo.getLineId()) && !Objects.equals(ClassRoom.getClassRoomCodeByLineId(queryVo.getLineId()), queryVo.getClassRoomCode())) {
            throw new CheckedException("选择的科室和选择的班组存在冲突，请核对");
        }
        if (CollUtil.isNotEmpty(queryVo.getClassRoomCodeList())) {
            lineIdList.clear();
            lineIdList.addAll(ClassRoom.getLineIdListByCodeList(queryVo.getClassRoomCodeList()));
        }
        if (CollUtil.isEmpty(queryVo.getLineIdList())) {
            lineIdList.clear();
            lineIdList.addAll(queryVo.getLineIdList());
        }
        // 当日的产量信息
//        List<YieldDayViewDto> allYieldDayList = yieldDayClient.queryList(YieldDayQueryDto.builder().rankLineIdList(lineIdList)
//                .modelCode(queryVo.getModelCode()).startDayDate(queryVo.getDate()).endDayDate(queryVo.getDate()).build());

        List<YieldDayViewDto> allYieldDayList = yieldDayClient.queryDailyProductionList(YieldDayQueryDto.builder()
                .lineIdList(lineIdList)
                .modelCode(queryVo.getModelCode())
                .dayDate(queryVo.getDate())
                .processLibCode(DefaultProcess.GROUP_CHECK.getCode()).build());
        if (CollUtil.isEmpty(allYieldDayList)) {
            throw new ServiceException("该天没有生产数据");
        }
        return allYieldDayList;
    }

    /**
     * @param weeks   0本周，1下周，-1上周 以此类推
     * @param isFirst true获取开始时间 false获取结束时间
     * @Description: 获取周 第一天或最后一天
     * @Author: sxm
     * @Date: 2024/4/19 15:00
     */
//    public LocalDate getStartOrEndDayOfWeek(LocalDate time, long weeks, Boolean isFirst) {
//        LocalDate resDate = time.plusWeeks(weeks);
//        DayOfWeek week = resDate.getDayOfWeek();
//        int value = week.getValue();
//        LocalDate date;
//        if (isFirst) {
//            date = resDate.minusDays(value);
//        } else {
//            date = resDate.plusDays(6 - value);
//        }
//        return date;
//    }

    /**
     * @Description: 获取工价键值对
     * @Author: sxm
     * @Date: 2024/4/12 16:31
     */
    private Map<String, BigDecimal> getProcessPrice(List<YieldDayViewDto> yieldDayList) {
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        List<String> modelIdList = yieldDayList.stream().map(YieldDayViewDto::getModelId).distinct().collect(Collectors.toList());

        List<ModelAnalysisProcessViewDto> analysisProcessViewDtoList = analysisProcessClient.queryList(modelIdList);
        if (CollUtil.isEmpty(analysisProcessViewDtoList)) {
            return null;
        }
        return analysisProcessViewDtoList.stream().filter(item -> item.getWages() != null).collect(Collectors.toMap(item -> item.getModelId() + item.getArticleNo() + item.getProcessId(), ModelAnalysisProcessViewDto::getWages, (k1, k2) -> k2));
    }

    /**
     * @Description: 获取款下货号的单价
     * @Author: sxm
     * @Date: 2024/4/12 16:31
     */
    private BigDecimal getModelPrice(String modelId, String articleNo) {
        List<ModelAnalysisProcessViewDto> analysisProcessViewDtoList = analysisProcessClient.queryModel(ModelAnalysisQueryDto.builder().eqModelId(modelId).articleNo(articleNo).build());
        if (CollUtil.isEmpty(analysisProcessViewDtoList)) {
            return null;
        }
        return analysisProcessViewDtoList.stream().map(ModelAnalysisProcessViewDto::getWages).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
    }


    private void setThisEfficiency(WeekDataParamMap weekDataResult, HangerLineViewDto line, LineFinishByWeekReportGetVo model) {
//        // 本周效率
//        if (weekDataResult.thisMaintainDetailMap().containsKey(line.getId()) && weekDataResult.thisJ01YieldMap().containsKey(line.getId())) {
//            int thisWeekSum = weekDataResult.thisJ01YieldMap().get(line.getId()).stream().mapToInt(YieldDayViewDto::getDayNum).sum();
//            List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtos = weekDataResult.thisMaintainDetailMap().get(line.getId());
//
//            // 要取最新的SAH值
//            BigDecimal sah = BigDecimal.ZERO;
//            if (CollUtil.isNotEmpty(kanbanMaintainDetailViewDtos)) {
//                List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtoList = kanbanMaintainDetailViewDtos.stream().sorted(Comparator.comparing(KanbanMaintainDetailViewDto::getMaintainDate, Comparator.reverseOrder())).collect(Collectors.toList());
//                if (kanbanMaintainDetailViewDtoList.get(0).getPieceMinute() != null) {
//                    sah = kanbanMaintainDetailViewDtoList.get(0).getPieceMinute();
//                }
//            }
//
//            // 最新的出勤人数
//            int attendance = 0;
//            List<KanbanMaintainViewDto> kanbanMaintainViewDtos = weekDataResult.thisMaintainMap().get(line.getId());
//            if (CollUtil.isNotEmpty(kanbanMaintainViewDtos)) {
//                List<KanbanMaintainViewDto> kanbanMaintainViewDtoList = kanbanMaintainViewDtos.stream().sorted(Comparator.comparing(KanbanMaintainViewDto::getMaintainDate, Comparator.reverseOrder())).collect(Collectors.toList());
//                KanbanMaintainViewDto kanbanMaintainViewDto = kanbanMaintainViewDtoList.get(0);
//                if (kanbanMaintainViewDto.getAttendance() != null) {
//                    attendance = kanbanMaintainViewDto.getAttendance();
//                }
//            }
//            // 出勤时间
//            int workTime = 11;
//            int workDays = 6;
//            if (weekDataResult.thiscalendarSettingDeptViewDtoMap().containsKey(line.getDeptId())) {
//                List<CalendarSettingDeptViewDto> calendarSettingDeptViewDtos = weekDataResult.thiscalendarSettingDeptViewDtoMap().get(line.getDeptId());
//                if (CollUtil.isNotEmpty(calendarSettingDeptViewDtos)) {
//                    CalendarSettingDeptViewDto calendarSettingDeptViewDto = calendarSettingDeptViewDtos.get(0);
//                    workTime = calendarSettingDeptViewDto.getWorkTime();
//                }
//            }
//            // 本周周平均效率==（产量*SAH）/（出勤人数*出勤时间*出勤天数）
//            if (thisWeekSum > 0 && sah.compareTo(BigDecimal.ZERO) > 0 && attendance > 0) {
//                BigDecimal lastWeekEfficiency = new BigDecimal(thisWeekSum).multiply(sah).divide(new BigDecimal(attendance * workTime * workDays), 2, BigDecimal.ROUND_HALF_UP);
//                model.setLastWeekEfficiency(lastWeekEfficiency);
//            }
//
//            model.setThisWeekEfficiency(model.getLastWeekEfficiency());
//        }
        model.setThisWeekYieldEfficiency(model.getLastWeekEfficiency());
        //本周效率=（本周对应款产量*SAH）/（本周每日上班人数*时长）相加  注:若同时做多款则每个款产量*SAH相加本周时间统计到上一日
        thisWeekEfficiency(weekDataResult, line, model);


    }

    private static void thisWeekEfficiency(WeekDataParamMap weekDataResult, HangerLineViewDto line, LineFinishByWeekReportGetVo model) {
        List<YieldDayViewDto> yieldDayViewDtos = weekDataResult.thisJ01YieldMap().get(line.getId());
        if (CollUtil.isNotEmpty(yieldDayViewDtos)) {
            // 按照款式分组
            Map<String, List<YieldDayViewDto>> yieldDayGroupByModelCode = yieldDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getModelId));

            // 获取上周的SAH值 按照款式分组
            Map<String, List<KanbanMaintainDetailViewDto>> kanbanDetailGroupByModelCode = new HashMap<>();
            List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtos = weekDataResult.thisMaintainDetailMap().get(line.getId());
            if (CollUtil.isNotEmpty(kanbanMaintainDetailViewDtos)) {
                kanbanDetailGroupByModelCode = kanbanMaintainDetailViewDtos.stream().collect(Collectors.groupingBy(KanbanMaintainDetailViewDto::getModelId));
            }

            // 上周对应款产量*对应款SAH
            List<BigDecimal> thisPerCapitaWageList = new ArrayList<>();
            Map<String, List<KanbanMaintainDetailViewDto>> finalKanbanDetailGroupByModelCode = kanbanDetailGroupByModelCode;
            yieldDayGroupByModelCode.forEach((modelId, list) -> {
                BigDecimal pieceMinute = BigDecimal.ZERO;
                if (finalKanbanDetailGroupByModelCode.containsKey(modelId)) {
                    pieceMinute = ObjectUtil.defaultIfNull(finalKanbanDetailGroupByModelCode.get(modelId).get(0).getPieceMinute(), BigDecimal.ZERO);
                }
                int thisSum = list.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
                thisPerCapitaWageList.add(new BigDecimal(thisSum).multiply(pieceMinute));
            });
            BigDecimal thisSumSah = thisPerCapitaWageList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);


            Map<LocalDate, List<CalendarSettingDeptViewDto>> calendarSettingDeptViewDtoMap = new HashMap<>();
            if (weekDataResult.thiscalendarSettingDeptViewDtoMap().containsKey(line.getDeptId())) {
                List<CalendarSettingDeptViewDto> calendarSettingDeptViewDtos = weekDataResult.thiscalendarSettingDeptViewDtoMap().get(line.getDeptId());
                if (CollUtil.isNotEmpty(calendarSettingDeptViewDtos)) {
                    calendarSettingDeptViewDtoMap = calendarSettingDeptViewDtos.stream().collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getSolarCalendarTime));
                }
            }

            // (每日上班人数*时长）相加
            Integer lastAttendance = 0;
            List<KanbanMaintainViewDto> kanbanMaintainViewDtos = weekDataResult.thisMaintainMap().get(line.getId());
            if (CollUtil.isNotEmpty(kanbanMaintainViewDtos)) {
                for (KanbanMaintainViewDto kanbanMaintainViewDto : kanbanMaintainViewDtos) {
                    Integer workDayTimes = 11;
                    if (calendarSettingDeptViewDtoMap.containsKey(kanbanMaintainViewDto.getMaintainDate())) {
                        CalendarSettingDeptViewDto calendarSettingDeptViewDto = calendarSettingDeptViewDtoMap.get(kanbanMaintainViewDto.getMaintainDate()).get(0);
                        workDayTimes = calendarSettingDeptViewDto.getWorkTime();
                    }

                    lastAttendance += kanbanMaintainViewDto.getAttendance() * workDayTimes;
                }
            }
            if (thisSumSah.compareTo(BigDecimal.ZERO) > 0 && lastAttendance > 0) {
                BigDecimal thisWeekEfficiency = thisSumSah.divide(new BigDecimal(lastAttendance), 2, RoundingMode.HALF_UP);
                model.setThisWeekEfficiency(thisWeekEfficiency);
            }
        }
    }

    private void setThisWeekProductionAndWage(WeekDataParamMap weekDataResult, HangerLineViewDto line, LineFinishByWeekReportGetVo model) {
        if (weekDataResult.thisAllYieldMap().containsKey(line.getId())) {
            BigDecimal thisChanZhiSum = BigDecimal.ZERO;
            List<YieldDayViewDto> thisYieldDayList = weekDataResult.thisAllYieldMap().get(line.getId());
            // 产值
            if (MapUtil.isNotEmpty(weekDataResult.thisProcessPriceMap())) {
                Map<String, List<YieldDayViewDto>> yieldByUserMap = thisYieldDayList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getUserId));
                for (String userId : yieldByUserMap.keySet()) {
                    List<YieldDayViewDto> list = yieldByUserMap.get(userId);
                    for (YieldDayViewDto item : list) {
                        BigDecimal processPrice = weekDataResult.thisProcessPriceMap().get(item.getModelId() + item.getArticleNo() + item.getProcessLibId());
                        BigDecimal mul = NumberUtil.mul(item.getDayNum(), processPrice);
                        thisChanZhiSum = NumberUtil.add(thisChanZhiSum, mul);
                    }
                }
                // 人均产值 = 该班组总产值/人员数量
//                    thisWeekProduction = NumberUtil.div(thisChanZhiSum, yieldByUserMap.keySet().size(), 2);
//                    thisWeekWage = thisWeekProduction;

                if (weekDataResult.thisPerCapitaWageMap().containsKey(line.getId())) {
                    List<BigDecimal> thisPerCapitaWageList = weekDataResult.thisPerCapitaWageMap().get(line.getId());
//                        thisWeekProduction = thisPerCapitaWageList.get(0);
//                        thisWeekWage =thisPerCapitaWageList.get(1);
                    model.setThisWeekProduction(thisPerCapitaWageList.get(0));
                    model.setThisWeekWage(thisPerCapitaWageList.get(1));
                }

            }
            if (weekDataResult.thisJ01YieldMap().containsKey(line.getId())) {
                int thisWeekSum = weekDataResult.thisJ01YieldMap().get(line.getId()).stream().mapToInt(YieldDayViewDto::getDayNum).sum();
                model.setThisWeekYield(thisWeekSum);
            }

        }
    }

    private void setLastWeekYieldAndEfficiency(WeekDataParamMap weekDataResult, HangerLineViewDto line, LineFinishByWeekReportGetVo model) {
        if (weekDataResult.lastMaintainDetailMap().containsKey(line.getId()) && weekDataResult.lastJ01YieldMap().containsKey(line.getId())) {
            int lastWeekSum = weekDataResult.lastJ01YieldMap().get(line.getId()).stream().mapToInt(YieldDayViewDto::getDayNum).sum();
//            List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtos = weekDataResult.lastMaintainDetailMap().get(line.getId());
//            // 要取最新的SAH值
//            BigDecimal sah = BigDecimal.ZERO;
//            if (CollUtil.isNotEmpty(kanbanMaintainDetailViewDtos)) {
//                List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtoList = kanbanMaintainDetailViewDtos.stream().sorted(Comparator.comparing(KanbanMaintainDetailViewDto::getMaintainDate, Comparator.reverseOrder())).collect(Collectors.toList());
//                if (kanbanMaintainDetailViewDtoList.get(0).getPieceMinute() != null) {
//                    sah = kanbanMaintainDetailViewDtoList.get(0).getPieceMinute();
//                }
//            }

            // 最新的出勤人数
//            int attendance = 0;
//            List<KanbanMaintainViewDto> kanbanMaintainViewDtos = weekDataResult.lastMaintainMap().get(line.getId());
//            if (CollUtil.isNotEmpty(kanbanMaintainViewDtos)) {
//                List<KanbanMaintainViewDto> kanbanMaintainViewDtoList = kanbanMaintainViewDtos.stream().sorted(Comparator.comparing(KanbanMaintainViewDto::getMaintainDate, Comparator.reverseOrder())).collect(Collectors.toList());
//                KanbanMaintainViewDto kanbanMaintainViewDto = kanbanMaintainViewDtoList.get(0);
//                if (kanbanMaintainViewDto.getAttendance() != null) {
//                    attendance = kanbanMaintainViewDto.getAttendance();
//                }
//            }
            // 出勤时间
//            int workTime = 11;
//            int workDays = 6;
//            if (weekDataResult.lastcalendarSettingDeptViewDtoMap().containsKey(line.getDeptId())) {
//                List<CalendarSettingDeptViewDto> calendarSettingDeptViewDtos = weekDataResult.lastcalendarSettingDeptViewDtoMap().get(line.getDeptId());
//                if (CollUtil.isNotEmpty(calendarSettingDeptViewDtos)) {
//                    CalendarSettingDeptViewDto calendarSettingDeptViewDto = calendarSettingDeptViewDtos.get(0);
//                    workTime = calendarSettingDeptViewDto.getWorkTime();
//                }
//            }


            // （上周对应款产量*对应款SAH）/(（每日上班人数*时长）相加）注:若同时做多款则每个款产量*SAH相加
            efficiency(weekDataResult, line, model);


            // 上周平均效率==（产量*SAH）/（出勤人数*出勤时间*出勤天数）
//            if (lastWeekSum > 0 && sah.compareTo(BigDecimal.ZERO) > 0 && attendance > 0) {
//                BigDecimal lastWeekEfficiency = new BigDecimal(lastWeekSum).multiply(sah).divide(new BigDecimal(attendance * workTime * workDays), 2, BigDecimal.ROUND_HALF_UP);
//                model.setLastWeekEfficiency(lastWeekEfficiency);
//            }

            model.setLastWeekYield(lastWeekSum);

//                int sum = kanbanMaintainDetailViewDtos.stream().mapToInt(KanbanMaintainDetailViewDto::getDailyTargetQuantity).sum();
//                if (sum > 0) {
//                    lastWeekEfficiency = getRate(lastWeekSum, sum, 4);
//                }
        }
    }

    private static void efficiency(WeekDataParamMap weekDataResult, HangerLineViewDto line, LineFinishByWeekReportGetVo model) {
        List<YieldDayViewDto> yieldDayViewDtos = weekDataResult.lastJ01YieldMap().get(line.getId());
        if (CollUtil.isNotEmpty(yieldDayViewDtos)) {
            // 按照款式分组
            Map<String, List<YieldDayViewDto>> yieldDayGroupByModelCode = yieldDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getModelId));

            // 获取上周的SAH值 按照款式分组
            Map<String, List<KanbanMaintainDetailViewDto>> kanbanDetailGroupByModelCode = new HashMap<>();
            List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtos = weekDataResult.lastMaintainDetailMap().get(line.getId());
            if (CollUtil.isNotEmpty(kanbanMaintainDetailViewDtos)) {
                kanbanDetailGroupByModelCode = kanbanMaintainDetailViewDtos.stream().collect(Collectors.groupingBy(KanbanMaintainDetailViewDto::getModelId));
            }

            // 上周对应款产量*对应款SAH
            List<BigDecimal> lastPerCapitaWageList = new ArrayList<>();
            Map<String, List<KanbanMaintainDetailViewDto>> finalKanbanDetailGroupByModelCode = kanbanDetailGroupByModelCode;
            yieldDayGroupByModelCode.forEach((modelId, list) -> {
                BigDecimal pieceMinute = BigDecimal.ZERO;
                if (finalKanbanDetailGroupByModelCode.containsKey(modelId)) {
                    KanbanMaintainDetailViewDto kanbanMaintainDetailViewDto = finalKanbanDetailGroupByModelCode.get(modelId).get(0);
                    if (kanbanMaintainDetailViewDto.getPieceMinute() != null) {
                        pieceMinute = kanbanMaintainDetailViewDto.getPieceMinute();
                    }
                }
                int lastSum = list.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
                lastPerCapitaWageList.add(new BigDecimal(lastSum).multiply(pieceMinute));
            });
            BigDecimal lastSumSah = lastPerCapitaWageList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);


            Map<LocalDate, List<CalendarSettingDeptViewDto>> calendarSettingDeptViewDtoMap = new HashMap<>();
            if (weekDataResult.lastcalendarSettingDeptViewDtoMap().containsKey(line.getDeptId())) {
                List<CalendarSettingDeptViewDto> calendarSettingDeptViewDtos = weekDataResult.lastcalendarSettingDeptViewDtoMap().get(line.getDeptId());
                if (CollUtil.isNotEmpty(calendarSettingDeptViewDtos)) {
                    calendarSettingDeptViewDtoMap = calendarSettingDeptViewDtos.stream().collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getSolarCalendarTime));
                }
            }

            // (每日上班人数*时长）相加
            Integer lastAttendance = 0;
            List<KanbanMaintainViewDto> kanbanMaintainViewDtos = weekDataResult.lastMaintainMap().get(line.getId());
            if (CollUtil.isNotEmpty(kanbanMaintainViewDtos)) {
                for (KanbanMaintainViewDto kanbanMaintainViewDto : kanbanMaintainViewDtos) {
                    Integer workDayTimes = 11;
                    if (calendarSettingDeptViewDtoMap.containsKey(kanbanMaintainViewDto.getMaintainDate())) {
                        CalendarSettingDeptViewDto calendarSettingDeptViewDto = calendarSettingDeptViewDtoMap.get(kanbanMaintainViewDto.getMaintainDate()).get(0);
                        workDayTimes = calendarSettingDeptViewDto.getWorkTime();
                    }

                    lastAttendance += kanbanMaintainViewDto.getAttendance() * workDayTimes;
                }
            }
            if (lastSumSah.compareTo(BigDecimal.ZERO) > 0 && lastAttendance > 0) {
                BigDecimal lastWeekEfficiency = lastSumSah.divide(new BigDecimal(lastAttendance), 2, RoundingMode.HALF_UP);
                model.setLastWeekEfficiency(lastWeekEfficiency);
            }
        }
    }

    private void setProductionAndWage(WeekDataParamMap weekDataResult, HangerLineViewDto line, LineFinishByWeekReportGetVo model) {
        if (weekDataResult.lastAllYieldMap().containsKey(line.getId())) {
            BigDecimal lastChanZhiSum = BigDecimal.ZERO;
            List<YieldDayViewDto> lastYieldDayList = weekDataResult.lastAllYieldMap().get(line.getId());
            // 产值
            if (MapUtil.isNotEmpty(weekDataResult.lastProcessPriceMap())) {
                Map<String, List<YieldDayViewDto>> yieldByUserMap = lastYieldDayList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getUserId));
                for (String userId : yieldByUserMap.keySet()) {
                    List<YieldDayViewDto> list = yieldByUserMap.get(userId);
                    for (YieldDayViewDto item : list) {
                        BigDecimal processPrice = weekDataResult.lastProcessPriceMap().get(item.getModelId() + item.getArticleNo() + item.getProcessLibId());
                        BigDecimal mul = NumberUtil.mul(item.getDayNum(), processPrice);
                        lastChanZhiSum = NumberUtil.add(lastChanZhiSum, mul);
                    }
                }
                // 人均产值 = 该班组总产值/人员数 改成 =税前加工费*台产
//                    lastWeekProduction = NumberUtil.div(lastChanZhiSum, yieldByUserMap.keySet().size(), 2);
//                    lastWeekWage = lastWeekProduction;

                //改成 =税前加工费*台产
                if (weekDataResult.lastPerCapitaWageMap().containsKey(line.getId())) {
                    List<BigDecimal> lastPerCapitaWageList = weekDataResult.lastPerCapitaWageMap().get(line.getId());
                    model.setLastWeekProduction(lastPerCapitaWageList.get(0));
                    model.setLastWeekWage(lastPerCapitaWageList.get(1));
                }

            }
        }
    }
}

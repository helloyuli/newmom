package com.cnatii.mom.report.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.crop.client.InstructFormPrintClient;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.hanger.OverhaulType;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.enums.report.RuleBrandCompleteType;
import com.cnatii.mom.common.enums.report.RuleFactoryDataKanbanEnum;
import com.cnatii.mom.common.enums.third.YearProductionReportType;
import com.cnatii.mom.common.hanger.client.KanbanMaintainClient;
import com.cnatii.mom.common.hanger.client.OverhaulClient;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.*;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.report.dto.query.*;
import com.cnatii.mom.common.report.dto.view.YearProductionDetailViewDto;
import com.cnatii.mom.common.report.dto.view.YearProductionViewDto;
import com.cnatii.mom.report.biz.*;
import com.cnatii.mom.report.entity.*;
import com.cnatii.mom.report.mapper.YearProductionDetailMapper;
import com.cnatii.mom.report.mapper.YearProductionMapper;
import com.cnatii.mom.report.service.KanbanFactoryDataService;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import jodd.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 工厂大数据看板服务类
 * 大屏接口多个设计：业务原因
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
@Service
@RequiredArgsConstructor
public class KanbanFactoryDataServiceImpl implements KanbanFactoryDataService {


    private final RuleFactoryDataKanbanBiz factoryDataKanbanBiz;
    private final RuleBrandOrderMonitorBiz ruleBrandOrderMonitorBiz;
    private final RuleBrandCompleteMonitorBiz ruleBrandCompleteMonitorBiz;
    @Resource
    YieldDayClient yieldDayClient;
    @Resource
    private ProductBiweeklyPlanItemClient productBiweeklyPlanItemClient;
    @Resource
    private OverhaulClient overhaulClient;

    /**
     * 订单明细
     */
    @Resource
    private OrderDetailsClient orderDetailsClient;

    @Resource
    private OrderClient orderClient;
    /**
     * 产量汇总上报
     */
    @Resource
    private YieldApproveSummaryBiz yieldApproveSummaryBiz;

    /**
     * 年度生产详情
     */
    @Resource
    private YearProductionDetailBiz yearProductionDetailBiz;
    @Resource
    private YearProductionBiz yearProductionBiz;

    /**
     * 当日看板数据
     */
    @Resource
    KanbanMaintainClient maintainClient;
    /**
     * 款式
     */
    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private ReceiveLogBiz receiveLogBiz;

    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;

    @Resource
    private InstructFormPrintClient instructFormPrintClient;

    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;

    @Resource
    private DataBrandClient dataBrandClient;

    /**
     * 今日概览
     *
     * @return
     */
    @Override
    public ObjectNode todayOverview() {

        //今日日期
        LocalDate toDayDate = LocalDate.now();

        //今日概览
        //计划产量(双周产量)
        List<BiweeklyPlanItemViewDto> itemViewDtos = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("sum(number) as number")).startPlantTime(toDayDate).endPlantTime(toDayDate).build());
        int planNumber = CollUtil.isNotEmpty(itemViewDtos) && itemViewDtos.stream().allMatch(Objects::nonNull) ? itemViewDtos.get(0).getNumber() : 0;
        //投入产量(挂片产量)
        List<YieldDayViewDto> hangingPieceYieldDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder().startDayDate(toDayDate).endDayDate(toDayDate).processLibCode(DefaultProcess.HANGING_PIECE.getCode()).sortStatus(Boolean.FALSE).selectColumns(List.of("sum(day_num) as day_num")).build());
        int hangingPieceNumber = CollUtil.isNotEmpty(hangingPieceYieldDayViewDtos) && hangingPieceYieldDayViewDtos.stream().allMatch(Objects::nonNull) ? hangingPieceYieldDayViewDtos.get(0).getDayNum() : 0;
        //产出数(组检产量)
        List<YieldDayViewDto> groupCheckYieldDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder().startDayDate(toDayDate).endDayDate(toDayDate).processLibCode(DefaultProcess.GROUP_CHECK.getCode()).sortStatus(Boolean.FALSE).selectColumns(List.of("sum(day_num) as day_num")).build());
        int groupCheckNumber = CollUtil.isNotEmpty(groupCheckYieldDayViewDtos) && groupCheckYieldDayViewDtos.stream().allMatch(Objects::nonNull) ? groupCheckYieldDayViewDtos.get(0).getDayNum() : 0;
        //效率(组检 / 计划产量)
        BigDecimal efficiency = planNumber > 0 ? BigDecimal.valueOf(hangingPieceNumber * 100L).divide(BigDecimal.valueOf(planNumber), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;

        //今日概览
        ObjectNode overviewNode = JsonUtils.createJson();
        //计划产量(双周产量)
        overviewNode.put("planNumber", planNumber);
        //投入产量(挂片产量)
        overviewNode.put("hangingPieceNumber", hangingPieceNumber);
        //产出数(组检产量)
        overviewNode.put("groupCheckNumber", groupCheckNumber);
        //效率(组检 / 计划产量)
        overviewNode.put("efficiency", efficiency.toString());

        return overviewNode;
    }


    /**
     * 生产执行情况
     *
     * @return
     */
    @Override
    public JSONObject weekOverview() {

        //今日日期
        LocalDate toDayDate = LocalDate.now();

        //生产执行情况（过去七天(包含当日) 目标产量、实际产量）
        LocalDate toDayDateBefore = toDayDate.minusDays(6);
        //周计划产量
        HashMap<LocalDate, Integer> plantTimeAndNumberBiweeklyPlanItemMap = new HashMap<>();
        List<BiweeklyPlanItemViewDto> weekItemViewDtos = productBiweeklyPlanItemClient.queryList(BiweeklyPlanItemQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("sum(number) as number", "plant_time")).groupByColumns(List.of("plant_time")).startPlantTime(toDayDateBefore).endPlantTime(toDayDate).build());
        if (CollUtil.isNotEmpty(weekItemViewDtos) && weekItemViewDtos.stream().allMatch(Objects::nonNull)) {
            plantTimeAndNumberBiweeklyPlanItemMap.putAll(weekItemViewDtos.stream().collect(Collectors.groupingBy(BiweeklyPlanItemViewDto::getPlantTime, Collectors.summingInt(BiweeklyPlanItemViewDto::getNumber))));
        }
        //周实际产量
        HashMap<LocalDate, Integer> plantTimeAndNumberYieldDayMap = new HashMap<>();
        List<YieldDayViewDto> weekIDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder().startDayDate(toDayDate).endDayDate(toDayDate).processLibCode(DefaultProcess.GROUP_CHECK.getCode()).sortStatus(Boolean.FALSE).selectColumns(List.of("sum(day_num) as day_num", "day_date")).groupByColumns(List.of("day_date")).build());
        if (CollUtil.isNotEmpty(weekIDayViewDtos) && weekIDayViewDtos.stream().allMatch(Objects::nonNull)) {
            plantTimeAndNumberYieldDayMap.putAll(weekIDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate, Collectors.summingInt(YieldDayViewDto::getDayNum))));
        }

        //生成生产执行情况

        //日期
        List<String> dayDateList = new ArrayList<>();
        //计划产量
        List<Integer> biweeklyPlanItemNumberList = new ArrayList<>();
        //日吊挂产量
        List<Integer> yieldDayNumberList = new ArrayList<>();


        Period between = Period.between(toDayDateBefore, toDayDate);
        for (int i = 0; i < between.getDays() + 1; i++) {
            LocalDate localDate = toDayDateBefore.plusDays(i);

            //日双周计划产量
            biweeklyPlanItemNumberList.add(plantTimeAndNumberBiweeklyPlanItemMap.getOrDefault(localDate, 0));
            //日实际产量
            yieldDayNumberList.add(plantTimeAndNumberYieldDayMap.getOrDefault(localDate, 0));
            //日期拼接
            dayDateList.add(localDate.getMonthValue() + "/" + localDate.getDayOfMonth());
        }

        JSONArray numberList = new JSONArray();
        JSONObject dateJSON = new JSONObject();
        dateJSON.put("name", "目标产量");
        dateJSON.put("data", biweeklyPlanItemNumberList);
        numberList.add(dateJSON);
        dateJSON = new JSONObject();
        dateJSON.put("name", "实际产量");
        dateJSON.put("data", yieldDayNumberList);
        numberList.add(dateJSON);


        JSONObject returnJSON = new JSONObject();
        returnJSON.put("titleList", dayDateList);
        returnJSON.put("dataList", numberList);

        return returnJSON;
    }


    /**
     * 生成质量分析（达成效率）
     *
     * @return
     */
    @Override
    public JSONObject weekQualityEfficiency() {

        //今日日期
        LocalDate toDayDate = LocalDate.now();

        //生产执行情况（过去七天 目标产量、实际产量）
        LocalDate toDayDateBefore = toDayDate.minusDays(6);

        //周实际产量
        HashMap<LocalDate, Integer> plantTimeAndNumberYieldDayMap = new HashMap<>();
        List<YieldDayViewDto> weekIDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder().startDayDate(toDayDate).endDayDate(toDayDate).processLibCode(DefaultProcess.GROUP_CHECK.getCode()).sortStatus(Boolean.FALSE).selectColumns(List.of("sum(day_num) as day_num", "day_date")).groupByColumns(List.of("day_date")).build());
        if (CollUtil.isNotEmpty(weekIDayViewDtos) && weekIDayViewDtos.stream().allMatch(Objects::nonNull)) {
            plantTimeAndNumberYieldDayMap.putAll(weekIDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate, Collectors.summingInt(YieldDayViewDto::getDayNum))));
        }
        List<OverhaulViewDto> overhaulViewDtos = overhaulClient.queryList(OverhaulQueryDto.builder().startCreateTime(toDayDateBefore.atTime(LocalTime.MIN)).endCreateTime(toDayDate.atTime(LocalTime.MAX)).overhaulType(OverhaulType.GROP.getCode()).build());
        Map<LocalDate, List<OverhaulViewDto>> overhaulMap = new HashMap<>();
        if (CollUtil.isNotEmpty(overhaulViewDtos) && overhaulViewDtos.stream().allMatch(Objects::nonNull)) {
            overhaulMap.putAll(overhaulViewDtos.stream().collect(Collectors.groupingBy(item -> item.getCreateTime().toLocalDate())));
        }

        //日期
        List<String> dayDateList = new ArrayList<>();
        //效率列表
        List<BigDecimal> efficiencyList = new ArrayList<>();

        Period between = Period.between(toDayDateBefore, toDayDate);
        for (int i = 0; i < between.getDays() + 1; i++) {
            LocalDate localDate = toDayDateBefore.plusDays(i);

            //日实际产量
            int yieldDayNumber = plantTimeAndNumberYieldDayMap.getOrDefault(localDate, 0);
            //生成质量分析
            // 当天检修数
            List<OverhaulViewDto> viewDtos = overhaulMap.get(localDate);
            int repairNum = 0;
            if (CollUtil.isNotEmpty(viewDtos)) {
                // 根据单件流id分组  单个单件流为一件
                Map<String, List<OverhaulViewDto>> map = viewDtos.stream().collect(Collectors.groupingBy(OverhaulViewDto::getSingleFlowId));
                repairNum = map.keySet().size();
            }
            //品质 + 产量总数
            int daySum = repairNum + yieldDayNumber;

            //质量分析
            BigDecimal efficiency = daySum > 0 ? BigDecimal.valueOf(yieldDayNumber * 100L).divide(BigDecimal.valueOf(daySum), 2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
            //日期拼接
            dayDateList.add(localDate.getMonthValue() + "/" + localDate.getDayOfMonth());
            //效率列表
            efficiencyList.add(efficiency);
        }

        JSONObject returnJSON = new JSONObject();
        returnJSON.put("titleList", dayDateList);

        JSONArray numberList = new JSONArray();
        JSONObject dateJSON = new JSONObject();
        dateJSON.put("name", "生产质量分析");
        dateJSON.put("data", efficiencyList);
        numberList.add(dateJSON);

        returnJSON.put("dataList", numberList);

        return returnJSON;
    }


    /**
     * 数据总览
     *
     * @return
     */
    @Override
    public JSONObject dataScreening() {

        //查询默认启动状态的数据
        HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap = new HashMap<>();
        List<RuleFactoryDataKanban> ruleFactoryDataKanbans = factoryDataKanbanBiz.queryList(RuleFactoryDataKanbanQueryDto.builder().showStatus(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(ruleFactoryDataKanbans)) {
            dataKanbanHashMap.putAll(ruleFactoryDataKanbans.stream().collect(Collectors.toMap(RuleFactoryDataKanban::getCode, Function.identity(), (k1, k2) -> k1)));
        }

        //查询真实数量
        AtomicBoolean realBoolean = new AtomicBoolean(Boolean.TRUE);
        //默认数量 递增的固定数量（添加前置数量、固定数量 ---> 在这里里面即可）

        //当前时间
        LocalDateTime nowLocalDateTime = LocalDateTime.now();
        //一年中第一天
        LocalDateTime firstDayOfYearTime = nowLocalDateTime.with(TemporalAdjusters.firstDayOfYear()).toLocalDate().atTime(LocalTime.MIN);

        //1、本年度数据
        //累计接单数量(订单数量 )
        BigDecimal summaryOrderNum = getSummaryOrderNum(dataKanbanHashMap, realBoolean, firstDayOfYearTime, nowLocalDateTime);

        //年累计交货数量
        BigDecimal summaryDeliveryNum = getSummaryDeliveryNum(dataKanbanHashMap, RuleFactoryDataKanbanEnum.YEAR_SUMMARY_DELIVERY_NUM, realBoolean, YieldApproveSummaryQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("sum(summary_num) as summary_num")).startCreateTime(firstDayOfYearTime).processLibCode(DefaultProcess.GROUP_CHECK.getCode()).endCreateTime(nowLocalDateTime));

        //年目标交货量
        BigDecimal yearTargetNum = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.YEAR_TARGET_NUM.getCode(), realBoolean);
        if (realBoolean.get()) {
            //计算数量(年目标交货产量获取数据) 注:来源未知  按理来说应该不是固定的，但是设计就这样

        }


        //交货达成率(年累计交货量 / 年目标交货量)
        BigDecimal deliveryCompleteEfficiency = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.DELIVERY_COMPLETE_EFFICIENCY.getCode(), realBoolean);
        if (realBoolean.get()) {
            //计算数量
            if (yearTargetNum.compareTo(BigDecimal.ZERO) > 0) {
                deliveryCompleteEfficiency = deliveryCompleteEfficiency.multiply(BigDecimal.valueOf(100)).divide(yearTargetNum, 2, RoundingMode.HALF_UP);
            }
        }


        //2、季度数据
        //查询季度()
        String quarterCode = "";
        RuleFactoryDataKanban ruleFactoryDataKanban = dataKanbanHashMap.get(String.valueOf(RuleFactoryDataKanbanEnum.QUARTER_CODE.getCode()));
        if (ObjectUtil.isNotEmpty(ruleFactoryDataKanban) && StrUtil.isNotBlank(ruleFactoryDataKanban.getQuarterCode())) {
            quarterCode = ruleFactoryDataKanban.getQuarterCode();
        } else {
            //季度
            int quarter = LocalDate.now().get(IsoFields.QUARTER_OF_YEAR);
            //年
            int year = LocalDate.now().getYear();
            quarterCode = String.valueOf(year).substring(2) + "Q" + quarter;
        }


        //季度统一按照款式来
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().quarterDictionaryDetailCode(quarterCode).build());
        if (CollUtil.isEmpty(modelViewDtos)) {
            return JSONObject.parseObject("{}");
        }
        //货号
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build());
        List<String> articleNoList = modelColourGroupViewDtos.stream().map(ModelColourGroupViewDto::getColourArticleNo).distinct().toList();


        BigDecimal quarterOrderCompleteNum = getQuarterOrderCompleteNum(dataKanbanHashMap, realBoolean, articleNoList);


        BigDecimal relevantDateDeliveryNum = getRelevantDateDeliveryNum(dataKanbanHashMap, realBoolean, quarterCode);

        BigDecimal relevantDateIncrease = getRelevantDateIncrease(dataKanbanHashMap, realBoolean, relevantDateDeliveryNum, quarterOrderCompleteNum);

        BigDecimal chainBaseIncrease = getChainBaseIncrease(dataKanbanHashMap, realBoolean, quarterCode);

        JSONObject returnObject = new JSONObject();
        //累计接单数量
        returnObject.put("summaryOrderNum", summaryOrderNum + "个");
        //累计交货数量
        returnObject.put("summaryDeliveryNum", summaryDeliveryNum.divide(BigDecimal.valueOf(10000), 2, RoundingMode.HALF_UP) + "万");
        //年目标交货量
        returnObject.put("yearTargetNum", yearTargetNum.intValue());
        //交货达成率(年累计交货量 / 年目标交货量)
        returnObject.put("deliveryCompleteEfficiency", deliveryCompleteEfficiency);
        //季度
        returnObject.put("quarterCode", quarterCode);
        //季度订单完成数
        returnObject.put("quarterOrderCompleteNum", quarterOrderCompleteNum.intValue());
        //同期(去年同季度)交货量
        returnObject.put("relevantDateDeliveryNum", relevantDateDeliveryNum.intValue());
        //同比(去年同季度)增长  (当前季度 / 历史季度)
        returnObject.put("relevantDateIncrease", relevantDateIncrease);
        //环比(上一季度)增长
        returnObject.put("chainBaseIncrease", chainBaseIncrease);

        return returnObject;
    }

    private BigDecimal getSummaryDeliveryNum(HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap, RuleFactoryDataKanbanEnum yearSummaryDeliveryNum, AtomicBoolean realBoolean, YieldApproveSummaryQueryDto.YieldApproveSummaryQueryDtoBuilder FALSE) {
        BigDecimal summaryDeliveryNum = getRuleConfig(dataKanbanHashMap, yearSummaryDeliveryNum.getCode(), realBoolean);
        if (realBoolean.get()) {
            //计算数量
            List<YieldApproveSummary> approveSummaries = yieldApproveSummaryBiz.queryList(FALSE.build());
            if (CollUtil.isNotEmpty(approveSummaries) && approveSummaries.stream().allMatch(Objects::nonNull)) {
                //累计交货数量(完成数量)
                Integer summaryNum = approveSummaries.get(0).getSummaryNum();
                summaryDeliveryNum = summaryDeliveryNum.add(BigDecimal.valueOf(summaryNum));
            }
        }
        return summaryDeliveryNum;
    }

    private BigDecimal getSummaryOrderNum(HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap, AtomicBoolean realBoolean, LocalDateTime firstDayOfYearTime, LocalDateTime nowLocalDateTime) {
        BigDecimal summaryOrderNum = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.SUMMARY_ORDER_NUM.getCode(), realBoolean);
        //默认初始为0
        if (realBoolean.get()) {
            //计算累计接单数量（年---接单数量）（订单个数，和订单里面的数量没什么关系）
            List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsClient.queryList(OrderDetailsQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("COUNT(DISTINCT order_id) as number")).startCreateTime(firstDayOfYearTime).endCreateTime(nowLocalDateTime).build());
            if (CollUtil.isNotEmpty(orderDetailsViewDtos) && orderDetailsViewDtos.stream().allMatch(Objects::nonNull)) {
                //接单数量汇总
                Long number = orderDetailsViewDtos.get(0).getNumber();
                summaryOrderNum = summaryOrderNum.add(BigDecimal.valueOf(number.intValue()));
            }
        }
        return summaryOrderNum;
    }

    private BigDecimal getQuarterOrderCompleteNum(HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap, AtomicBoolean realBoolean, List<String> articleNoList) {
        //季度订单完成数
        BigDecimal quarterOrderCompleteNum = getSummaryDeliveryNum(dataKanbanHashMap, RuleFactoryDataKanbanEnum.QUARTER_ORDER_COMPLETE_NUM, realBoolean, YieldApproveSummaryQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("sum(summary_num) as summary_num")).articleNoList(articleNoList)/*.startCreateTime(startQuarterDateTime).endCreateTime(nowLocalDateTime)*/.processLibCode(DefaultProcess.GROUP_CHECK.getCode()));
        return quarterOrderCompleteNum;
    }

    private BigDecimal getRelevantDateIncrease(HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap, AtomicBoolean realBoolean, BigDecimal relevantDateDeliveryNum, BigDecimal quarterOrderCompleteNum) {
        //同比(去年同季度)增长  (当前季度 / 历史季度)
        BigDecimal relevantDateIncrease = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.RELEVANT_DATE_INCREASE.getCode(), realBoolean);
        if (realBoolean.get()) {
            //计算数量
            if (relevantDateDeliveryNum.compareTo(BigDecimal.ZERO) > 0) {
                relevantDateIncrease = quarterOrderCompleteNum.multiply(BigDecimal.valueOf(100)).divide(relevantDateDeliveryNum, 2, RoundingMode.HALF_UP);
            }

        }
        return relevantDateIncrease;
    }

    private BigDecimal getRelevantDateDeliveryNum(HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap, AtomicBoolean realBoolean, String quarterCode) {
        //同期(去年同季度)交货量
        BigDecimal relevantDateDeliveryNum = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.RELEVANT_DATE_DELIVERY_NUM.getCode(), realBoolean);
        if (realBoolean.get()) {


            String[] split = quarterCode.split("Q");
            String year = split[0];
            String newQuarterCode = Integer.parseInt(year) - 1 + "Q" + split[1];

            //季度统一按照款式来
            List<ModelViewDto> newModelViewDtos = productModelClient.queryList(ModelQueryDto.builder().quarterDictionaryDetailCode(newQuarterCode).build());
            if (CollUtil.isNotEmpty(newModelViewDtos)) {
                //货号
                List<ModelColourGroupViewDto> newModelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(newModelViewDtos.stream().map(ModelViewDto::getId).toList()).build());
                List<String> newArticleNoList = newModelColourGroupViewDtos.stream().map(ModelColourGroupViewDto::getColourArticleNo).distinct().toList();

                //计算数量
                List<YieldApproveSummary> approveSummaries = yieldApproveSummaryBiz.queryList(YieldApproveSummaryQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("sum(summary_num) as summary_num")).articleNoList(newArticleNoList)/*.startCreateTime(startQuarterDateTime.minusYears(1)).endCreateTime(endQuarterDateTime.minusYears(1))*/.processLibCode(DefaultProcess.GROUP_CHECK.getCode()).build());
                if (CollUtil.isNotEmpty(approveSummaries) && approveSummaries.stream().allMatch(Objects::nonNull)) {
                    //累计交货数量(完成数量)
                    Integer summaryNum = approveSummaries.get(0).getSummaryNum();
                    relevantDateDeliveryNum = relevantDateDeliveryNum.add(BigDecimal.valueOf(summaryNum));

                }
            }
        }
        return relevantDateDeliveryNum;
    }

    private BigDecimal getChainBaseIncrease(HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap, AtomicBoolean realBoolean, String quarterCode) {
        //环比(上一季度)增长
        BigDecimal chainBaseIncrease = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.CHAIN_BASE_INCREASE.getCode(), realBoolean);
        if (realBoolean.get()) {


            String[] split = quarterCode.split("Q");
            String year = split[0];
            String quarter = split[1];

            String newQuarterCode;
            if (Integer.parseInt(quarter) == 0) {
                newQuarterCode = Integer.parseInt(year) - 1 + "Q" + 4;
            } else {
                newQuarterCode = Integer.parseInt(year) + "Q" + (Integer.parseInt(quarter) - 1);
            }


            //季度统一按照款式来
            List<ModelViewDto> newModelViewDtos = productModelClient.queryList(ModelQueryDto.builder().quarterDictionaryDetailCode(newQuarterCode).build());
            if (CollUtil.isNotEmpty(newModelViewDtos)) {
                //货号
                List<ModelColourGroupViewDto> newModelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(newModelViewDtos.stream().map(ModelViewDto::getId).toList()).build());
                List<String> newArticleNoList = newModelColourGroupViewDtos.stream().map(ModelColourGroupViewDto::getColourArticleNo).distinct().toList();

                //计算数量
                //上一季度的数量
                List<YieldApproveSummary> approveSummaries = yieldApproveSummaryBiz.queryList(YieldApproveSummaryQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("sum(summary_num) as summary_num")).articleNoList(newArticleNoList)/*.startCreateTime(startQuarterDateTime.minusMonths(3)).endCreateTime(LocalDateTime.of(startQuarterDateTime.minusDays(1).toLocalDate(),LocalTime.MAX))*/.processLibCode(DefaultProcess.GROUP_CHECK.getCode()).build());
                if (CollUtil.isNotEmpty(approveSummaries) && approveSummaries.stream().allMatch(Objects::nonNull)) {
                    //累计交货数量(完成数量)
                    Integer summaryNum = approveSummaries.get(0).getSummaryNum();
                    if (summaryNum > 0) {
                        chainBaseIncrease = chainBaseIncrease.multiply(BigDecimal.valueOf(100L)).divide(BigDecimal.valueOf(summaryNum), 2, RoundingMode.HALF_UP);
                    }
                }
            }

        }
        return chainBaseIncrease;
    }


    /**
     * 季度品牌完成情况总览
     *
     * @return
     */
    @Override
    public JSONObject quarterBrandComplete() {

        //查询默认启动状态的数据
        HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap = new HashMap<>();
        List<RuleFactoryDataKanban> ruleFactoryDataKanbans = factoryDataKanbanBiz.queryList(RuleFactoryDataKanbanQueryDto.builder().showStatus(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(ruleFactoryDataKanbans)) {
            dataKanbanHashMap.putAll(ruleFactoryDataKanbans.stream().collect(Collectors.toMap(RuleFactoryDataKanban::getCode, Function.identity(), (k1, k2) -> k1)));
        }


        //品牌名称
        LinkedHashSet<String> returnBrandNameSet = new LinkedHashSet<>();
        //材料配套、裁剪完成、车缝完成
        JSONArray returnArray = new JSONArray();

        //季度品牌完成情况总览
        RuleFactoryDataKanban ruleFactoryDataKanban1 = dataKanbanHashMap.get(String.valueOf(RuleFactoryDataKanbanEnum.QUARTER_BRAND_COMPLETE.getCode()));
        if (ruleFactoryDataKanban1 != null) {
            //品牌完成情况
            List<RuleBrandCompleteMonitor> ruleBrandCompleteMonitors = ruleBrandCompleteMonitorBiz.queryList(RuleBrandCompleteMonitorQueryDto.builder().ruleFactoryDataKanbanId(ruleFactoryDataKanban1.getId()).build());
            if (CollUtil.isNotEmpty(ruleBrandCompleteMonitors)) {

                QuarterBrandParamMap result = getQuarterBrandParamMap(dataKanbanHashMap, ruleBrandCompleteMonitors);


                //遍历品牌完成情况总览-汇总类型
                for (RuleBrandCompleteType brandCompleteType : RuleBrandCompleteType.values()) {

                    //数量
                    List<BigDecimal> dataArrayList = new ArrayList<>();


                    if (result.dataBrandViewDtoList().size() > 5) {

                        List<DataBrandViewDto> brandViewDtoList1 = result.dataBrandViewDtoList().subList(0, 5);
                        handleBrandView(returnBrandNameSet,
                                ruleBrandCompleteMonitors,
                                result.brandIdAndModelIdList(),
                                result.modelAndOrderNumMap(),
                                result.modelIdAndSewNumMap(),
                                result.modelIdAndArticleNoGroup(),
                                result.articleNoAndNumGroup(),
                                result.modelIdAndPartCodeListGroup(),
                                result.modelIdAndNextIdAndPartCodeGroup(),
                                result.modelIdAndNextIdGroup(),
                                brandViewDtoList1,
                                brandCompleteType,
                                dataArrayList);


                        //合并剩余品牌
                        List<DataBrandViewDto> brandViewDtoList2 = result.dataBrandViewDtoList().subList(5, result.dataBrandViewDtoList().size());
                        otherMergeBrand(returnBrandNameSet, ruleBrandCompleteMonitors, result.brandIdAndModelIdList(), result.modelAndOrderNumMap(), result.modelIdAndSewNumMap(), result.modelIdAndArticleNoGroup(), result.articleNoAndNumGroup(), result.modelIdAndPartCodeListGroup(), result.modelIdAndNextIdAndPartCodeGroup(), result.modelIdAndNextIdGroup(), brandCompleteType, dataArrayList, brandViewDtoList2);

                    } else {

                        handleBrandView(returnBrandNameSet,
                                ruleBrandCompleteMonitors,
                                result.brandIdAndModelIdList(),
                                result.modelAndOrderNumMap(),
                                result.modelIdAndSewNumMap(),
                                result.modelIdAndArticleNoGroup(),
                                result.articleNoAndNumGroup(),
                                result.modelIdAndPartCodeListGroup(),
                                result.modelIdAndNextIdAndPartCodeGroup(),
                                result.modelIdAndNextIdGroup(),
                                result.dataBrandViewDtoList(),
                                brandCompleteType,
                                dataArrayList);


                    }


                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("name", brandCompleteType.getName());
                    jsonObject.put("data", dataArrayList);

                    returnArray.add(jsonObject);
                }


            }
        }

        //返回数据
        JSONObject returnJSON = new JSONObject();
        //品牌
        returnJSON.put("titleList", returnBrandNameSet);
        //品牌设置
        returnJSON.put("dataList", returnArray);

        return returnJSON;
    }

    private QuarterBrandParamMap getQuarterBrandParamMap(HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap, List<RuleBrandCompleteMonitor> ruleBrandCompleteMonitors) {
        //查询季度()
        String quarterCode = "";
        RuleFactoryDataKanban ruleFactoryDataKanban = dataKanbanHashMap.get(String.valueOf(RuleFactoryDataKanbanEnum.QUARTER_CODE.getCode()));
        if (ObjectUtil.isNotEmpty(ruleFactoryDataKanban) && StrUtil.isNotBlank(ruleFactoryDataKanban.getQuarterCode())) {
            quarterCode = ruleFactoryDataKanban.getQuarterCode();
        } else {
            //季度
            int quarter = LocalDate.now().get(IsoFields.QUARTER_OF_YEAR);
            //年
            int year = LocalDate.now().getYear();
            quarterCode = String.valueOf(year).substring(2) + "Q" + quarter;
        }

        //查询当前季度的所有款式
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().quarterDictionaryDetailCode(quarterCode).brandIdList(ruleBrandCompleteMonitors.stream().map(RuleBrandCompleteMonitor::getBrandId).toList()).build());
        Map<String, List<String>> brandIdAndModelIdList = modelViewDtos.stream().collect(Collectors.groupingBy(ModelViewDto::getBrandId, Collectors.mapping(ModelViewDto::getId, Collectors.toList())));


        //计算累计接单数量（年---接单数量）
        HashMap<String, Long> modelAndOrderNumMap = new HashMap<>();
        List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsClient.queryList(OrderDetailsQueryDto.builder().sortStatus(Boolean.FALSE).styleIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).selectColumns(List.of("style_id", "sum(number) as number")).groupByColumns(List.of("style_id")).build());
        if (CollUtil.isNotEmpty(orderDetailsViewDtos) && orderDetailsViewDtos.stream().allMatch(Objects::nonNull)) {
            modelAndOrderNumMap.putAll(orderDetailsViewDtos.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getStyleId, Collectors.summingLong(OrderDetailsViewDto::getNumber))));
        }


        //货号

        //车缝数(上吊挂的产量)
        Map<String, Long> modelIdAndSewNumMap = new HashMap<>();
        List<YieldDayViewDto> yieldDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder().isDateSearch(false).modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).eqProcessLibCode(DefaultProcess.GROUP_CHECK.getCode()).sortStatus(Boolean.FALSE).selectColumns(List.of("model_id", "sum(day_num) as day_num")).groupByColumns(List.of("model_id")).build());
        if (CollUtil.isNotEmpty(yieldDayViewDtos) && yieldDayViewDtos.stream().allMatch(Objects::nonNull)) {
            modelIdAndSewNumMap.putAll(yieldDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getModelId, Collectors.summingLong(YieldDayViewDto::getDayNum))));
        }


        //吊挂领裁日志（裁剪配套数据）
        //货号
        Map<String, List<String>> modelIdAndArticleNoGroup = new HashMap<>();
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build());
        if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
            //款号对应货号
            modelIdAndArticleNoGroup.putAll(modelColourGroupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId, Collectors.mapping(ModelColourGroupViewDto::getColourArticleNo, Collectors.toList()))));
        }
        //吊挂领裁日志
        Map<String, Integer> articleNoAndNumGroup = new HashMap<>();
        ReceiveLogQueryDto receiveLogQueryDto = ReceiveLogQueryDto.builder().articleNoList(modelColourGroupViewDtos.stream().map(ModelColourGroupViewDto::getColourArticleNo).distinct().toList()).build();
        List<ReceiveLog> receiveLogList = receiveLogBiz.queryList(receiveLogQueryDto);
        if (CollUtil.isNotEmpty(receiveLogList)) {
            articleNoAndNumGroup.putAll(receiveLogList.stream().collect(Collectors.groupingBy(ReceiveLog::getArticleNo, Collectors.summingInt(ReceiveLog::getNum))));
        }


        //裁剪完成(分包完成则代表完成)
        //裁剪计划裁次 ----> (这里为什么不查唛架，因为唛架可能新增布种，然后裁剪计划没更新就会有布种的差异)
        Map<String, List<String>> modelIdAndPartCodeListGroup = new HashMap<>();
        ProductCropPlanTimesQueryDto planTimesQueryDto = ProductCropPlanTimesQueryDto.builder().selectColumns(List.of("model_id", "part_code")).groupByColumns(List.of("model_id", "part_code")).modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build();
        planTimesQueryDto.setSortStatus(Boolean.FALSE);
        List<ProductCropPlanTimesViewDto> planTimesViewDtos = productCropPlanTimesClient.queryList(planTimesQueryDto);
        if (CollUtil.isNotEmpty(planTimesViewDtos)) {
            //按照款号和布种分组
            modelIdAndPartCodeListGroup.putAll(planTimesViewDtos.stream().collect(Collectors.groupingBy(ProductCropPlanTimesViewDto::getModelId, Collectors.mapping(ProductCropPlanTimesViewDto::getPartCode, Collectors.toList()))));
        }
        //裁剪,取值:对应顺序号，拉布裁剪记录表中对应顺序号()，全部布种分包完成，则将对应分包数体现在裁剪中，点击裁剪直接跳转到拉布裁剪记录表中，对应款拉布信息
        Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup = new HashMap<>();
        //查询菲票,菲票只要生成就默认分包
        InstructFormPrintQueryDto formPrintQueryDto = InstructFormPrintQueryDto.builder().modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build();
        formPrintQueryDto.setSelectColumns(List.of("model_id", "crop_plan_times_id", "next_id", "part_code"));
        formPrintQueryDto.setGroupByColumns(List.of("model_id", "crop_plan_times_id", "next_id", "part_code"));
        formPrintQueryDto.setSortStatus(Boolean.FALSE);
        List<InstructFormPrintViewDto> formPrintViewDtos = instructFormPrintClient.queryList(formPrintQueryDto);
        if (CollUtil.isNotEmpty(formPrintViewDtos)) {
            //按款+布种分组 --> 再按照顺序号分组
            modelIdAndNextIdAndPartCodeGroup.putAll(formPrintViewDtos.stream().collect(Collectors.groupingBy(InstructFormPrintViewDto::getModelId, Collectors.groupingBy(InstructFormPrintViewDto::getNextId, Collectors.mapping(InstructFormPrintViewDto::getPartCode, Collectors.toSet())))));
        }
        //查询工作指令单顺序号
        Map<String, List<InstructFormCropSortViewDto>> modelIdAndNextIdGroup = new HashMap<>();
        List<InstructFormCropSortViewDto> formCropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder().modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build());
        if (CollUtil.isNotEmpty(formCropSortViewDtos)) {
            //按照款式分组，过滤顺序号出来
            modelIdAndNextIdGroup.putAll(formCropSortViewDtos.stream().collect(Collectors.groupingBy(InstructFormCropSortViewDto::getModelId, Collectors.toList())));
        }


        //品牌列表
        List<String> brandIdList = ruleBrandCompleteMonitors.stream().map(RuleBrandCompleteMonitor::getBrandId).toList();
        DataBrandQueryDto brandQueryDto = DataBrandQueryDto.builder().idList(brandIdList).build();
        brandQueryDto.setSortColumn("+sort");
        List<DataBrandViewDto> dataBrandViewDtoList = dataBrandClient.queryList(brandQueryDto);
        QuarterBrandParamMap result = new QuarterBrandParamMap(brandIdAndModelIdList, modelAndOrderNumMap, modelIdAndSewNumMap, modelIdAndArticleNoGroup, articleNoAndNumGroup, modelIdAndPartCodeListGroup, modelIdAndNextIdAndPartCodeGroup, modelIdAndNextIdGroup, dataBrandViewDtoList);
        return result;
    }

    private record QuarterBrandParamMap(Map<String, List<String>> brandIdAndModelIdList,
                                        HashMap<String, Long> modelAndOrderNumMap,
                                        Map<String, Long> modelIdAndSewNumMap,
                                        Map<String, List<String>> modelIdAndArticleNoGroup,
                                        Map<String, Integer> articleNoAndNumGroup,
                                        Map<String, List<String>> modelIdAndPartCodeListGroup,
                                        Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup,
                                        Map<String, List<InstructFormCropSortViewDto>> modelIdAndNextIdGroup,
                                        List<DataBrandViewDto> dataBrandViewDtoList) {
    }


    /**
     * 订单完成数、今日生产数
     *
     * @return
     */
    @Override
    public JSONObject orderNumAndPeopleNum() {

        //查询默认启动状态的数据
        HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap = new HashMap<>();
        List<RuleFactoryDataKanban> ruleFactoryDataKanbans = factoryDataKanbanBiz.queryList(RuleFactoryDataKanbanQueryDto.builder().showStatus(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(ruleFactoryDataKanbans)) {
            dataKanbanHashMap.putAll(ruleFactoryDataKanbans.stream().collect(Collectors.toMap(RuleFactoryDataKanban::getCode, Function.identity(), (k1, k2) -> k1)));
        }

        //查询真实数量
        AtomicBoolean realBoolean = new AtomicBoolean(Boolean.TRUE);
        //默认数量 递增的固定数量（添加前置数量、固定数量 ---> 在这里里面即可）

        //3、数据监控
        //订单总完成数量
        BigDecimal orderCompleteToal = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.ORDER_COMPLETE_TOAL.getCode(), realBoolean);
        if (realBoolean.get()) {
            //计算数量
            Integer allCompleteOrderCount = yearProductionDetailBiz.allCompleteOrderCount();
            orderCompleteToal = orderCompleteToal.add(BigDecimal.valueOf(allCompleteOrderCount));
        }

        //今日生产人数
        BigDecimal todayWorkerNum = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.TODAY_WORKER_NUM.getCode(), realBoolean);
        if (realBoolean.get()) {
            //计算数量
            List<KanbanMaintainViewDto> maintainList = maintainClient.queryList(KanbanMaintainQueryDto.builder().lineIdList(ClassRoom.getAllLineId()).maintainDate(LocalDate.now()).build());
            if (CollUtil.isNotEmpty(maintainList) && maintainList.stream().allMatch(Objects::nonNull)) {
                int sum = maintainList.stream().filter(m -> m.getAttendance() != null).mapToInt(KanbanMaintainViewDto::getAttendance).sum();
                todayWorkerNum = todayWorkerNum.add(BigDecimal.valueOf(sum));
            }
        }


        JSONObject returnObject = new JSONObject();
        //订单总完成数量
        returnObject.put("orderCompleteToal", orderCompleteToal.intValue());
        //今日生产人数
        returnObject.put("todayWorkerNum", todayWorkerNum.intValue());

        return returnObject;
    }


    /**
     * 在产监控
     *
     * @return
     */
    @Override
    public JSONObject quarterBrandMonitor() {

        //查询默认启动状态的数据
        HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap = new HashMap<>();
        List<RuleFactoryDataKanban> ruleFactoryDataKanbans = factoryDataKanbanBiz.queryList(RuleFactoryDataKanbanQueryDto.builder().showStatus(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(ruleFactoryDataKanbans)) {
            dataKanbanHashMap.putAll(ruleFactoryDataKanbans.stream().collect(Collectors.toMap(RuleFactoryDataKanban::getCode, Function.identity(), (k1, k2) -> k1)));
        }


        //在产监控
        //订单监控数据
        List<List<String>> orderMonitorData = new ArrayList<>();
        //季度品牌监控(老厂数据)
        RuleFactoryDataKanban ruleFactoryDataKanban2 = dataKanbanHashMap.get(String.valueOf(RuleFactoryDataKanbanEnum.QUARTER_BRAND_MONITOR.getCode()));
        if (ruleFactoryDataKanban2 != null) {


            Map<String, List<RuleBrandOrderMonitor>> brandIdMonitorsGroup = new HashMap<>();
            HashMap<String, Integer> brandIdAndOrderCountMap = new HashMap<>();
            HashMap<String, Integer> brandIdAndGpSumMap = new HashMap<>();
            HashMap<String, Integer> brandIdAndZJSumMap = new HashMap<>();
            List<String> brandIdList = new ArrayList<>();

            //查询在产监控数据设置
            queryOrderMonitorData(dataKanbanHashMap, ruleFactoryDataKanban2, brandIdMonitorsGroup, brandIdAndOrderCountMap, brandIdAndGpSumMap, brandIdAndZJSumMap, brandIdList);


            //获取品牌设置
            DataBrandQueryDto brandQueryDto = DataBrandQueryDto.builder().idList(brandIdList).build();
            brandQueryDto.setSortColumn("+sort");
            List<DataBrandViewDto> brandViewDtoList = dataBrandClient.queryList(brandQueryDto);
            if (CollUtil.isNotEmpty(brandViewDtoList)) {
                brandViewDtoList.forEach(brandViewDto -> {
                    //接单数
                    int continueNumber = brandIdAndOrderCountMap.getOrDefault(brandViewDto.getId(), 0);
                    //投入数
                    int inputNumber = brandIdAndGpSumMap.getOrDefault(brandViewDto.getId(), 0);
                    //产出数
                    int outputNumber = brandIdAndZJSumMap.getOrDefault(brandViewDto.getId(), 0);

                    //在线监控设置
                    if (brandIdMonitorsGroup.containsKey(brandViewDto.getId())) {
                        RuleBrandOrderMonitor ruleBrandOrderMonitor = brandIdMonitorsGroup.get(brandViewDto.getId()).get(0);
                        if (ruleBrandOrderMonitor.getContinueNumber() != null) {
                            continueNumber = continueNumber + ruleBrandOrderMonitor.getContinueNumber();
                        }
                        if (ruleBrandOrderMonitor.getInputNumber() != null) {
                            inputNumber = inputNumber + ruleBrandOrderMonitor.getInputNumber();
                        }
                        if (ruleBrandOrderMonitor.getOutputNumber() != null) {
                            outputNumber = outputNumber + ruleBrandOrderMonitor.getOutputNumber();
                        }
                    }

                    BigDecimal efficiency = BigDecimal.ZERO;
                    if (inputNumber > 0) {
                        efficiency = BigDecimal.valueOf(outputNumber * 100L).divide(BigDecimal.valueOf(inputNumber), 2, RoundingMode.HALF_UP);
                    }
                    List<String> dataList = new ArrayList<>();
                    dataList.add(brandViewDto.getBrandName());
                    dataList.add(String.valueOf(continueNumber));
                    dataList.add(String.valueOf(inputNumber));
                    dataList.add(String.valueOf(outputNumber));
                    dataList.add(efficiency.toString());
                    orderMonitorData.add(dataList);
                });
            }
        }

        //返回
        JSONObject returnJSON = new JSONObject();
        //标题字段名
        List<String> titleList = new ArrayList<>();
        titleList.add("品牌名称");
        titleList.add("接单数");
        titleList.add("投入数");
        titleList.add("产出数");
        titleList.add("完成率");
        returnJSON.put("titleList", titleList);
        //返回类别数据
        returnJSON.put("dataList", orderMonitorData);

        return returnJSON;
    }


    /**
     * 品牌占比监控
     *
     * @return
     */
    @Override
    public JSONArray brandProportion() {

        //查询默认启动状态的数据
        HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap = new HashMap<>();
        List<RuleFactoryDataKanban> ruleFactoryDataKanbans = factoryDataKanbanBiz.queryList(RuleFactoryDataKanbanQueryDto.builder().showStatus(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(ruleFactoryDataKanbans)) {
            dataKanbanHashMap.putAll(ruleFactoryDataKanbans.stream().collect(Collectors.toMap(RuleFactoryDataKanban::getCode, Function.identity(), (k1, k2) -> k1)));
        }

        //查询真实数量
        AtomicBoolean realBoolean = new AtomicBoolean(Boolean.TRUE);
        //默认数量 递增的固定数量（添加前置数量、固定数量 ---> 在这里里面即可）

        //当前时间
        LocalDateTime nowLocalDateTime = LocalDateTime.now();
        //一年中第一天
        LocalDateTime firstDayOfYearTime = nowLocalDateTime.with(TemporalAdjusters.firstDayOfYear());

        //1、本年度数据
        //累计接单数量
        BigDecimal summaryOrderNum = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.SUMMARY_ORDER_NUM.getCode(), realBoolean);
        //默认初始为0
        if (realBoolean.get()) {
            //计算累计接单数量（年---接单数量）
            List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsClient.queryList(OrderDetailsQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("sum(number) as number")).startCreateTime(firstDayOfYearTime).endCreateTime(nowLocalDateTime).build());
            if (CollUtil.isNotEmpty(orderDetailsViewDtos) && orderDetailsViewDtos.stream().allMatch(Objects::nonNull)) {
                //接单数量汇总
                Long number = orderDetailsViewDtos.get(0).getNumber();
                summaryOrderNum = summaryOrderNum.add(BigDecimal.valueOf(number));
            }
        }

        JSONArray returnProportionArray = new JSONArray();
        //季度品牌监控(老厂数据)
        RuleFactoryDataKanban ruleFactoryDataKanban2 = dataKanbanHashMap.get(String.valueOf(RuleFactoryDataKanbanEnum.QUARTER_BRAND_MONITOR.getCode()));
        if (ruleFactoryDataKanban2 != null) {

            //查询数据
            //查询数据监控设置
            Map<String, List<RuleBrandOrderMonitor>> brandIdMonitorsGroup = new HashMap<>();
            HashMap<String, Integer> brandIdAndOrderCountMap = new HashMap<>();
            HashMap<String, Integer> brandIdAndGpSumMap = new HashMap<>();
            HashMap<String, Integer> brandIdAndZJSumMap = new HashMap<>();
            List<String> brandIdList = new ArrayList<>();

            //查询在产监控数据设置
            queryOrderMonitorData(dataKanbanHashMap, ruleFactoryDataKanban2, brandIdMonitorsGroup, brandIdAndOrderCountMap, brandIdAndGpSumMap, brandIdAndZJSumMap, brandIdList);

            //组装数据列表，借用对象
            List<RuleBrandOrderMonitor> brandOrderMonitorList = new ArrayList<>();

            //获取品牌设置
            DataBrandQueryDto brandQueryDto = DataBrandQueryDto.builder().idList(brandIdList).build();
            brandQueryDto.setSortColumn("+sort");
            List<DataBrandViewDto> brandViewDtoList = dataBrandClient.queryList(brandQueryDto);
            if (CollUtil.isNotEmpty(brandViewDtoList)) {
                brandViewDtoList.forEach(brandViewDto -> {
                    //接单数
                    int continueNumber = brandIdAndOrderCountMap.getOrDefault(brandViewDto.getId(), 0);
                    //投入数
                    int inputNumber = brandIdAndGpSumMap.getOrDefault(brandViewDto.getId(), 0);
                    //产出数
                    int outputNumber = brandIdAndZJSumMap.getOrDefault(brandViewDto.getId(), 0);


                    //在线监控设置
                    if (brandIdMonitorsGroup.containsKey(brandViewDto.getId())) {
                        RuleBrandOrderMonitor ruleBrandOrderMonitor = brandIdMonitorsGroup.get(brandViewDto.getId()).get(0);
                        if (ruleBrandOrderMonitor.getContinueNumber() != null) {
                            continueNumber = continueNumber + ruleBrandOrderMonitor.getContinueNumber();
                        }
                        if (ruleBrandOrderMonitor.getInputNumber() != null) {
                            inputNumber = inputNumber + ruleBrandOrderMonitor.getInputNumber();
                        }
                        if (ruleBrandOrderMonitor.getOutputNumber() != null) {
                            outputNumber = outputNumber + ruleBrandOrderMonitor.getOutputNumber();
                        }
                    }

                    RuleBrandOrderMonitor brandOrderMonitor = RuleBrandOrderMonitor.builder().brandName(brandViewDto.getBrandName()).inputNumber(inputNumber).continueNumber(continueNumber).outputNumber(outputNumber).build();
                    brandOrderMonitorList.add(brandOrderMonitor);
                });
            }

            //查询数据监控设置
            if (CollUtil.isNotEmpty(brandOrderMonitorList)) {

                //超过5个品牌剩余的设置为其他
                if (brandOrderMonitorList.size() > 5) {

                    List<RuleBrandOrderMonitor> sortList = brandOrderMonitorList.stream().sorted(Comparator.comparing(RuleBrandOrderMonitor::getContinueNumber).reversed()).collect(Collectors.toList());
                    //截取前面五条数据
                    List<RuleBrandOrderMonitor> subList1 = sortList.subList(0, 5);
                    assembleProportion(returnProportionArray, subList1, summaryOrderNum);

                    //汇总五条之后的数据
                    List<RuleBrandOrderMonitor> subList2 = sortList.subList(5, brandOrderMonitorList.size());
                    //其他数据汇总
                    int continueNumber = subList2.stream().mapToInt(RuleBrandOrderMonitor::getContinueNumber).sum();
                    int inputNumber = subList2.stream().mapToInt(RuleBrandOrderMonitor::getInputNumber).sum();
                    int outputNumber = subList2.stream().mapToInt(RuleBrandOrderMonitor::getOutputNumber).sum();
                    String color = subList2.get(0).getColor();
                    RuleBrandOrderMonitor other = RuleBrandOrderMonitor.builder().continueNumber(continueNumber).inputNumber(inputNumber).outputNumber(outputNumber).color(color).brandName("其他").build();
                    assembleProportion(returnProportionArray, Collections.singletonList(other), summaryOrderNum);

                } else {
                    assembleProportion(returnProportionArray, brandOrderMonitorList, summaryOrderNum);
                }
            }
        }

        return returnProportionArray;
    }


    /**
     * 月产量走势
     *
     * @return
     */
    @Override
    public JSONObject monthYieldTrend() {


        List<YearProduction> yearProductionList = yearProductionBiz.queryList(YearProductionQueryDto.builder().year(LocalDateTime.now().getYear()).reportType(YearProductionReportType.PRODUCTION.getCode()).build());
        List<String> yearProductionIdList = yearProductionList.stream().map(YearProduction::getId).collect(Collectors.toList());
        List<YearProductionDetail> productionDetailList = yearProductionDetailBiz.queryList(YearProductionDetailQueryDto.builder().reportYearProductionIdList(yearProductionIdList).build());
        List<YearProductionViewDto> productionViewDtoList = YearProductionMapper.INSTANCE.entityList2ViewDtoList(yearProductionList);
        List<YearProductionDetailViewDto> productionDetailViewDtoList = YearProductionDetailMapper.INSTANCE.entityList2ViewDtoList(productionDetailList);
        Map<String, List<YearProductionDetailViewDto>> detailMap = productionDetailViewDtoList.stream().collect(Collectors.groupingBy(YearProductionDetailViewDto::getReportYearProductionId));
        // 子表赋值到对应的主表中
        productionViewDtoList.forEach(item -> item.setSonList(detailMap.get(item.getId())));
        Map<Integer, List<YearProductionViewDto>> yearProductionMap = productionViewDtoList.stream().collect(Collectors.groupingBy(YearProductionViewDto::getClassRoom));


        //月份数据
        LinkedHashSet<String> monthList = new LinkedHashSet<>();


        //月产量走势
        JSONArray classRoomArray = new JSONArray();


        // 组装三个课室的数据
        for (ClassRoom classRoom : ClassRoom.values()) {
            List<YearProductionViewDto> productionViewDtos = yearProductionMap.get(classRoom.getCode());
            // 按月份升序s
            List<YearProductionViewDto> productionSorts = productionViewDtos.stream().sorted(Comparator.comparing(YearProductionViewDto::getMonth)).toList();
            Map<Integer, List<YearProductionViewDto>> groupByMonthMap = productionSorts.stream().collect(Collectors.groupingBy(YearProductionViewDto::getMonth));

            List<Integer> arrayList = new ArrayList<>();
            groupByMonthMap.forEach((monthTrend, list) -> {

                List<YearProductionDetailViewDto> sonList = list.stream().flatMap(item -> item.getSonList().stream()).toList();
                BigDecimal reduce = sonList.stream().map(YearProductionDetailViewDto::getData).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(10000), 3, RoundingMode.HALF_UP);
                //数据组装
                arrayList.add(reduce.intValue());
                monthList.add(monthTrend + "月");
            });

            JSONObject classRoomJSON = new JSONObject();
            classRoomJSON.put("name", classRoom.getName());
            classRoomJSON.put("data", arrayList);

            classRoomArray.add(classRoomJSON);
        }


        JSONObject returnJSON = new JSONObject();
        //月份
        returnJSON.put("titleList", monthList);
        //科室数据组装
        returnJSON.put("dataList", classRoomArray);

        return returnJSON;
    }


    /**
     * 检验数量比对
     *
     * @return
     */
    @Override
    public JSONArray punctualSummary() {

        PunctualParamMap result = getPunctualParamMap();

        //返回数据组装
        JSONArray proportionList = new JSONArray();
        JSONArray dataList = new JSONArray();
        JSONArray valueList = new JSONArray();
        JSONObject object = new JSONObject();


        //年准时交付率
        JSONObject proportion = new JSONObject();
        //合格数
        dataList = new JSONArray();
        //效率
        object = new JSONObject();
        //准时交付率
        object.put("value", result.yearPunctualDeliver());
        object.put("color", "#45ECD0");
        dataList.add(object);
        object = new JSONObject();
        //剩余效率率
        object.put("value", BigDecimal.valueOf(100).subtract(result.yearPunctualDeliver()));
        object.put("color", "#006856");
        dataList.add(object);
        //按照万件计算
        proportion.put("value", result.yearSummaryDeliveryNum().divide(BigDecimal.valueOf(10000), 2, RoundingMode.CEILING));
        proportion.put("data", dataList);
        proportionList.add(proportion);


        //月准时交付率
        proportion = new JSONObject();
        //合格数
        dataList = new JSONArray();
        //效率
        object = new JSONObject();
        //准时交付率
        object.put("value", result.quarterPunctualDeliver());
        object.put("color", "#096DD9");
        dataList.add(object);
        object = new JSONObject();
        //剩余效率率
        object.put("value", BigDecimal.valueOf(100).subtract(result.quarterPunctualDeliver()));
        object.put("color", "#096DD9");
        dataList.add(object);

        proportion.put("value", result.quarterOrderCompleteNum().divide(BigDecimal.valueOf(10000), 2, RoundingMode.CEILING));
        proportion.put("data", dataList);
        proportionList.add(proportion);


        //年平均合格率
        proportion = new JSONObject();
        //合格数
        dataList = new JSONArray();
        valueList = new JSONArray();
        //合格效率
        BigDecimal yearInspectPassEfficiency = BigDecimal.ZERO;
        if (result.yearInspectNum().compareTo(BigDecimal.ZERO) > 0) {
            yearInspectPassEfficiency = result.yearInspectPassNum().multiply(BigDecimal.valueOf(100)).divide(result.yearInspectNum(), 2, RoundingMode.HALF_UP);
        }
        object = new JSONObject();
        //不合格率
        object.put("value", BigDecimal.valueOf(100).subtract(yearInspectPassEfficiency));
        object.put("color", "#FF9500");
        dataList.add(object);
        object = new JSONObject();
        //合格率
        object.put("value", yearInspectPassEfficiency);
        object.put("color", "#84D00");
        dataList.add(object);
        object = new JSONObject();
        //检验数
        object.put("value", result.yearInspectNum().intValue());
        object.put("name", "检验数");
        valueList.add(object);
        object = new JSONObject();
        //检验合格数
        object.put("value", result.yearInspectPassNum().intValue());
        object.put("name", "合格数");
        valueList.add(object);
        proportion.put("data", dataList);
        proportion.put("value", valueList);
        proportionList.add(proportion);


        //月平均合格率
        proportion = new JSONObject();
        //合格数
        dataList = new JSONArray();
        valueList = new JSONArray();
        //合格效率
        BigDecimal monthInspectPassEfficiency = BigDecimal.ZERO;
        if (result.monthInspectNum().compareTo(BigDecimal.ZERO) > 0) {
            monthInspectPassEfficiency = result.monthInspectPassNum().multiply(BigDecimal.valueOf(100)).divide(result.monthInspectNum(), 2, RoundingMode.HALF_UP);
        }
        object = new JSONObject();
        //不合格率
        object.put("value", BigDecimal.valueOf(100).subtract(monthInspectPassEfficiency));
        object.put("color", "#FFC53D");
        dataList.add(object);
        object = new JSONObject();
        //合格率
        object.put("value", monthInspectPassEfficiency);
        object.put("color", "#635300");
        dataList.add(object);
        object = new JSONObject();
        //检验数
        object.put("value", result.monthInspectNum().intValue());
        object.put("name", "检验数");
        valueList.add(object);
        object = new JSONObject();
        //检验合格数
        object.put("value", result.monthInspectPassNum().intValue());
        object.put("name", "合格数");
        valueList.add(object);
        proportion.put("data", dataList);
        proportion.put("value", valueList);
        proportionList.add(proportion);


        return proportionList;
    }

    private PunctualParamMap getPunctualParamMap() {
        //查询默认启动状态的数据
        HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap = new HashMap<>();
        List<RuleFactoryDataKanban> ruleFactoryDataKanbans = factoryDataKanbanBiz.queryList(RuleFactoryDataKanbanQueryDto.builder().showStatus(Boolean.TRUE).build());
        if (CollUtil.isNotEmpty(ruleFactoryDataKanbans)) {
            dataKanbanHashMap.putAll(ruleFactoryDataKanbans.stream().collect(Collectors.toMap(RuleFactoryDataKanban::getCode, Function.identity(), (k1, k2) -> k1)));
        }

        //查询真实数量
        AtomicBoolean realBoolean = new AtomicBoolean(Boolean.TRUE);
        //默认数量 递增的固定数量（添加前置数量、固定数量 ---> 在这里里面即可）

        //当前时间
        LocalDateTime nowLocalDateTime = LocalDateTime.now();
        //一年中第一天
        LocalDateTime firstDayOfYearTime = nowLocalDateTime.with(TemporalAdjusters.firstDayOfYear()).toLocalDate().atTime(LocalTime.MIN);
        //当月的第一天
        LocalDateTime firstDayOfMonthTime = nowLocalDateTime.with(TemporalAdjusters.firstDayOfMonth()).toLocalDate().atTime(LocalTime.MIN);


        //年检验数
        BigDecimal yearInspectNum = getNum(dataKanbanHashMap, RuleFactoryDataKanbanEnum.YEAR_INSPECT_NUM, realBoolean, OverhaulQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("COUNT(DISTINCT single_flow_id) as flaw_num")), firstDayOfYearTime, nowLocalDateTime);


        //年检验合格数
        BigDecimal yearInspectPassNum = getNum(dataKanbanHashMap, RuleFactoryDataKanbanEnum.YEAR_INSPECT_PASS_NUM, realBoolean, OverhaulQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("COUNT(DISTINCT single_flow_id) as flaw_num")).overhaulStatus(Boolean.TRUE), firstDayOfYearTime, nowLocalDateTime);


        //月检验数
        BigDecimal monthInspectNum = getNum(dataKanbanHashMap, RuleFactoryDataKanbanEnum.MONTH_INSPECT_NUM, realBoolean, OverhaulQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("COUNT(DISTINCT single_flow_id) as flaw_num")), nowLocalDateTime.toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atTime(0, 0, 0), nowLocalDateTime);

        //月检验合格数
        BigDecimal monthInspectPassNum = getNum(dataKanbanHashMap, RuleFactoryDataKanbanEnum.MONTH_INSPECT_PASS_NUM, realBoolean, OverhaulQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("COUNT(DISTINCT single_flow_id) as flaw_num")).overhaulStatus(Boolean.TRUE), nowLocalDateTime.toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atTime(0, 0, 0), nowLocalDateTime);


        //年交货量
        //累计交货数量
        BigDecimal yearSummaryDeliveryNum = getSummaryDeliveryNum(dataKanbanHashMap, RuleFactoryDataKanbanEnum.YEAR_SUMMARY_DELIVERY_NUM, realBoolean, YieldApproveSummaryQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("sum(summary_num) as summary_num")).startCreateTime(firstDayOfYearTime).processLibCode(DefaultProcess.GROUP_CHECK.getCode()).endCreateTime(nowLocalDateTime));


        //查询季度()
        String quarterCode = "";
        RuleFactoryDataKanban ruleFactoryDataKanban = dataKanbanHashMap.get(String.valueOf(RuleFactoryDataKanbanEnum.QUARTER_CODE.getCode()));
        if (ObjectUtil.isNotEmpty(ruleFactoryDataKanban) && StrUtil.isNotBlank(ruleFactoryDataKanban.getQuarterCode())) {
            quarterCode = ruleFactoryDataKanban.getQuarterCode();
        } else {
            //季度
            int quarter = LocalDate.now().get(IsoFields.QUARTER_OF_YEAR);
            //年
            int year = LocalDate.now().getYear();
            quarterCode = String.valueOf(year).substring(2) + "Q" + quarter;
        }
        //季度统一按照款式来
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().quarterDictionaryDetailCode(quarterCode).build());
        //货号
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build());
        List<String> articleNoList = modelColourGroupViewDtos.stream().map(ModelColourGroupViewDto::getColourArticleNo).distinct().toList();
        //季度订单完成数
        BigDecimal quarterOrderCompleteNum = getQuarterOrderCompleteNum(dataKanbanHashMap, realBoolean, articleNoList);


        //年准时交付率
        BigDecimal yearPunctualDeliver = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.YEAR_PUNCTUAL_DELIVER.getCode(), realBoolean);
        if (realBoolean.get()) {
            //计算数量
            //年目标交货数量


        }


        //季度准时交付率 （）
        BigDecimal quarterPunctualDeliver = getRuleConfig(dataKanbanHashMap, RuleFactoryDataKanbanEnum.QUARTER_PUNCTUAL_DELIVER.getCode(), realBoolean);
        if (realBoolean.get()) {
            //计算数量
            //月目标交货数量

        }
        PunctualParamMap result = new PunctualParamMap(yearInspectNum, yearInspectPassNum, monthInspectNum, monthInspectPassNum, yearSummaryDeliveryNum, quarterOrderCompleteNum, yearPunctualDeliver, quarterPunctualDeliver);
        return result;
    }

    private BigDecimal getNum(HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap, RuleFactoryDataKanbanEnum yearInspectNum, AtomicBoolean realBoolean, OverhaulQueryDto.OverhaulQueryDtoBuilder FALSE, LocalDateTime firstDayOfYearTime, LocalDateTime nowLocalDateTime) {
        BigDecimal inspectNum = getRuleConfig(dataKanbanHashMap, yearInspectNum.getCode(), realBoolean);
        if (realBoolean.get()) {
            //计算数量 flaw_num 这里借用一个字段，统计次数的
            List<OverhaulViewDto> overhaulViewDtos = overhaulClient.queryList(FALSE.startCreateTime(firstDayOfYearTime).endCreateTime(nowLocalDateTime).overhaulType(OverhaulType.GROP.getCode()).build());
            if (CollUtil.isNotEmpty(overhaulViewDtos) && overhaulViewDtos.stream().allMatch(Objects::nonNull)) {
                inspectNum = inspectNum.add(BigDecimal.valueOf(overhaulViewDtos.get(0).getFlawNum()));
            }
        }
        return inspectNum;
    }

    private record PunctualParamMap(BigDecimal yearInspectNum, BigDecimal yearInspectPassNum,
                                    BigDecimal monthInspectNum, BigDecimal monthInspectPassNum,
                                    BigDecimal yearSummaryDeliveryNum, BigDecimal quarterOrderCompleteNum,
                                    BigDecimal yearPunctualDeliver, BigDecimal quarterPunctualDeliver) {
    }


    /**
     * 获取规则配置
     *
     * @param dataKanbanHashMap
     * @param code
     * @param realBoolean
     */
    private BigDecimal getRuleConfig(HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap, Integer code, AtomicBoolean realBoolean) {

        BigDecimal customNumber = BigDecimal.ZERO;

        //每个方法进来初始化字段
        realBoolean.set(Boolean.TRUE);
        RuleFactoryDataKanban ruleFactoryDataKanban = dataKanbanHashMap.get(String.valueOf(code));
        if (ruleFactoryDataKanban != null && ruleFactoryDataKanban.getShowType() != null) {
            //按照配置更改
            if (ruleFactoryDataKanban.getShowType() == 0) {
                realBoolean.set(Boolean.TRUE);
            } else if (ruleFactoryDataKanban.getShowType() == 1) {
                realBoolean.set(Boolean.TRUE);
                if (ruleFactoryDataKanban.getCustomNumber() != null) {
                    customNumber = ruleFactoryDataKanban.getCustomNumber();
                }
            } else if (ruleFactoryDataKanban.getShowType() == 2) {
                realBoolean.set(Boolean.FALSE);
                if (ruleFactoryDataKanban.getCustomNumber() != null) {
                    customNumber = ruleFactoryDataKanban.getCustomNumber();
                }
            }
        }

        return customNumber;
    }


    /**
     * 封装品牌占比数据
     *
     * @param returnProportionArray
     * @param ruleBrandOrderMonitors
     * @param finalSummaryOrderNum
     */
    private void assembleProportion(JSONArray returnProportionArray, List<RuleBrandOrderMonitor> ruleBrandOrderMonitors, BigDecimal finalSummaryOrderNum) {
        ruleBrandOrderMonitors.forEach(ruleBrandOrderMonitor -> {
            JSONObject proportionJSON = new JSONObject();
            proportionJSON.put("name", ruleBrandOrderMonitor.getBrandName());
            BigDecimal proportion = BigDecimal.ZERO;
            if (finalSummaryOrderNum.compareTo(BigDecimal.ZERO) > 0 && ruleBrandOrderMonitor.getContinueNumber() > 0) {
                proportion = BigDecimal.valueOf(ruleBrandOrderMonitor.getContinueNumber() * 100L).divide(finalSummaryOrderNum, 2, RoundingMode.HALF_UP);
            }
            proportionJSON.put("value", proportion);
            proportionJSON.put("number", ruleBrandOrderMonitor.getContinueNumber());
            //颜色
            if (StringUtil.isBlank(ruleBrandOrderMonitor.getColor())) {
                //没设置颜色默认颜色
                proportionJSON.put("color", "#FFA600");
            } else {
                proportionJSON.put("color", ruleBrandOrderMonitor.getColor());
            }
            returnProportionArray.add(proportionJSON);
        });
    }

    /**
     * 查询在产监控数据设置
     *
     * @param dataKanbanHashMap
     * @param ruleFactoryDataKanban2
     * @param brandIdMonitorsGroup
     * @param brandIdAndOrderCountMap
     * @param brandIdAndGpSumMap
     * @param brandIdAndZJSumMap
     * @param brandIdList
     */
    private void queryOrderMonitorData(HashMap<String, RuleFactoryDataKanban> dataKanbanHashMap, RuleFactoryDataKanban ruleFactoryDataKanban2, Map<String, List<RuleBrandOrderMonitor>> brandIdMonitorsGroup, HashMap<String, Integer> brandIdAndOrderCountMap, HashMap<String, Integer> brandIdAndGpSumMap, HashMap<String, Integer> brandIdAndZJSumMap, List<String> brandIdList) {
        //查询季度()
        String quarterCode = "";
        RuleFactoryDataKanban ruleFactoryDataKanban = dataKanbanHashMap.get(String.valueOf(RuleFactoryDataKanbanEnum.QUARTER_CODE.getCode()));
        if (ObjectUtil.isNotEmpty(ruleFactoryDataKanban) && StrUtil.isNotBlank(ruleFactoryDataKanban.getQuarterCode())) {
            quarterCode = ruleFactoryDataKanban.getQuarterCode();
        } else {
            //季度
            int quarter = LocalDate.now().get(IsoFields.QUARTER_OF_YEAR);
            //年
            int year = LocalDate.now().getYear();
            quarterCode = String.valueOf(year).substring(2) + "Q" + quarter;
        }

        //查询订单
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().quarterDictionaryDetailCode(quarterCode).build());
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            Map<String, List<String>> bandIdAndModelIdList = modelViewDtos.stream().collect(Collectors.groupingBy(ModelViewDto::getBrandId, Collectors.mapping(ModelViewDto::getModelId, Collectors.toList())));
            //接单数
            List<OrderViewDto> orderViewDtos = orderClient.queryList(OrderQueryDto.builder().styleIdList(modelViewDtos.stream().map(ModelViewDto::getModelId).toList()).build());
            if (CollUtil.isNotEmpty(orderViewDtos)) {
                Map<String, Long> modelIdAndOrderCountMap = orderViewDtos.stream().collect(Collectors.groupingBy(OrderViewDto::getStyleId, Collectors.counting()));
                //遍历品牌，设置品牌季度接单数量
                for (Map.Entry<String, List<String>> brandIdAndModelIdEntry : bandIdAndModelIdList.entrySet()) {
                    int brandOrderSum = brandIdAndModelIdEntry.getValue().stream().mapToInt(modelId -> modelIdAndOrderCountMap.getOrDefault(modelId, 0L).intValue()).sum();
                    brandIdAndOrderCountMap.put(brandIdAndModelIdEntry.getKey(), brandOrderSum);
                }
            }

            //投入数（挂片）
            //货号
            List<ModelColourGroupViewDto> newModelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelViewDtos.stream().map(ModelViewDto::getId).toList()).build());
            List<String> newArticleNoList = newModelColourGroupViewDtos.stream().map(ModelColourGroupViewDto::getColourArticleNo).distinct().toList();
            Map<String, List<String>> modelIdAndArticleNoList = newModelColourGroupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId, Collectors.mapping(ModelColourGroupViewDto::getColourArticleNo, Collectors.toList())));

            //计算数量
            //投入产量(挂片产量)
            List<YieldApproveSummary> g01ApproveSummaries = yieldApproveSummaryBiz.queryList(YieldApproveSummaryQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("sum(summary_num) as summary_num", "article_no")).groupByColumns(List.of("article_no")).articleNoList(newArticleNoList).processLibCode(DefaultProcess.HANGING_PIECE.getCode()).build());
            if (CollUtil.isNotEmpty(g01ApproveSummaries) && g01ApproveSummaries.stream().allMatch(Objects::nonNull)) {
                Map<String, Integer> articleNoAndSumMap = g01ApproveSummaries.stream().collect(Collectors.groupingBy(YieldApproveSummary::getArticleNo, Collectors.summingInt(YieldApproveSummary::getSummaryNum)));

                //遍历品牌数据
                for (Map.Entry<String, List<String>> brandIdAndModelIdEntry : bandIdAndModelIdList.entrySet()) {
                    List<String> modelIdList = brandIdAndModelIdEntry.getValue();
                    //挂片数量
                    int brandIdG01Number = modelIdList.stream().mapToInt(modelId -> {
                        List<String> articeleNoList = modelIdAndArticleNoList.get(modelId);
                        return articeleNoList.stream().mapToInt(articleNo -> articleNoAndSumMap.getOrDefault(articleNo, 0)).sum();
                    }).sum();
                    brandIdAndGpSumMap.put(brandIdAndModelIdEntry.getKey(), brandIdG01Number);
                }
            }


            //产出数(组检产量)
            List<YieldApproveSummary> j01ApproveSummaries = yieldApproveSummaryBiz.queryList(YieldApproveSummaryQueryDto.builder().sortStatus(Boolean.FALSE).selectColumns(List.of("sum(summary_num) as summary_num", "article_no")).groupByColumns(List.of("article_no")).articleNoList(newArticleNoList).processLibCode(DefaultProcess.GROUP_CHECK.getCode()).build());
            if (CollUtil.isNotEmpty(j01ApproveSummaries) && j01ApproveSummaries.stream().allMatch(Objects::nonNull)) {
                Map<String, Integer> articleNoAndSumMap = j01ApproveSummaries.stream().collect(Collectors.groupingBy(YieldApproveSummary::getArticleNo, Collectors.summingInt(YieldApproveSummary::getSummaryNum)));

                //遍历品牌数据
                for (Map.Entry<String, List<String>> brandIdAndModelIdEntry : bandIdAndModelIdList.entrySet()) {
                    List<String> modelIdList = brandIdAndModelIdEntry.getValue();
                    //挂片数量
                    int brandIdJ01Number = modelIdList.stream().mapToInt(modelId -> {
                        List<String> articeleNoList = modelIdAndArticleNoList.get(modelId);
                        return articeleNoList.stream().mapToInt(articleNo -> articleNoAndSumMap.getOrDefault(articleNo, 0)).sum();
                    }).sum();
                    brandIdAndZJSumMap.put(brandIdAndModelIdEntry.getKey(), brandIdJ01Number);
                }
            }


            //获取品牌
            brandIdList.addAll(modelViewDtos.stream().map(ModelViewDto::getBrandId).distinct().toList());
        }


        List<RuleBrandOrderMonitor> ruleBrandOrderMonitors = ruleBrandOrderMonitorBiz.queryList(RuleBrandOrderMonitorQueryDto.builder().ruleFactoryDataKanbanId(ruleFactoryDataKanban2.getId()).build());
        if (CollUtil.isNotEmpty(ruleBrandOrderMonitors)) {
            //获取品牌
            brandIdList.addAll(ruleBrandOrderMonitors.stream().map(RuleBrandOrderMonitor::getBrandId).toList());
            //数据监控老厂设置
            brandIdMonitorsGroup.putAll(ruleBrandOrderMonitors.stream().collect(Collectors.groupingBy(RuleBrandOrderMonitor::getBrandId)));
        }
    }


    /**
     * 处理其他合并的数据
     */
    private void otherMergeBrand(LinkedHashSet<String> returnBrandNameSet, List<RuleBrandCompleteMonitor> ruleBrandCompleteMonitors, Map<String, List<String>> brandIdAndModelIdList, HashMap<String, Long> modelAndOrderNumMap, Map<String, Long> modelIdAndSewNumMap, Map<String, List<String>> modelIdAndArticleNoGroup, Map<String, Integer> articleNoAndNumGroup, Map<String, List<String>> modelIdAndPartCodeListGroup, Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup, Map<String, List<InstructFormCropSortViewDto>> modelIdAndNextIdGroup, RuleBrandCompleteType brandCompleteType, List<BigDecimal> dataArrayList, List<DataBrandViewDto> brandViewDtoList2) {
        List<String> filterBrandIdList2 = brandViewDtoList2.stream().map(DataBrandViewDto::getId).toList();


        List<RuleBrandCompleteMonitor> brandCompleteMonitors = ruleBrandCompleteMonitors.stream().filter(ruleBrandCompleteMonitor -> filterBrandIdList2.contains(ruleBrandCompleteMonitor.getBrandId())).toList();

        AtomicInteger sumBrandOrderNum = new AtomicInteger(0);
        AtomicInteger sumCustomNumber = new AtomicInteger(0);

        //遍历看板规则设置()
        brandCompleteMonitors.forEach(ruleBrandCompleteMonitor -> {

            //款式id列表
            List<String> modelIdList = brandIdAndModelIdList.get(ruleBrandCompleteMonitor.getBrandId());

            //品牌对应款式的订单数
            int brandOrderNum = 0;
            if (CollUtil.isNotEmpty(modelIdList) && CollUtil.isNotEmpty(modelAndOrderNumMap)) {
                brandOrderNum = modelIdList.stream().mapToInt(modelId -> modelAndOrderNumMap.getOrDefault(modelId, 0L).intValue()).sum();
            }
            sumBrandOrderNum.getAndAdd(brandOrderNum);


            //获取品牌完成情况 (自定义数量设置或者 按照真实数据查询)
            if (ruleBrandCompleteMonitor.getSummaryCompleteType().equals(brandCompleteType.getCode())) {
                int customNumber = handle(modelIdAndSewNumMap, modelIdAndArticleNoGroup, articleNoAndNumGroup, modelIdAndPartCodeListGroup, modelIdAndNextIdAndPartCodeGroup, modelIdAndNextIdGroup, brandCompleteType, ruleBrandCompleteMonitor, modelIdList);

                sumCustomNumber.getAndAdd(customNumber);

            }


        });

        //对应 材料配套、裁剪完成、车缝完成 完成比率
        BigDecimal proportion = BigDecimal.ZERO;
        if (sumBrandOrderNum.get() > 0) {
            proportion = BigDecimal.valueOf(sumCustomNumber.get() * 100L).divide(BigDecimal.valueOf(sumBrandOrderNum.get()), 0, RoundingMode.HALF_UP);
        }
        //品牌名称设置
        returnBrandNameSet.add("其他");
        dataArrayList.add(proportion);
    }

    private int handle(Map<String, Long> modelIdAndSewNumMap, Map<String, List<String>> modelIdAndArticleNoGroup, Map<String, Integer> articleNoAndNumGroup, Map<String, List<String>> modelIdAndPartCodeListGroup, Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup, Map<String, List<InstructFormCropSortViewDto>> modelIdAndNextIdGroup, RuleBrandCompleteType brandCompleteType, RuleBrandCompleteMonitor ruleBrandCompleteMonitor, List<String> modelIdList) {
        int customNumber = 0;
        if (ruleBrandCompleteMonitor.getType().equals(0) && CollUtil.isNotEmpty(modelIdList)) {


            //真实数量计算
            if (brandCompleteType.getCode().equals(RuleBrandCompleteType.MATERIAL_MATCHING.getCode())) {
                //材料配套(领裁日志)
                //通过遍历对应品牌id,获取款号列表，然后遍历货号，然后获取对应货号的领裁日志数量
                customNumber = modelIdList.stream().mapToInt(modelId -> {
                    List<String> articleNoList = modelIdAndArticleNoGroup.get(modelId);

                    int modelReceiveLogNumTotal = 0;
                    if (CollUtil.isNotEmpty(articleNoList)) {
                        modelReceiveLogNumTotal = articleNoList.stream().mapToInt(articleNo -> articleNoAndNumGroup.getOrDefault(articleNo, 0)).sum();
                    }
                    return modelReceiveLogNumTotal;
                }).sum();

            } else if (brandCompleteType.getCode().equals(RuleBrandCompleteType.CROP_COMPLETE.getCode())) {
                //裁剪完成 数量
                customNumber = modelIdList.stream().mapToInt(modelId -> {
                    //查询款式对应的布种，全部布种分包才是裁剪完成
                    List<String> partCodeList = modelIdAndPartCodeListGroup.get(modelId);
                    //款式对应的顺序号
                    Map<Integer, Set<String>> nextIdAndPartCodeGroup = modelIdAndNextIdAndPartCodeGroup.get(modelId);
                    //顺序号遍历(比对布种 是否 是全部完成)
                    List<InstructFormCropSortViewDto> nextIdList = modelIdAndNextIdGroup.get(modelId);
                    if (CollUtil.isEmpty(partCodeList) || nextIdAndPartCodeGroup == null || CollUtil.isEmpty(nextIdList)) {
                        return 0;
                    }
                    AtomicInteger cropNumTotal = new AtomicInteger(0);
                    nextIdList.forEach(nextid -> {
                        Set<String> partCodeListFb = nextIdAndPartCodeGroup.get(nextid.getSerialNumber());
                        if (partCodeListFb != null) {
                            if (partCodeListFb.size() >= partCodeList.size()) {
                                //如果报工布种大于裁剪计划裁次布种，则全部完成
                                cropNumTotal.getAndAdd(nextid.getQuality());
                            }
                        }
                    });
                    return cropNumTotal.get();
                }).sum();
            } else if (brandCompleteType.getCode().equals(RuleBrandCompleteType.SEWING_COMPLETE.getCode())) {
                //车缝数(上吊挂的产量)  （遍历款式，获取款式的日产量数据就散）
                customNumber = modelIdList.stream().mapToInt(modelId -> modelIdAndSewNumMap.getOrDefault(modelId, 0L).intValue()).sum();
            }
        } else if (ruleBrandCompleteMonitor.getType().equals(2)) {
            //固定数量
            customNumber = ruleBrandCompleteMonitor.getCustomNumber();
        }
        return customNumber;
    }

    /**
     * 处理品牌数据
     */
    private void handleBrandView(LinkedHashSet<String> returnBrandNameSet, List<RuleBrandCompleteMonitor> ruleBrandCompleteMonitors,
                                 Map<String, List<String>> brandIdAndModelIdList, HashMap<String, Long> modelAndOrderNumMap,
                                 Map<String, Long> modelIdAndSewNumMap, Map<String, List<String>> modelIdAndArticleNoGroup, Map<String, Integer> articleNoAndNumGroup,
                                 Map<String, List<String>> modelIdAndPartCodeListGroup, Map<String, Map<Integer, Set<String>>> modelIdAndNextIdAndPartCodeGroup,
                                 Map<String, List<InstructFormCropSortViewDto>> modelIdAndNextIdGroup, List<DataBrandViewDto> dataBrandViewDtoList,
                                 RuleBrandCompleteType brandCompleteType, List<BigDecimal> dataArrayList) {
        List<String> filterBrandIdList = dataBrandViewDtoList.stream().map(DataBrandViewDto::getId).toList();

        List<RuleBrandCompleteMonitor> brandCompleteMonitors = ruleBrandCompleteMonitors.stream().filter(ruleBrandCompleteMonitor -> filterBrandIdList.contains(ruleBrandCompleteMonitor.getBrandId())).toList();

        //遍历看板规则设置()
        brandCompleteMonitors.forEach(ruleBrandCompleteMonitor -> {

            //款式id列表
            List<String> modelIdList = brandIdAndModelIdList.get(ruleBrandCompleteMonitor.getBrandId());

            //品牌对应款式的订单数
            int brandOrderNum = 0;
            if (CollUtil.isNotEmpty(modelIdList) && CollUtil.isNotEmpty(modelAndOrderNumMap)) {
                brandOrderNum = modelIdList.stream().mapToInt(modelId -> modelAndOrderNumMap.getOrDefault(modelId, 0L).intValue()).sum();
            }


            //获取品牌完成情况 (自定义数量设置或者 按照真实数据查询)
            if (ruleBrandCompleteMonitor.getSummaryCompleteType().equals(brandCompleteType.getCode())) {
                int customNumber = handle(modelIdAndSewNumMap, modelIdAndArticleNoGroup, articleNoAndNumGroup, modelIdAndPartCodeListGroup, modelIdAndNextIdAndPartCodeGroup, modelIdAndNextIdGroup, brandCompleteType, ruleBrandCompleteMonitor, modelIdList);


                //对应 材料配套、裁剪完成、车缝完成 完成比率
                BigDecimal proportion = BigDecimal.ZERO;
                if (brandOrderNum > 0) {
                    proportion = BigDecimal.valueOf(customNumber * 100L).divide(BigDecimal.valueOf(brandOrderNum), 0, RoundingMode.HALF_UP);
                }

                dataArrayList.add(proportion);
            }

            //品牌名称设置
            returnBrandNameSet.add(ruleBrandCompleteMonitor.getBrandName());
        });
    }

}

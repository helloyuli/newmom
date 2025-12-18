package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.crop.InspectTypeEnum;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ReportRecordClient;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.service.YieldBalanceService;
import com.cnatii.mom.hanger.vo.query.YieldProcessLibBalanceQueryVo;
import com.cnatii.mom.hanger.vo.query.YieldStationBalanceQueryVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * <p>
 * 产量站位平衡图 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Slf4j
@Service
public class YieldBalanceServiceImpl implements YieldBalanceService {
    @Resource
    private StationBiz stationBiz;

    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private RankBiz rankBiz;

    @Resource
    private YieldDayBiz yieldDayBiz;

    @Resource
    private ProcessFlowBiz processFlowBiz;

    @Resource
    private ReportRecordClient reportRecordClient;

    /**
     * 按照条件查询站位产量平衡图
     *
     * @param queryVo
     * @return
     */
    @Override
    public Object queryYieldStationBalance(YieldStationBalanceQueryVo queryVo) {
        ObjectNode returnChart = JsonUtils.createJson();

        // 1.根据产线ID查询产线信息
        Line line = lineBiz.queryById(queryVo.getLineId());

        if (!Optional.ofNullable(line).isPresent()) {
            throw new ServiceException("当前产线信息不存在");
        }

        // 当前生产线
        returnChart.put("lineCode", line.getLineCode());

        // 2.根据产线ID查询产线对应的站位信息
        HangerStationQueryDto queryStationDto = HangerStationQueryDto.builder()
                .eqLineId(line.getId())
                .displayStatus(Boolean.TRUE)
                .build();

        List<Station> stationList = stationBiz.queryList(queryStationDto);

        if (CollUtil.isEmpty(stationList)) {
            throw new ServiceException("产线对应的站位信息不存在");
        }

        // 站位总数
        returnChart.put("stationCount", stationList.size());

        // 3.根据货号和产线查询当前人机信息和工序信息
        RankQueryDto queryRankDto = RankQueryDto.builder()
                .eqModelId(queryVo.getModelId())
                .eqLineId(queryVo.getLineId())
                .build();

        List<Rank> ranks = rankBiz.queryList(queryRankDto);

        if (CollUtil.isEmpty(ranks)) {
            throw new ServiceException("人机排布信息不存在");
        }

        // 根据人机主表ID查询人机工序信息
        /*RankProcessQueryDto queryRankProcessDto = RankProcessQueryDto.builder()
                .rankIdList(ranks.stream().map(Rank::getId).collect(Collectors.toList()))
                .build();

        List<RankProcess> rankProcessList = rankProcessBiz.queryList(queryRankProcessDto);*/
        List<String> rankIdList = ranks.stream().map(Rank::getId).collect(Collectors.toList());
        List<RankProcessFlow> rankProcessFlowList = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().rankIdList(rankIdList).build());

        if (CollUtil.isEmpty(rankProcessFlowList)) {
            throw new ServiceException("当前人机未同步工序信息");
        }

        // 排除相同工序ID
        rankProcessFlowList = rankProcessFlowList.stream().collect(Collectors.toMap(RankProcessFlow::getProcessId,
                        rankProcess -> rankProcess, (oldValue, newValue) -> oldValue)).values().stream()
                .collect(Collectors.toList());

        // 工序总数
        returnChart.put("processLibCount", rankProcessFlowList.size());

        // 工序集合
        ArrayNode processLibList = JsonUtils.createArrayJson();

        for (RankProcessFlow rankProcessFlow : rankProcessFlowList) {
            ObjectNode json = JsonUtils.createJson();
            json.put("processLibId", rankProcessFlow.getProcessId());
            json.put("processLibName", rankProcessFlow.getProcessName());
            processLibList.add(json);
        }

        returnChart.putPOJO("processLibList", processLibList);

        // 5.查询当日产量信息
        YieldDayQueryDto queryYieldDayDto = YieldDayQueryDto.builder()
                .startDayDate(LocalDate.now())
                .endDayDate(LocalDate.now())
                .lineId(line.getId())
                .modelId(queryVo.getModelId())
                .build();

        List<YieldDay> yieldDayList = yieldDayBiz.queryList(queryYieldDayDto);


        // 产生产量的人数
        if (CollUtil.isEmpty(yieldDayList)) {
            returnChart.put("stationUserCount", 0);
//            returnChart.put("stationUserCount", 0);
//            returnChart.put("stationUserCount", 0);
        } else {
            // 去重统计当前已生成产量的人数
            List<String> userIds = yieldDayList.stream().map(YieldDay::getUserId)
                    .distinct().collect(Collectors.toList());

            returnChart.put("stationUserCount", userIds.size());
        }

        // 5.站位对应工序信息
        ArrayNode chartList = JsonUtils.createArrayJson();
        if (CollUtil.isEmpty(yieldDayList)) {
            returnChart.putPOJO("chartList", chartList);

            return returnChart;
        }

        // 重组站位对应的工序集合
        Map<String, List<YieldDay>> groupedByStationMap = yieldDayList.stream()
                .collect(Collectors.groupingBy(YieldDay::getStationCode));

        // 根据站位编号进行升序排序
        Map<String, List<YieldDay>> sortByStationMap = new TreeMap<>(groupedByStationMap);

        for (Map.Entry<String, List<YieldDay>> entry : sortByStationMap.entrySet()) {
            ObjectNode jsonNodes = JsonUtils.createJson();
            ArrayNode stationProcessLibList = JsonUtils.createArrayJson();

            // 站位编号
            jsonNodes.put("stationCode", entry.getKey());

            // 根据工序名称抽取
            Map<String, List<YieldDay>> groupedByProcessLibMap = entry.getValue().stream()
                    .collect(Collectors.groupingBy(YieldDay::getProcessLibName));

            for (Map.Entry<String, List<YieldDay>> entryLib : groupedByProcessLibMap.entrySet()) {
                ObjectNode objectNode = JsonUtils.createJson();
                // 工序名称
                objectNode.put("processLibName", entryLib.getKey());

                // 工序产量
                objectNode.put("totalNumber", entryLib.getValue().stream().mapToInt(YieldDay::getDayNum).sum());

                stationProcessLibList.add(objectNode);
            }

            jsonNodes.putPOJO("stationProcessLibList", stationProcessLibList);
            chartList.add(jsonNodes);
        }

        // 站位工序集合
        returnChart.putPOJO("chartList", chartList);

        // 6.返回前端展示格式
        return returnChart;
    }


    /**
     * 按照条件查询工序线产量平衡图
     *
     * @param queryVo
     * @return
     */
    @Override
    public Object queryYieldProcessLibBalance(YieldProcessLibBalanceQueryVo queryVo) {
        ObjectNode returnChart = JsonUtils.createJson();

        // 1.根据产线ID查询产线信息
        Line line = lineBiz.queryById(queryVo.getLineId());

        if (Optional.ofNullable(line).isEmpty()) {
            throw new ServiceException("当前产线信息不存在");
        }

        returnChart.put("lineCode", line.getLineCode());

        // 2.查询当日产量信息
        YieldDayQueryDto queryYieldDayDto = YieldDayQueryDto.builder()
                .startDayDate(LocalDate.now())
                .endDayDate(LocalDate.now())
                .rankLineId(line.getId())
                .modelId(queryVo.getModelId())
                .build();

        List<YieldDay> yieldDayList = yieldDayBiz.queryList(queryYieldDayDto);

        // 产生产量的人数
        if (CollUtil.isEmpty(yieldDayList)) {
            returnChart.put("userCount", 0);
        } else {
            // 去重统计当前已生成产量的人数
            List<String> userIds = yieldDayList.stream().map(YieldDay::getUserId)
                    .distinct().toList();

            returnChart.put("userCount", userIds.size());
        }

        // 3.站位对应工序信息
        ArrayNode chartList = JsonUtils.createArrayJson();
        if (CollUtil.isEmpty(yieldDayList)) {
            returnChart.putPOJO("chartList", chartList);
            return returnChart;
        }

        //所有工序总数列表
        List<Integer> processLibTotalNumList = new ArrayList<>();
        // 重组对应的工序集合
        Map<String, List<YieldDay>> groupedByProcessLibCodeMap = yieldDayList.stream()
                .collect(Collectors.groupingBy(YieldDay::getProcessLibId, LinkedHashMap::new, Collectors.toList()));

        List<String> processIdKeyList = groupedByProcessLibCodeMap.keySet().stream().distinct().toList();

        /*ProcessFlowQueryDto flowQueryDto = ProcessFlowQueryDto.builder()
                .modelId(queryVo.getModelId())
                .processIdList(processIdKeyList)
                .build();
        List<ProcessFlow> processFlows = processFlowBiz.queryList(flowQueryDto);*/
        // 替换成该款式的人机排位工序流
        RankProcessFlowQueryDto rankProcessFlowQueryDto = RankProcessFlowQueryDto.builder()
                .eqModelId(queryVo.getModelId())
                .processIdList(processIdKeyList)
                .rankId(queryVo.getId())
                .build();
        List<RankProcessFlow> rankProcessFlowList = rankProcessFlowBiz.queryList(rankProcessFlowQueryDto);

        if (CollUtil.isNotEmpty(rankProcessFlowList)) {
            // 去除重复工序
            rankProcessFlowList = rankProcessFlowList.stream().collect(Collectors.toMap(RankProcessFlow::getProcessId,
                            rankProcess -> rankProcess, (oldValue, newValue) -> oldValue)).values().stream()
                    .collect(Collectors.toList());

            // 按工序号进行升序
            Comparator<RankProcessFlow> comparator = new Comparator<RankProcessFlow>() {
                @Override
                public int compare(RankProcessFlow o1, RankProcessFlow o2) {
                    return Integer.compare(o1.getSortNum(), o2.getSortNum());
                }
            };
            Collections.sort(rankProcessFlowList, comparator);

            Map<String, IntSummaryStatistics> summaryStatisticsMap = rankProcessFlowList.stream().collect(Collectors.groupingBy(RankProcessFlow::getProcessId,
                    Collectors.summarizingInt(RankProcessFlow::getStandTime)));
            //按照款式工序流的工序排序
            for (RankProcessFlow rankProcessFlow : rankProcessFlowList) {
                String processIdKey = rankProcessFlow.getProcessId();
                List<YieldDay> yieldDays = groupedByProcessLibCodeMap.get(processIdKey);

                YieldDay yieldDay = yieldDays.get(0);

                ObjectNode jsonNodes = JsonUtils.createJson();
                ArrayNode processLibList = JsonUtils.createArrayJson();

                //工序总数量
                int processLibTotalNum = 0;

                //内部根据用户分组
                LinkedHashMap<String, List<YieldDay>> groupedByUserMap = yieldDays.stream().collect(Collectors
                        .groupingBy(YieldDay::getUserId, LinkedHashMap::new, Collectors.toList()));
                for (Map.Entry<String, List<YieldDay>> userMap : groupedByUserMap.entrySet()) {

                    List<YieldDay> userYieldDays = userMap.getValue();
                    YieldDay userYieldDay = userYieldDays.get(0);

                    ObjectNode objectNode = JsonUtils.createJson();
                    //名称和工号
                    objectNode.put("userName", userYieldDay.getUserName());
                    objectNode.put("userPresentNum", userYieldDay.getUserPresentNum());

                    // 工序产量
                    int totalNumber = userYieldDays.stream().mapToInt(YieldDay::getDayNum).sum();
                    processLibTotalNum = processLibTotalNum + totalNumber;
                    objectNode.put("totalNumber", totalNumber);
                    IntSummaryStatistics intSummaryStatistics = summaryStatisticsMap.get(processIdKey);
                    if (intSummaryStatistics != null) {
                        //秒
                        long processLibTime = intSummaryStatistics.getSum() * totalNumber;
                        objectNode.put("processLibTime", processLibTime);
                    } else {
                        objectNode.put("processLibTime", 0);
                    }


                    //工序内站位归总
                    LinkedHashMap<String, List<YieldDay>> stationNameAndCodeGroup = userYieldDays.stream().collect(Collectors
                            .groupingBy(g -> g.getStationName() + "-" + g.getStationCode(), LinkedHashMap::new, Collectors.toList()));
                    String stationNameAndCodeJoin = String.join(",", stationNameAndCodeGroup.keySet());
                    jsonNodes.put("stationNameAndCodeJoin", stationNameAndCodeJoin);

                    processLibList.add(objectNode);
                }

                jsonNodes.putPOJO("userProcessLibList", processLibList);
                // 工序名称
                jsonNodes.put("processLibName", yieldDay.getProcessLibName());
                jsonNodes.put("processLibCode", yieldDay.getProcessLibCode());
                jsonNodes.put("processLibId", yieldDay.getProcessLibId());

                //工序件数 --> 为了下面好计算
                processLibTotalNumList.add(processLibTotalNum);
                //工序内数量归总
                jsonNodes.put("processLibTotalNum", processLibTotalNum);

                chartList.add(jsonNodes);
            }
        }


        //总
        int allProcessTotalNum = processLibTotalNumList.stream().mapToInt(Integer::intValue).sum();
        BigDecimal allProcessTotalNumBigDecimal = new BigDecimal(allProcessTotalNum + "");
//        //最大
//        int maxProcessTotalNum = processLibTotalNumList.stream().mapToInt(Integer::intValue).max().getAsInt();
//        BigDecimal maxProcessTotalNumBigDecimal = new BigDecimal(maxProcessTotalNum + "");
//
//        //最小
//        int minProcessTotalNum = processLibTotalNumList.stream().mapToInt(Integer::intValue).min().getAsInt();
//        BigDecimal minProcessTotalNumBigDecimal = new BigDecimal(minProcessTotalNum + "");


        // 工序总数
        int processLibCount = groupedByProcessLibCodeMap.keySet().size();
        BigDecimal processLibCountBigDecimal = new BigDecimal(processLibCount + "");
        returnChart.put("processLibCount", processLibCount);

//        //平衡值
//        BigDecimal balanceValueBigDecimal = allProcessTotalNumBigDecimal.divide(processLibCountBigDecimal, 1, RoundingMode.HALF_UP);
//        returnChart.put("balanceValue", balanceValueBigDecimal);


        //注：瓶颈工序的件数说明：工序件数最少的
        //目标线  根据生产计划所定的目标总数，单位：件
        returnChart.put("targetTotalNum", 0);
        //平衡线  实际最高合计总数/工序总数，单位：%
        BigDecimal realityTotalNum = allProcessTotalNumBigDecimal.divide(processLibCountBigDecimal, 2, RoundingMode.HALF_UP);
        returnChart.put("realityTotalNum", realityTotalNum);
        //平衡值  在做各工序实际最高点合计/工序总数，单位：件
        BigDecimal balanceValue = allProcessTotalNumBigDecimal.divide(processLibCountBigDecimal, 2, RoundingMode.HALF_UP);
        returnChart.put("balanceValue", balanceValue);

//        //平衡率  【瓶颈工序的件数/实际最高合计总数】/工序总数*100%  ，单位：%，瓶颈工序的件数说明：工序件数最少的
//        double balanceProportion = minProcessTotalNumBigDecimal.divide(allProcessTotalNumBigDecimal, 8, RoundingMode.HALF_UP)
//                .divide(processLibCountBigDecimal, 6, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)).doubleValue();
//        returnChart.put("balanceProportion", balanceProportion);

//        //平衡率取值=（工序最少的产量*工序数量）/产量总和，需要剔除挂片、组检、中检、组检，算出的百分比取整四舍五入
//        //平衡率 (100%)
//        int balanceProportion = minProcessTotalNumBigDecimal.multiply(BigDecimal.valueOf(processLibCount * 100L)).divide(BigDecimal.valueOf(allProcessTotalNum), 0, RoundingMode.HALF_UP).intValue();
//        returnChart.put("balanceProportion", balanceProportion);



        //按照款的维度再次进行分组
        Map<String, List<YieldDay>> listMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDay::getModelCode));
        //平衡率汇总
        AtomicReference<BigDecimal> balanceRatingAtomic = new AtomicReference<>(BigDecimal.ZERO);
        listMap.forEach((modelCode, modelDayList) -> {
            //查询工序数量
            long processCodeCount = modelDayList.stream().map(YieldDay::getProcessLibCode).distinct().count();
            //产量总和
            long modelCodeYieldSum = modelDayList.stream().mapToLong(YieldDay::getDayNum).sum();
            //工序产量汇总，过滤最小的产量
            Map.Entry<String, Integer> processMinDaynumMap = modelDayList.stream()
                    .collect(Collectors.groupingBy(YieldDay::getProcessLibCode, Collectors.summingInt(YieldDay::getDayNum)))
                    .entrySet()
                    .stream()
                    .min(Map.Entry.comparingByValue()).orElse(null);

            //工序产量汇总最小的产量
            int minDayNumSum = processMinDaynumMap == null ? 0 : processMinDaynumMap.getValue();
            //平衡率 (100%)，按照款式累计
            BigDecimal divided = BigDecimal.valueOf(minDayNumSum * processCodeCount * 100).divide(BigDecimal.valueOf(modelCodeYieldSum), 2, RoundingMode.HALF_UP);
            //平衡率汇总
            balanceRatingAtomic.getAndAccumulate(divided, BigDecimal::add);
        });
        //平衡率按照款式计算
        BigDecimal balanceRating = balanceRatingAtomic.get().divide(BigDecimal.valueOf(listMap.size()), 0, RoundingMode.HALF_UP);
        returnChart.put("balanceProportion", balanceRating);

        // 站位工序集合
        returnChart.putPOJO("chartList", chartList);
        // 6.返回前端展示格式
        return returnChart;
    }

    /**
     * 按照条件查询线外工序线产量平衡图
     *
     * @param queryVo
     * @return
     */
    @Override
    public Object queryOutProcessLibBalance(YieldProcessLibBalanceQueryVo queryVo) {
        ObjectNode returnChart = JsonUtils.createJson();

        // 1.根据产线ID查询产线信息
        Line line = lineBiz.queryById(queryVo.getLineId());

        if (Optional.ofNullable(line).isEmpty()) {
            throw new ServiceException("当前产线信息不存在");
        }

        returnChart.put("lineCode", line.getLineCode());

        // 2.查询当日产量信息
        ReportRecordQueryDto reportRecordQueryDto = ReportRecordQueryDto.builder()
                .reportDate(LocalDateTimeUtil.formatTime(LocalDate.now()))
                .productLineId(line.getId())
                .eqModelId(queryVo.getModelId())
                .reportType(InspectTypeEnum.HANGER_LINE_OUT.getCode())
                .build();

        List<ReportRecordViewDto> reportRecordList = reportRecordClient.queryList(reportRecordQueryDto);

        // 产生产量的人数
        if (CollUtil.isEmpty(reportRecordList)) {
            returnChart.put("userCount", 0);
        } else {
            // 去重统计当前已生成产量的人数
            List<String> userIds = reportRecordList.stream().map(ReportRecordViewDto::getUserId)
                    .distinct().toList();

            returnChart.put("userCount", userIds.size());
        }

        // 3.站位对应工序信息
        ArrayNode chartList = JsonUtils.createArrayJson();
        if (CollUtil.isEmpty(reportRecordList)) {
            returnChart.putPOJO("chartList", chartList);
            return returnChart;
        }

        //所有工序总数列表
        List<Integer> processLibTotalNumList = new ArrayList<>();
        // 重组对应的工序集合
        Map<String, List<ReportRecordViewDto>> groupedByProcessLibCodeMap = reportRecordList.stream()
                .collect(Collectors.groupingBy(ReportRecordViewDto::getProcessLibId, LinkedHashMap::new, Collectors.toList()));

        List<String> processIdKeyList = groupedByProcessLibCodeMap.keySet().stream().distinct().toList();

        // 替换成该款式的人机排位工序流
        RankProcessFlowQueryDto rankProcessFlowQueryDto = RankProcessFlowQueryDto.builder()
                .eqModelId(queryVo.getModelId())
                .processIdList(processIdKeyList)
                .build();
        List<RankProcessFlow> rankProcessFlowList = rankProcessFlowBiz.queryList(rankProcessFlowQueryDto);

        if (CollUtil.isNotEmpty(rankProcessFlowList)) {
            // 去除重复工序
            rankProcessFlowList = rankProcessFlowList.stream().collect(Collectors.toMap(RankProcessFlow::getProcessId,
                            rankProcess -> rankProcess, (oldValue, newValue) -> oldValue)).values().stream()
                    .collect(Collectors.toList());

            // 按工序号进行升序
            Comparator<RankProcessFlow> comparator = new Comparator<RankProcessFlow>() {
                @Override
                public int compare(RankProcessFlow o1, RankProcessFlow o2) {
                    return Integer.compare(o1.getSortNum(), o2.getSortNum());
                }
            };
            Collections.sort(rankProcessFlowList, comparator);

            Map<String, IntSummaryStatistics> summaryStatisticsMap = rankProcessFlowList.stream().collect(Collectors.groupingBy(RankProcessFlow::getProcessId,
                    Collectors.summarizingInt(RankProcessFlow::getStandTime)));

            // 按照款式工序流的工序排序
            for (RankProcessFlow rankProcessFlow : rankProcessFlowList) {
                String processIdKey = rankProcessFlow.getProcessId();
                List<ReportRecordViewDto> recordViewDtos = groupedByProcessLibCodeMap.get(processIdKey);

                ReportRecordViewDto reportRecordViewDto = recordViewDtos.get(0);

                ObjectNode jsonNodes = JsonUtils.createJson();
                ArrayNode processLibList = JsonUtils.createArrayJson();

                //工序总数量
                int processLibTotalNum = 0;

                //内部根据用户分组
                LinkedHashMap<String, List<ReportRecordViewDto>> groupedByUserMap = recordViewDtos.stream().collect(Collectors
                        .groupingBy(ReportRecordViewDto::getUserId, LinkedHashMap::new, Collectors.toList()));
                for (Map.Entry<String, List<ReportRecordViewDto>> userMap : groupedByUserMap.entrySet()) {

                    List<ReportRecordViewDto> reportRecordViewDtos = userMap.getValue();
                    ReportRecordViewDto userReportRecord = reportRecordViewDtos.get(0);

                    ObjectNode objectNode = JsonUtils.createJson();
                    //名称和工号
                    objectNode.put("userName", userReportRecord.getUserName());
                    objectNode.put("userPresentNum", userReportRecord.getWorkNo());

                    // 工序产量
                    int totalNumber = reportRecordViewDtos.stream().mapToInt(ReportRecordViewDto::getReportCount).sum();
                    processLibTotalNum = processLibTotalNum + totalNumber;
                    objectNode.put("totalNumber", totalNumber);
                    IntSummaryStatistics intSummaryStatistics = summaryStatisticsMap.get(processIdKey);
                    if (intSummaryStatistics != null) {
                        //秒
                        long processLibTime = intSummaryStatistics.getSum() * totalNumber;
                        objectNode.put("processLibTime", processLibTime);
                    } else {
                        objectNode.put("processLibTime", 0);
                    }

                    //工序内站位归总
                    jsonNodes.put("stationNameAndCodeJoin", "");

                    processLibList.add(objectNode);
                }

                jsonNodes.putPOJO("userProcessLibList", processLibList);
                // 工序名称
                jsonNodes.put("processLibName", reportRecordViewDto.getProcessLibName());
                jsonNodes.put("processLibCode", reportRecordViewDto.getProcessLibCode());
                jsonNodes.put("processLibId", reportRecordViewDto.getProcessLibId());

                //工序件数 --> 为了下面好计算
                processLibTotalNumList.add(processLibTotalNum);
                //工序内数量归总
                jsonNodes.put("processLibTotalNum", processLibTotalNum);

                chartList.add(jsonNodes);
            }
        }

        //总
        int allProcessTotalNum = processLibTotalNumList.stream().mapToInt(Integer::intValue).sum();
        BigDecimal allProcessTotalNumBigDecimal = new BigDecimal(allProcessTotalNum + "");

        //最大
        int maxProcessTotalNum = processLibTotalNumList.stream().mapToInt(Integer::intValue).max().getAsInt();
        BigDecimal maxProcessTotalNumBigDecimal = new BigDecimal(maxProcessTotalNum + "");

        //最小
        int minProcessTotalNum = processLibTotalNumList.stream().mapToInt(Integer::intValue).min().getAsInt();
        BigDecimal minProcessTotalNumBigDecimal = new BigDecimal(minProcessTotalNum + "");

        // 工序总数
        int processLibCount = groupedByProcessLibCodeMap.keySet().size();
        BigDecimal processLibCountBigDecimal = new BigDecimal(processLibCount + "");
        returnChart.put("processLibCount", processLibCount);

        //注：瓶颈工序的件数说明：工序件数最少的
        //目标线  根据生产计划所定的目标总数，单位：件
        returnChart.put("targetTotalNum", 0);

        //平衡线  实际最高合计总数/工序总数，单位：%
        BigDecimal realityTotalNum = allProcessTotalNumBigDecimal.divide(processLibCountBigDecimal, 2, RoundingMode.HALF_UP);
        returnChart.put("realityTotalNum", realityTotalNum);

        //平衡值  在做各工序实际最高点合计/工序总数，单位：件
        BigDecimal balanceValue = allProcessTotalNumBigDecimal.divide(processLibCountBigDecimal, 2, RoundingMode.HALF_UP);
        returnChart.put("balanceValue", balanceValue);

        //平衡率  【瓶颈工序的件数/实际最高合计总数】/工序总数*100%  ，单位：%，瓶颈工序的件数说明：工序件数最少的
        double balanceProportion = minProcessTotalNumBigDecimal.divide(allProcessTotalNumBigDecimal, 8, RoundingMode.HALF_UP)
                .divide(processLibCountBigDecimal, 6, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)).doubleValue();
        returnChart.put("balanceProportion", balanceProportion);

        // 站位工序集合
        returnChart.putPOJO("chartList", chartList);

        // 6.返回前端展示格式
        return returnChart;
    }
}

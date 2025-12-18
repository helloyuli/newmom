package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.hanger.OverhaulType;
import com.cnatii.mom.common.hanger.client.*;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.common.product.client.OrderClient;
import com.cnatii.mom.common.product.client.ProductCalendarSettingDeptClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.service.ProductionModelService;
import com.cnatii.mom.report.vo.output.ProductionModelComparisonGetVo;
import com.cnatii.mom.report.vo.output.ProductionModelGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @program: mom_git
 * @description: 款式生产
 * @author: sxm
 * @create: 2024-08-07 13:19
 **/
@Service
@Slf4j
public class ProductionModelServiceImpl implements ProductionModelService {
    @Resource
    private ProductModelClient modelClient;
    @Resource
    private YieldDayClient yieldDayClient;
    @Resource
    private OrderClient orderClient;
    @Resource
    private KanbanMaintainClient kanbanClient;
    @Resource
    private KanbanMaintainDetailClient kanbanDetailClient;
    @Resource
    private OverhaulClient overhaulClient;
    @Resource
    private HangerLineClient hangerLineClient;
    @Resource
    private RankClient rankClient;
    @Resource
    private ProductCalendarSettingDeptClient calendarSettingDeptClient;
    @Resource
    private OverhaulFlawClient overhaulFlawClient;

    /**
     * @Description: 移动端在产款式查询
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @Override
    public RestResult<List<ProductionModelGetVo>> queryProductionModel(ProductionModelQueryDto queryDto) {
        // 人机排位正在生产中的款式
        List<String> inProductionModelIdList = new ArrayList<>();
        List<RankViewDto> rankViewDtos = rankClient.queryList(RankQueryDto.builder().status(3).build());
        if (CollUtil.isNotEmpty(rankViewDtos)) {
            inProductionModelIdList = rankViewDtos.stream().map(RankViewDto::getModelId).distinct().toList();
        }
        YieldDayQueryDto yieldDayQueryDto = YieldDayQueryDto.builder().index(queryDto.getIndex()).size(queryDto.getSize()).build();
        if (StrUtil.isNotBlank(queryDto.getSearchCriteria())) {
            List<ModelViewDto> modelList = modelClient.queryList(ModelQueryDto.builder().searchCriteria(queryDto.getSearchCriteria()).build());
            if (CollUtil.isEmpty(modelList)) {
                throw new ServiceException("未查询到当前款式");
            }
            yieldDayQueryDto.setModelIdList(modelList.stream().map(ModelViewDto::getId).toList());
        }
        if (CollUtil.isEmpty(yieldDayQueryDto.getModelIdList())) {
            yieldDayQueryDto.setModelIdList(inProductionModelIdList);
        } else {
            // 筛选出在生产中的款式
            List<String> productionModelIdList = yieldDayQueryDto.getModelIdList().stream().filter(inProductionModelIdList::contains).toList();
            if (CollUtil.isEmpty(productionModelIdList)) {
                throw new ServiceException("当前款式无生产中信息");
            } else {
                yieldDayQueryDto.setModelIdList(productionModelIdList);
            }
        }

        PageInfo<YieldDayViewDto> pageInfo = yieldDayClient.queryProductionModelPage(yieldDayQueryDto);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            throw new ServiceException("当前款式无生产信息");
        }
        List<String> modelIdList = pageInfo.getList().stream().map(YieldDayViewDto::getModelId).collect(Collectors.toList());
        List<ModelViewDto> modelList = modelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelMap = modelList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));

        // 订单批次  取该款最新的订单
        List<OrderViewDto> orderViewDtoList = orderClient.queryList(OrderQueryDto.builder().styleIdList(modelIdList).build());
        LinkedHashMap<String, List<OrderViewDto>> orderMap = new LinkedHashMap<>();
        if (CollUtil.isNotEmpty(orderViewDtoList)) {
            orderMap = orderViewDtoList.stream().collect(Collectors.groupingBy(OrderViewDto::getStyleId, LinkedHashMap::new, Collectors.toList()));
        }

        List<ProductionModelGetVo> list = new ArrayList<>();
        LinkedHashMap<String, List<OrderViewDto>> finalOrderMap = orderMap;
        pageInfo.getList().forEach(item -> {
            ModelViewDto model = modelMap.get(item.getModelId());
            // 出现了已经有产量  但款式里查不到这个款
            if (model != null) {
                ProductionModelGetVo getVo = new ProductionModelGetVo();
                getVo.setModelId(item.getModelId());
                getVo.setModelCode(model.getModelCode());
                getVo.setStyleClassifyName(model.getStyleClassifyName());
                getVo.setBrandName(model.getBrandName());
                getVo.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                getVo.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
                getVo.setImgUrlList(model.getImgUrlList());
                getVo.setLineName(item.getLineName());
                // 总产量
                getVo.setYieldQuantity(item.getDayNum());
                // 订单批次
                if (finalOrderMap.containsKey(item.getModelId())) {
                    List<OrderViewDto> thisModelOrderList = finalOrderMap.get(item.getModelId());
                    getVo.setOrderBatchName(thisModelOrderList.iterator().next().getOrderBatchName());
                }
                // 订单数量
                getVo.setOrderNum(model.getOrderSumQuality());

                list.add(getVo);
            }
        });
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(list, page);
    }


    /**
     * @Description: 移动端款式生产对比
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @Override
    public List<ProductionModelComparisonGetVo> queryModelProductionComparison(YieldAnalysisInfoQueryDto queryDto) {
        YieldDayQueryDto queryModel = getYieldDayQueryDto(queryDto);
        /// 查询昨天产量
        Map<String, List<YieldDayViewDto>> yesterDayYieldMap = new HashMap<>();
        Map<String, List<KanbanMaintainViewDto>> yesterdayKanbanMap = new HashMap<>();
        if (queryDto.getDay() != null) {
            LocalDate yesterday = queryDto.getDay().minusDays(1);
            //为周日，需要减一天
            if (yesterday.getDayOfWeek() == DayOfWeek.SUNDAY) {
                yesterday = yesterday.minusDays(1);
            }
            yesterDayYieldMap = getYesterDayYieldMap(queryDto, yesterday, yesterDayYieldMap);
            yesterdayKanbanMap = getYesterdayKanbanMap(yesterday, yesterdayKanbanMap);
        }
        Map<String, List<KanbanMaintainDetailViewDto>> kanbabDetailMap = getKanbabDetailMap(queryDto);


        List<YieldDayViewDto> yieldList = yieldDayClient.queryList(queryModel);
        if (CollUtil.isEmpty(yieldList)) {
            return null;
        }

        // 获取时间最大值 和 时间最小值
        LocalDate startTime = yieldList.stream().min(Comparator.comparing(YieldDayViewDto::getDayDate)).orElse(null).getDayDate();
        LocalDate endTime = yieldList.stream().max(Comparator.comparing(YieldDayViewDto::getDayDate)).orElse(null).getDayDate();

        List<ProductionModelComparisonGetVo> resultList = new ArrayList<>();
        Map<String, List<YieldDayViewDto>> byLineYieldMap = yieldList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getLineId));
        // 瑕疵数据
//        Map<String, List<OverhaulViewDto>> overhaulbyLineMap = getOverhaulbyLineMap(queryDto, byLineYieldMap, yieldList);

        Map<String, List<YieldDayViewDto>> finalYesterDayYieldMap = yesterDayYieldMap;
        Map<String, List<KanbanMaintainViewDto>> finalYesterdayKanbanMap = yesterdayKanbanMap;
        byLineYieldMap.forEach((lineId, thisLineYieldList) -> {
            YieldDayViewDto next = thisLineYieldList.iterator().next();
            ProductionModelComparisonGetVo getVo = new ProductionModelComparisonGetVo();
            getVo.setLineName(next.getLineName());
            // 取最开始时间与结束时间来获得这段时间内的出勤人员
            LocalDate min = thisLineYieldList.stream().min(Comparator.comparing(YieldDayViewDto::getDayDate))
                    .map(YieldDayViewDto::getDayDate)
                    .orElse(null);
            LocalDate max = thisLineYieldList.stream().max(Comparator.comparing(YieldDayViewDto::getDayDate))
                    .map(YieldDayViewDto::getDayDate)
                    .orElse(null);
            // 上线天数
            //long onlineDay = min.until(max, ChronoUnit.DAYS) + 1;
            int kanbanAttendanceTotal = 0;
            /** 出勤人数 */
            Long attendance = 30L;
            List<KanbanMaintainViewDto> maintainViewDtoList = kanbanClient.queryList(KanbanMaintainQueryDto.builder()
                    .lineId(lineId)
                    .startMaintainDate(min)
                    .endMaintainDate(max)
                    .build());
            if (CollUtil.isNotEmpty(maintainViewDtoList)) {
                KanbanMaintainViewDto kanbanMaintainViewDto = maintainViewDtoList.stream().filter(i -> i.getMaintainDate().equals(max)).findFirst().orElse(null);
                if (kanbanMaintainViewDto != null && kanbanMaintainViewDto.getAttendance() != null) {
                    attendance = Long.valueOf(kanbanMaintainViewDto.getAttendance());
                }
                // 汇总所有出勤人数
                kanbanAttendanceTotal = maintainViewDtoList.stream().map(KanbanMaintainViewDto::getAttendance).reduce(Integer::sum).orElse(0);
            }
            getVo.setAttendance(attendance);

            /** 产量 */
            int yieldQuantity = thisLineYieldList.stream().filter(item -> item.getDayNum() != null).mapToInt(YieldDayViewDto::getDayNum).sum();
            getVo.setYieldQuantity(yieldQuantity);
            /** 台产 */
            setYieldByUnit(queryDto, lineId, finalYesterDayYieldMap, finalYesterdayKanbanMap, getVo, yieldQuantity, kanbanAttendanceTotal);
            // 效率
            setEfficient(queryDto, lineId, thisLineYieldList, kanbabDetailMap, yieldQuantity, attendance, getVo, maintainViewDtoList);

            /** 完成率 */
            int finishRate = 100;

            // 计划数
            setDailyTargetQuantity(queryDto, lineId, thisLineYieldList, finishRate, yieldQuantity, getVo);
            // 合格率
            setQualifiedRate(lineId, startTime, endTime, getVo);

            /** 合格率 */
//            int repairNum = 0;
//            List<OverhaulViewDto> overhaulViewDtos = finalOverhaulbyLineMap.get(lineId);
//            if (CollUtil.isNotEmpty(overhaulViewDtos)) {
//                // 根据单件流id分组  单个单件流为一件
//                Map<String, List<OverhaulViewDto>> map = overhaulViewDtos.stream().collect(Collectors.groupingBy(OverhaulViewDto::getSingleFlowId));
//                repairNum = map.keySet().size();
//            }
//            getVo.setQualifiedRate(getYieldRate(yieldQuantity, repairNum));

            /** 效率 */
            // 如果对应的看板没维护SAH 则直接返回0
//            if (CollUtil.isEmpty(maintainDetailViewDtoList) || maintainDetailViewDtoList.stream().allMatch(item -> item.getPieceMinute() == null)) {
//                getVo.setEfficient(BigDecimal.ZERO);
//            } else {
//                KanbanMaintainDetailViewDto maintainDetailViewDto = maintainDetailViewDtoList.stream().filter(item -> item.getPieceMinute() != null).findFirst().orElse(null);
//                int workDay = thisLineYieldList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate)).keySet().size();
//                getVo.setEfficient(computeTodayEfficiency(lineId, maintainDetailViewDto.getPieceMinute(), yieldQuantity, attendance, workDay));
//            }

            resultList.add(getVo);
        });
        resultList.sort(Comparator.comparing(ProductionModelComparisonGetVo::getLineName));
        return resultList;
    }

    private static void setYieldByUnit(YieldAnalysisInfoQueryDto queryDto, String lineId, Map<String, List<YieldDayViewDto>> finalYesterDayYieldMap, Map<String, List<KanbanMaintainViewDto>> finalYesterdayKanbanMap, ProductionModelComparisonGetVo getVo, int yieldQuantity, int kanbanAttendanceTotal) {
        if (queryDto.getDay() != null) {
            if (finalYesterDayYieldMap.containsKey(lineId) && finalYesterdayKanbanMap.containsKey(lineId)) {
                List<YieldDayViewDto> yieldDayViewDtos = finalYesterDayYieldMap.get(lineId);
                List<KanbanMaintainViewDto> kanbanMaintainViewDtos = finalYesterdayKanbanMap.get(lineId);
                if (CollUtil.isNotEmpty(yieldDayViewDtos) && CollUtil.isNotEmpty(kanbanMaintainViewDtos)) {
                    // 昨天产量
                    int yesterdayYieldQuantity = yieldDayViewDtos.stream().filter(item -> item.getDayNum() != null).mapToInt(YieldDayViewDto::getDayNum).sum();
                    // 昨天出勤人数
                    Integer yesterdayAttendance = 0;
                    if (kanbanMaintainViewDtos.get(0).getAttendance() != null) {
                        yesterdayAttendance = kanbanMaintainViewDtos.get(0).getAttendance();
                    }
                    // 昨日台产=昨日产量/昨日出勤人数
                    if (yesterdayYieldQuantity != 0 && yesterdayAttendance != 0) {
                        BigDecimal bigYesterdayYieldQuantity = new BigDecimal(yesterdayYieldQuantity);
                        BigDecimal bigYesterdayAttendance = new BigDecimal(yesterdayAttendance);
                        getVo.setYieldByUnit(String.valueOf(bigYesterdayYieldQuantity.divide(bigYesterdayAttendance, 2, BigDecimal.ROUND_HALF_UP)));
                    }
                }
            }
        } else {
            //总览台产= 总产量/（上线天数对应出勤人数合计）
            if (yieldQuantity != 0 && kanbanAttendanceTotal != 0) {
                BigDecimal bigYieldQuantity = new BigDecimal(yieldQuantity);
                BigDecimal bigAttendanceTotal = new BigDecimal(kanbanAttendanceTotal);
                getVo.setYieldByUnit(String.valueOf(bigYieldQuantity.divide(bigAttendanceTotal, 2, BigDecimal.ROUND_HALF_UP)));
            }
        }
    }

    private void setDailyTargetQuantity(YieldAnalysisInfoQueryDto queryDto, String lineId, List<YieldDayViewDto> thisLineYieldList, int finishRate, int yieldQuantity, ProductionModelComparisonGetVo getVo) {
        int dailyTargetQuantitySum = 0;
        // 生产的日期集合
        List<LocalDate> workDayList = thisLineYieldList.stream().map(YieldDayViewDto::getDayDate).distinct().collect(Collectors.toList());
        List<KanbanMaintainDetailViewDto> maintainDetailViewDtoList = kanbanDetailClient.queryList(KanbanMaintainDetailQueryDto.builder()
                .maintainDateList(workDayList)
                .lineId(lineId)
                .modelId(queryDto.getModelId())
                .build());
        if (CollUtil.isNotEmpty(maintainDetailViewDtoList)) {
            dailyTargetQuantitySum = maintainDetailViewDtoList.stream().filter(item -> item.getDailyTargetQuantity() != null).mapToInt(KanbanMaintainDetailViewDto::getDailyTargetQuantity).sum();
            if (dailyTargetQuantitySum != 0) {
                finishRate = yieldQuantity * 100 / dailyTargetQuantitySum;
            }
        }
        getVo.setDailyTargetQuantity(dailyTargetQuantitySum);
        getVo.setFinishRate(finishRate);
    }

    private void setQualifiedRate(String lineId, LocalDate startTime, LocalDate endTime, ProductionModelComparisonGetVo getVo) {
        Map<String, Integer> overhaulFlawMap = overhaulFlawClient
                .queryDayFlawTestRate(OverhaulFlawQueryDto.builder()
                        .lineId(lineId)
                        .startCreateTime(startTime.atStartOfDay())
                        .endCreateTime(endTime.atStartOfDay()).build());

        if (overhaulFlawMap.containsKey("合格")) {
            Integer value = overhaulFlawMap.get("合格");
            if (value > 98) {
                getVo.setQualifiedRate(98);
            } else {
                getVo.setQualifiedRate(value);
            }
        }
    }

    private static void setEfficient(YieldAnalysisInfoQueryDto queryDto, String lineId, List<YieldDayViewDto> thisLineYieldList, Map<String, List<KanbanMaintainDetailViewDto>> kanbabDetailMap, int yieldQuantity, Long attendance, ProductionModelComparisonGetVo getVo, List<KanbanMaintainViewDto> maintainViewDtoList) {
        if (kanbabDetailMap.containsKey(lineId)) {
            List<KanbanMaintainDetailViewDto> maintainDetailViewDtos = kanbabDetailMap.get(lineId);
            if (queryDto.getDay() != null) {
                KanbanMaintainDetailViewDto maintainDetailViewDto =
                        maintainDetailViewDtos.stream().filter(item -> item.getMaintainDate().equals(queryDto.getDay())).findFirst().orElse(null);
                if (maintainDetailViewDto != null) {
                    BigDecimal efficiency = efficiency(queryDto.getDay(), maintainDetailViewDto, yieldQuantity, attendance);
                    getVo.setEfficient(efficiency);
                }
            } else {
                // 汇总之后求平均值
                List<BigDecimal> efficiencyList = new ArrayList<>();
                thisLineYieldList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate)).forEach((date, dayYieldList) -> {
                    KanbanMaintainDetailViewDto kanbanMaintainDetailViewDto = maintainDetailViewDtos.stream().filter(item -> item.getMaintainDate().equals(date)).findFirst().orElse(null);

                    Long thisAttendance = 30L;
                    KanbanMaintainViewDto kanbanMaintainViewDto = maintainViewDtoList.stream().filter(i -> i.getMaintainDate().equals(date)).findFirst().orElse(null);
                    if (kanbanMaintainViewDto != null && kanbanMaintainViewDto.getAttendance() != null) {
                        thisAttendance = Long.valueOf(kanbanMaintainViewDto.getAttendance());
                    }

                    if (kanbanMaintainDetailViewDto != null) {
                        int thisDayYieldQuantity = dayYieldList.stream().filter(item -> item.getDayNum() != null).mapToInt(YieldDayViewDto::getDayNum).sum();
                        BigDecimal efficiency = efficiency(kanbanMaintainDetailViewDto.getMaintainDate(), kanbanMaintainDetailViewDto, thisDayYieldQuantity, thisAttendance);
                        efficiencyList.add(efficiency);
                    }
                });
                int dayCount = thisLineYieldList.stream().map(YieldDayViewDto::getDayDate).distinct().toList().size();
                if (CollUtil.isNotEmpty(efficiencyList)) {
                    BigDecimal efficiencySum = efficiencyList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
                    if (dayCount != 0 && !efficiencyList.isEmpty()) {
                        getVo.setEfficient(efficiencySum.divide(new BigDecimal(dayCount), 2, BigDecimal.ROUND_HALF_UP));
                    }
                }
            }
        }
    }

    private Map<String, List<OverhaulViewDto>> getOverhaulbyLineMap(YieldAnalysisInfoQueryDto queryDto, Map<String, List<YieldDayViewDto>> byLineYieldMap, List<YieldDayViewDto> yieldList) {
        Map<String, List<OverhaulViewDto>> overhaulbyLineMap = new HashMap<>();
        List<OverhaulViewDto> overhaulList = queryToDayFlaw(new ArrayList<>(byLineYieldMap.keySet()), yieldList.iterator().next().getModelCode(), queryDto.getDay(), queryDto.getDay(), null);
        if (CollUtil.isNotEmpty(overhaulList)) {
            overhaulbyLineMap = overhaulList.stream().collect(Collectors.groupingBy(OverhaulViewDto::getLineId));
        }
        return overhaulbyLineMap;
    }

    private Map<String, List<KanbanMaintainDetailViewDto>> getKanbabDetailMap(YieldAnalysisInfoQueryDto queryDto) {
        Map<String, List<KanbanMaintainDetailViewDto>> kanbabDetailMap = new HashMap<>();
        List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtos = kanbanDetailClient.queryList(KanbanMaintainDetailQueryDto.builder()
                .modelId(queryDto.getModelId())
                .build());
        if (CollUtil.isNotEmpty(kanbanMaintainDetailViewDtos)) {
            kanbabDetailMap = kanbanMaintainDetailViewDtos.stream().collect(Collectors.groupingBy(KanbanMaintainDetailViewDto::getLineId));
        }
        return kanbabDetailMap;
    }

    private static YieldDayQueryDto getYieldDayQueryDto(YieldAnalysisInfoQueryDto queryDto) {
        YieldDayQueryDto queryModel = YieldDayQueryDto.builder()
                .modelId(queryDto.getModelId())
                .eqProcessLibCode("J01").build();
        // 查总的  无时间限制
        if (queryDto.getDay() == null) {
            queryModel.setIsDateSearch(Boolean.FALSE);
        } else {
            // 查当天
            queryModel.setStartDayDate(queryDto.getDay());
            queryModel.setEndDayDate(queryDto.getDay());
        }
        return queryModel;
    }

    private Map<String, List<YieldDayViewDto>> getYesterDayYieldMap(YieldAnalysisInfoQueryDto queryDto, LocalDate yesterday, Map<String, List<YieldDayViewDto>> yesterDayYieldMap) {
        List<YieldDayViewDto> yieldDayViewDtos = yieldDayClient.queryList(YieldDayQueryDto.builder().modelId(queryDto.getModelId())
                .eqProcessLibCode("J01").build()
                .setStartDayDate(yesterday)
                .setEndDayDate(yesterday));
        if (CollUtil.isNotEmpty(yieldDayViewDtos)) {
            yesterDayYieldMap = yieldDayViewDtos.stream().collect(Collectors.groupingBy(YieldDayViewDto::getLineId));
        }
        return yesterDayYieldMap;
    }

    private Map<String, List<KanbanMaintainViewDto>> getYesterdayKanbanMap(LocalDate yesterday, Map<String, List<KanbanMaintainViewDto>> yesterdayKanbanMap) {
        List<KanbanMaintainViewDto> kanbanViewDtoList = kanbanClient.queryList(KanbanMaintainQueryDto.builder().startMaintainDate(yesterday).endMaintainDate(yesterday).build());
        if (CollUtil.isNotEmpty(kanbanViewDtoList)) {
            yesterdayKanbanMap = kanbanViewDtoList.stream().collect(Collectors.groupingBy(KanbanMaintainViewDto::getLineId));
        }
        return yesterdayKanbanMap;
    }

    private static BigDecimal efficiency(LocalDate day, KanbanMaintainDetailViewDto maintainDetailViewDto, int yieldQuantity, Long attendance) {
        // 默认一天工作时间
        LocalTime startTime = LocalTime.of(8, 0);
        LocalTime endTime = LocalTime.of(20, 10);

        //默认的工作分钟数
        int defaultWorkingMinutes = (int) ChronoUnit.MINUTES.between(maintainDetailViewDto.getWorkStartTime(), maintainDetailViewDto.getWorkEndTime());
        if (defaultWorkingMinutes <= 0) {
            return BigDecimal.ZERO;
        }
        if (day.equals(LocalDate.now())) {
            // 按照当前排名的
            // 判断当前时间与8点相差多少分钟，最后再判断是否12:00-13:30之后，是的话则扣减掉12:00-13：30分钟   判断是否在17:30-18:10之后，是的话则扣减掉12:00-13:30和17:30-18:10分钟
            // LocalTime.now()当前时间大于endTime 按照endTime计算
            int minutes = (int) ChronoUnit.MINUTES.between(startTime, LocalTime.now().isAfter(endTime) ? endTime : LocalTime.now());
            if (minutes <= 0) {
                return BigDecimal.ZERO;
            }
            if (minutes < 330) {
                defaultWorkingMinutes = minutes;
            }
            // 当时间在下午5:30分钟前，出勤时间=当前时间-8点-中午休息1.5H
            if (minutes >= 330) {
                defaultWorkingMinutes = minutes - 90;
            }
            // 当时间在晚上6:10分后，出勤时间=当前时间-8点-中午休息1.5h-晚上休息40分钟
            if (minutes >= 610) {
                defaultWorkingMinutes = minutes - 90 - 40;
            }
        } else {
            // 扣减掉12:00-13:30，以及17:30-18:10的时间
            defaultWorkingMinutes = defaultWorkingMinutes - 130;
        }
        // 换算成小时
        BigDecimal workingHour = NumberUtil.div(new BigDecimal(defaultWorkingMinutes), new BigDecimal(60), 2);
        // 产量*sah
        BigDecimal total = NumberUtil.mul(yieldQuantity, maintainDetailViewDto.getPieceMinute() == null ? BigDecimal.ZERO : maintainDetailViewDto.getPieceMinute());
        // 出勤人数*出勤时间
        BigDecimal peopleWorkMinTotal = NumberUtil.mul(attendance, workingHour);

        // 效
        // 率=（产量*SAH）/（出勤人数*出勤时间）
        if (total.compareTo(BigDecimal.ZERO) != 0 && peopleWorkMinTotal.compareTo(BigDecimal.ZERO) != 0) {
            return NumberUtil.mul(NumberUtil.div(total, peopleWorkMinTotal, 2), 100);
        }
        return BigDecimal.ZERO;
    }


    /**
     * @Description: 瑕疵的检修件数
     * @Author: sxm
     * @Date: 2024/4/7 16:33
     */
    private List<OverhaulViewDto> queryToDayFlaw(List<String> lineIdList, String modelCode, LocalDate startTime, LocalDate endTime, Integer overhaulType) {
        // 默认组检
        if (overhaulType == null) {
            overhaulType = OverhaulType.GROP.getCode();
        }
        OverhaulQueryDto queryBkDto = OverhaulQueryDto.builder()
                .lineIdList(lineIdList)
                .modelCode(modelCode)
                .startCreateTime(startTime != null ? startTime.atTime(LocalTime.MIN) : null)
                .endCreateTime(endTime != null ? endTime.atTime(LocalTime.MAX) : null)
                .overhaulType(overhaulType)
                .build();

        return overhaulClient.queryList(queryBkDto);
    }


    /**
     * @Description: 获取合格率
     * @Author: sxm
     * @Date: 2024/4/8 11:25
     */
    private Integer getYieldRate(Integer flawHgNum, Integer flawNum) {
        // 总产量
        Integer quantityNum = flawNum + flawHgNum;
        if (quantityNum == 0) {
            return 0;
        }
        // 合格率
        return flawHgNum * 100 / quantityNum;
    }


    /**
     * @Description: 求效率
     * @Author: sxm
     * @Date: 2024/4/7 11:07
     */
    private BigDecimal computeTodayEfficiency(String lineId, BigDecimal SAH, Integer realityYield, Long efficiencyPeopleNum, Integer workDay) {
        // 默认一天工作时间的分钟数 11个小时 减去中午12点-1:30，下午5:30-18:10不计入工作时间
        Number minutesDifferencePlanned = 11 * 60 - 90 - 40;
        // 出勤人数*工作天数
        BigDecimal mul = NumberUtil.mul(workDay, minutesDifferencePlanned);
        // 单件用时（分钟）
        BigDecimal pieceMinute = NumberUtil.mul(SAH, 60);
        // 产量*SAH
        BigDecimal total = NumberUtil.mul(realityYield, pieceMinute);
        // 人数*上班时间
        BigDecimal peopleWorkMinTotal = NumberUtil.mul(efficiencyPeopleNum, mul);
        // 返回效率
        return peopleWorkMinTotal.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : NumberUtil.div(total, peopleWorkMinTotal);
    }
}

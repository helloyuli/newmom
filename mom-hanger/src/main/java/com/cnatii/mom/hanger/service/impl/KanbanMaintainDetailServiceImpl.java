package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.hanger.OverhaulFinishStatus;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.enums.hanger.StationType;
import com.cnatii.mom.common.enums.product.WorkTimeEnum;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainDetailAddDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.cnatii.mom.common.product.client.OrderDetailsClient;
import com.cnatii.mom.common.product.client.ProductCalendarSettingDeptClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import com.cnatii.mom.common.report.dto.view.ReceiveLogViewDto;
import com.cnatii.mom.hanger.api.MesApi;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.mapper.KanbanMaintainDetailMapper;
import com.cnatii.mom.hanger.service.*;
import com.cnatii.mom.hanger.vo.query.YieldProcessLibBalanceQueryVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * <p>
 * 看板数据维护明细 服务实现类
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Slf4j
@Service
public class KanbanMaintainDetailServiceImpl implements KanbanMaintainDetailService {

    @Resource
    private KanbanMaintainDetailBiz detailBiz;

    @Resource
    private YieldDayService yieldDayService;

    @Resource
    private SingleFlowService singleFlowService;

    @Resource
    private KanbanMaintainBiz maintainBiz;

    @Resource
    private StationService stationService;

    @Resource
    private StationBiz stationBiz;

    @Resource
    private RankBiz rankBiz;

    @Resource
    private OverhaulBiz overhaulBiz;

    @Resource
    private OverhaulFlawService overhaulFlawService;

    @Resource
    private YieldBalanceService yieldBalanceService;

    @Resource
    private OrderDetailsClient orderDetailsClient;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private MesApi mesApi;

    @Resource
    private ReceiveLogBiz receiveLogBiz;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private ProductCalendarSettingDeptClient calendarSettingDeptClient;

    @Resource
    private KanbanMaintainService kanbanService;

    @Resource
    private LineMonthlyProductionBiz lineMonthlyProductionBiz;

    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");

    /**
     * 查询看板数据维护明细集合
     *
     * @param dto
     * @return
     */
    @Override
    public List<KanbanMaintainDetailViewDto> queryList(KanbanMaintainDetailQueryDto dto) {
        List<KanbanMaintainDetail> kanbanMaintainDetails = detailBiz.queryList(dto);
        return KanbanMaintainDetailMapper.INSTANCE.entityList2ViewDtoList(kanbanMaintainDetails);
    }

    /**
     * 保存看板数据维护明细
     *
     * @param addDtoList
     * @return
     */
    @Override
    public Boolean save(List<KanbanMaintainDetailAddDto> addDtoList) {
        return detailBiz.batchAdd(addDtoList);
    }

    /**
     * @describe 七日内生产任务执行情况
     * @author csy
     * @date 2024/1/2 13:40
     **/
    @Override
    public JSONArray taskPerformance(String lineId) {
        JSONArray responseJa = new JSONArray();

        // 最近有组检产量的7天，包含今日
        List<LocalDate> localDateList = yieldDayService.queryLastYieldDay(lineId);

        // 查询数据维护明细
        KanbanMaintainDetailQueryDto queryDto = KanbanMaintainDetailQueryDto.builder()
                .lineId(lineId)
                .maintainDateList(localDateList)
                .build();
        queryDto.setSortColumn("+maintainDate");
        List<KanbanMaintainDetail> maintainDetailList = detailBiz.queryList(queryDto);
        if (CollUtil.isEmpty(maintainDetailList)) {
            return responseJa;
        }

        // 查询数据维护主表
        Map<LocalDate, List<KanbanMaintain>> kanbanMainMap = new HashMap<>();
        List<KanbanMaintain> kanbanMaintains = maintainBiz.queryList(KanbanMaintainQueryDto.builder().maintainDateList(localDateList).lineId(lineId).build());
        if (CollUtil.isNotEmpty(kanbanMaintains)){
            kanbanMainMap = kanbanMaintains.stream().collect(Collectors.groupingBy(KanbanMaintain::getMaintainDate));
        }

        // 时间正序排序 取第一天和最后一天
        Collections.sort(localDateList);
        LocalDate startDate = localDateList.get(0);
        LocalDate endDate = localDateList.get(localDateList.size() - 1);

        // 获取当前产线近七天获取维护的上班时间
        Map<LocalDate, List<CalendarSettingDeptViewDto>> byLocalDayMap = getCalendarSettingDeptByDate(lineId, startDate, endDate);

        // 对象放入对应的日期的列表中
        Map<LocalDate, List<KanbanMaintainDetail>> map = maintainDetailList.stream().collect(Collectors
                .groupingBy(KanbanMaintainDetail::getMaintainDate, LinkedHashMap::new, Collectors.toList()));

        // 遍历map中的每个日期和对应的列表
        Map<LocalDate, List<CalendarSettingDeptViewDto>> finalByLocalDayMap = byLocalDayMap;
        Map<LocalDate, List<KanbanMaintain>> finalKanbanMainMap = kanbanMainMap;
        map.forEach((date, list) -> {
            JSONObject responseJb = new JSONObject();

            // 目标数
            int dailyTargetQuantity = list.stream().filter(item -> item.getDailyTargetQuantity() != null)
                    .mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();

            CalendarSettingDeptViewDto calendarSettingDeptViewDto = null;
            if (finalByLocalDayMap.containsKey(date)) {
                calendarSettingDeptViewDto = finalByLocalDayMap.get(date).get(0);
            }

            if (calendarSettingDeptViewDto == null) {
                // 查询不到日历的数据的话 先借用产前维护数据的上班时间 班组日历mesApi 测试可以调通 正式不知道为什么查不到数据
                if (finalKanbanMainMap.containsKey(date)){
                    KanbanMaintain kanbanMaintain = finalKanbanMainMap.get(date).get(0);
                    calendarSettingDeptViewDto = CalendarSettingDeptViewDto.builder()
                            .workStartTime(kanbanMaintain.getWorkStartTime())
                            .workEndTime(kanbanMaintain.getWorkEndTime())
                            .workTime(WorkTimeEnum.getWorkTimeByTime(kanbanMaintain.getWorkStartTime(), kanbanMaintain.getWorkEndTime()))
                            .build();
                }
            }

            // 如果是当天的则计算分钟数,否则取维护目标数量
            double minutesEfficiencyNum;
            if (date.equals(LocalDate.now())) {
                // 目标分钟数
//                minutesEfficiencyNum = computeTodayEfficiencyNum(dailyTargetQuantity);
                minutesEfficiencyNum = computeTodayEfficiencyNumNew(dailyTargetQuantity, calendarSettingDeptViewDto, date);
            } else {
                minutesEfficiencyNum = dailyTargetQuantity;
            }

            responseJb.put("dailyTargetQuantity", minutesEfficiencyNum);

            // 实际产量(根据产线和时间统计产量(以组检完成为准))
            Integer practicalQuantity = yieldDayService.sumYieldDayByDateLine(date, date, lineId, "J01");
            responseJb.put("practicalQuantity", practicalQuantity);

            // 目标达成率
            if (minutesEfficiencyNum > 0) {
                responseJb.put("achievingRate", practicalQuantity * 100 / minutesEfficiencyNum);
            } else {
                responseJb.put("achievingRate", 0);
            }

            responseJb.put("date", date.format(DateTimeFormatter.ofPattern("MM/dd")));

            responseJa.add(responseJb);
        });

        return responseJa;
    }

    /**
     * @describe 数据概要
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @Override
    public JSONObject dataSummary(String lineId) {
        LocalDate now = LocalDate.now();
        JSONObject responseJb = new JSONObject();

        // 今日投入(取挂片报工数据)
        Integer investToday = yieldDayService.sumYieldDayByDateLine(now, now, lineId, "G01");
        responseJb.put("investToday", investToday);

        // 当日总产量(根据产线和时间统计产量(以组检完成为准))
        Integer practicalQuantity = yieldDayService.sumYieldDayByDateLine(now, now, lineId, "J01");
        responseJb.put("practicalQuantity", practicalQuantity);

        // 查询数据维护明细
        KanbanMaintainDetailQueryDto queryDto = KanbanMaintainDetailQueryDto.builder()
                .lineId(lineId)
                .maintainDate(now)
                .build();
        List<KanbanMaintainDetail> maintainDetailList = detailBiz.queryList(queryDto);

        if (CollUtil.isNotEmpty(maintainDetailList)) {
            int dailyTargetNum = maintainDetailList.stream().filter(item -> item.getDailyTargetQuantity() != null).mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();

            // 今日目标
            if (dailyTargetNum <= 0) {
                responseJb.put("dailyTargetNum", 0);
            } else {
                responseJb.put("dailyTargetNum", dailyTargetNum);
            }

            // 计算分钟数
//            double minutesEfficiencyNum = computeTodayEfficiencyNum(dailyTargetNum);

            // 当日生产效率
//            if (minutesEfficiencyNum > 0) {
//                responseJb.put("achievingRate", Math.ceil(practicalQuantity * 100 / minutesEfficiencyNum));
//            } else {
//                responseJb.put("achievingRate", 0);
//            }
            BigDecimal realEfficiencyNew = BigDecimal.ZERO;
            for (KanbanMaintainDetail detail : maintainDetailList) {
                Integer producedQuantity = yieldDayService.sumYieldDayByLineModelCode(lineId, detail.getModelCode(),
                        LocalDate.now(), LocalDate.now());
                BigDecimal achievingRate = getEfficiencyNew(lineId, now, detail, producedQuantity);
                realEfficiencyNew = realEfficiencyNew.add(achievingRate);
            }
            responseJb.put("achievingRate", realEfficiencyNew);

        } else {
            responseJb.put("dailyTargetNum", 0);
            responseJb.put("achievingRate", 0);
        }

        return responseJb;
    }

    /**
     * 计算效率
     *
     * @param lineId            产线id
     * @param now               现在时间
     * @param detail            维护详细
     * @param practicalQuantity 实际数量
     * @return {@link BigDecimal }
     * @author lifuhao
     * @date 2024/11/05 19:28:41
     */
    private BigDecimal getEfficiencyNew(String lineId, LocalDate now, KanbanMaintainDetail detail, Integer practicalQuantity) {
        // 获取当前产线近七天获取维护的上班时间
        Map<LocalDate, List<CalendarSettingDeptViewDto>> byLocalDayMap = getCalendarSettingDeptByDate(lineId, now, now);

        // 出勤人数 按产线分组
        Map<String, List<KanbanMaintainViewDto>> kanbanMaintainByLineMap = new HashMap<>();
        List<KanbanMaintainViewDto> kanbanMaintainList = kanbanService.queryList(KanbanMaintainQueryDto.builder().lineId(lineId).startMaintainDate(now).endMaintainDate(now).build());
        if (CollUtil.isNotEmpty(kanbanMaintainList)) {
            kanbanMaintainByLineMap = kanbanMaintainList.stream().collect(Collectors.groupingBy(KanbanMaintainViewDto::getLineId));
        }
        // 效率计算 （新）  
//        List<BigDecimal> efficiencyList = new ArrayList<>();
//        for (KanbanMaintainDetail kanbanMaintainDetail : maintainDetailList) {
        CalendarSettingDeptViewDto calendarSettingDeptViewDto = null;
        if (byLocalDayMap.containsKey(now)) {
            calendarSettingDeptViewDto = byLocalDayMap.get(now).get(0);
        }
        Integer efficiencyPeopleNum = 0;
        if (kanbanMaintainByLineMap.containsKey(lineId)) {
            efficiencyPeopleNum = kanbanMaintainByLineMap.get(lineId).get(0).getAttendance();
        }
//            efficiencyList.add(getEfficiencyNewTwo(now,detail.getPieceMinute(), practicalQuantity,efficiencyPeopleNum,calendarSettingDeptViewDto));
//        }
        return getEfficiencyNewTwo(now, detail.getPieceMinute(), practicalQuantity, efficiencyPeopleNum, calendarSettingDeptViewDto);
        // 多个款的话就取效率平均值
//        BigDecimal reduce = efficiencyList.stream().filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
//        BigDecimal achievingRate = CollUtil.isEmpty(efficiencyList) ? BigDecimal.ZERO : NumberUtil.div(reduce, maintainDetailList.size(), 0);
//        return achievingRate;
    }

    /**
     * 按日期获取日历设置部门
     *
     * @param lineId    线路id
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return {@link Map }<{@link LocalDate }, {@link List }<{@link CalendarSettingDeptViewDto }>>
     * @author lifuhao
     * @date 2024/11/05 19:12:37
     */
    private Map<LocalDate, List<CalendarSettingDeptViewDto>> getCalendarSettingDeptByDate(String lineId, LocalDate startDate, LocalDate endDate) {
        Map<LocalDate, List<CalendarSettingDeptViewDto>> byLocalDayMap = new HashMap<>();
        Line line = lineBiz.queryById(lineId);
        if (line != null && StrUtil.isNotBlank(line.getDeptId())) {
            Map<String, Object> paramMap = new HashMap<>();
            paramMap.put("accountDeptIdList", Arrays.asList(line.getDeptId().split(",")));
            paramMap.put("startSolarCalendarTime", startDate);
            paramMap.put("endSolarCalendarTime", endDate);
            List<CalendarSettingDeptViewDto> settingDeptViewDtoList = mesApi.queryCalendarSettingDeptList(paramMap);
            if (CollUtil.isNotEmpty(settingDeptViewDtoList)) {
                byLocalDayMap = settingDeptViewDtoList.stream().collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getSolarCalendarTime));
            }
        }
        return byLocalDayMap;
    }


    /**
     * 计算效率 (新)
     *
     * @param day                 当天时间
     * @param SAH                 sah值
     * @param realityYield        产量
     * @param efficiencyPeopleNum 上班人数
     * @param calendarSettingDept 日历设置部门 上班时间
     * @return {@link BigDecimal }
     * @author lifuhao
     * @date 2024/11/06 15:17:49
     * 具体规则如当前时间为15:27分时产量为531件，人数30，SAH0.6时。出勤时间=（15:27-8:00）-1小时30分（中午休息时间）=7小时27分-1小时30分=5小时57分=5.95H
     * 效率=（531*0.6）/（30*5.95）=1.79=179%
     */
    private BigDecimal getEfficiencyNewTwo(LocalDate day, BigDecimal SAH, Integer realityYield, Integer efficiencyPeopleNum, CalendarSettingDeptViewDto calendarSettingDept) {

        // 默认一天工作时间
        LocalTime startTime = LocalTime.of(8, 0);
        LocalTime endTime = LocalTime.of(20, 10);

        if (!Objects.isNull(calendarSettingDept)) {
            startTime = calendarSettingDept.getWorkStartTime();
            endTime = calendarSettingDept.getWorkEndTime();
        }
        int defaultWorkingMinutes = (int) ChronoUnit.MINUTES.between(startTime, endTime);

        if (defaultWorkingMinutes <= 0) {
            return BigDecimal.ZERO;
        }

        if (day.equals(LocalDate.now())) {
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
        BigDecimal total = NumberUtil.mul(realityYield, SAH);
        // 出勤人数*出勤时间
        BigDecimal peopleWorkMinTotal = NumberUtil.mul(efficiencyPeopleNum, workingHour);

        // 返回效率  效率=（产量*SAH）/（出勤人数*出勤时间）
        return peopleWorkMinTotal.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : NumberUtil.mul(NumberUtil.div(total, peopleWorkMinTotal, 2), 100);
    }

    /**
     * 当日员工产量统计
     *
     * @param lineId
     * @return
     */
    @Override
    public JSONArray employeeOutputStatistics(String lineId) {
        JSONArray responseJa = new JSONArray();

        // 根据日期产线分组查询用户信息
        Map<String, Integer> sumMap = yieldDayService.groupByDateLineUser(LocalDate.now(), lineId);
        if (MapUtil.isEmpty(sumMap)) {
            return responseJa;
        }

        sumMap = sumMap.entrySet().stream()
                .sorted(Collections.reverseOrder(Map.Entry.comparingByValue()))
                .collect(Collectors.toMap(x -> x.getKey(), x -> x.getValue(), (x1, x2) -> x2, LinkedHashMap::new));

        for (Map.Entry<String, Integer> entry : sumMap.entrySet()) {
            JSONObject responseJb = new JSONObject();
            // 员工姓名
            responseJb.put("userName", entry.getKey());
            // 实际产量
            responseJb.put("practicalQuantity", entry.getValue());
            responseJa.add(responseJb);
        }

        return responseJa;
    }


    /**
     * @describe 在产款式信息
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @Override
    public JSONArray inProductionModelInfo(String lineId) {
        JSONArray responseArray = new JSONArray();

        // 根据产线查询对应看板详情信息
        List<KanbanMaintainDetail> detailList = detailBiz.queryList(KanbanMaintainDetailQueryDto.builder()
                .lineId(lineId).maintainDate(LocalDate.now()).build());

        if (CollUtil.isEmpty(detailList)) {
            return responseArray;
        }

        List<String> modelCodeList = detailList.stream().map(KanbanMaintainDetail::getModelCode).collect(Collectors.toList());
        if (CollUtil.isEmpty(modelCodeList)) {
            return responseArray;
        }
        // 查询该产线当前这些款式的人机排位
        List<Rank> rankList = rankBiz.queryList(RankQueryDto.builder().lineId(lineId).modelCodeList(modelCodeList).build());
        if (CollUtil.isEmpty(rankList)) {
            return responseArray;
        }
        // 款号 以及对应的人机排位
        Map<String, List<Rank>> rankMap = rankList.stream().collect(Collectors.groupingBy(Rank::getModelCode));

        // 根据款号 获取货号信息
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap = getModelColourGroupMap(detailList);
        //获取当前得产线信息
        Line line = lineBiz.queryById(lineId);

        //获取上班时间
        CalendarSettingDeptViewDto calendar = getCalendar(line);


        // 初始化数据内容
        for (KanbanMaintainDetail detail : detailList) {
            List<Rank> ranks = rankMap.get(detail.getModelCode());
            // 如果该款式对应的人机排位 全部属于已完成状态，则看班上不展示该款式信息
            boolean isDoneBool = ranks.stream().allMatch(item -> RankStatus.DONE.getCode().equals(item.getStatus()));
            if (isDoneBool) {
                continue;
            }

            //组装初始化数据
            JSONObject responseJb = handleInitResponseJb(lineId, detail, calendar, modelColourGroupMap);

            responseArray.add(responseJb);
        }
        //以上效率只计算了单款的效率，最后还需要做和
        handleVoSetTodayEfficiency(responseArray);
        return responseArray;
    }

    private JSONObject handleInitResponseJb(String lineId, KanbanMaintainDetail detail, CalendarSettingDeptViewDto calendar, Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap) {
        JSONObject responseJb = new JSONObject();
        // 款号
        responseJb.put("modelCode", detail.getModelCode());
        // 产品
        responseJb.put("styleClassifyName", detail.getStyleClassifyName());

        // 分配数
        Integer allotmentQuantity = detail.getAllotmentQuantity() == null ? 0 : detail.getAllotmentQuantity();
        responseJb.put("allotmentQuantity", allotmentQuantity);

        // 完成数(以组检完成为准根据款式汇总)
        Integer finishQuantity = yieldDayService.sumYieldDayByLineModelCode(lineId, detail.getModelCode(),
                null, LocalDate.now());
        responseJb.put("finishQuantity", finishQuantity);

        // 转款倍率(挂片第一件出站时间到组检出站时间/SAH)
        responseJb.put("transferRatio", 2.17);

        // 款上线时间以裁片第一次上架为准
        HangerSingleFlowQueryDto querySingleFlowDto = HangerSingleFlowQueryDto.builder()
                .eqLineId(lineId).modelCode(detail.getModelCode()).build();
        querySingleFlowDto.setSortColumn("+updateTime");

        SingleFlow singleFlow = singleFlowService.queryByModel(querySingleFlowDto);
        if (Optional.ofNullable(singleFlow).isEmpty()) {
            responseJb.put("firstPutOnTime", LocalDate.now().format(formatter));
        } else {
            responseJb.put("firstPutOnTime", singleFlow.getUpdateTime().toLocalDate().format(formatter));
        }


        // 总比例(当前款式当前班组完成数/分配数*100%)
        if (allotmentQuantity > 0) {
            responseJb.put("aggregateScheduling", finishQuantity * 100 / allotmentQuantity);
        } else {
            responseJb.put("aggregateScheduling", 100);
        }

        // 今日目标
        Integer dailyTargetQuantity = detail.getDailyTargetQuantity() == null ? 0 : detail.getDailyTargetQuantity();
        responseJb.put("dailyTargetQuantity", dailyTargetQuantity);

        // 今日已经生产
        Integer producedQuantity = yieldDayService.sumYieldDayByLineModelCode(lineId, detail.getModelCode(),
                LocalDate.now(), LocalDate.now());
        responseJb.put("producedQuantity", producedQuantity);

        // 今日不良品
        // Integer badProductQuantity = overhaulFlawService.queryDayFlawTestNum(lineId);
        // responseJb.put("badProductQuantity", badProductQuantity);

        // 7:30-21:30 10个小数今日效率(今日目标数量/【工作时间(h)*60】累计分钟产量和/累计分钟计划数量和*100%)
//            responseJb.put("todayEfficiency", computeTodayEfficiency(dailyTargetQuantity, producedQuantity));
        responseJb.put("todayEfficiency", getEfficiencyNew(lineId, LocalDate.now(), detail, producedQuantity));

        //当前时间得目前量
        double currentTimeTargetQuantity = computeTodayEfficiencyNumNew(dailyTargetQuantity, calendar, LocalDate.now());


        // 今日目标(达成率) 修改为当前目标达成率
        if (dailyTargetQuantity > 0) {
            responseJb.put("todayAggregateScheduling", new BigDecimal(producedQuantity).divide(BigDecimal.valueOf(currentTimeTargetQuantity), 2, RoundingMode.HALF_UP).multiply(new BigDecimal(100)));
        } else {
            responseJb.put("todayAggregateScheduling", 0);
        }

        // 领裁数量 (总)
        if (modelColourGroupMap.containsKey(detail.getModelId())) {
            Integer quantity = getCuttingQuantity(lineId, detail, modelColourGroupMap);
            responseJb.put("leadingCuttingQuantity", quantity);
        } else {
            responseJb.put("leadingCuttingQuantity", 0);
        }

        // 挂片数 (总)
        List<YieldDay> yieldDays = yieldDayService.queryList(YieldDayQueryDto.builder()
                .rankLineId(lineId)
                .eqModelCode(detail.getModelCode())
                .eqProcessLibCode("G01")
                .isDateSearch(false)
                .build());
        if (CollUtil.isNotEmpty(yieldDays)) {
            int monthlyInputs = yieldDays.stream().mapToInt(YieldDay::getDayNum).sum();
            responseJb.put("hangingPiecesQuantity", monthlyInputs);
        } else {
            responseJb.put("hangingPiecesQuantity", 0);
        }

        // 上线天数 取对应款对应班组第一件良品数产生日期-今日（扣减周末）
        long daysOnline = getDaysOnline(lineId, detail);
        responseJb.put("daysOnline", daysOnline);
        return responseJb;
    }

    private static void handleVoSetTodayEfficiency(JSONArray responseArray) {
        if (CollUtil.isNotEmpty(responseArray) && responseArray.size() > 1) {
            BigDecimal realEfficiency = new BigDecimal(0);
            for (int i = 0; i < responseArray.size(); i++) {
                JSONObject tmpObj = responseArray.getJSONObject(i);
                realEfficiency = realEfficiency.add(new BigDecimal(tmpObj.getString("todayEfficiency")));
            }
            for (int i = 0; i < responseArray.size(); i++) {
                JSONObject tmpObj = responseArray.getJSONObject(i);
                tmpObj.put("todayEfficiency", realEfficiency);
            }
        }
    }

    private long getDaysOnline(String lineId, KanbanMaintainDetail detail) {
        List<YieldDay> yieldDayList = yieldDayService.queryList(YieldDayQueryDto.builder()
                .rankLineId(lineId)
                .eqModelCode(detail.getModelCode())
                .eqProcessLibCode("J01")
                .isDateSearch(false)
                .build());
        if (CollUtil.isNotEmpty(yieldDayList)) {
            // 时间正序获取上线第一天的时间
            YieldDay yieldDay = yieldDayList.stream().sorted(Comparator.comparing(YieldDay::getDayDate)).distinct().findFirst().orElse(null);
            if (yieldDay == null) {
                return 0;
            } else {
                long daysOnline = getDaysExcludingSundays(yieldDay.getDayDate(), LocalDate.now());
                return daysOnline;
            }
        } else {
            return 0;
        }
    }

    private Integer getCuttingQuantity(String lineId, KanbanMaintainDetail detail, Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap) {
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = modelColourGroupMap.get(detail.getModelId());
        List<String> articleNoList = modelColourGroupViewDtos.stream().map(ModelColourGroupViewDto::getColourArticleNo).distinct().toList();
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("articleNoList", articleNoList);
        paramMap.put("lineId", lineId);

        List<HangerReceiveSummaryViewDto> hangerReceiveSummaryViewDtoList = mesApi.queryHangerReceiveSummaryList(paramMap);
        if (CollUtil.isNotEmpty(hangerReceiveSummaryViewDtoList)) {
            Integer quantity = hangerReceiveSummaryViewDtoList.stream().map(HangerReceiveSummaryViewDto::getNum).reduce(Integer::sum).orElse(0);
            return quantity;
        } else {
            Integer leadingCutting = receiveLogBiz.queryArticleNoListSum(lineId, articleNoList);
            if (leadingCutting == null) {
                leadingCutting = 0;
            }
            return leadingCutting;
        }
    }

    /**
     * 获取日历
     *
     * @param line 线
     * @return {@link CalendarSettingDeptViewDto }
     */
    private CalendarSettingDeptViewDto getCalendar(Line line) {
        CalendarSettingDeptViewDto calendar = null;
        Map<String, Object> param = new HashMap<>();
        param.put("accountDeptId", line.getDeptId());
        param.put("solarCalendarTime", LocalDate.now());
        List<CalendarSettingDeptViewDto> calendarList = mesApi.queryCalendarSettingDeptList(param);
        if (CollUtil.isNotEmpty(calendarList)) {
            calendar = calendarList.get(0);
        }
        return calendar;
    }

    /**
     * 获得领裁数量
     *
     * @param paramMap 参数图
     * @return {@link Integer }
     * @author lifuhao
     * @date 2024/11/14 16:40:05
     */
    private Integer getLeadingCuttingQuantity(Map<String, Object> paramMap) {
        List<HangerReceiveSummaryViewDto> hangerReceiveSummaryViewDtoList = mesApi.queryHangerReceiveSummaryList(paramMap);

        if (CollUtil.isNotEmpty(hangerReceiveSummaryViewDtoList)) {
            return hangerReceiveSummaryViewDtoList.stream()
                    .filter(HangerReceiveSummaryViewDto::getIsCorrection)
                    .map(HangerReceiveSummaryViewDto::getNum)
                    .reduce(Integer::sum)
                    .orElse(0);
        } else {
            List<ReceiveLogViewDto> receiveLogViewDtos = mesApi.queryReceiveLogList(paramMap);
            return CollUtil.isNotEmpty(receiveLogViewDtos)
                    ? receiveLogViewDtos.stream()
                    .map(ReceiveLogViewDto::getNum)
                    .reduce(Integer::sum)
                    .orElse(0)
                    : 0;
        }
    }

    /**
     * 获取模型颜色组图
     *
     * @param detailList 明细表
     * @return {@link Map }<{@link String }, {@link List }<{@link ModelColourGroupViewDto }>>
     */
    private Map<String, List<ModelColourGroupViewDto>> getModelColourGroupMap(List<KanbanMaintainDetail> detailList) {
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap = new HashMap<>();
        List<String> modelIdList = detailList.stream().map(KanbanMaintainDetail::getModelId).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(modelIdList)) {
            Map<String, Object> paramMap = new HashMap<>();
            paramMap.put("modelIdList", modelIdList);
            List<ModelColourGroupViewDto> modelColourGroupViewDtos = mesApi.queryColourGroupList(paramMap);
            if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
                modelColourGroupMap = modelColourGroupViewDtos.stream().collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId));
            }
        }
        return modelColourGroupMap;
    }

    /**
     * 获取两个时间区间 不包含周日
     *
     * @param dayDate 第一个日期
     * @return long
     * @author lifuhao
     * @date 2024/10/29 16:41:56
     */
    private static long getDaysExcludingSundays(LocalDate dayDate, LocalDate now) {
        // 判断当前日期和DayDate日期相差多少天
        long totalDays = ChronoUnit.DAYS.between(dayDate, now);

        // 获取不包括周日的日期数量
        return Stream.iterate(dayDate, date -> date.plusDays(1))
                .limit(totalDays + 1) // +1 以包含当前日期
                .filter(date -> date.getDayOfWeek().getValue() != 7) // 过滤出不是周日的日期
                .count();
    }

    /**
     * @describe 人机排位图
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @Override
    public JSONObject hangerRank(String lineId) {
        // 根据产线查询对应的站位信息
        List<Station> stationList = stationService.queryListByLine(lineId);

        JSONObject responseJb = new JSONObject();
        JSONArray responseJa = new JSONArray();
        for (Station station : stationList) {
            JSONObject jb = new JSONObject();
            // 姓名
            jb.put("userName", station.getCurrentUserName());

            // 站位号
            jb.put("stationNum", station.getStationCode());

            // 在制品数量
            jb.put("inProductionQuantity", station.getCurrentVolume() + "/" + station.getMaxVolume());

            // 1正常 2满站 3停用
            switch (station.getStationStatus()) {
                case "0":
                    jb.put("state", 0);
                    jb.put("stateName", "停用");
                    break;
                case "2":
                    jb.put("state", 2);
                    jb.put("stateName", "满站");
                    break;
                default:
                    jb.put("state", 1);
                    jb.put("stateName", "正常");
            }

            responseJa.add(jb);
        }

        responseJb.put("list", responseJa);

        // 今日出勤数
        KanbanMaintain kanbanMaintain = maintainBiz.queryByModel(KanbanMaintainQueryDto.builder()
                .lineId(lineId).maintainDate(LocalDate.now()).build());

        // 出勤人数
        if (kanbanMaintain != null) {
            responseJb.put("attendance", kanbanMaintain.getAttendance());
        } else {
            responseJb.put("attendance", 0);
        }

        // 总WIP数
        if (CollUtil.isNotEmpty(stationList)) {
            responseJb.put("wipAmount", stationList.stream().mapToInt(Station::getCurrentVolume).sum());
        } else {
            responseJb.put("wipAmount", 0);
        }

        // 总站位数
        if (CollUtil.isNotEmpty(stationList)) {
            responseJb.put("totalStationNum", stationList.size());
        } else {
            responseJb.put("totalStationNum", 0);
        }

        // 实际使用站位
        if (CollUtil.isNotEmpty(stationList)) {
            responseJb.put("actualStationNum", stationList.stream().filter(station ->
                    StrUtil.isNotBlank(station.getCurrentUserId())).count());
        } else {
            responseJb.put("actualStationNum", 0);
        }

        return responseJb;
    }

    /**
     * @describe 不良指标分布
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @Override
    public JSONArray badIndicator(String lineId) {
        // 根据产线查询当日线内4大疵点+合格信息
        Map<String, Integer> overhaulFlawMap = overhaulFlawService.queryDayFlawTestRate(lineId,
                LocalDateTimeUtil.getDayStart(LocalDateTime.now()), LocalDateTimeUtil.getDayEnd(LocalDateTime.now()));

        // 封装前端返回格式
        JSONArray responseJa = new JSONArray();
        for (Map.Entry<String, Integer> entry : overhaulFlawMap.entrySet()) {
            JSONObject responseJb = new JSONObject();
            responseJb.put("badProblem", entry.getKey());
            // 不良指标分布于合格率默认98%为最高值
            if (entry.getValue() > 98) {
                responseJb.put("badRate", 98);
            } else {
                responseJb.put("badRate", entry.getValue());
            }
            responseJa.add(responseJb);
        }

        return responseJa;
    }

    /**
     * @describe 近7天有产量的良品率的趋势
     * @author sxm
     * @date 2024/1/2 13:40
     **/
    @Override
    public JSONArray standardTendency(String lineId) {
        // 最近有组检产量的7天，包含今日
        List<LocalDate> localDateList = yieldDayService.queryLastYieldDay(lineId);
        // 查询返回的是降序的时间，看板展示的升序
        localDateList = localDateList.stream().sorted(Comparator.comparing(Function.identity())).collect(Collectors.toList());
        // 封装7日产量结构体
        JSONArray responseJa = new JSONArray();
        for (LocalDate day : localDateList) {
            JSONObject responseJb = new JSONObject();
            // 日期
            responseJb.put("date", day.format(DateTimeFormatter.ofPattern("MM/dd")));
            // 不良品数
            LocalDateTime dateTime = day.atTime(LocalTime.now());
            Map<String, Integer> overhaulFlawMap = overhaulFlawService.queryDayFlawTestRate(lineId,
                    LocalDateTimeUtil.getDayStart(dateTime), LocalDateTimeUtil.getDayEnd(dateTime));

            // 合格率
            if (overhaulFlawMap.isEmpty() || Objects.isNull(overhaulFlawMap.get("合格")) || overhaulFlawMap.get("合格") <= 0) {
                responseJb.put("standardQuantity", 0);
            } else {
                responseJb.put("standardQuantity", overhaulFlawMap.get("合格"));
            }

            responseJa.add(responseJb);

        }
        return responseJa;
    }

    /**
     * 近七天生产情况 车间级别 看板数据
     *
     * @param worktype 车间唯一标识 0:全部产线（1-16）,1:A区 (1-5) 2:B区 (6-10) 3:C区 (11-16)
     * @return
     */
    @Override
    public JSONArray sevenDayProduction(Integer worktype) {
        JSONArray responseJa = new JSONArray();

        if (worktype == null) {
            return responseJa;
        }

        // 根据车间类型查询产线列表
        List<String> lineIdListByCode = ClassRoom.getLineIdListByCode(worktype);

        if (CollUtil.isEmpty(lineIdListByCode)) {
            //默认获取全部产线
            lineIdListByCode = ClassRoom.getAllLineId();
        }

        // 最近有组检产量的7天，包含今日  多条产线 按区
        List<LocalDate> localDateList = yieldDayService.queryLineIdsLastYieldDay(lineIdListByCode);

        if (CollUtil.isEmpty(localDateList)) {
            return responseJa;
        }

        // 查询PC端数据维护明细
        KanbanMaintainDetailQueryDto queryDto = KanbanMaintainDetailQueryDto.builder()
                .lineIdList(lineIdListByCode)
                .maintainDateList(localDateList)
                .build();
        queryDto.setSortColumn("+maintainDate");
        List<KanbanMaintainDetail> maintainDetailList = detailBiz.queryList(queryDto);
        if (CollUtil.isEmpty(maintainDetailList)) {
            return responseJa;
        }

        // 数据明细根据日期进行分组
        Map<LocalDate, List<KanbanMaintainDetail>> map = maintainDetailList.stream().collect(Collectors
                .groupingBy(KanbanMaintainDetail::getMaintainDate, LinkedHashMap::new, Collectors.toList()));

        List<String> finalLineIdListByCode = lineIdListByCode;
        // 遍历map中的每个日期和对应的列表
        map.forEach((date, list) -> {
            JSONObject responseJb = new JSONObject();

            // 目标数
            int dailyTargetQuantity = list.stream().filter(item -> item.getDailyTargetQuantity() != null)
                    .mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();

            // 如果是当天的则计算分钟数,否则取维护目标数量
            double minutesEfficiencyNum;
            if (date.equals(LocalDate.now())) {
                // 目标分钟数
                minutesEfficiencyNum = computeTodayEfficiencyNum(dailyTargetQuantity);
            } else {
                minutesEfficiencyNum = dailyTargetQuantity;
            }

            // 目标数
            responseJb.put("targetNum", minutesEfficiencyNum);

            // 实际产量(根据产线和时间统计产量(以组检完成为准))
            List<YieldDay> yieldDaysJ01 = yieldDayService.sumYieldDayByDateLineIn(date, date, finalLineIdListByCode, "J01");
            if (CollUtil.isNotEmpty(yieldDaysJ01)) {
                responseJb.put("completedQuantity", yieldDaysJ01.stream().mapToInt(YieldDay::getDayNum).sum());
            } else {
                responseJb.put("completedQuantity", 0);
            }

            // 日期
            responseJb.put("date", date.format(DateTimeFormatter.ofPattern("MM/dd")));

            responseJa.add(responseJb);
        });
        return responseJa;
    }

    /**
     * 车间月度汇总
     *
     * @param worktype 车间类型
     * @return
     */
    @Override
    public JSONArray workMonthSummary(Integer worktype) {
        LocalDate now = LocalDate.now();

        //获取当前月份第一天
        LocalDate firstDayOfMonth = now.withDayOfMonth(1);
        LocalDate lastDayOfLastMonth = now.with(TemporalAdjusters.lastDayOfMonth());

        JSONArray responseJa = new JSONArray();

        if (worktype == null) {
            return responseJa;
        }

        // 根据车间类型查询产线列表
        List<String> lineIdListByCode = ClassRoom.getLineIdListByCode(worktype);

        if (CollUtil.isEmpty(lineIdListByCode)) {
            //默认获取全部产线
            lineIdListByCode = ClassRoom.getAllLineId();
        }

        JSONObject responseJb = new JSONObject();

        // 当月投入数(取挂片报工数据)
        List<YieldDay> yearYieldDaysG = yieldDayService.sumYieldDayByDateLineIn(firstDayOfMonth, lastDayOfLastMonth, lineIdListByCode, "G01");
        if (CollUtil.isNotEmpty(yearYieldDaysG)) {
            int monthlyInputs = yearYieldDaysG.stream().mapToInt(YieldDay::getDayNum).sum();
            responseJb.put("monthlyInputs", monthlyInputs);
        } else {
            responseJb.put("monthlyInputs", 0);
        }

        // 当月总产量(根据产线和时间统计产量(以组检完成为准))
        int monthlyCompleted = 0;
        List<YieldDay> yearYieldDaysJ = yieldDayService.sumYieldDayByDateLineIn(firstDayOfMonth, lastDayOfLastMonth, lineIdListByCode, "J01");
        if (CollUtil.isNotEmpty(yearYieldDaysJ)) {
            monthlyCompleted = yearYieldDaysJ.stream().mapToInt(YieldDay::getDayNum).sum();
            responseJb.put("monthlyCompleted", monthlyCompleted);
        } else {
            responseJb.put("monthlyCompleted", 0);
        }


        // 查询数据维护明细
        KanbanMaintainDetailQueryDto queryDto = KanbanMaintainDetailQueryDto.builder()
                .lineIdList(lineIdListByCode)
                .startMaintainDate(firstDayOfMonth)
                .endMaintainDate(lastDayOfLastMonth)
                .build();
        List<KanbanMaintainDetail> maintainDetailList = detailBiz.queryList(queryDto);

        if (CollUtil.isNotEmpty(maintainDetailList)) {
            int monthlyTargets = maintainDetailList.stream().filter(item -> item.getDailyTargetQuantity() != null).mapToInt(item
                    -> item.getDailyTargetQuantity()).sum();

            int monthlyPacked = maintainDetailList.stream().filter(item -> item.getPackingQuantity() != null).mapToInt(item
                    -> item.getPackingQuantity()).sum();

            // 当月目标数
            if (monthlyTargets <= 0) {
                responseJb.put("monthlyTargets", 0);
            } else {
                responseJb.put("monthlyTargets", monthlyTargets);
            }

            // 当月包装数
            if (monthlyPacked <= 0) {
                responseJb.put("monthlyPacked", 0);
            } else {
                responseJb.put("monthlyPacked", monthlyPacked);
            }
            // 效率  当月产出数/当月目标数
            if (monthlyTargets > 0 || monthlyCompleted > 0) {
                responseJb.put("monthlyEfficiency", monthlyCompleted * 100 / monthlyTargets);
            } else {
                responseJb.put("monthlyEfficiency", 0);
            }
        } else {
            responseJb.put("monthlyPacked", 0);
            responseJb.put("monthlyTargets", 0);
            responseJb.put("monthlyEfficiency", 0);
        }

        responseJa.add(responseJb);
        return responseJa;

    }

    /**
     * 生产订单进度
     *
     * @param worktype
     * @return
     */
    @Override
    public JSONArray orderProgress(Integer worktype) {

        LocalDate now = LocalDate.now();
        // LocalDate now = now1.minusMonths(1).withDayOfMonth(15);
        JSONArray responseJa = new JSONArray();

        if (worktype == null) {
            return responseJa;
        }

        // 根据车间类型查询产线列表
        List<String> lineIdListByCode = ClassRoom.getLineIdListByCode(worktype);

        if (CollUtil.isEmpty(lineIdListByCode)) {
            //默认获取全部产线
            lineIdListByCode = ClassRoom.getAllLineId();
        }

        // 根据产线查询对应看板详情信息
        List<KanbanMaintainDetail> detailList = detailBiz.queryList(KanbanMaintainDetailQueryDto.builder()
                .lineIdList(lineIdListByCode).maintainDate(now.plusDays(-1)).build());

        if (CollUtil.isEmpty(detailList)) {
            return responseJa;
        }

        List<String> modelidList = detailList.stream().map(KanbanMaintainDetail::getModelId).collect(Collectors.toList());

        // 获取款式订单详情
        Map<String, List<OrderDetailsViewDto>> orderDetailsMap = getOrderDetailsMap(modelidList);


        List<String> modelCodeList = detailList.stream().map(KanbanMaintainDetail::getModelCode).collect(Collectors.toList());
        if (CollUtil.isEmpty(modelCodeList)) {
            return responseJa;
        }

        // 获取产出数  key:款号
        Map<String, List<YieldDay>> modelyieldDaysJMap = getYieldDayByProcessLibCodeMap(now, lineIdListByCode, "J01", "0");

        // 投入数  key:款号
        Map<String, List<YieldDay>> modelyieldDaysGMap = getYieldDayByProcessLibCodeMap(now, lineIdListByCode, "G01", "0");

        // 初始化数据内容
        for (KanbanMaintainDetail detail : detailList) {

            JSONObject responseJb = new JSONObject();
            // 1.款号
            responseJb.put("modelCode", detail.getModelCode());

            long orderqty = 0;
            // 2.订单数
            if (orderDetailsMap.containsKey(detail.getModelId())) {
                orderqty = orderDetailsMap.get(detail.getModelId()).stream().mapToLong(OrderDetailsViewDto::getNumber).sum();
            }
            responseJb.put("orderqty", orderqty);

            // 3.分配数
            Integer allotmentQuantity = detail.getAllotmentQuantity() == null ? 0 : detail.getAllotmentQuantity();
            responseJb.put("distributionqty", allotmentQuantity);

            // 4.完成数
            Integer outputqty = 0;
            if (modelyieldDaysJMap.containsKey(detail.getModelCode())) {
                outputqty = modelyieldDaysJMap.get(detail.getModelCode()).stream().mapToInt(YieldDay::getDayNum).sum();
            }
            responseJb.put("outputqty", outputqty);

            // 5.投入数(取挂片报工数据)
            Integer inputsqty = 0;
            if (modelyieldDaysGMap.containsKey(detail.getModelCode())) {
                inputsqty = modelyieldDaysGMap.get(detail.getModelCode()).stream().mapToInt(YieldDay::getDayNum).sum();
            }
            responseJb.put("inputsqty", inputsqty);

            // 后道入库数
            Integer afterStorageQuantity = detail.getAfterStorageQuantity() == null ? 0 : detail.getAfterStorageQuantity();
            // 包装完成数
            Integer packingQuantity = detail.getPackingQuantity() == null ? 0 : detail.getPackingQuantity();

            // 6.完成率   产出数/分配数
            if (allotmentQuantity > 0) {
                responseJb.put("completionRate", outputqty * 100 / allotmentQuantity);
            } else {
                responseJb.put("completionRate", 0);
            }

            // 7.后道入库数
            responseJb.put("afterStorageQty", afterStorageQuantity);
            // 8.包装完成数
            responseJb.put("packingQty", packingQuantity);
            // 9.包装WIP
            responseJb.put("packingWip", afterStorageQuantity - packingQuantity);


            // 10.合格率 款式级别  合格数/产出数
            putQualificationRate(detail, modelyieldDaysJMap, outputqty, responseJb);
            responseJa.add(responseJb);
        }

        return responseJa;
    }

    /**
     * 输入合格率
     *
     * @param detail             细节
     * @param modelyieldDaysJMap 模型产量天数jmap
     * @param outputqty          输出数量
     * @param responseJb         响应jb
     */
    private void putQualificationRate(KanbanMaintainDetail detail, Map<String, List<YieldDay>> modelyieldDaysJMap, Integer outputqty, JSONObject responseJb) {
        if (modelyieldDaysJMap.containsKey(detail.getModelCode())) {
            List<YieldDay> yieldDayList = modelyieldDaysJMap.get(detail.getModelCode());
            int qualifiedQuantity = yieldDayList.stream().filter(item -> item.getDayNum() != null).mapToInt(item
                    -> item.getDayNum()).sum();

            if (outputqty > 0 && qualifiedQuantity > 0) {
                responseJb.put("qualificationRate", qualifiedQuantity * 100 / outputqty);
            } else {
                responseJb.put("qualificationRate", "0");
            }
        }
    }

    /**
     * 获取订单详细信息图
     *
     * @param modelidList 模型ID列表
     * @return {@link Map }<{@link String }, {@link List }<{@link OrderDetailsViewDto }>>
     */
    private Map<String, List<OrderDetailsViewDto>> getOrderDetailsMap(List<String> modelidList) {
        Map<String, Object> paraMap = new HashMap<>();
        paraMap.put("styleIdList", modelidList);
        List<OrderDetailsViewDto> orderDetailsViewDtos = mesApi.queryOrderHttpList(paraMap);
        Map<String, List<OrderDetailsViewDto>> orderDetailsMap = new HashMap<>();
        if (CollUtil.isNotEmpty(orderDetailsViewDtos)) {
            orderDetailsMap = orderDetailsViewDtos
                    .stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getStyleId, Collectors.toList()));
        }
        return orderDetailsMap;
    }

    /**
     * // 根据不同工序获取当日车间 数量 并根据款号分组
     *
     * @param now
     * @param lineIdListByCode
     * @param processLibCode
     * @param type             0:按款号分组 1:按班组分组
     * @return
     */
    private Map<String, List<YieldDay>> getYieldDayByProcessLibCodeMap(LocalDate now, List<String> lineIdListByCode, String processLibCode, String type) {
        // 根据不同工序获取当日车间 数量 并根据款号分组
        List<YieldDay> yieldDays = yieldDayService
                .queryList(YieldDayQueryDto
                        .builder()
                        .startDayDate(now)
                        .endDayDate(now)
                        .lineIdList(lineIdListByCode)
                        .eqProcessLibCode(processLibCode)
                        .build()
                );
        Map<String, List<YieldDay>> modelcodeYieldDays = new HashMap<>();
        if (CollUtil.isNotEmpty(yieldDays)) {
            if (type.equals("0")) {
                modelcodeYieldDays = yieldDays.stream().collect(Collectors.groupingBy(YieldDay::getModelCode));
            } else {
                modelcodeYieldDays = yieldDays.stream().collect(Collectors.groupingBy(YieldDay::getLineId, Collectors.toList()));
            }
        }
        return modelcodeYieldDays;
    }

    /**
     * 当日班组生产情况
     *
     * @param worktype
     * @return
     */
    @Override
    public JSONArray teamWorkProduction(Integer worktype) {
        LocalDate now = LocalDate.now();
        //LocalDate now = now1.minusMonths(1).withDayOfMonth(15);
        JSONArray responseJa = new JSONArray();

        if (worktype == null) {
            return responseJa;
        }

        // 根据车间类型查询产线列表
        List<String> lineIdListByCode = ClassRoom.getLineIdListByCode(worktype);

        if (CollUtil.isEmpty(lineIdListByCode)) {
            //默认获取全部产线
            lineIdListByCode = ClassRoom.getAllLineId();
        }

        List<Line> lines = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdListByCode).build());

        // 获取PC数据维护信息
        Map<String, List<KanbanMaintain>> todaykanbanMap = getKanbanMaintainListMap(now, lineIdListByCode);
        if (CollUtil.isEmpty(todaykanbanMap)) {
            return responseJa;
        }

        // 获取昨日数据维护信息
        LocalDate yesterdayDate = now.plusDays(-1);
        Map<String, List<KanbanMaintain>> yesterDaykanbanMap = getKanbanMaintainListMap(yesterdayDate, lineIdListByCode);


        // 查询PC数据维护明细
        KanbanMaintainDetailQueryDto queryDto = KanbanMaintainDetailQueryDto.builder()
                .lineIdList(lineIdListByCode)
                .startMaintainDate(now)
                .build();
        Map<String, List<KanbanMaintainDetail>> kanbanMaintainDetailMap = detailBiz.queryList(queryDto)
                .stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getLineId, Collectors.toList()));

        // 车缝wip
        List<Station> stations = stationBiz.queryList(HangerStationQueryDto.builder().lineIdList(lineIdListByCode).build());
        Map<String, List<Station>> stationMap = stations.stream().collect(Collectors.groupingBy(Station::getLineId, Collectors.toList()));

        // 昨日产量
        Map<String, List<YieldDay>> yesterdayYieldDaysMapJ = getYieldDayByProcessLibCodeMap(yesterdayDate, lineIdListByCode, "J01", "1");

        // 今日投入
        Map<String, List<YieldDay>> todayYieldDaysMapG = getYieldDayByProcessLibCodeMap(now, lineIdListByCode, "G01", "1");

        // 今日产量
        Map<String, List<YieldDay>> todayYieldDaysJMap = getYieldDayByProcessLibCodeMap(now, lineIdListByCode, "J01", "1");

        // 合格率 key:lineId value:合格率
        Map<String, Integer> overhaulRateMap = overhaulFlawService.queryFlawAnalysisMapByLineIdList(lineIdListByCode, now);

        for (Line line : lines) {
            JSONObject responseJb = new JSONObject();
            // 1.班组名称
            responseJb.put("lineName", line.getLineName());

            // 今日班组对应的维护信息
            List<KanbanMaintain> kanbanMaintainList = new ArrayList<>();
            if (todaykanbanMap.containsKey(line.getId())) {
                kanbanMaintainList = todaykanbanMap.get(line.getId());
            }
            if (CollUtil.isEmpty(kanbanMaintainList)) {
                continue;
            }
            KanbanMaintain kanbanMaintain = kanbanMaintainList.get(0);

            // 2.出勤数
            putAttendanceCount(kanbanMaintain, responseJb);

            // 3.今日投入(取挂片报工数据)
            putInvestToday(line, todayYieldDaysMapG, responseJb);

            // 4.今日产量(根据产线和时间统计产量(以组检完成为准))
            int outputqty = 0;
            if (todayYieldDaysJMap.containsKey(line.getId())) {
                List<YieldDay> yieldDayList = todayYieldDaysJMap.get(line.getId());
                outputqty = yieldDayList.stream().filter(item -> item.getDayNum() != null).mapToInt(YieldDay::getDayNum).sum();
            }
            responseJb.put("outputqty", outputqty);

            // 班组对应的PC数据维护明细
            List<KanbanMaintainDetail> maintainDetailList = new ArrayList<>();
            if (kanbanMaintainDetailMap.containsKey(line.getId())) {
                maintainDetailList = kanbanMaintainDetailMap.get(line.getId());
            }
            putTargetAndRate(maintainDetailList, responseJb, outputqty);

            // 8.合格率
            if (overhaulRateMap.containsKey(line.getId())) {
                responseJb.put("qualificationRate", Math.ceil(overhaulRateMap.get(line.getId())) + "%");
            } else {
                responseJb.put("qualificationRate", 0 + "%");
            }

            List<KanbanMaintain> yesterDaykanbanList = yesterDaykanbanMap.get(line.getId());
            if (CollUtil.isEmpty(yesterDaykanbanList)) {
                responseJb.put("yesterdaysqty", 0);
            } else {
                KanbanMaintain yesterDaykanban = yesterDaykanbanList.get(0);
                // 9.昨日台产 昨日产量/昨日出勤人数
                int yesterdayQuantity = 0;
                if (yesterdayYieldDaysMapJ.containsKey(line.getId())) {
                    List<YieldDay> yieldDayList = yesterdayYieldDaysMapJ.get(line.getId());
                    yesterdayQuantity = yieldDayList.stream().filter(item -> item.getDayNum() != null).mapToInt(YieldDay::getDayNum).sum();
                }
                if (yesterDaykanban != null && yesterDaykanban.getAttendance() != null
                        && yesterDaykanban.getAttendance().compareTo(0) > 0) {
                    responseJb.put("yesterdaysqty", Math.ceil((double) yesterdayQuantity / (double) kanbanMaintain.getAttendance()));
                } else {
                    responseJb.put("yesterdaysqty", 0);
                }
            }

            // 根据产线查询对应的站位信息
            setSewingWip(line, stationMap, responseJb);
            responseJa.add(responseJb);
        }
        return responseJa;
    }

    private static void setSewingWip(Line line, Map<String, List<Station>> stationMap, JSONObject responseJb) {
        List<Station> stationList = new ArrayList<>();
        if (stationMap.containsKey(line.getId())) {
            stationList = stationMap.get(line.getId())
                    .stream().filter(station -> !Objects.equals(station.getStationTypeCode(), StationType.BIAN_GUI.getCode())
                            && !Objects.equals(station.getStationTypeCode(), StationType.WEI_XIU.getCode())
                            && !Objects.equals(station.getStationTypeCode(), StationType.SHANG_CAI.getCode()))
                    .collect(Collectors.toList());
        }

        // 10.总WIP数 当前班组下所有站位的总衣架数
        if (CollUtil.isNotEmpty(stationList)) {
            responseJb.put("sewingWip", stationList.stream().mapToInt(Station::getCurrentVolume).sum());
        } else {
            responseJb.put("sewingWip", 0);
        }
    }

    /**
     * 设定目标和比率
     *
     * @param maintainDetailList 维护详细列表
     * @param responseJb         响应jb
     * @param outputqty          输出数量
     */
    private void putTargetAndRate(List<KanbanMaintainDetail> maintainDetailList, JSONObject responseJb, Integer outputqty) {
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            int targetNum = maintainDetailList.stream().filter(item -> item.getDailyTargetQuantity() != null).mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
            // 5.今日目标
            if (targetNum > 0) {
                // 上班时间暂定写死 9.5 小时
                double dayhour = 9.5;
                double completionRate = dayhour * 100 / targetNum;
                // 6.达成率  当日上班时间/目标产量=节拍时间   按节拍时间递增
                responseJb.put("completionRate", Math.ceil(completionRate) + "%");

                responseJb.put("targetNum", targetNum);
            } else {
                responseJb.put("targetNum", 0);
                responseJb.put("completionRate", 0 + "%");
            }

            // 7.效率 当日产量/当日目标数
            if (targetNum > 0 || outputqty > 0) {
                responseJb.put("efficiency", Math.ceil(outputqty * 100 / targetNum) + "%");
            } else {
                responseJb.put("efficiency", 0 + "%");
            }
        } else {
            responseJb.put("targetNum", 0);
            responseJb.put("efficiency", 0 + "%");
            responseJb.put("completionRate", 0 + "%");
        }
    }

    /**
     * 立即投资
     *
     * @param line               线
     * @param todayYieldDaysMapG 今日收益日地图
     * @param responseJb         响应jb
     */
    private void putInvestToday(Line line, Map<String, List<YieldDay>> todayYieldDaysMapG, JSONObject responseJb) {
        Integer investToday = 0;
        if (todayYieldDaysMapG.containsKey(line.getId())) {
            List<YieldDay> yieldDayList = todayYieldDaysMapG.get(line.getId());
            investToday = yieldDayList.stream().filter(item -> item.getDayNum() != null).mapToInt(YieldDay::getDayNum).sum();
        }
        responseJb.put("inputsqty", investToday);
    }

    /**
     * 统计出勤人数
     *
     * @param kanbanMaintain 看板维护
     * @param responseJb     响应jb
     */
    private void putAttendanceCount(KanbanMaintain kanbanMaintain, JSONObject responseJb) {
        if (kanbanMaintain != null) {
            responseJb.put("attendanceCount", kanbanMaintain.getAttendance());
        } else {
            responseJb.put("attendanceCount", 0);
        }
    }

    /**
     * 根据不同时间 获取PC数据维护信息主表 以班组分组
     *
     * @param now
     * @param lineIdListByCode
     * @return
     */
    private Map<String, List<KanbanMaintain>> getKanbanMaintainListMap(LocalDate now, List<String> lineIdListByCode) {
        Map<String, List<KanbanMaintain>> todaykanbanMap = new HashMap<>();
        List<KanbanMaintain> kanbanMaintains = maintainBiz.queryList(KanbanMaintainQueryDto.builder()
                .lineIdList(lineIdListByCode).maintainDate(now).build());
        if (CollUtil.isNotEmpty(kanbanMaintains)) {
            // 根据班组分组
            todaykanbanMap = kanbanMaintains.stream().collect(Collectors.groupingBy(k -> k.getLineId(), Collectors.toList()));
        }
        return todaykanbanMap;
    }

    /**
     * 车间生产异常信息
     *
     * @param worktype
     * @return
     */
    @Override
    public JSONArray abnormalInformation(Integer worktype) {
        LocalDate now = LocalDate.now();
        LocalDateTime startOfToday = now.atStartOfDay();
        LocalDateTime endOfToday = now.atTime(LocalTime.MAX);

        JSONArray responseJa = new JSONArray();

        if (worktype == null) {
            return responseJa;
        }

        // 根据车间类型查询产线列表
        List<String> lineIdListByCode = ClassRoom.getLineIdListByCode(worktype);

        if (CollUtil.isEmpty(lineIdListByCode)) {
            //默认获取全部产线
            lineIdListByCode = ClassRoom.getAllLineId();
        }

        // 查询产线信息
        List<Line> lines = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdListByCode).build());

        // 查询PC数据维护明细
        KanbanMaintainDetailQueryDto queryDto = KanbanMaintainDetailQueryDto.builder()
                .lineIdList(lineIdListByCode)
                .maintainDate(now)
                .build();

        List<KanbanMaintainDetail> kanbanMaintainDetails = detailBiz.queryList(queryDto);

        if (CollUtil.isEmpty(kanbanMaintainDetails)) {
            return responseJa;
        }

        // 根据产线分组
        Map<String, List<KanbanMaintainDetail>> kanbanMaintainDetailMapByLine = kanbanMaintainDetails
                .stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getLineId, Collectors.toList()));

        List<String> modelcodeList = kanbanMaintainDetails.stream().map(KanbanMaintainDetail::getModelCode).collect(Collectors.toList());


        // 根据产线查询当日线内4大疵点+合格信息  key:款号 value:四大疵点合格率
        Map<String, Integer> modelCodeDayFlawTestRateMap = overhaulFlawService.queryModelCodeDayFlawTestRate(modelcodeList,
                LocalDateTimeUtil.getDayStart(LocalDateTime.now()), LocalDateTimeUtil.getDayEnd(LocalDateTime.now()));


        // 检修疵点记录表
        List<OverhaulFlaw> overhaulFlawList = overhaulFlawService.queryList(OverhaulFlawQueryDto
                .builder()
                .modelCodeList(modelcodeList)
                .startCreateTime(startOfToday)
                .endCreateTime(endOfToday)
                .build()
        );

        // 缺货站号 占位有人但存货量少于3  过滤停用,未登录的站位
        Map<String, List<Station>> stationMap = getStationMap(lineIdListByCode);

        if (CollUtil.isEmpty(overhaulFlawList)) {
            return responseJa;
        }
        Map<Object, List<OverhaulFlaw>> objectListMap = overhaulFlawList.stream().collect(Collectors.groupingBy(OverhaulFlaw::getModelCode, Collectors.toList()));

        // 遍历所有产线
        for (Line line : lines) {
            List<KanbanMaintainDetail> kanbanMaintainDetailList = new ArrayList<>();
            if (kanbanMaintainDetailMapByLine.containsKey(line.getId())) {
                kanbanMaintainDetailList = kanbanMaintainDetailMapByLine.get(line.getId());
                if (CollUtil.isNotEmpty(kanbanMaintainDetailList)) {
                }
            }

            //1. 缺货站号
            putLineInfo(line, stationMap, responseJa);

            //2.返修次数 返修率
            for (KanbanMaintainDetail kanbanMaintainDetail : kanbanMaintainDetailList) {
                // 当前款的返修次数
                Integer repairQuantity = Objects.equals(kanbanMaintainDetail.getRepairQuantity(), null) ? 0 : kanbanMaintainDetail.getRepairQuantity();
                // 当前款的返修率小于
                Integer repairRateQuantity = Objects.equals(kanbanMaintainDetail.getRepairRateQuantity(), null) ? 0 : kanbanMaintainDetail.getRepairRateQuantity();

                Integer flawRateSum = 0;
                if (modelCodeDayFlawTestRateMap.containsKey(kanbanMaintainDetail.getModelCode())) {
                    flawRateSum = modelCodeDayFlawTestRateMap.get(kanbanMaintainDetail.getModelCode());
                }

                //小于四大返修合格率 显示到看板
                putRepairInfo(kanbanMaintainDetail, repairRateQuantity, flawRateSum, responseJa);

                List<OverhaulFlaw> overhaulFlaws = objectListMap.get(kanbanMaintainDetail.getModelCode());
                Map<String, List<OverhaulFlaw>> overhaulFlawMap = overhaulFlaws.stream().collect(Collectors.groupingBy(OverhaulFlaw::getProcessLibId, Collectors.toList()));
                for (String processLibId : overhaulFlawMap.keySet()) {
                    List<OverhaulFlaw> flawList = overhaulFlawMap.get(processLibId);
                    // 当前工序返修次数大于款式维护的返修次数
                    if (repairQuantity > 0 && repairQuantity < flawList.size()) {
                        JSONObject responseJb = new JSONObject();
                        responseJb.put("lineName", kanbanMaintainDetail.getLineName());
                        responseJb.put("typeName", "返修");
                        // 款号
                        responseJb.put("modelCode", kanbanMaintainDetail.getModelCode());
                        // 工序名称
                        responseJb.put("processName", flawList.get(0).getProcessLibName());
                        //返修次
                        responseJb.put("repairTimes", repairQuantity);

                        responseJa.add(responseJb);
                    }
                }
            }
        }

        return responseJa;
    }

    /**
     * 输入维修信息
     *
     * @param kanbanMaintainDetail 看板维护细节
     * @param repairRateQuantity   维修率数量
     * @param flawRateSum          缺陷率总和
     * @param responseJa           响应ja
     */
    private void putRepairInfo(KanbanMaintainDetail kanbanMaintainDetail, Integer repairRateQuantity, Integer flawRateSum, JSONArray responseJa) {
        if (repairRateQuantity > 0 && repairRateQuantity > flawRateSum) {
            JSONObject responseJb = new JSONObject();
            responseJb.put("lineName", kanbanMaintainDetail.getLineName());
            responseJb.put("typeName", "返修");
            // 款号
            responseJb.put("modelCode", kanbanMaintainDetail.getModelCode());
            //返修率
            responseJb.put("repair", repairRateQuantity);
            //工序
            responseJb.put("processName", "");

            responseJa.add(responseJb);
        }
    }

    /**
     * 输入行信息
     *
     * @param line       线
     * @param stationMap 车站地图
     * @param responseJa 响应ja
     */
    private void putLineInfo(Line line, Map<String, List<Station>> stationMap, JSONArray responseJa) {
        if (stationMap.containsKey(line.getId())) {
            List<Station> stationList = stationMap.get(line.getId());
            List<String> stationCodeList = new ArrayList<>();
            if (CollUtil.isNotEmpty(stationList)) {
                stationCodeList = stationList.stream().map(Station::getStationCode).distinct().collect(Collectors.toList());
            }
            JSONObject responseJb = new JSONObject();
            responseJb.put("lineName", line.getLineName());
            responseJb.put("typeName", "瓶颈");
            responseJb.put("lineCode", StrUtil.join("/", stationCodeList));
            responseJa.add(responseJb);
        }
    }

    /**
     * 获取车站地图
     *
     * @param lineIdListByCode 按代码列出行id
     * @return {@link Map }<{@link String }, {@link List }<{@link Station }>>
     */
    private Map<String, List<Station>> getStationMap(List<String> lineIdListByCode) {
        Map<String, List<Station>> stationMap = new HashMap<>();
        List<Station> stations = stationBiz.queryList(HangerStationQueryDto.builder().lineIdList(lineIdListByCode).build());
        if (CollUtil.isNotEmpty(stations)) {
            List<Station> stationList = stations.stream().filter(station -> Objects.equals(station.getStationStatus(), "1")
                    && station.getOnTrackVolume() < 3 && StrUtil.isNotBlank(station.getCurrentWorkNo())).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(stationList)) {
                stationMap = stationList.stream().collect(Collectors.groupingBy(Station::getLineId, Collectors.toList()));
            }
        }
        return stationMap;
    }

    /**
     * 工序产量平衡图
     *
     * @param lineId
     * @param modelCode
     * @return
     */
    @Override
    public Object yieldProcessLibBalance(String lineId, String modelCode) {
        if (StrUtil.isBlank(lineId) || StrUtil.isBlank(modelCode)) {
            return null;
        }

        // 根据款号和产线查询对应的款式ID
        KanbanMaintainDetailQueryDto queryDto = KanbanMaintainDetailQueryDto.builder()
                .lineId(lineId)
                .maintainDate(LocalDate.now())
                .modelCode(modelCode)
                .build();
        KanbanMaintainDetail detail = detailBiz.queryByModel(queryDto);

        if (Optional.ofNullable(detail).isEmpty()) {
            return null;
        }

        // 查询对应的款式工序
        YieldProcessLibBalanceQueryVo queryVo = YieldProcessLibBalanceQueryVo.builder()
                .lineId(lineId)
                .modelId(detail.getModelId())
                .build();

        return yieldBalanceService.queryYieldProcessLibBalance(queryVo);
    }

    /**
     * 获取维护的对应款式数据 去重
     *
     * @param queryKanbanMaintainDto 查询看板维护数据
     * @return {@link List }<{@link KanbanMaintainDetailViewDto }>
     * @author lifuhao
     * @date 2024/10/28 09:34:01
     */
    @Override
    public List<KanbanMaintainDetailViewDto> queryModelList(KanbanMaintainDetailQueryDto queryKanbanMaintainDto) {
        List<KanbanMaintainDetail> kanbanMaintainDetailList = detailBiz.queryList(queryKanbanMaintainDto);
        List<String> modelCodeList = kanbanMaintainDetailList.stream().map(KanbanMaintainDetail::getModelCode).distinct().toList();
        //用人机筛选掉已完成的数据
        List<Rank> ranks = rankBiz.queryList(RankQueryDto.builder().modelCodeList(modelCodeList)
                .eqLineId(queryKanbanMaintainDto.getLineId()).build());
        if (CollUtil.isNotEmpty(ranks)) {
            List<String> checkModelCodeList = ranks.stream().filter(i -> RankStatus.DONE.getCode().equals(i.getStatus())).map(Rank::getModelCode).toList();
            if (CollUtil.isNotEmpty(checkModelCodeList)) {
                modelCodeList = modelCodeList.stream().filter(i -> !checkModelCodeList.contains(i)).toList();
            }
        }
        List<KanbanMaintainDetailViewDto> kanbanMaintainDetailViewDtoList = new ArrayList<>();
        for (String s : modelCodeList) {
            KanbanMaintainDetailViewDto detailViewDto = KanbanMaintainDetailViewDto.builder()
                    .lineId(queryKanbanMaintainDto.getLineId())
                    .modelCode(s)
                    .build();
            kanbanMaintainDetailViewDtoList.add(detailViewDto);
        }
        return kanbanMaintainDetailViewDtoList;

    }

    /**
     * 月度达成情况
     *
     * @param lineId 产线id
     * @return {@link JSONObject }
     * @author lifuhao
     * @date 2025/03/20 13:33:46
     */
    @Override
    public JSONObject monthlyAchievement(String lineId) {
        JSONObject result = new JSONObject();
        if (StrUtil.isBlank(lineId)) {
            return result;
        }

        // 封装标题头
        encapsulationMonthlyColumns(result);

        // 封装数据源
        encapsulationMonthlyDataSource(lineId, result);

        // 返回结果
        return result;
    }

    /**
     * 封装月度产值数据源
     *
     * @param lineId 产线id
     * @param result 结构
     * @author lifuhao
     * @date 2025/03/21 20:21:22
     */
    private void encapsulationMonthlyDataSource(String lineId, JSONObject result) {

        // 查询产线
        Line line = lineBiz.queryById(lineId);
        if (Objects.isNull(line)) {
            return;
        }
        List<String> deptIdList = Arrays.stream(line.getDeptId().split(",")).toList();
        // 获取当前产线 当前年份的计划产量数量
        List<LineMonthlyProduction> lineMonthlyProductions = lineMonthlyProductionBiz.queryList(LineMonthlyProductionQueryDto.builder().deptIdList(deptIdList).yearName(LocalDate.now().getYear()).build());
        Map<Integer, List<LineMonthlyProduction>> lineMonthlyProductionMap = new HashMap<>();
        Map<String, List<LineMonthlyProduction>> modelIdAndMonthProductionMap;
        if (CollUtil.isNotEmpty(lineMonthlyProductions)) {
            List<String> modelIdList = lineMonthlyProductions.stream().map(LineMonthlyProduction::getModelId).distinct().toList();
            // 查询基础款式的fob价格 用于计算
            Map<String, List<ModelColourGroupViewDto>> modelColourGroupbyModelIdMap = getModelColourGroupbyModelIdMap(modelIdList);
            modelIdAndMonthProductionMap = lineMonthlyProductions.stream()
                    .filter(s -> StrUtil.isNotBlank(s.getModelId()) && s.getPlannedProduction() != null).collect(Collectors.groupingBy(LineMonthlyProduction::getModelId));

            // 循环计算 计划产值 = 计划产量 * 基础款式fob价格
            for (String modelId : modelIdAndMonthProductionMap.keySet()) {
                if (modelColourGroupbyModelIdMap.containsKey(modelId)) {
                    // 取到fob价格
                    ModelColourGroupViewDto modelColourGroupViewDto = modelColourGroupbyModelIdMap.get(modelId).get(0);
                    // 循环当前款维护的月产量数据
                    for (LineMonthlyProduction lineMonthlyProduction : modelIdAndMonthProductionMap.get(modelId)) {
                        // 计算月产值
                        if (lineMonthlyProduction.getPlannedProduction() != null && modelColourGroupViewDto.getFobPrice() != null) {
                            //借用 monthlyProduction 不保存数据库
                            BigDecimal monthlyProduction = lineMonthlyProduction.getPlannedProduction().multiply(modelColourGroupViewDto.getFobPrice());
                            if (monthlyProduction.compareTo(BigDecimal.ZERO) > 0) {
                                lineMonthlyProduction.setMonthlyProduction(monthlyProduction.divide(new BigDecimal(10000), 2, BigDecimal.ROUND_HALF_UP));
                            }
                        }
                    }
                }
            }
            // 按照月份 分组
            lineMonthlyProductionMap = lineMonthlyProductions.stream()
                    .filter(s -> s.getMonthlyProduction() != null).collect(Collectors.groupingBy(LineMonthlyProduction::getMonthName));
        }

        // 月份达成率 key:月份 value:达成率
        Map<Integer, BigDecimal> achievementRateMap = new HashMap<>();
        // 月份实际产值 key:月份 value:实际产值
        Map<Integer, BigDecimal> actualProductionMap = new HashMap<>();
        // 当前年份的计划产值合计
        BigDecimal productionTotal = BigDecimal.ZERO;
        // 当前年份的合计达成率
        BigDecimal totalAchievementRate = BigDecimal.ZERO;

        // 表头
        String[] dataIndex = getMonthDataIndex();
        // 数据
        List<JSONObject> dataSource = new ArrayList<>();
        for (int i = 0; i < getTitle().length; i++) {
            JSONObject responseJb = new JSONObject();
            responseJb.put("title", getTitle()[i]);
            if (i == 0) {
                // 目标产值
                // 当前年份的月计划产量合计
                BigDecimal total = BigDecimal.ZERO;
                if (CollUtil.isNotEmpty(lineMonthlyProductions)) {
                    total = lineMonthlyProductions.stream().map(LineMonthlyProduction::getMonthlyProduction).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                }
                // 有序循环月份
                for (int m = 0; m < dataIndex.length; m++) {
                    if (lineMonthlyProductionMap.containsKey(m + 1)) {
                        List<LineMonthlyProduction> lineMonthlyProductionList = lineMonthlyProductionMap.get(m + 1);
                        BigDecimal monthTotal = lineMonthlyProductionList.stream().filter(s -> s.getMonthlyProduction() != null).map(LineMonthlyProduction::getMonthlyProduction).reduce(BigDecimal::add).get();
                        responseJb.put(dataIndex[m], monthTotal);
                        productionTotal = productionTotal.add(monthTotal);
                    } else {
                        responseJb.put(dataIndex[m], null);
                    }
                    // 颜色默认蓝色
                    responseJb.put(dataIndex[m] + "_color", "#006EFF");
                }
                // 合计
                responseJb.put("total", total);
                responseJb.put("total_color", "#006EFF");
            } else if (i == 1) {
                // 实际产值
                // 当前年份的实际产值合计
                BigDecimal total = BigDecimal.ZERO;
                // 获取当前年份第一天 和最后一天 到年月日
                LocalDate startDate = LocalDate.of(LocalDate.now().getYear(), 1, 1);
                LocalDate endDate = LocalDate.of(LocalDate.now().getYear(), 12, 31);
                YieldDayQueryDto build = YieldDayQueryDto.builder()
                        .selectColumns(List.of("model_id", "article_no", "day_date", "day_num"))
                        .startDayDate(startDate)
                        .endDayDate(endDate)
                        .lineId(lineId)
                        .eqProcessLibCode("J01")
                        .isDateSearch(true).build();
                List<YieldDay> yieldDays = yieldDayService.queryList(build);

                //  根据月份分组
                Map<Integer, List<YieldDay>> montlyDayNumMap = new HashMap<>();
                // 基础款式货号信息键值对 用于获取对应的fob价格
                Map<String, List<ModelColourGroupViewDto>> modelColourGroupMap = new HashMap<>();
                if (CollUtil.isNotEmpty(yieldDays)) {
                    // 根据月份分组 LocalDate 根据月份分组
                    montlyDayNumMap = yieldDays.stream().collect(Collectors.groupingBy(s -> s.getDayDate().getMonthValue()));

                    // 获取基础款式货号信息
                    List<String> modelIdList = yieldDays.stream().map(YieldDay::getModelId).distinct().toList();
                    if (CollUtil.isNotEmpty(modelIdList)) {
                        Map<String, Object> paramMap = new HashMap<>();
                        paramMap.put("modelIdList", modelIdList);
                        List<ModelColourGroupViewDto> modelColourGroupViewDtos = mesApi.queryColourGroupList(paramMap);
                        if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
                            modelColourGroupMap = modelColourGroupViewDtos.stream()
                                    .filter(s -> s.getFobPrice() != null)
                                    .collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getColourArticleNo()));
                        }
                    }
                }

                // 有序循环月份
                for (int m = 0; m < dataIndex.length; m++) {

                    List<BigDecimal> monthActualList = new ArrayList<>();
                    if (montlyDayNumMap.containsKey(m + 1)) {
                        List<YieldDay> montlyDayNumList = montlyDayNumMap.get(m + 1);
                        Map<String, List<YieldDay>> monthlyModelArticleMap = montlyDayNumList.stream()
                                .collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getArticleNo()));
                        Map<String, List<ModelColourGroupViewDto>> finalModelColourGroupMap = modelColourGroupMap;
                        monthlyModelArticleMap.forEach((key, value) -> {
                            if (finalModelColourGroupMap.containsKey(key)) {
                                // 获取当前分组的fob价格
                                ModelColourGroupViewDto modelColourGroupViewDto = finalModelColourGroupMap.get(key).get(0);

                                // 汇总当前分组的产量合计
                                Integer dayNumTotal = value.stream().map(YieldDay::getDayNum).reduce(Integer::sum).orElse(0);

                                // 实际产值 = 实际产量*fob价格
                                BigDecimal actualValue = BigDecimal.valueOf(dayNumTotal).multiply(modelColourGroupViewDto.getFobPrice());
                                monthActualList.add(actualValue);
                            }
                            // 没有维护for价格 一律不计算到实际产量中
                        });
                    }

                    // 当前月的实际产值合计
                    BigDecimal actualTotal = monthActualList.stream().reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
                    actualProductionMap.put(m + 1, actualTotal);
                    // 计算达成率 = 实际产值/计划产值
                    BigDecimal achievementRate = BigDecimal.ZERO;
                    if (lineMonthlyProductionMap.containsKey(m + 1)) {
                        LineMonthlyProduction lineMonthlyProduction = lineMonthlyProductionMap.get(m + 1).get(0);
                        if (lineMonthlyProduction.getMonthlyProduction().compareTo(BigDecimal.ZERO) > 0 && actualTotal.compareTo(BigDecimal.ZERO) > 0) {
                            achievementRate = actualTotal.multiply(BigDecimal.valueOf(100))
                                    .divide(lineMonthlyProduction.getMonthlyProduction().multiply(BigDecimal.valueOf(10000)), 2, RoundingMode.HALF_UP);
                        }
                    }
                    achievementRateMap.put(m + 1, achievementRate);
                    responseJb.put(dataIndex[m], actualTotal.compareTo(BigDecimal.ZERO) == 0 ? null : actualTotal.divide(BigDecimal.valueOf(10000), 2, RoundingMode.HALF_UP));
                    // 颜色
                    responseJb.put(dataIndex[m] + "_color", getColorByAchievementRate(achievementRate));

                    // 换算成万元后保存
                    total = total.add(actualTotal.divide(BigDecimal.valueOf(10000), 2, RoundingMode.HALF_UP));

                }
                // 计算合计达成率 = 实际产值(合计) /计划产值(合计)
                if (productionTotal.compareTo(BigDecimal.ZERO) > 0 && total.compareTo(BigDecimal.ZERO) > 0) {
                    totalAchievementRate = total.multiply(BigDecimal.valueOf(100)).divide(productionTotal, 2, RoundingMode.HALF_UP);
                }
                // 合计
                responseJb.put("total", total.compareTo(BigDecimal.ZERO) == 0 ? null : total);
                responseJb.put("total_color", getColorByAchievementRate(totalAchievementRate));

            } else if (i == 2) {
                // 达成率
                // 有序循环月份
                for (int m = 0; m < dataIndex.length; m++) {
                    if (achievementRateMap.containsKey(m + 1)) {
                        BigDecimal monthAchievementRate = achievementRateMap.get(m + 1);
                        responseJb.put(dataIndex[m], monthAchievementRate.compareTo(BigDecimal.ZERO) == 0 ? null : monthAchievementRate + "%");
                        responseJb.put(dataIndex[m] + "_color", getColorByAchievementRate(achievementRateMap.get(m + 1)));
                    } else {
                        responseJb.put(dataIndex[m], null);
                        responseJb.put(dataIndex[m] + "_color", "#FF0000");
                    }
                }
                // 合计
                responseJb.put("total", totalAchievementRate.compareTo(BigDecimal.ZERO) == 0 ? null : totalAchievementRate + "%");
                responseJb.put("total_color", getColorByAchievementRate(totalAchievementRate));
            }
            // 保存到集合
            dataSource.add(responseJb);
        }
        result.put("dataSource", dataSource);
    }

    private Map<String, List<ModelColourGroupViewDto>> getModelColourGroupbyModelIdMap(List<String> modelIdList) {
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupbyModelIdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelIdList)) {
            Map<String, Object> paramMap = new HashMap<>();
            paramMap.put("modelIdList", modelIdList);
            List<ModelColourGroupViewDto> modelColourGroupViewDtos = mesApi.queryColourGroupList(paramMap);
            if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
                modelColourGroupbyModelIdMap = modelColourGroupViewDtos.stream().filter(s -> s.getFobPrice() != null)
                        .collect(Collectors.groupingBy(s -> s.getModelId()));
            }
        }
        return modelColourGroupbyModelIdMap;
    }

    /**
     * 封装月度产值标题头
     *
     * @param result 返回结果
     * @return {@link String[] }
     * @author lifuhao
     * @date 2025/03/21 20:17:46
     */
    private static void encapsulationMonthlyColumns(JSONObject result) {
        // 获取当前月份
        int month = LocalDate.now().getMonthValue();

        List<JSONObject> columns = new ArrayList<>();
        JSONObject responseJb = new JSONObject();
        responseJb.put("title", "月份");
        responseJb.put("dataIndex", "title");
        columns.add(responseJb);
        String[] dataIndex = getMonthDataIndex();
        for (int i = 0; i < dataIndex.length; i++) {
            responseJb = new JSONObject();
            if (month == i + 1) {
                responseJb.put("backgroundColor", "#D9E6FF7F");
            }
            responseJb.put("title", i + 1 + "月");
            responseJb.put("dataIndex", dataIndex[i]);
            columns.add(responseJb);
        }
        responseJb = new JSONObject();
        responseJb.put("title", "合计");
        responseJb.put("dataIndex", "total");
        columns.add(responseJb);
        result.put("columns", columns);
    }

    private static String[] getMonthDataIndex() {
        return new String[]{"january", "february", "march", "april", "may", "june", "july", "august", "september", "october", "november", "december"};
    }

    private static String[] getTitle() {
        return new String[]{"目标产值", "实际产值", "达成率"};
    }


    /**
     * 按达成率获取颜色
     * 90 - 110 绿色
     * >110 橙色
     * <90 红色
     *
     * @param achievementRate 完成率
     * @return {@link String }
     * @author lifuhao
     * @date 2025/03/21 16:16:09
     */
    public String getColorByAchievementRate(BigDecimal achievementRate) {
        if (achievementRate.compareTo(BigDecimal.valueOf(90)) >= 0 && achievementRate.compareTo(BigDecimal.valueOf(110)) <= 0) {
            return "#69CC00";
        } else if (achievementRate.compareTo(BigDecimal.valueOf(110)) > 0) {
            return "#FFA500";
        } else if (achievementRate.compareTo(BigDecimal.valueOf(90)) < 0) {
            return "#FF0000";
        }
        return "#FF0000";
    }

    /**
     * 当月度达成情况
     *
     * @param lineId 产线id
     * @return {@link JSONObject }
     * @author lifuhao
     * @date 2025/03/20 13:33:50
     */
    @Override
    public JSONObject thisMonthlyAchievement(String lineId) {
        JSONObject result = new JSONObject();
        if (StrUtil.isBlank(lineId)) {
            return result;
        }
        // 获取明天日期 并往前推九天 获取十天的日期 作为页面显示的日期
        LocalDate endDate = LocalDate.now().plusDays(1);
        LocalDate startDate = endDate.minusDays(9);

        // 默认的十天数据
        List<LocalDate> tenDays = new ArrayList<>();
        long numOfDaysBetween = ChronoUnit.DAYS.between(startDate, endDate);
        for (int i = 0; i <= numOfDaysBetween; i++) {
            tenDays.add(startDate.plusDays(i));
        }

        // 封装标题头
        encapsulationThisMonthColumns(tenDays, result);

        // 封装数据源
        encapsulationThisMonthDataSource(lineId, tenDays, startDate, endDate, result);

        // 返回结果
        return result;
    }

    /**
     * 封装当前月数据源
     *
     * @param lineId    线路id
     * @param tenDays   十天
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @param result    后果
     * @author lifuhao
     * @date 2025/03/21 20:33:13
     */
    private void encapsulationThisMonthDataSource(String lineId, List<LocalDate> tenDays, LocalDate startDate, LocalDate endDate, JSONObject result) {
        // 表头
        String[] dataIndex = getThisMonthDataIndex();

        // 查询看板数据维护明细 用于获取对应的每日目标计划数量
        Map<LocalDate, List<KanbanMaintainDetail>> kanbanMaintainDetailMap = new HashMap<>();
        KanbanMaintainDetailQueryDto queryDto = KanbanMaintainDetailQueryDto.builder()
                .lineId(lineId)
                .maintainDateList(tenDays)
                .build();
        queryDto.setSortColumn("+maintainDate");
        List<KanbanMaintainDetail> maintainDetailList = detailBiz.queryList(queryDto);
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            kanbanMaintainDetailMap = maintainDetailList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getMaintainDate));
        }

        // 查询近十天的产量数据
        Map<LocalDate, List<YieldDay>> tenDaySumMap = new HashMap<>();
        List<String> modelIdList = new ArrayList<>();
        YieldDayQueryDto build = YieldDayQueryDto.builder()
                .selectColumns(List.of("model_id", "article_no", "day_date", "day_num"))
                .startDayDate(startDate)
                .endDayDate(endDate)
                .lineId(lineId)
                .eqProcessLibCode("J01")
                .isDateSearch(true).build();
        List<YieldDay> yieldDays = yieldDayService.queryList(build);
        if (CollUtil.isNotEmpty(yieldDays)) {
            modelIdList = yieldDays.stream().map(YieldDay::getModelId).distinct().toList();
            tenDaySumMap = yieldDays.stream().collect(Collectors.groupingBy(YieldDay::getDayDate));
        }

        // 查询基础款式的fob价格 用于计算
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupbyModelIdMap = new HashMap<>();
        Map<String, List<ModelColourGroupViewDto>> modelColourGroupbyModelIdAndArticleNoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelIdList)) {
            Map<String, Object> paramMap = new HashMap<>();
            paramMap.put("modelIdList", modelIdList);
            List<ModelColourGroupViewDto> modelColourGroupViewDtos = mesApi.queryColourGroupList(paramMap);
            if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
                modelColourGroupbyModelIdMap = modelColourGroupViewDtos.stream().filter(s -> s.getFobPrice() != null)
                        .collect(Collectors.groupingBy(ModelColourGroupViewDto::getModelId));
                modelColourGroupbyModelIdAndArticleNoMap = modelColourGroupViewDtos.stream()
                        .filter(s -> s.getFobPrice() != null)
                        .collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getColourArticleNo()));
            }
        }

        // 数据
        List<JSONObject> dataSource = new ArrayList<>();
        // 十天的计划产值
        Map<LocalDate, BigDecimal> tenDayPlannedMap = new HashMap<>();
        // 十天的达成率
        Map<LocalDate, BigDecimal> tenDayAchievementRateMap = new HashMap<>();
        // 十天的计划产值合计
        BigDecimal tenDaystotal = BigDecimal.ZERO;
        // 十天的实际产值合计
        BigDecimal tenDaystotalActual = BigDecimal.ZERO;
        // 十天的总达成率
        BigDecimal totalAchievementRate = BigDecimal.ZERO;

        for (int i = 0; i < getTitle().length; i++) {
            JSONObject responseJb = new JSONObject();
            responseJb.put("title", getTitle()[i]);
            if (i == 0) {
                // 目标产值
                for (int d = 0; d < tenDays.size(); d++) {
                    // 当天的计划产值汇总
                    BigDecimal oneDayTotal = BigDecimal.ZERO;
                    // 目标产值 = 计划产量*fob价格
                    if (kanbanMaintainDetailMap.containsKey(tenDays.get(d))) {
                        // 这一天可能会做多个款 所以需要遍历 计算之后进行合计 
                        List<KanbanMaintainDetail> kanbanMaintainDetails = kanbanMaintainDetailMap.get(tenDays.get(d));
                        for (KanbanMaintainDetail kanbanMaintainDetail : kanbanMaintainDetails) {
                            if (modelColourGroupbyModelIdMap.containsKey(kanbanMaintainDetail.getModelId())) {
                                ModelColourGroupViewDto modelColourGroupViewDto = modelColourGroupbyModelIdMap
                                        .get(kanbanMaintainDetail.getModelId()).stream()
                                        .filter(s -> s.getFobPrice() != null)
                                        .findFirst().orElse(null);
                                if (!Objects.isNull(modelColourGroupViewDto) && kanbanMaintainDetail.getDailyTargetQuantity() != null) {
                                    BigDecimal dayPlanned = modelColourGroupViewDto.getFobPrice()
                                            .multiply(BigDecimal.valueOf(kanbanMaintainDetail.getDailyTargetQuantity()))
                                            .setScale(2, RoundingMode.HALF_UP);
                                    oneDayTotal = oneDayTotal.add(dayPlanned);
                                }
                            }
                        }
                    }
                    tenDaystotal = tenDaystotal.add(oneDayTotal);
                    responseJb.put(dataIndex[d], oneDayTotal.compareTo(BigDecimal.ZERO) == 0 ? null : oneDayTotal.divide(BigDecimal.valueOf(10000), 2, RoundingMode.HALF_UP));
                    responseJb.put(dataIndex[d] + "_color", "#006EFF");
                    tenDayPlannedMap.put(tenDays.get(d), oneDayTotal);
                }
                responseJb.put("total", tenDaystotal.compareTo(BigDecimal.ZERO) == 0 ? null : tenDaystotal.divide(BigDecimal.valueOf(10000), 2, RoundingMode.HALF_UP));
                responseJb.put("total_color", "#006EFF");
            } else if (i == 1) {
                // 实际产值
                // 十天实际产值合计
                Map<String, List<ModelColourGroupViewDto>> finalModelColourGroupbyModelIdAndArticleNoMap = modelColourGroupbyModelIdAndArticleNoMap;
                for (int d = 0; d < tenDays.size(); d++) {
                    // 实际产值 = 实际产量*fob价格
                    // 当天实际产值 合计
                    List<BigDecimal> actualValueList = new ArrayList<>();
                    BigDecimal oneDayTotal = BigDecimal.ZERO;
                    if (tenDaySumMap.containsKey(tenDays.get(d))) {
                        List<YieldDay> yieldDayList = tenDaySumMap.get(tenDays.get(d));
                        if (CollUtil.isNotEmpty(yieldDayList)) {
                            Map<String, List<YieldDay>> modelArticleMap = yieldDayList.stream()
                                    .collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getArticleNo()));
                            modelArticleMap.forEach((key, value) -> {
                                if (finalModelColourGroupbyModelIdAndArticleNoMap.containsKey(key)) {
                                    ModelColourGroupViewDto modelColourGroupViewDto = finalModelColourGroupbyModelIdAndArticleNoMap.get(key).get(0);
                                    Integer dayNumTotal = value.stream().map(YieldDay::getDayNum).reduce(Integer::sum).orElse(0);
                                    BigDecimal actualValue = BigDecimal.valueOf(dayNumTotal).multiply(modelColourGroupViewDto.getFobPrice());
                                    actualValueList.add(actualValue);
                                }
                            });
                        }
                    }
                    if (CollUtil.isNotEmpty(actualValueList)) {
                        oneDayTotal = actualValueList.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
                    }

                    // 达成率 = 实际产值/计划产值
                    BigDecimal achievementRate = BigDecimal.ZERO;
                    if (tenDayPlannedMap.containsKey(tenDays.get(d))) {
                        // 当天的计划产值
                        BigDecimal dayPlanneTotal = tenDayPlannedMap.get(tenDays.get(d));
                        if (dayPlanneTotal.compareTo(BigDecimal.ZERO) > 0 && oneDayTotal.compareTo(BigDecimal.ZERO) > 0) {
                            achievementRate = oneDayTotal.multiply(BigDecimal.valueOf(100)).divide(dayPlanneTotal, 2, RoundingMode.HALF_UP);
                        }
                    }
                    tenDayAchievementRateMap.put(tenDays.get(d), achievementRate);
                    tenDaystotalActual = tenDaystotalActual.add(oneDayTotal);
                    responseJb.put(dataIndex[d], oneDayTotal.compareTo(BigDecimal.ZERO) == 0 ? null : oneDayTotal.divide(BigDecimal.valueOf(10000), 2, RoundingMode.HALF_UP));
                    responseJb.put(dataIndex[d] + "_color", getColorByAchievementRate(achievementRate));
                }
                // 计算合计达成率 = 实际产值合计/计划产值合计
                if (tenDaystotal.compareTo(BigDecimal.ZERO) > 0 && tenDaystotalActual.compareTo(BigDecimal.ZERO) > 0) {
                    totalAchievementRate = tenDaystotalActual.multiply(BigDecimal.valueOf(100)).divide(tenDaystotal, 2, RoundingMode.HALF_UP);
                }
                responseJb.put("total", tenDaystotalActual.compareTo(BigDecimal.ZERO) == 0 ? null : tenDaystotalActual.divide(BigDecimal.valueOf(10000), 2, RoundingMode.HALF_UP));
                responseJb.put("total_color", getColorByAchievementRate(totalAchievementRate));
            } else {
                // 达成率
                for (int d = 0; d < tenDays.size(); d++) {
                    if (tenDayAchievementRateMap.containsKey(tenDays.get(d))) {
                        BigDecimal achievementRate = tenDayAchievementRateMap.get(tenDays.get(d));
                        responseJb.put(dataIndex[d], achievementRate.compareTo(BigDecimal.ZERO) == 0 ? null : achievementRate + "%");
                        responseJb.put(dataIndex[d] + "_color", getColorByAchievementRate(achievementRate));
                    } else {
                        responseJb.put(dataIndex[d], null);
                        responseJb.put(dataIndex[d] + "_color", "#FF0000");
                    }
                }
                responseJb.put("total", totalAchievementRate.compareTo(BigDecimal.ZERO) == 0 ? null : totalAchievementRate + "%");
                responseJb.put("total_color", getColorByAchievementRate(totalAchievementRate));
            }
            dataSource.add(responseJb);

        }
        result.put("dataSource", dataSource);
    }

    /**
     * 月度产值当前月近十天标题头封装
     *
     * @param tenDays 十天
     * @param result  结果
     * @return {@link String[] }
     * @author lifuhao
     * @date 2025/03/21 20:26:14
     */
    private static void encapsulationThisMonthColumns(List<LocalDate> tenDays, JSONObject result) {
        List<JSONObject> columns = new ArrayList<>();
        JSONObject responseJb = new JSONObject();
        responseJb.put("title", "日期");
        responseJb.put("dataIndex", "title");
        columns.add(responseJb);
        String[] dataIndex = getThisMonthDataIndex();
        // 有序循环当月最近的十天日期
        for (int i = 0; i < tenDays.size(); i++) {
            responseJb = new JSONObject();
            if (tenDays.get(i).equals(LocalDate.now())) {
                responseJb.put("backgroundColor", "#D9E6FF7F");
            }
            responseJb.put("title", tenDays.get(i).getMonth().getValue() + "/" + tenDays.get(i).getDayOfMonth());
            responseJb.put("dataIndex", dataIndex[i]);
            columns.add(responseJb);
        }
        responseJb = new JSONObject();
        responseJb.put("title", "合计");
        responseJb.put("dataIndex", "total");
        columns.add(responseJb);
        result.put("columns", columns);
    }

    /**
     * 获取本月数据title
     *
     * @return {@link String[] }
     * @author lifuhao
     * @date 2025/03/21 20:25:15
     */
    private static String[] getThisMonthDataIndex() {
        String[] dataIndex = new String[]{"one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten"};
        return dataIndex;
    }

    /**
     * 查询不良品数量
     *
     * @param lineId
     * @return
     */
    private Integer overhaulNumByTime(String lineId, LocalDateTime startTime, LocalDateTime endTime) {
        OverhaulQueryDto queryOverhaulDto = OverhaulQueryDto.builder()
                .lineId(lineId)
                .startCreateTime(LocalDateTimeUtil.getDayStart(startTime))
                .endCreateTime(LocalDateTimeUtil.getDayEnd(endTime))
                .finishStatus(OverhaulFinishStatus.YES.getCode())
                .build();

        List<Overhaul> overhaulList = overhaulBiz.queryList(queryOverhaulDto);

        if (CollUtil.isEmpty(overhaulList)) {
            return 0;
        }

        // 去除重复单件流
        List<Overhaul> overhaulFlawNumList = overhaulList.stream().collect(Collectors.toMap(Overhaul::getSingleFlowId,
                        overhaul -> overhaul, (oldValue, newValue) -> oldValue)).values().stream()
                .collect(Collectors.toList());

        // 返回对应的不良品数量
        return overhaulFlawNumList.size();
    }

    /**
     * 查询不良品数量
     *
     * @param lineId
     * @return
     */
    private Integer overhaulNum(String lineId) {
        OverhaulQueryDto queryOverhaulDto = OverhaulQueryDto.builder()
                .lineId(lineId)
                .startCreateTime(LocalDateTimeUtil.getDayStart(LocalDateTime.now()))
                .endCreateTime(LocalDateTimeUtil.getDayEnd(LocalDateTime.now()))
                .finishStatus(OverhaulFinishStatus.YES.getCode())
                .build();

        List<Overhaul> overhaulList = overhaulBiz.queryList(queryOverhaulDto);

        if (CollUtil.isEmpty(overhaulList)) {
            return 0;
        }

        // 去除重复单件流
        List<Overhaul> overhaulFlawNumList = overhaulList.stream().collect(Collectors.toMap(Overhaul::getSingleFlowId,
                        overhaul -> overhaul, (oldValue, newValue) -> oldValue)).values().stream()
                .collect(Collectors.toList());

        // 返回对应的不良品数量
        return overhaulFlawNumList.size();
    }

    /**
     * 7:30-21:30 10个小数今日效率(今日目标数量/【工作时间(h)*60】累计分钟产量和/累计分钟计划数量和*100%)
     *
     * @return
     */
    private double computeTodayEfficiency(Integer dailyTargetQuantity, Integer producedQuantity) {
        // 1.计算当前时间是否在7:30-21:30范围内
        LocalTime currentTime = LocalTime.now();
        LocalTime startTime = LocalTime.of(7, 30);
        LocalTime endTime = LocalTime.of(21, 30);

        // 如果当前时间小于7:30直接返回0
        if (!currentTime.isAfter(startTime)) {
            return 0;
        }

        // 如果当前时间在21:30之后默认当前时间为21：30
        if (!currentTime.isBefore(endTime)) {
            currentTime = endTime;
        }

        // 2.计算当前时间距离7:30相差多少分钟
        long minutesDifference = ChronoUnit.MINUTES.between(startTime, currentTime);

        // 3.计算分钟计划数据
        long minutesDifferencePlanned = ChronoUnit.MINUTES.between(startTime, endTime);

        // 计划每分钟数
        double minutesPlannedNum = new BigDecimal(Double.toString(dailyTargetQuantity))
                .divide(new BigDecimal(Double.toString(minutesDifferencePlanned)),
                        2, RoundingMode.HALF_UP).doubleValue();

        // 距离当前时间计划总数
        double currentPlannedNum = minutesPlannedNum * minutesDifference;

        if (currentPlannedNum == 0) {
            return 0;
        }
        // 4.计算效率实际产量除以距离当前时间计划总数
        double todayEfficiency = new BigDecimal(producedQuantity).divide(BigDecimal.valueOf(currentPlannedNum),
                2, RoundingMode.HALF_UP).doubleValue();
        // 5.返回今日效率
        return todayEfficiency * 100;
    }

    /**
     * 7:30-21:30 10个小数(今日目标数量/【工作时间(h)*60】累计分钟产量和)
     *
     * @return
     */
    private double computeTodayEfficiencyNum(Integer dailyTargetQuantity) {
        // 1.计算当前时间是否在7:30-21:30范围内
        LocalTime currentTime = LocalTime.now();
        LocalTime startTime = LocalTime.of(7, 30);
        LocalTime endTime = LocalTime.of(21, 30);

        // 如果当前时间小于7:30直接返回0
        if (!currentTime.isAfter(startTime)) {
            return 0;
        }

        // 如果当前时间在21:30之后默认当前时间为21：30
        if (!currentTime.isBefore(endTime)) {
            currentTime = endTime;
        }

        // 2.计算当前时间距离7:30相差多少分钟
        long minutesDifference = ChronoUnit.MINUTES.between(startTime, currentTime);

        // 看板中的当前目标要同APP一样，去掉12-1:30  5:30-6:30的数据
        if (currentTime.isAfter(LocalTime.of(12, 00)) && currentTime.isBefore(LocalTime.of(17, 00))) {
            minutesDifference = minutesDifference - 90;
        } else if (currentTime.isAfter(LocalTime.of(17, 00))) {
            minutesDifference = minutesDifference - 180;
        }

        // 3.计算分钟目标数据
        long minutesDifferenceTarget = ChronoUnit.MINUTES.between(startTime, endTime);

        // 目标每分钟数
        double minutesPlannedNum = new BigDecimal(Double.toString(dailyTargetQuantity))
                .divide(new BigDecimal(Double.toString(minutesDifferenceTarget)),
                        2, RoundingMode.HALF_UP).doubleValue();

        // 4.返回今日分钟目标数
        return minutesPlannedNum * minutesDifference;
    }

    /**
     * 7:30-21:30 10个小数(今日目标数量/【工作时间(h)*60】累计分钟产量和) (新版)
     *
     * @return
     */
    private double computeTodayEfficiencyNumNew(Integer dailyTargetQuantity, CalendarSettingDeptViewDto calendarSettingDeptViewDto, LocalDate date) {

        // 默认工作时间
        LocalTime startTime = LocalTime.of(8, 0);
        LocalTime endTime = LocalTime.of(17, 30);
        Integer workTime = 8;

        if (!Objects.isNull(calendarSettingDeptViewDto)) {
            if (calendarSettingDeptViewDto.getWorkStartTime() != null){
                startTime = calendarSettingDeptViewDto.getWorkStartTime();
            }
            if (calendarSettingDeptViewDto.getWorkEndTime() != null){
                endTime = calendarSettingDeptViewDto.getWorkEndTime();
            }
            if (calendarSettingDeptViewDto.getWorkTime() != null && calendarSettingDeptViewDto.getWorkTime() > 0){
                workTime = calendarSettingDeptViewDto.getWorkTime();
            }
        }

        // 1.计算分钟目标数据 减去休息时间130分钟
        long minutesDifferenceTarget = workTime * 60;

        // 2.计算当前分钟数
        if (date.equals(LocalDate.now())) {
            // 当天当前时间超过维护时间，则返回当日目标数即可
            if (LocalTime.now().isAfter(endTime)) {
                return dailyTargetQuantity;
            }
            // 判断当前时间与8点相差多少分钟，最后再判断是否12:00-13:30之后，是的话则扣减掉12:00-13：30分钟   判断是否在17:30-18:10之后，是的话则扣减掉12:00-13:30和17:30-18:10分钟
            long minutes = ChronoUnit.MINUTES.between(startTime, LocalTime.now().isAfter(endTime) ? endTime : LocalTime.now());
            if (minutes <= 0) {
                return 0;
            }
            if (minutes >= 330 && minutes < 610) {
                minutes -= 90; // 减去午休时间 1.5小时
            }
            if (minutes >= 610) {
                minutes -= 130; // 减去晚上休息时间
            }

            // 目标每分钟数
            double minutesPlannedNum = new BigDecimal(Double.toString(dailyTargetQuantity))
                    .divide(new BigDecimal(Double.toString(minutesDifferenceTarget)),
                            2, RoundingMode.HALF_UP).doubleValue();

            // 返回今日分钟目标数
            return minutesPlannedNum * minutes;
        } else {
            return dailyTargetQuantity;
        }
    }
}

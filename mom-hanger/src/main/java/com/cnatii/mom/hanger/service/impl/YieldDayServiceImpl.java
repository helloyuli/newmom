package com.cnatii.mom.hanger.service.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.data.client.DataStyleClassifyClient;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.enums.hanger.Time;
import com.cnatii.mom.common.enums.hanger.TransferEfficiencyTime;
import com.cnatii.mom.common.enums.product.DefaultProcess;
import com.cnatii.mom.common.enums.product.WorkTimeEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.hanger.dto.add.YieldDayAddDto;
import com.cnatii.mom.common.hanger.dto.add.YieldHourAddDto;
import com.cnatii.mom.common.hanger.dto.query.*;
import com.cnatii.mom.common.hanger.dto.view.*;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.client.OrderClient;
import com.cnatii.mom.common.product.client.ProductCalendarSettingDeptClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.hanger.biz.*;
import com.cnatii.mom.hanger.dao.YieldDayDao;
import com.cnatii.mom.hanger.entity.*;
import com.cnatii.mom.hanger.mapper.YieldDayMapper;
import com.cnatii.mom.hanger.service.YieldDayService;
import com.cnatii.mom.hanger.vo.ProductionEfficiencyVo;
import com.cnatii.mom.hanger.vo.input.YieldDaySumVo;
import com.cnatii.mom.hanger.vo.output.YieldDayReportGetVo;
import com.cnatii.mom.hanger.vo.poi.EasyPoiYieldDay;
import com.cnatii.mom.hanger.vo.query.PeriodYieldQueryVo;
import com.cnatii.mom.hanger.vo.query.YieldDayQueryVo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 日产量汇总表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class YieldDayServiceImpl implements YieldDayService {
    @Resource
    private YieldDayBiz biz;

    @Resource
    private DoneLogBiz doneLogBiz;

    @Resource
    private LineBiz lineBiz;

    @Resource
    private StationBiz stationBiz;

    @Resource
    private SingleFlowBiz singleFlowBiz;

    @Resource
    private KanbanMaintainBiz kanbanBiz;

    @Resource
    private KanbanMaintainDetailBiz kanbanDetailBiz;

    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;

    @Resource
    private RankBiz rankBiz;

    @Resource
    private ModelAnalysisProcessClient analysisProcessClient;

    @Resource
    private YieldDayDao dao;

    @Resource
    private AccountUserClient userClient;
    @Resource
    private ProductCalendarSettingDeptClient calendarSettingDeptClient;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private TransferEfficiencySpecifyTimeBiz transferEfficiencyBiz;

    @Resource
    private DataStyleClassifyClient dataStyleClassifyClient;

    @Resource
    private OrderClient orderClient;

    @Resource
    private ProductCalendarSettingDeptClient productCalendarSettingDeptClient;

    @Resource
    private YieldHourBiz yieldHourBiz;


    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    @Qualifier("com.cnatii.mom.common.product.client.ModelAnalysisProcessClient")
    @Autowired
    private ModelAnalysisProcessClient modelAnalysisProcessClient;

    /**
     * @Description: 求效率
     * @Author: sxm
     * @Date: 2024/4/7 11:07
     */
    private static BigDecimal computeTodayEfficiency(LocalDate day, Integer yieldQuantity, Integer targetQuantity) {
        // 工作时间
        LocalTime startTime = LocalTime.of(7, 30);
        LocalTime endTime = LocalTime.of(21, 30);
        // 一天工作时间的分钟数
        Number minutesDifferencePlanned = ChronoUnit.MINUTES.between(startTime, endTime);
        // 计划每分钟应该生产数量
        BigDecimal minutesPlannedNum = NumberUtil.div(targetQuantity, minutesDifferencePlanned, 2);
        // 今日工作分钟
        Number minutesDifference;
        // 如果是今日 则需要判断当前时间
        if (day.equals(LocalDate.now())) {
            // 1.计算当前时间是否在7:30-21:30范围内
            LocalTime currentTime = LocalTime.now();
            // 如果当前时间小于7:30直接返回0
            if (!currentTime.isAfter(startTime)) {
                return BigDecimal.ZERO;
            }
            // 如果当前时间在21:30之后默认当前时间为21：30
            if (!currentTime.isBefore(endTime)) {
                currentTime = endTime;
            }
            // 计算当前时间距离7:30相差多少分钟
            minutesDifference = ChronoUnit.MINUTES.between(startTime, currentTime);
        } else {
            // 不是今日 则查看正常开始到结束的分钟数
            minutesDifference = minutesDifferencePlanned;
        }

        // 距离当前时间计划总数
        BigDecimal currentPlannedNum = NumberUtil.mul(minutesPlannedNum, minutesDifference);
        if (currentPlannedNum.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        // 4.计算效率实际产量除以距离当前时间计划总数
        BigDecimal todayEfficiency = NumberUtil.div(yieldQuantity, currentPlannedNum, 2);
        // 5.返回今日效率
        return NumberUtil.mul(todayEfficiency, 100);
    }

    /**
     * @Description: 求效率
     * @Author: sxm
     * @Date: 2024/4/7 11:07
     */
    private BigDecimal getEfficiencyNew(LocalDate day, BigDecimal SAH, Integer realityYield, Integer efficiencyPeopleNum, CalendarSettingDeptViewDto calendarSettingDept) {
        // 默认一天工作时间的分钟数 11个小时
        Number minutesDifferencePlanned = 11 * 60;
        LocalTime startTime = LocalTime.of(8, 0);
        LocalTime endTime = LocalTime.of(21, 10);

        if (calendarSettingDept != null) {
            minutesDifferencePlanned = calendarSettingDept.getWorkTime() * 60;
            startTime = calendarSettingDept.getWorkStartTime();
            endTime = calendarSettingDept.getWorkEndTime();
        }

        // 今日工作分钟
        Number minutesDifference;
        // 如果是今日 则需要判断当前时间
        if (day.equals(LocalDate.now())) {
            // 1.计算当前时间是否在上班范围内
            LocalTime currentTime = LocalTime.now();
            // 如果当前时间小于上班时间直接返回0
            if (!currentTime.isAfter(startTime)) {
                return BigDecimal.ZERO;
            }
            // 如果当前时间在下班之后默认当前时间为下班
            if (!currentTime.isBefore(endTime)) {
                currentTime = endTime;
            }
            // 计算当前时间距离上班相差多少分钟
            minutesDifference = ChronoUnit.MINUTES.between(startTime, currentTime);
        } else {
            // 不是今日 则查看正常开始到结束的分钟数
            minutesDifference = minutesDifferencePlanned;
        }
        // 单件用时（分钟）
        BigDecimal pieceMinute = NumberUtil.mul(SAH, 60);
        // 产量*单件用时
        BigDecimal total = NumberUtil.mul(realityYield, pieceMinute);
        // 人数*上班时间
        BigDecimal peopleWorkMinTotal = NumberUtil.mul(efficiencyPeopleNum, minutesDifference);
        // 返回效率
        return peopleWorkMinTotal.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : NumberUtil.div(NumberUtil.mul(total, 100), peopleWorkMinTotal);
    }


    /**
     * @Description: 求效率 (新)
     * @Author: lfh
     * @Date: 2024/11/1 11:07
     * 效率=（产量*SAH）/（出勤人数*出勤时间）
     * 出勤时间=看板维护中对应维护的时间（8点开始计算，扣减掉12:00-13:30，以及17:30-18:10的时间）
     * 具体规则如当前时间为15:27分时产量为531件，人数30，SAH0.6时。出勤时间=（15:27-8:00）-1小时30分（中午休息时间）=7小时27分-1小时30分=5小时57分=5.95H
     * 效率=（531*0.6）/（30*5.95）=1.79=179%
     */
    private BigDecimal getEfficiencyNewTwo(LocalDate day, BigDecimal SAH, Integer realityYield, Integer efficiencyPeopleNum, CalendarSettingDeptViewDto calendarSettingDept) {

        // 默认一天工作时间
        LocalTime startTime = LocalTime.of(8, 0);
        LocalTime endTime = LocalTime.of(17, 30);

        if (!Objects.isNull(calendarSettingDept)) {
            startTime = calendarSettingDept.getWorkStartTime();
            endTime = calendarSettingDept.getWorkEndTime();
        }
        //默认的工作分钟数
        int defaultWorkingMinutes = (int) ChronoUnit.MINUTES.between(startTime, endTime);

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
        BigDecimal total = NumberUtil.mul(realityYield, SAH);
        // 出勤人数*出勤时间
        BigDecimal peopleWorkMinTotal = NumberUtil.mul(efficiencyPeopleNum, workingHour);

        // 返回效率  效率=（产量*SAH）/（出勤人数*出勤时间）
        return peopleWorkMinTotal.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : NumberUtil.mul(NumberUtil.div(total, peopleWorkMinTotal, 2), 100);
    }

    /**
     * @Description: 获取查询效率的前置条件
     * @Author: sxm
     * @Date: 2024/8/8 17:37
     */
    private ProductionEfficiencyVo queryEfficiencyCondition(List<String> lineIdList, LocalDate startDay, LocalDate endDay) {
        // 出勤人数 按产线分组
        Map<String, List<KanbanMaintain>> kanbanMaintainByLineMap = new HashMap<>();
        List<KanbanMaintain> kanbanMaintainList = kanbanBiz.queryList(KanbanMaintainQueryDto.builder().lineIdList(lineIdList).startMaintainDate(startDay).endMaintainDate(endDay).build());
        if (CollUtil.isNotEmpty(kanbanMaintainList)) {
            kanbanMaintainByLineMap = kanbanMaintainList.stream().collect(Collectors.groupingBy(KanbanMaintain::getLineId));
        }

        // 目标 按产线分组
        Map<String, List<KanbanMaintainDetail>> maintainDetailByLineMap = new HashMap<>();
        // 目标 按日分组
        Map<LocalDate, List<KanbanMaintainDetail>> maintainDetailByDayMap = new HashMap<>();
        // SAH 按产线与款分组
        Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap = new HashMap<>();
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(startDay).endMaintainDate(endDay).build());
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            maintainDetailByLineMap = maintainDetailList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getLineId));
            maintainDetailByDayMap = maintainDetailList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getMaintainDate));
            maintainDetailByLineMap.forEach((lineId, byLineList) -> {
                Map<String, List<KanbanMaintainDetail>> byModelMap = byLineList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getModelId));
                Map<String, BigDecimal> sahByModelMap = new HashMap<>();
                byModelMap.forEach((modelId, byModelList) -> {
                    KanbanMaintainDetail kanbanMaintainDetail = byModelList.stream().filter(item -> item.getPieceMinute() != null).findFirst().orElse(null);
                    if (kanbanMaintainDetail != null) {
                        sahByModelMap.put(modelId, kanbanMaintainDetail.getPieceMinute());
                    }
                });
                maintainDetailByLineAndModelMap.put(lineId, sahByModelMap);
            });
        }

        // 工作时间按产线分组与日期分组 <lineId,<day, workTime>>
        Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap = new HashMap<>();
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        Map<String, List<Line>> lineMap = new HashMap<>();
        List<String> deptIdList = new ArrayList<>();
        for (Line line : lineList) {
            if (StrUtil.isBlank(line.getDeptId())) {
                continue;
            }
            String[] split = line.getDeptId().split(",");
            deptIdList.addAll(Arrays.asList(split));
            for (String deptId : split) {
                lineMap.computeIfAbsent(deptId, k -> new ArrayList<>()).add(line);
            }
        }
//        Map<String, List<Line>> lineMap = lineList.stream().collect(Collectors.groupingBy(Line::getDeptId));
//        List<String> deptIdList = lineList.stream().map(Line::getDeptId).collect(Collectors.toList());
        List<CalendarSettingDeptViewDto> settingDeptViewDtoList = calendarSettingDeptClient.queryList(CalendarSettingDeptQueryDto.builder().accountDeptIdList(deptIdList).startSolarCalendarTime(startDay).endSolarCalendarTime(endDay).build());
        if (CollUtil.isNotEmpty(settingDeptViewDtoList)) {
            Map<String, List<CalendarSettingDeptViewDto>> byDeptMap = settingDeptViewDtoList.stream().collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getAccountDeptId));
            byDeptMap.forEach((deptId, list) -> {
                if (lineMap.containsKey(deptId)) {
                    List<Line> lines = lineMap.get(deptId);
                    // 按日期分组
                    Map<LocalDate, CalendarSettingDeptViewDto> byDayMap = list.stream().collect(Collectors.toMap(CalendarSettingDeptViewDto::getSolarCalendarTime, Function.identity()));
                    byLineAndDayCalendarSettingMap.put(lines.get(0).getId(), byDayMap);
                }
            });
        }
        ProductionEfficiencyVo efficiencyCondition = new ProductionEfficiencyVo();
        efficiencyCondition.setKanbanMaintainByLineMap(kanbanMaintainByLineMap);
        efficiencyCondition.setMaintainDetailByLineMap(maintainDetailByLineMap);
        efficiencyCondition.setMaintainDetailByDayMap(maintainDetailByDayMap);
        efficiencyCondition.setByLineAndDayCalendarSettingMap(byLineAndDayCalendarSettingMap);
        efficiencyCondition.setMaintainDetailByLineAndModelMap(maintainDetailByLineAndModelMap);
        return efficiencyCondition;
    }





    /**
     * @Description: 获取查询效率的前置条件
     * @Author: sxm
     * @Date: 2024/8/8 17:37
     */
    private ProductionEfficiencyVo queryDayEfficiencyCondition(List<String> lineIdList, LocalDate startDay, LocalDate endDay) {
        // 出勤人数 按产线分组
        Map<String, List<KanbanMaintain>> kanbanMaintainByLineMap = new HashMap<>();
        List<KanbanMaintain> kanbanMaintainList = kanbanBiz.queryList(KanbanMaintainQueryDto.builder().lineIdList(lineIdList).startMaintainDate(startDay).endMaintainDate(endDay).build());
        if (CollUtil.isNotEmpty(kanbanMaintainList)) {
            // 根据天+产线进行分组
            kanbanMaintainByLineMap = kanbanMaintainList.stream().collect(Collectors.groupingBy(kan -> kan.getMaintainDate() + "-" + kan.getLineId()));
        }

        // 目标 按日分组
        // SAH 按产线与款分组
        Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap = new HashMap<>();
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(startDay).endMaintainDate(endDay).build());
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            Map<String, List<KanbanMaintainDetail>> maintainDetailMap = maintainDetailList.stream().collect(Collectors.groupingBy(kan -> kan.getMaintainDate() + "-" + kan.getLineId()));
            maintainDetailMap.forEach((lineId, byLineList) -> {
                Map<String, List<KanbanMaintainDetail>> byModelMap = byLineList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getModelId));
                Map<String, BigDecimal> sahByModelMap = new HashMap<>();
                byModelMap.forEach((modelId, byModelList) -> {
                    KanbanMaintainDetail kanbanMaintainDetail = byModelList.stream().filter(item -> item.getPieceMinute() != null).findFirst().orElse(null);
                    if (kanbanMaintainDetail != null) {
                        sahByModelMap.put(modelId, kanbanMaintainDetail.getPieceMinute());
                    }
                });
                maintainDetailByLineAndModelMap.put(lineId, sahByModelMap);
            });
        }

        // 工作时间按产线分组与日期分组 <lineId,<day, workTime>>
        Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap = new HashMap<>();
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        Map<String, List<Line>> lineMap = new HashMap<>();
        List<String> deptIdList = new ArrayList<>();
        for (Line line : lineList) {
            if (StrUtil.isBlank(line.getDeptId())) {
                continue;
            }
            String[] split = line.getDeptId().split(",");
            deptIdList.addAll(Arrays.asList(split));
            for (String deptId : split) {
                lineMap.computeIfAbsent(deptId, k -> new ArrayList<>()).add(line);
            }
        }

        List<CalendarSettingDeptViewDto> settingDeptViewDtoList = calendarSettingDeptClient.queryList(CalendarSettingDeptQueryDto.builder().accountDeptIdList(deptIdList).startSolarCalendarTime(startDay).endSolarCalendarTime(endDay).build());
        if (CollUtil.isNotEmpty(settingDeptViewDtoList)) {
            Map<String, List<CalendarSettingDeptViewDto>> byDeptMap = settingDeptViewDtoList.stream().collect(Collectors.groupingBy(CalendarSettingDeptViewDto::getAccountDeptId));
            byDeptMap.forEach((deptId, list) -> {
                if (lineMap.containsKey(deptId)) {
                    List<Line> lines = lineMap.get(deptId);
                    // 按日期分组
                    Map<LocalDate, CalendarSettingDeptViewDto> byDayMap = list.stream().collect(Collectors.toMap(CalendarSettingDeptViewDto::getSolarCalendarTime, Function.identity()));
                    byLineAndDayCalendarSettingMap.put(lines.get(0).getId(), byDayMap);
                }
            });
        }
        ProductionEfficiencyVo efficiencyCondition = new ProductionEfficiencyVo();
        efficiencyCondition.setKanbanMaintainByLineMap(kanbanMaintainByLineMap);
        efficiencyCondition.setByLineAndDayCalendarSettingMap(byLineAndDayCalendarSettingMap);
        efficiencyCondition.setMaintainDetailByLineAndModelMap(maintainDetailByLineAndModelMap);
        return efficiencyCondition;
    }

    /**
     * 分页查询日产量汇总表列表
     *
     * @param queryDto 查询日产量汇总表vo
     * @return 日产量汇总表列表
     */
    @Override
    public PageInfo<YieldDayViewDto> queryYieldDayPage(YieldDayQueryDto queryDto) {
        return biz.queryYieldDayPage(queryDto);
    }

    /**
     * 异步汇总当日产量(吊挂out时进行累加)
     *
     * @param yieldDaySumVo 汇总当日产量vo
     * @return
     */
    @Override
    public void gatherDayYield(YieldDaySumVo yieldDaySumVo, Line line, Station station) {
        log.info("日产量汇总:YieldDayServiceImpl#gatherDayYield入参:{}", JsonUtils.toJsonString(yieldDaySumVo));

        if (!Optional.ofNullable(yieldDaySumVo).isPresent()) {
            return;
        }

        // 3.根据单件流ID查询单件流信息(不能根据站位对应的单件流ID去查,数据可能会突然变更)
        SingleFlow singleFlow = singleFlowBiz.queryById(yieldDaySumVo.getSingleFlowId());

        if (!Optional.ofNullable(singleFlow).isPresent()) {
            log.info("日产量汇总:YieldDayServiceImpl#gatherDayYield单件流为空->ID:{}", yieldDaySumVo.getSingleFlowId());
            return;
        }

        // 4.根据数据封装查询日产量信息
        YieldDayQueryDto queryYieldDayDto = YieldDayQueryDto.builder()
                .userId(yieldDaySumVo.getUserId())
                .lineId(yieldDaySumVo.getLineId())
                .stationId(yieldDaySumVo.getStationId())
                .modelId(singleFlow.getModelId())
                .eqArticleNo(singleFlow.getArticleNo())
                .eqMeasures(singleFlow.getMeasures())
                .modelPartId(singleFlow.getModelPartId())
                .processLibId(yieldDaySumVo.getProcessLibId())
                .startDayDate(LocalDate.now())
                .endDayDate(LocalDate.now())
                .build();

        YieldDay yieldDay = biz.queryByModel(queryYieldDayDto);

        // 存在则累加工序产量否则就新增
        if (Optional.ofNullable(yieldDay).isPresent()) {
            biz.updateDayNumPlusById(yieldDay.getId());
        } else {
            biz.add(combYieldDayAdd(yieldDaySumVo, line, station, singleFlow));
        }

        //在根据数据封装写入日产量的同时写入时段产量
        YieldHourQueryDto hourQueryDto = YieldHourQueryDto.builder()
                .userId(yieldDaySumVo.getUserId())
                .lineId(yieldDaySumVo.getLineId())
                .stationId(yieldDaySumVo.getStationId())
                .modelId(singleFlow.getModelId())
                .articleNo(singleFlow.getArticleNo())
                .measures(singleFlow.getMeasures())
                .modelPartId(singleFlow.getModelPartId())
                .processLibId(yieldDaySumVo.getProcessLibId())
                .dayDate(LocalDate.now())
                .dayTime(LocalTime.now().getHour())
                .build();
        YieldHour yieldHour = yieldHourBiz.queryByModel(hourQueryDto);

        // 存在则累加工序产量否则就新增
        if (Optional.ofNullable(yieldHour).isPresent()) {
            yieldHourBiz.updateHourNumById(yieldHour.getId());
        } else {
            yieldHourBiz.add(combYieldHourAdd(yieldDaySumVo, line, station, singleFlow));
        }
    }

    /**
     * 导出产量汇总
     *
     * @param queryYieldDayDto
     * @param response
     */
    @Override
    public void exportYieldDay(YieldDayQueryDto queryYieldDayDto, HttpServletResponse response) {
        List<YieldDay> yieldDays = biz.queryList(queryYieldDayDto);
        if (CollUtil.isEmpty(yieldDays)) {
            throw new CheckedException("当前条件未查询到需要导出的汇总数据");
        }

        List<EasyPoiYieldDay> easyPoiYieldDayList = BeanUtil.copyToList(yieldDays, EasyPoiYieldDay.class);

        for (int i = 0; i < easyPoiYieldDayList.size(); i++) {
            EasyPoiYieldDay item = easyPoiYieldDayList.get(i);
            item.setSerialNumber(i + 1);
            item.setDayDateStr(item.getDayDate().toString());
        }

        ExcelUtil.exportExcel(easyPoiYieldDayList, "产量汇总明细导出", EasyPoiYieldDay.class, response);
    }

    /**
     * 组合需要新增日产量表数据
     *
     * @param sumVo
     * @param line
     * @param station
     * @param singleFlow
     * @return
     */
    private YieldDayAddDto combYieldDayAdd(YieldDaySumVo sumVo, Line line, Station station, SingleFlow singleFlow) {
        YieldDayAddDto addYieldDayDto = YieldDayAddDto.builder()
                .userId(sumVo.getUserId())
                .tenantId(TenantEnum.CHANGTING.getCode())
                .userPresentNum(sumVo.getUserPresentNum())
                .workNo(sumVo.getWorkNo())
                .userName(sumVo.getUserName())
                .lineId(sumVo.getLineId())
                .lineCode(line.getLineCode())
                .lineName(line.getLineName())
                .stationId(sumVo.getStationId())
                .stationCode(station.getStationCode())
                .stationName(station.getStationName())
                .modelId(singleFlow.getModelId())
                .modelCode(singleFlow.getModelCode())
                .articleNo(singleFlow.getArticleNo())
                .color(singleFlow.getColor())
                .measures(singleFlow.getMeasures())
                .modelPartId(singleFlow.getModelPartId())
                .modelPartCode(singleFlow.getModelPartCode())
                .modelPartName(singleFlow.getModelPartName())
                .processLibId(sumVo.getProcessLibId())
                .processLibCode(sumVo.getProcessLibCode())
                .processLibName(sumVo.getProcessLibName())
                .dayNum(1)
                .dayDate(LocalDate.now())
                .rankId(sumVo.getRankId())
                .rankLineId(sumVo.getRankLineId())
                .build();

        return addYieldDayDto;
    }

    /**
     * 组合需要新增日产量表数据
     *
     * @param sumVo
     * @param line
     * @param station
     * @param singleFlow
     * @return
     */
    private YieldHourAddDto combYieldHourAdd(YieldDaySumVo sumVo, Line line, Station station, SingleFlow singleFlow) {
        YieldHourAddDto addYieldHourDto = YieldHourAddDto.builder()
                .userId(sumVo.getUserId())
                .tenantId(TenantEnum.CHANGTING.getCode())
                .userPresentNum(sumVo.getUserPresentNum())
                .workNo(sumVo.getWorkNo())
                .userName(sumVo.getUserName())
                .lineId(sumVo.getLineId())
                .lineCode(line.getLineCode())
                .lineName(line.getLineName())
                .stationId(sumVo.getStationId())
                .stationCode(station.getStationCode())
                .stationName(station.getStationName())
                .modelId(singleFlow.getModelId())
                .modelCode(singleFlow.getModelCode())
                .articleNo(singleFlow.getArticleNo())
                .color(singleFlow.getColor())
                .measures(singleFlow.getMeasures())
                .modelPartId(singleFlow.getModelPartId())
                .modelPartCode(singleFlow.getModelPartCode())
                .modelPartName(singleFlow.getModelPartName())
                .processLibId(sumVo.getProcessLibId())
                .processLibCode(sumVo.getProcessLibCode())
                .processLibName(sumVo.getProcessLibName())
                .hourNum(1)
                .dayDate(LocalDate.now())
                .dayTime(LocalTime.now().getHour())
                .rankId(sumVo.getRankId())
                .rankLineId(sumVo.getRankLineId())
                .build();

        return addYieldHourDto;
    }

    /**
     * 根据用户ID汇总员工当日产量信息
     *
     * @param userId
     * @return
     */
    @Override
    public int sumYieldDayByUserId(String userId) {
        YieldDayQueryDto queryDto = YieldDayQueryDto.builder()
                .userId(userId)
                .startDayDate(LocalDate.now())
                .endDayDate(LocalDate.now())
                .build();

        List<YieldDay> yieldDayList = biz.queryList(queryDto);

        if (CollUtil.isEmpty(yieldDayList)) {
            return 0;
        }

        return yieldDayList.stream().mapToInt(YieldDay::getDayNum).sum();
    }

    /**
     * 实际产量(根据产线和时间统计产量)
     *
     * @param startDate
     * @param endDate
     * @param lineId
     * @return
     */
    @Override
    public Integer sumYieldDayByDateLine(LocalDate startDate, LocalDate endDate, String lineId, String processLibCode) {
        YieldDayQueryDto queryDto = YieldDayQueryDto.builder()
                .rankLineId(lineId)
                .startDayDate(startDate)
                .endDayDate(endDate)
                .eqProcessLibCode(processLibCode)
                .build();

        List<YieldDay> yieldDayList = biz.queryList(queryDto);

        if (CollUtil.isEmpty(yieldDayList)) {
            return 0;
        }

        return yieldDayList.stream().mapToInt(YieldDay::getDayNum).sum();
    }

    /**
     * 实际产量(根据产线和时间统计产量)  批量产线
     *
     * @param startDate
     * @param endDate
     * @param lineIds
     * @return
     */
    @Override
    public List<YieldDay> sumYieldDayByDateLineIn(LocalDate startDate, LocalDate endDate, List<String> lineIds, String processLibCode) {
        YieldDayQueryDto queryDto = YieldDayQueryDto.builder()
                .lineIdList(lineIds)
                .startDayDate(startDate)
                .endDayDate(endDate)
                .eqProcessLibCode(processLibCode)
                .build();

        List<YieldDay> yieldDayList = biz.queryList(queryDto);

        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        return yieldDayList;
    }

    /**
     * 每天实际产量(根据产线和时间统计产量(以组检完成为准))
     *
     * @param startDate
     * @param endDate
     * @param lineId
     * @return
     */
    @Override
    public Map<LocalDate, Integer> sumYieldDayMapByDateLine(LocalDate startDate, LocalDate endDate, String lineId) {
        Map<LocalDate, Integer> map = new HashMap<>();

        // 查询日期内的所有产量以组检为准
        YieldDayQueryDto queryDto = YieldDayQueryDto.builder()
                .lineId(lineId)
                .startDayDate(startDate)
                .endDayDate(endDate)
                .eqProcessLibCode("J01")
                .build();

        List<YieldDay> yieldDayList = biz.queryList(queryDto);

        if (CollUtil.isEmpty(yieldDayList)) {
            return map;
        }

        // 按日期时间进行分组
        Map<LocalDate, List<YieldDay>> yieldDayMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDay::getDayDate));

        // 根据日期统计当前产量
        for (Map.Entry<LocalDate, List<YieldDay>> entry : yieldDayMap.entrySet()) {
            map.put(entry.getKey(), entry.getValue().stream().mapToInt(YieldDay::getDayNum).sum());
        }

        return map;
    }

    /**
     * 根据日期产线分组查询用户信息
     *
     * @param date
     * @param lineId
     * @return
     */
    @Override
    public Map<String, Integer> groupByDateLineUser(LocalDate date, String lineId) {
        YieldDayQueryDto queryDto = YieldDayQueryDto.builder()
                .rankLineId(lineId)
                .startDayDate(date)
                .endDayDate(date)
                .build();

        List<YieldDay> yieldDayList = biz.queryList(queryDto);

        if (CollUtil.isEmpty(yieldDayList)) {
            return new HashMap<>();
        }

        // 汇总用户产量信息
        Map<String, Integer> sumMap = new HashMap<>();
        for (YieldDay yieldDay : yieldDayList) {
            String userName = yieldDay.getUserName();
            Integer dayNum = yieldDay.getDayNum();

            sumMap.put(userName, sumMap.getOrDefault(userName, 0) + dayNum);
        }

        return sumMap;
    }

    /**
     * 完成数以组检完成为准根据款式汇总
     *
     * @param lineId
     * @param modelCode
     * @return
     */
    @Override
    public Integer sumYieldDayByLineModelCode(String lineId, String modelCode, LocalDate startDate, LocalDate endDate) {
        List<String> daydates = new ArrayList<>();

        if (startDate != null) {
            daydates.add(startDate.format(formatter));
        } else {
            daydates.add(null);
        }

        if (endDate != null) {
            daydates.add(endDate.format(formatter));
        } else {
            daydates.add(null);
        }

        YieldDayQueryDto queryDto = YieldDayQueryDto.builder()
                .rankLineId(lineId)
                .eqModelCode(modelCode)
                .dayDates(daydates)
                .eqProcessLibCode("J01")
                .build();

        List<YieldDay> yieldDayList = biz.queryList(queryDto);

        if (CollUtil.isEmpty(yieldDayList)) {
            return 0;
        }

        return yieldDayList.stream().mapToInt(YieldDay::getDayNum).sum();
    }

    /**
     * 根据站位和时间统计产量
     *
     * @param startDate
     * @param endDate
     * @param stationId
     * @return
     */
    @Override
    public Integer sumYieldDayByDateStation(LocalDate startDate, LocalDate endDate, String stationId) {
        YieldDayQueryDto queryDto = YieldDayQueryDto.builder()
                .startDayDate(startDate)
                .endDayDate(endDate)
                .stationId(stationId)
                .build();

        List<YieldDay> yieldDayList = biz.queryList(queryDto);

        if (CollUtil.isEmpty(yieldDayList)) {
            return 0;
        }

        return yieldDayList.stream().mapToInt(YieldDay::getDayNum).sum();
    }

    /**
     * @describe最近有组检产量的7天，包含今日 多条产线 按区
     * @author lfh
     * @date 2024/04/26 10:22
     **/
    @Override
    public List<LocalDate> queryLineIdsLastYieldDay(List<String> lineIdList) {
        return dao.queryLineIdsLastYieldDay(lineIdList);
    }

    /**
     * 根据当前手机登录用户查询产线日产量
     *
     * @param queryYieldDayDto
     * @return
     */
    @Override
    public PageInfo<YieldDayLineSumViewDto> queryYieldDayLinePage(YieldDayQueryDto queryYieldDayDto) {
        // 1.查询用户对应产量
        List<YieldDay> yieldDays = biz.queryWrapperLineList(queryYieldDayDto);

        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }

        // 2.初始化需要返回前端数据
        List<YieldDayLineSumViewDto> yieldDayLineSumViewDtoPageInfos = new ArrayList<>();
        for (YieldDay yieldDay : yieldDays) {
            YieldDayLineSumViewDto yieldDayLineSumViewDto = new YieldDayLineSumViewDto();
            yieldDayLineSumViewDto.setLineId(yieldDay.getLineId());
            yieldDayLineSumViewDto.setLineName(yieldDay.getLineName());
            yieldDayLineSumViewDto.setDayDate(yieldDay.getDayDate());
            yieldDayLineSumViewDto.setModelCode(yieldDay.getModelCode());
            yieldDayLineSumViewDto.setArticleNo(yieldDay.getArticleNo());
            yieldDayLineSumViewDto.setDayNum(yieldDay.getDayNum());
            yieldDayLineSumViewDto.setUserId(yieldDay.getUserId());
            yieldDayLineSumViewDto.setUserName(yieldDay.getUserName());
            yieldDayLineSumViewDtoPageInfos.add(yieldDayLineSumViewDto);
        }

        if (CollUtil.isEmpty(yieldDayLineSumViewDtoPageInfos)) {
            return null;
        }

        // 3.返回结果信息
        PageInfo<YieldDayLineSumViewDto> srcPageInfo = new PageInfo<>(yieldDayLineSumViewDtoPageInfos);
        return srcPageInfo;
    }

    /**
     * 根据产线信息查询员工站位日产量
     *
     * @param queryYieldDayDto
     * @return
     */
    @Override
    public PageInfo<YieldDayStationSumViewDto> queryYieldDayStationPage(YieldDayQueryDto queryYieldDayDto) {
        List<YieldDay> yieldDays = biz.queryWrapperStationList(queryYieldDayDto);

        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }

        List<YieldDayStationSumViewDto> yieldDayStationSumViewDtos = getYieldDayStationSumViewDtos(yieldDays);
        if (CollUtil.isEmpty(yieldDayStationSumViewDtos)) {
            return null;
        }

        PageInfo<YieldDayStationSumViewDto> srcPageInfo = new PageInfo<>(yieldDayStationSumViewDtos);
        return srcPageInfo;
    }

    /**
     * 员工站位产量数据转换
     *
     * @param yieldDays
     * @return
     */
    private List<YieldDayStationSumViewDto> getYieldDayStationSumViewDtos(List<YieldDay> yieldDays) {
        List<YieldDayStationSumViewDto> yieldDayStationSumViewDtos = new ArrayList<>();

        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }

        for (YieldDay yieldDay : yieldDays) {
            YieldDayStationSumViewDto yieldDayStationSumViewDto = new YieldDayStationSumViewDto();
            yieldDayStationSumViewDto.setStationCode(yieldDay.getStationCode());
            yieldDayStationSumViewDto.setMeasures(yieldDay.getMeasures());
            yieldDayStationSumViewDto.setColor(yieldDay.getColor());
            yieldDayStationSumViewDto.setProcessLibName(yieldDay.getProcessLibName());
            yieldDayStationSumViewDto.setProcessLibCode(yieldDay.getProcessLibCode());
            yieldDayStationSumViewDto.setProcessLibCode(yieldDay.getProcessLibCode());
            yieldDayStationSumViewDto.setDayNum(yieldDay.getDayNum());

            yieldDayStationSumViewDtos.add(yieldDayStationSumViewDto);
        }

        if (CollUtil.isEmpty(yieldDayStationSumViewDtos)) {
            return null;
        }

        return yieldDayStationSumViewDtos;
    }

    /**
     * 根据员工信息查询产线日产量  (不带分页)
     *
     * @param queryYieldDayDto
     * @return
     */
    @Override
    public List<YieldDayLineSumViewDto> queryYieldDayLineList(YieldDayQueryDto queryYieldDayDto) {
        List<YieldDay> yieldDays = biz.queryLineList(queryYieldDayDto);

        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }

        List<YieldDayLineSumViewDto> yieldDayLineSumViewDtoPageInfos = new ArrayList<>();
        for (YieldDay yieldDay : yieldDays) {
            YieldDayLineSumViewDto yieldDayLineSumViewDto = new YieldDayLineSumViewDto();
            yieldDayLineSumViewDto.setLineId(yieldDay.getLineId());
            yieldDayLineSumViewDto.setLineName(yieldDay.getLineName());
            yieldDayLineSumViewDto.setDayDate(yieldDay.getDayDate());
            yieldDayLineSumViewDto.setModelCode(yieldDay.getModelCode());
            yieldDayLineSumViewDto.setArticleNo(yieldDay.getArticleNo());
            yieldDayLineSumViewDto.setDayNum(yieldDay.getDayNum());
            yieldDayLineSumViewDto.setUserId(yieldDay.getUserId());
            yieldDayLineSumViewDto.setUserName(yieldDay.getUserName());
            yieldDayLineSumViewDtoPageInfos.add(yieldDayLineSumViewDto);
        }
        if (CollUtil.isEmpty(yieldDayLineSumViewDtoPageInfos)) {
            return null;
        }

        return yieldDayLineSumViewDtoPageInfos;
    }

    /**
     * 根据产线信息查询员工站位日产量 (不分页)
     *
     * @param queryYieldDayDto
     * @return
     */
    @Override
    public List<YieldDayStationSumViewDto> queryYieldDayStationList(YieldDayQueryDto queryYieldDayDto) {
        List<YieldDay> yieldDays = biz.queryStationList(queryYieldDayDto);
        if (CollUtil.isEmpty(yieldDays)) {
            return null;
        }

        List<YieldDayStationSumViewDto> yieldDayStationSumViewDtos = getYieldDayStationSumViewDtos(yieldDays);
        if (CollUtil.isEmpty(yieldDayStationSumViewDtos)) {
            return null;
        }

        return yieldDayStationSumViewDtos;
    }

    /**
     * @describe 渲染时段产量报表
     * @author sxm
     * @date 2024/3/14 15:21
     **/
    @Override
    public List<List<Object>> initPeriodYield(PeriodYieldQueryVo queryVo) {
        if (queryVo.getDayDate().isAfter(LocalDate.now())) {
            throw new ServiceException("请勿选择未来日期");
        }
        List<YieldDay> yieldDayList = getYieldDays(queryVo);

        List<DoneLog> doneLogList = getDoneLogs(queryVo);

        // 查询当前产线今日的出勤人数
        KanbanMaintain kanbanMaintain = getKanbanMaintain(queryVo);

        // 获取当前产线以及款式的日目标数量数据
        KanbanMaintainDetail kanbanMaintainDetail = getKanbanMaintainDetail(queryVo);

        // 获取上下班时间
        Integer timeCode = getTiemCode(queryVo, kanbanMaintainDetail);

        // 判断当前的时间
        LocalTime currentTime = Objects.equals(queryVo.getDayDate(), LocalDate.now()) ? LocalTime.now() : null;
        List<List<Object>> result = new ArrayList<>();
        initTableHandler(yieldDayList, kanbanMaintain, kanbanMaintainDetail, result, timeCode);
        if (CollUtil.isEmpty(yieldDayList) || CollUtil.isEmpty(doneLogList)) {
            return result;
        }
        // 根据产线获取到对应的人机排位工序流来对工序进行排序
        List<YieldDayViewDto> yieldDayViewDtoList = sortByProcess(yieldDayList, queryVo);
        Map<String, List<DoneLog>> doneMap = doneLogList.stream().collect(Collectors.groupingBy(DoneLog::getProcessLibName));

        Map<String, List<YieldDayViewDto>> groupByProcessMap = yieldDayViewDtoList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getProcessLibName, LinkedHashMap::new, Collectors.toList()));
        groupByProcessMap.forEach((processLibName, list) -> {
            List<DoneLog> logList = doneMap.get(processLibName);
            Map<String, Integer> map = groupByTime(logList);

            List<Object> values = new ArrayList<>();
            // 工序
            values.add(YieldDayReportGetVo.builder().text(processLibName).build());
            // 时段累计完成数量
            int sum = 0;
            int timeSize = Time.getTimeStr(timeCode).size();

            // 时段目标数量 =  当前款目标维护数 / 当天工作时长(小时)
            int hourtargetQuantity = 0;
            if (kanbanMaintainDetail != null) {
                hourtargetQuantity = kanbanMaintainDetail.getDailyTargetQuantity() / (timeSize * 2);
            }
            for (int i = 0; i < timeSize; i++) {
                // 当前时间段目标产量
                int dayTargetQuantity = 0;
                if (hourtargetQuantity > 0) {
                    // 当前小时目标产量 = 时段目标产量 * ((i + 1) i(第一个分段就是0，第二个时间分段就是 1 以此类推 主要是做合计) * 2(每个时间分段是2小时))
                    dayTargetQuantity = hourtargetQuantity * ((i + 1) * 2);
                }
                values.add(YieldDayReportGetVo.builder().text(dayTargetQuantity).build());
                // 实际产量
                String time = Time.getTimeStr(timeCode).get(i);

                sum = getSum(currentTime, time, map, sum, values, dayTargetQuantity);
            }
            // 填充空格
            if (timeSize == 4) {
                values.add(YieldDayReportGetVo.builder().text("").build());
                values.add(YieldDayReportGetVo.builder().text("").build());
                values.add(YieldDayReportGetVo.builder().text("").build());
            }
            result.add(values);
        });
        return result;
    }

    /**
     *  获取时段产量
     *
     * @param currentTime 当前时间
     * @param time 时间段
     * @param map 存储时间段对应的数量
     * @param sum 累计数量
     * @param values  存储数据
     * @param dayTargetQuantity 当前时间段目标产量
     * @return int
     */
    private int getSum(LocalTime currentTime, String time, Map<String, Integer> map, int sum, List<Object> values, int dayTargetQuantity) {
        // 这个时间不为空的话说明这个是当天的当前时间
        // 非当天情况，直接显示累计值
        Integer timeOutput = map.getOrDefault(time, 0);
        if (currentTime == null) {
            sum += timeOutput;
            values.add(YieldDayReportGetVo.builder().text(sum).build());
            values.add(YieldDayReportGetVo.builder().text(sum - dayTargetQuantity).build());
            return sum;
        }
        // 拆分对应对应的时间区间
        LocalTime start = LocalTime.parse(time.split("-")[0], DateTimeFormatter.ofPattern("HH:mm"));
        boolean before = currentTime.isBefore(start) || currentTime.equals(start);
        if (before) {
            if (timeOutput > 0) {
                sum += timeOutput;
                values.add(YieldDayReportGetVo.builder().text(sum).build());
                // 差异
                values.add(YieldDayReportGetVo.builder().text(sum - dayTargetQuantity).build());
            } else {
                values.add(YieldDayReportGetVo.builder().text("").build());
                // 差异
                values.add(YieldDayReportGetVo.builder().text("").build());
            }
        } else {
            sum += timeOutput;
            values.add(YieldDayReportGetVo.builder().text(sum).build());
            // 差异
            values.add(YieldDayReportGetVo.builder().text(sum - dayTargetQuantity).build());
        }
        return sum;
    }

    private KanbanMaintainDetail getKanbanMaintainDetail(PeriodYieldQueryVo queryVo) {
        KanbanMaintainDetailQueryDto kanbanMaintainDetailQueryDto = KanbanMaintainDetailQueryDto.builder()
                .lineId(queryVo.getLineId())
                .modelCode(queryVo.getModelCode())
                .maintainDate(queryVo.getDayDate())
                .selectColumns(Arrays.asList("model_code", "daily_target_quantity", "work_start_time", "work_end_time", "maintain_date")).build();
        KanbanMaintainDetail kanbanMaintainDetail = kanbanDetailBiz.queryByModel(kanbanMaintainDetailQueryDto);
        return kanbanMaintainDetail;
    }

    private KanbanMaintain getKanbanMaintain(PeriodYieldQueryVo queryVo) {
        KanbanMaintainQueryDto kanbanMaintainQueryDto = KanbanMaintainQueryDto.builder().lineId(queryVo.getLineId())
                .maintainDate(queryVo.getDayDate())
                .selectColumns(Arrays.asList("line_name", "attendance")).build();
        KanbanMaintain kanbanMaintain = kanbanBiz.queryByModel(kanbanMaintainQueryDto);
        return kanbanMaintain;
    }

    private List<DoneLog> getDoneLogs(PeriodYieldQueryVo queryVo) {
        DoneLogQueryDto doneLogQueryDto = DoneLogQueryDto.builder().eqCurrentLineId(queryVo.getLineId())
                .processLibCodeList(queryVo.getProcessLibCodeList())
                .eqModelCode(queryVo.getModelCode())
                .eqDoneDate(queryVo.getDayDate()
                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd")))
                .selectColumns(Arrays.asList("process_lib_name", "done_count", "create_time"))
                .build();
        List<DoneLog> doneLogList = doneLogBiz.queryList(doneLogQueryDto);
        return doneLogList;
    }

    private List<YieldDay> getYieldDays(PeriodYieldQueryVo queryVo) {
        // 获取当前产线以及款式的日产量数据
        YieldDayQueryDto yieldDayQueryDto = YieldDayQueryDto.builder().lineId(queryVo.getLineId())
                .modelCode(queryVo.getModelCode())
                .processLibCodeList(queryVo.getProcessLibCodeList())
                .startDayDate(queryVo.getDayDate())
                .endDayDate(queryVo.getDayDate())
                .selectColumns(Arrays.asList("process_lib_name", "process_lib_id", "process_lib_code", "day_num")).build();
        List<YieldDay> yieldDayList = biz.queryList(yieldDayQueryDto);
        return yieldDayList;
    }

    /**
     * 获取时间code
     *
     * @param queryVo              查询vo
     * @param kanbanMaintainDetail 看板维护细节
     * @return {@link Integer }
     * @author lifuhao
     * @date 2024/10/28 17:09:57
     */
    private Integer getTiemCode(PeriodYieldQueryVo queryVo, KanbanMaintainDetail kanbanMaintainDetail) {
        Integer timeCode = 0;
        if (kanbanMaintainDetail != null) {
            if (kanbanMaintainDetail.getWorkStartTime() != null && kanbanMaintainDetail.getWorkEndTime() != null) {
                timeCode = WorkTimeEnum.getWorkTimeCodeByTime(kanbanMaintainDetail.getWorkStartTime(), kanbanMaintainDetail.getWorkEndTime());
            } else {
                // 当前款没有上班时间 则获取产线级别的上班时间
                Line line = lineBiz.queryById(queryVo.getLineId());
                if (line != null) {
                    List<CalendarSettingDeptViewDto> calendarSettingDeptViewDtos = productCalendarSettingDeptClient.queryList(CalendarSettingDeptQueryDto.builder().accountDeptId(line.getDeptId()).solarCalendarTime(queryVo.getDayDate()).build());
                    if (CollUtil.isNotEmpty(calendarSettingDeptViewDtos)) {
                        CalendarSettingDeptViewDto c = calendarSettingDeptViewDtos.get(0);
                        if (c.getWorkStartTime() != null && c.getWorkEndTime() != null) {
                            timeCode = WorkTimeEnum.getWorkTimeCodeByTime(c.getWorkStartTime(), c.getWorkEndTime());
                        }
                    }
                }
            }
        }
        return timeCode;
    }

    /**
     * @Description: 根据产线获取到对应的人机排位工序流来对工序进行排序
     * @Author: sxm
     * @Date: 2024/3/19 18:23
     */
    private List<YieldDayViewDto> sortByProcess(List<YieldDay> yieldDayList, PeriodYieldQueryVo queryVo) {
        List<YieldDayViewDto> yieldDayViewDtoList = YieldDayMapper.INSTANCE.entityList2ViewDtoList(yieldDayList);
        // 根据产线获取到对应的人机排位工序流来对工序进行排序
        Rank rank = rankBiz.queryByModel(RankQueryDto.builder().eqLineId(queryVo.getLineId()).modelCode(queryVo.getModelCode()).build());
        if (rank != null) {
            List<RankProcessFlow> rankProcessFlowList = rankProcessFlowBiz.queryList(RankProcessFlowQueryDto.builder().eqRankId(rank.getId()).modelCode(queryVo.getModelCode()).build());
            if (CollUtil.isNotEmpty(rankProcessFlowList)) {
                Map<String, Integer> processSortMap = rankProcessFlowList.stream().collect(Collectors.toMap(RankProcessFlow::getProcessId, RankProcessFlow::getSortNum, (v1, v2) -> v1));
                yieldDayViewDtoList.forEach(item -> item.setSort(processSortMap.containsKey(item.getProcessLibId()) ? processSortMap.get(item.getProcessLibId()) : 0));
                yieldDayViewDtoList = yieldDayViewDtoList.stream().sorted(Comparator.comparing(YieldDayViewDto::getSort)).collect(Collectors.toList());
            }
        }
        return yieldDayViewDtoList;
    }

    /**
     * @describe 按时间分段计算产量
     * @author sxm
     * @date 2024/3/14 18:40
     **/
    private Map<String, Integer> groupByTime(List<DoneLog> list) {
        Map<String, Integer> map = MapUtil.newIdentityMap(5);
        for (Time time : Time.values()) {
            if (CollUtil.isEmpty(list)) {
                map.put(time.getTime(), 0);
            } else {
                int sum = list.stream().filter(item ->
                        item.getCreateTime().toLocalTime().isAfter(time.getStartTime())
                                && item.getCreateTime().toLocalTime().isBefore(time.getEndTime())).mapToInt(DoneLog::getDoneCount).sum();
                map.put(time.getTime(), sum);
            }
        }
        return map;
    }

    /**
     * @describe 组装表头
     * @author sxm
     * @date 2024/3/14 16:48
     **/
    private void initTableHandler(List<YieldDay> yieldDayList, KanbanMaintain kanbanMaintain, KanbanMaintainDetail kanbanMaintainDetail, List<List<Object>> result, Integer timeCode) {
        if (kanbanMaintain == null) {
            kanbanMaintain = new KanbanMaintain();
        }
        if (kanbanMaintainDetail == null) {
            kanbanMaintainDetail = new KanbanMaintainDetail();
        }
        List<Object> spanOne = new ArrayList<>();
        spanOne.add(YieldDayReportGetVo.builder().text("组别").build());
        spanOne.add(YieldDayReportGetVo.builder().text(kanbanMaintain.getLineName()).colspan(3).build());
        spanOne.add(YieldDayReportGetVo.builder().text("款号").build());
        spanOne.add(YieldDayReportGetVo.builder().text(kanbanMaintainDetail.getModelCode()).colspan(2).build());
        spanOne.add(YieldDayReportGetVo.builder().text("当日目标").colspan(3).build());
        spanOne.add(YieldDayReportGetVo.builder().text(kanbanMaintainDetail.getDailyTargetQuantity()).colspan(2).build());
        spanOne.add(YieldDayReportGetVo.builder().text("日期").colspan(2).build());
        spanOne.add(YieldDayReportGetVo.builder().text(kanbanMaintainDetail.getMaintainDate()).colspan(2).build());
        result.add(spanOne);
        // 总产量
        int daySum = yieldDayList.stream().filter(item -> "J01".equals(item.getProcessLibCode())).mapToInt(YieldDay::getDayNum).sum();
        // 出勤人数
        Integer attendance = kanbanMaintain.getAttendance();
        List<Object> spanTwo = new ArrayList<>();
        spanTwo.add(YieldDayReportGetVo.builder().text("时间").rowspan(3).build());
        spanTwo.add(YieldDayReportGetVo.builder().text("人均产量").colspan(3).build());
        spanTwo.add(YieldDayReportGetVo.builder().text(attendance == null || attendance == 0 ? 0 : daySum / attendance + "件").colspan(3).build());
        spanTwo.add(YieldDayReportGetVo.builder().text("当天班组人数").colspan(3).build());
        spanTwo.add(YieldDayReportGetVo.builder().text(attendance).colspan(2).build());
        spanTwo.add(YieldDayReportGetVo.builder().text("设定工作时间").colspan(2).build());
        spanTwo.add(YieldDayReportGetVo.builder().text("10.0小时").colspan(3).build());
        result.add(spanTwo);
        List<Object> spanThree = new ArrayList<>();
        spanThree.add(YieldDayReportGetVo.builder().text("上午").colspan(6).build());
        spanThree.add(YieldDayReportGetVo.builder().text("下午").colspan(9).build());
        result.add(spanThree);
        List<Object> spanFour = new ArrayList<>();
        List<String> timeStr = Time.getTimeStr(timeCode);
        Time.getTimeStr(timeCode).forEach(item -> spanFour.add(YieldDayReportGetVo.builder().text(item).colspan(3).build()));
        if (timeStr.size() == 4) {
            spanFour.add(YieldDayReportGetVo.builder().text("-").colspan(3).build());
        }
        result.add(spanFour);
        List<Object> spanFive = new ArrayList<>();
        spanFive.add(YieldDayReportGetVo.builder().text("工序").build());
        for (int i = 0; i < 5; i++) {
            spanFive.add(YieldDayReportGetVo.builder().text("目标产量").build());
            spanFive.add(YieldDayReportGetVo.builder().text("实际产量").build());
            spanFive.add(YieldDayReportGetVo.builder().text("差异").build());
        }
        result.add(spanFive);
    }

    /**
     * 查询日产量汇总表列表（不分页）
     *
     * @param queryYieldDayDto 查询日产量汇总表dto
     * @return 日产量汇总表列表
     */
    @Override
    public List<YieldDay> queryList(YieldDayQueryDto queryYieldDayDto) {
        return biz.queryList(queryYieldDayDto);
    }

    /**
     * @describe 最近有组检产量的7天，包含今日
     * @author sxm
     * @date 2024/3/14 15:21
     **/
    @Override
    public List<LocalDate> queryLastYieldDay(String lineId) {
        return biz.queryLastYieldDay(lineId);
    }

    /**
     * @Description:导出时段产量报表
     * @Author: sxm
     * @Date: 2024/3/19 9:54
     */
    @Override
    public void exportPeriodYield(PeriodYieldQueryVo queryVo, HttpServletResponse response) {
        if (queryVo.getDayDate().isAfter(LocalDate.now())) {
            throw new ServiceException("请勿选择未来日期");
        }
        List<YieldDay> yieldDayList = getYieldDays(queryVo);

        List<DoneLog> doneLogList = getDoneLogs(queryVo);

        // 查询当前产线今日的出勤人数
        KanbanMaintain kanbanMaintain = getKanbanMaintain(queryVo);
        if (kanbanMaintain == null) {
            throw new ServiceException("未找到当前产线看板数据");
        }

        // 获取当前产线以及款式的日目标数量数据
        KanbanMaintainDetail kanbanMaintainDetail = getKanbanMaintainDetail(queryVo);
        if (kanbanMaintainDetail == null) {
            throw new ServiceException("未找到当前产线看板数据");
        }

//        List<YieldDay> yieldDayList = biz.queryList(YieldDayQueryDto.builder().lineId(queryVo.getLineId()).modelCode(queryVo.getModelCode()).processLibNameList(queryVo.getProcessLibNameList()).startDayDate(queryVo.getDayDate()).endDayDate(queryVo.getDayDate()).build());
//        List<DoneLog> doneLogList = doneLogBiz.queryList(DoneLogQueryDto.builder().eqCurrentLineId(queryVo.getLineId()).eqModelCode(queryVo.getModelCode()).processLibNameList(queryVo.getProcessLibNameList()).eqDoneDate(queryVo.getDayDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))).build());
        // 查询当前产线今日的出勤人数
//        KanbanMaintain kanbanMaintain = kanbanBiz.queryByModel(KanbanMaintainQueryDto.builder().eqLineId(queryVo.getLineId()).maintainDate(queryVo.getDayDate()).build());

        // 获取当前产线以及款式的日目标数量数据
//        KanbanMaintainDetail kanbanMaintainDetail = kanbanDetailBiz.queryByModel(KanbanMaintainDetailQueryDto.builder().eqLineId(queryVo.getLineId()).eqModelCode(queryVo.getModelCode()).maintainDate(queryVo.getDayDate()).build());

        // 总产量
        int daySum = yieldDayList.stream().filter(item -> "J01".equals(item.getProcessLibCode())).mapToInt(YieldDay::getDayNum).sum();
        // 出勤人数
        Integer attendance = kanbanMaintain.getAttendance();
        /** 1、组装表头 */
        Map<String, Object> headerMap = new HashMap<>();
        headerMap.put("lineName", kanbanMaintain.getLineName());
        headerMap.put("modelCode", queryVo.getModelCode());
        headerMap.put("dailyTargetQuantity", kanbanMaintainDetail.getDailyTargetQuantity());
        headerMap.put("day", queryVo.getDayDate());
        headerMap.put("perCapita", attendance == null || attendance == 0 ? 0 : daySum / attendance + "件");
        headerMap.put("attendance", attendance);

        // 获取上下班时间
        Integer timeCode = getTiemCode(queryVo, kanbanMaintainDetail);

        // 填充动态时间标签
        if (WorkTimeEnum.ELEVEN.getCode().equals(timeCode)) {
            headerMap.put("dynamicsTime", "18:10-21:10");
        } else if (WorkTimeEnum.TEN.getCode().equals(timeCode)) {
            headerMap.put("dynamicsTime", "18:10-20:10");
        } else {
            headerMap.put("dynamicsTime", "-");
        }


        /** 2、组装工序产量数据 */
        List<Map> bodyList = new ArrayList<>();
        // 根据产线获取到对应的人机排位工序流来对工序进行排序
        List<YieldDayViewDto> yieldDayViewDtoList = sortByProcess(yieldDayList, queryVo);
        Map<String, List<DoneLog>> doneMap = doneLogList.stream().collect(Collectors.groupingBy(DoneLog::getProcessLibName));
        Map<String, List<YieldDayViewDto>> groupByProcessMap = yieldDayViewDtoList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getProcessLibName, LinkedHashMap::new, Collectors.toList()));
        groupByProcessMap.forEach((processLibName, list) -> {
            List<DoneLog> logList = doneMap.get(processLibName);
            Map<String, Integer> map = groupByTime(logList);
            Map<Object, Object> bodyMap = new HashMap<>();
            // 工序
            bodyMap.put("processName", processLibName);
            // 时段累计完成数量
            int sum = 0;
            // 第几列
            int span = 1;
            for (int i = 0; i < Time.getTimeStr(timeCode).size(); i++) {
                // 当前时间段目标产量
                int dayTargetQuantity = 0;
                if (kanbanMaintainDetail != null) {
                    dayTargetQuantity = kanbanMaintainDetail.getDailyTargetQuantity() / Time.getTimeStr(timeCode).size() * (i + 1);
                }
                bodyMap.put(span++ + "", dayTargetQuantity);
                // 实际产量
                String time = Time.getTimeStr(timeCode).get(i);
                sum += map.get(time);

                String[] parts = time.split("-");
                LocalTime start = LocalTime.parse(parts[0], DateTimeFormatter.ofPattern("HH:mm"));
                LocalTime end = LocalTime.parse(parts[1], DateTimeFormatter.ofPattern("HH:mm"));
                boolean isToday = queryVo.getDayDate().isEqual(LocalDate.now()) && (LocalTime.now().isBefore(start) || LocalTime.now().isAfter(end));
                if (isToday) {
                    bodyMap.put(span++ + "", 0);
                    bodyMap.put(span++ + "", 0);
                } else {
                    bodyMap.put(span++ + "", sum);
                    // 差异
                    bodyMap.put(span++ + "", sum - dayTargetQuantity);
                }
            }
            // 填充空格
            if (Time.getTimeStr(timeCode).size() == 4) {
                bodyMap.put(span++ + "", "");
                bodyMap.put(span++ + "", "");
                bodyMap.put(span++ + "", "");
            }
            bodyList.add(bodyMap);
        });
        //  dataMap对应的是模板中  {字段名}格式
        try {
            ExcelUtil.templateExcelExport(response, queryVo.getDayDate() + "_report.xlsx", "/template/periodYieldPoiTemplate.xlsx", headerMap, bodyList);
        } catch (Exception e) {
            throw new ServiceException("导出失败");
        }
    }

    /**
     * @Description: 移动端车间产量分析本月报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisByMonth(LocalDate month) {
        if (month == null) {
            month = LocalDate.now();
        }
        LocalDate firstDayOfMonth = month.withDayOfMonth(1);
        LocalDate lastDayOfMonth = month.with(TemporalAdjusters.lastDayOfMonth());
        // AT01-AT16的产线id
        List<String> lineIdList = ClassRoom.getAllLineId();
        // 月初至月末的产量信息
        List<YieldDay> yieldDayList = biz.queryList(YieldDayQueryDto.builder().lineIdList(lineIdList).eqProcessLibCode("J01").startDayDate(firstDayOfMonth).endDayDate(lastDayOfMonth).build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        // 月初至今的产量目标
        Map<LocalDate, List<KanbanMaintainDetail>> maintainDetailMap = new HashMap<>();
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(firstDayOfMonth).endMaintainDate(lastDayOfMonth).build());
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            maintainDetailMap = maintainDetailList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getMaintainDate));
        }

        List<YieldAnalysisViewDto> resultList = new ArrayList<>();
        Map<LocalDate, List<YieldDay>> yieldMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDay::getDayDate));
        Map<LocalDate, List<KanbanMaintainDetail>> finalMaintainDetailMap = maintainDetailMap;
        List<YieldAnalysisViewDto> finalResultList = resultList;
        yieldMap.forEach((day, list) -> {
            int sum = list.stream().mapToInt(YieldDay::getDayNum).sum();
            if (sum > 0) {
                int dailyTargetQuantity = 0;
                if (finalMaintainDetailMap.containsKey(day)) {
                    List<KanbanMaintainDetail> kanbanMaintainDetailList = finalMaintainDetailMap.get(day);
                    dailyTargetQuantity = kanbanMaintainDetailList.stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
                }
                YieldAnalysisViewDto vo = new YieldAnalysisViewDto();
                vo.setDateFormatter(day.format(DateTimeFormatter.ofPattern("M月d日")));
                vo.setDate(day);
                // 本日目标数量合计
                vo.setDailyTargetQuantity(dailyTargetQuantity);
                vo.setYieldQuantity(sum);
                vo.setFinishRate(dailyTargetQuantity == 0 ? BigDecimal.valueOf(100) : getRate(sum, dailyTargetQuantity, 4));
                // 效率
                vo.setEfficiency(computeTodayEfficiency(day, sum, dailyTargetQuantity));
                finalResultList.add(vo);
            }
        });
        resultList = resultList.stream().sorted(Comparator.comparing(YieldAnalysisViewDto::getDate).reversed()).collect(Collectors.toList());
        return resultList;
    }

    /**
     * @Description: 移动端车间产量七日产量分析柱状图
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public List<YieldAnalysisViewDto> standardTendency() {
        // 最近有组检产量的7天，包含今日
        List<LocalDate> localDateList = biz.queryLastYieldDay(null);
        // 查询返回的是降序的时间，看板展示的升序
        localDateList = localDateList.stream().sorted(Comparator.comparing(Function.identity())).collect(Collectors.toList());
        List<YieldDayViewDto> yieldDayList = biz.queryDayNumByDay(YieldDayQueryDto.builder().eqProcessLibCode("J01")
                .dayDateList(localDateList).build());
        Map<LocalDate, List<YieldDayViewDto>> yieldMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate));
        List<YieldAnalysisViewDto> resultList = new ArrayList<>();
        for (LocalDate day : localDateList) {
            YieldAnalysisViewDto vo = new YieldAnalysisViewDto();
            vo.setDateFormatter(day.format(DateTimeFormatter.ofPattern("MM/dd")));
            int sum = yieldMap.get(day).stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            vo.setYieldQuantity(sum);
            resultList.add(vo);
        }
        return resultList;
    }

    /**
     * @Description: 移动端车间产量分析某日报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisByDay(LocalDate day) {
        // AT01-AT16的产线id
        List<String> lineIdList = ClassRoom.getAllLineId();
        // 查询当天数据
        List<YieldDay> yieldDayList = biz.queryList(YieldDayQueryDto.builder().lineIdList(lineIdList).startDayDate(day).endDayDate(day).build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        List<YieldAnalysisViewDto> resultList = new ArrayList<>();
        // 目标
        Map<String, List<KanbanMaintainDetail>> maintainDetailMap = new HashMap<>();
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(day).endMaintainDate(day).build());
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            maintainDetailMap = maintainDetailList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getLineName));
        }
        Map<String, List<KanbanMaintainDetail>> finalMaintainDetailMap = maintainDetailMap;

        Map<String, List<YieldDay>> yieldMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDay::getLineName));
        List<YieldAnalysisViewDto> finalResultList = resultList;
        yieldMap.forEach((lineName, list) -> {
            YieldDay yieldDay = list.get(0);
            // 按照1-16产线查的产量数据不知道为什么会多个AT20产线的数据 故此加个判断
            if (lineIdList.contains(yieldDay.getLineId())) {
                YieldAnalysisViewDto resultVo = new YieldAnalysisViewDto();
                resultVo.setLineName(lineName);
                // 投入
                Integer inputQuantity = list.stream().filter(item -> "G01".equals(item.getProcessLibCode())).mapToInt(YieldDay::getDayNum).sum();
                resultVo.setInputQuantity(inputQuantity);
                // 目标
                Integer targetQuantity = 0;
                if (finalMaintainDetailMap.containsKey(lineName)) {
                    targetQuantity = finalMaintainDetailMap.get(lineName).stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
                }
                resultVo.setDailyTargetQuantity(targetQuantity);
                // 产量
                Integer yieldQuantity = list.stream().filter(item -> "J01".equals(item.getProcessLibCode())).mapToInt(YieldDay::getDayNum).sum();
                resultVo.setYieldQuantity(yieldQuantity);
                // 达成率
                resultVo.setFinishRate(targetQuantity == 0 ? BigDecimal.valueOf(100) : getRate(yieldQuantity, targetQuantity, 4));
                // 效率
                BigDecimal efficiency = computeTodayEfficiency(day, yieldQuantity, targetQuantity);
                resultVo.setEfficiency(efficiency);
                // 当前目标 = 当前产量 / 效率 * 100
                resultVo.setDailyTargetQuantityByNow(efficiency.compareTo(BigDecimal.ZERO) > 0 ? NumberUtil.div(yieldQuantity, efficiency).multiply(new BigDecimal("100")).intValue() : 0);
                finalResultList.add(resultVo);
            }
        });
        resultList = resultList.stream().sorted(Comparator.comparing(YieldAnalysisViewDto::getLineName)).collect(Collectors.toList());
        return resultList;
    }


    /**
     * @Description: 移动端车间产量分析某日报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisByDayV2(YieldAnalysisInfoQueryDto queryDto) {
        // 选中的产线id
        List<String> lineIdList = getIdList(queryDto);
        // 查询当天数据
        List<YieldDayViewDto> yieldDayList = biz.queryPushAndDayNumByLine(YieldDayQueryDto.builder().lineIdList(lineIdList)
                .startDayDate(queryDto.getDay()).endDayDate(queryDto.getDay()).build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        ProductionEfficiencyVo productionEfficiency = queryEfficiencyCondition(lineIdList, queryDto.getDay(), queryDto.getDay());
        // 出勤人数
        Map<String, List<KanbanMaintain>> kanbanMaintainByLineMap = productionEfficiency.getKanbanMaintainByLineMap();
        // 工作时间按产线分组与日期分组 <lineId,<day, workTime>>
        Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap = productionEfficiency.getByLineAndDayCalendarSettingMap();
        // SAH 按产线与款分组
        Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap = productionEfficiency.getMaintainDetailByLineAndModelMap();
        return getYieldAnalysisViewDtoList(queryDto, lineIdList, yieldDayList, kanbanMaintainByLineMap, byLineAndDayCalendarSettingMap, maintainDetailByLineAndModelMap);
    }

    private static List<String> getIdList(YieldAnalysisInfoQueryDto queryDto) {
        List<String> lineIdList = queryDto.getLineIdList();
        if (CollUtil.isNotEmpty(lineIdList)) {
            lineIdList = queryDto.getLineIdList();
        } else {
            // AT01-AT16的产线id
            lineIdList = ClassRoom.getAllLineId();
        }
        return lineIdList;
    }

    /**
     *  获取移动端车间产量分析某日报表
     *
     * @param queryDto 查询条件
     * @param lineIdList 产线列表
     * @param yieldDayList 产线数据
     * @param kanbanMaintainByLineMap  Kanban数据
     * @param byLineAndDayCalendarSettingMap 工作时间数据
     * @param maintainDetailByLineAndModelMap 模型数据
     * @return {@link List }<{@link YieldAnalysisViewDto }>
     */
    private List<YieldAnalysisViewDto> getYieldAnalysisViewDtoList(YieldAnalysisInfoQueryDto queryDto, List<String> lineIdList, List<YieldDayViewDto> yieldDayList, Map<String, List<KanbanMaintain>> kanbanMaintainByLineMap, Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap, Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap) {
        List<YieldAnalysisViewDto> resultList = new ArrayList<>();
        // 目标
        Map<String, List<KanbanMaintainDetail>> maintainDetailMap = new HashMap<>();
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(queryDto.getDay()).endMaintainDate(queryDto.getDay()).build());
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            maintainDetailMap = maintainDetailList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getLineName));
        }
        Map<String, List<KanbanMaintainDetail>> finalMaintainDetailMap = maintainDetailMap;


        //产线键值对(因为hanger_yield_day里面只能用rank_line_id是没有名称冗余的，因此需要进行反查)
        List<Line> lines = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdList).build());
        Map<String, Line> lineMap = null;
        if (CollUtil.isNotEmpty(lines)) {
            lineMap = lines.stream().collect(Collectors.toMap(Line::getId, Function.identity()));
        }
        Map<String, List<YieldDayViewDto>> yieldMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getLineId));
        List<YieldAnalysisViewDto> finalResultList = resultList;
        Map<String, Line> finalLineMap = lineMap;
        yieldMap.forEach((lineId, list) -> {
            if (CollUtil.isNotEmpty(finalLineMap) && finalLineMap.containsKey(lineId)) {
                String lineName = finalLineMap.get(lineId).getLineName();
                // 按照1-16产线查的产量数据不知道为什么会多个AT20产线的数据 故此加个判断
                YieldAnalysisViewDto resultVo = new YieldAnalysisViewDto();
                resultVo.setLineName(lineName);
                resultVo.setLineId(list.get(0).getLineId());
                // 投入
                Integer inputQuantity = list.stream().mapToInt(YieldDayViewDto::getLinePush).sum();
                resultVo.setInputQuantity(inputQuantity);
                // 目标
                Integer targetQuantity = 0;
                if (finalMaintainDetailMap.containsKey(lineName)) {
                    targetQuantity = finalMaintainDetailMap.get(lineName).stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
                }
                resultVo.setDailyTargetQuantity(targetQuantity);
                // 产量
                Integer yieldQuantity = list.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
                resultVo.setYieldQuantity(yieldQuantity);
                // 达成率 改成当前达成率
//                resultVo.setFinishRate(targetQuantity == 0 ? BigDecimal.valueOf(100) : getRate(yieldQuantity, targetQuantity, 4));
                // 效率
//                BigDecimal efficiency = computeTodayEfficiency(queryDto.getDay(), yieldQuantity, targetQuantity);
//                resultVo.setEfficiency(efficiency);
                // 效率
                BigDecimal efficiency = computingEfficiency(queryDto.getDay(), list, kanbanMaintainByLineMap, byLineAndDayCalendarSettingMap, maintainDetailByLineAndModelMap);

                resultVo.setEfficiency(efficiency);
                // 获取该产线的工作时间
                CalendarSettingDeptViewDto calendarSettingDeptViewDto = null;
                if (byLineAndDayCalendarSettingMap.containsKey(list.get(0).getLineId())) {
                    Map<LocalDate, CalendarSettingDeptViewDto> byLineCalendarSettingMap = byLineAndDayCalendarSettingMap.get(list.get(0).getLineId());
                    if (byLineCalendarSettingMap.containsKey(queryDto.getDay())) {
                        calendarSettingDeptViewDto = byLineCalendarSettingMap.get(queryDto.getDay());
                    }
                }
                // 获取当前目标分钟数
                double efficiencyNum = computeTodayEfficiencyNumNew(targetQuantity, calendarSettingDeptViewDto, queryDto.getDay());
                resultVo.setDailyTargetQuantityByNow((int) efficiencyNum);

                // 目标达成率
//                if (efficiencyNum > 0) {
//                    resultVo.setFinishRate(new BigDecimal(yieldQuantity * 100 / efficiencyNum));
//                } else {
//                    resultVo.setFinishRate(new BigDecimal(100));
//                }

                // 当前目标 = 当前产量 / 效率 * 100
//                Integer dailyTargetQuantityByNow = efficiency.compareTo(BigDecimal.ZERO) > 0 ? NumberUtil.div(yieldQuantity, efficiency).multiply(new BigDecimal("100")).intValue() : 0;
//                resultVo.setDailyTargetQuantityByNow(dailyTargetQuantityByNow);
                // 当前达成率
                resultVo.setFinishRate(efficiencyNum == 0 ? BigDecimal.valueOf(100) : getCompletionRate(yieldQuantity, efficiencyNum, 2));

                finalResultList.add(resultVo);
            }
        });
        resultList = resultList.stream().sorted(Comparator.comparing(YieldAnalysisViewDto::getLineName)).collect(Collectors.toList());
        return resultList;
    }


    /**
     *  获取指定时间段内指定产线的指定款号的总效率
     *
     * @param queryDto 查询参数
     * @return {@link Object }
     */
    @Override
    public Object queryYieldAnalysisByDayV3(YieldAnalysisInfoQueryDto queryDto) {
        List<String> lineIdList = getIdList(queryDto);
        // 查询当天数据
        List<YieldDayViewDto> yieldDayList = biz.queryPushAndDayNumByLine(YieldDayQueryDto.builder().lineIdList(lineIdList)
                .startDayDate(queryDto.getDay()).endDayDate(queryDto.getDay()).build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        ProductionEfficiencyVo productionEfficiency = queryDayEfficiencyCondition(lineIdList, queryDto.getDay(), queryDto.getDay());
        // 出勤人数
        Map<String, List<KanbanMaintain>> kanbanMaintainByLineMap = productionEfficiency.getKanbanMaintainByLineMap();
        // 工作时间按产线分组与日期分组 <lineId,<day, workTime>>
        Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap = productionEfficiency.getByLineAndDayCalendarSettingMap();
        // SAH 按产线与款分组
        Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap = productionEfficiency.getMaintainDetailByLineAndModelMap();
        List<YieldAnalysisViewDto> analysisViewDtoList = getYieldAnalysisViewDtoList(queryDto, lineIdList, yieldDayList, kanbanMaintainByLineMap, byLineAndDayCalendarSettingMap, maintainDetailByLineAndModelMap);
        // 总目标数
        int totalTargetQuantity = 0;
        // 总产量
        int totalYieldQuantity = 0;
        // 当前总目标数
        int totalTargetQuantityByNow = 0;
        // 总投入
        int totalInputQuantity = 0;
        for (YieldAnalysisViewDto viewDto : analysisViewDtoList) {
            totalTargetQuantity += viewDto.getDailyTargetQuantity() != null ? viewDto.getDailyTargetQuantity() : 0;
            totalYieldQuantity += viewDto.getYieldQuantity() != null ? viewDto.getYieldQuantity() : 0;
            totalTargetQuantityByNow += viewDto.getDailyTargetQuantityByNow() != null ? viewDto.getDailyTargetQuantityByNow() : 0;
            totalInputQuantity += viewDto.getInputQuantity() != null ? viewDto.getInputQuantity() : 0;
        }

        JSONObject total = new JSONObject();
        total.put("total", "合计");
        // 总目标数
        total.put("totalTargetQuantitySum", totalTargetQuantity);
        // 总产量
        total.put("totalYieldSum", totalYieldQuantity);
        // 当前总目标数
        total.put("totalTargetQuantityByNowSum", totalTargetQuantityByNow);
        // 总投入数
        total.put("totalInputSum", totalInputQuantity);
        // 总达成率
        total.put("totalFinishRate", totalTargetQuantityByNow == 0 ? BigDecimal.valueOf(100) : getCompletionRate(totalYieldQuantity, totalTargetQuantityByNow, 2));
        // 总效率计算
        BigDecimal efficiency = computingEfficiency(queryDto.getDay(), yieldDayList, kanbanMaintainByLineMap, byLineAndDayCalendarSettingMap, maintainDetailByLineAndModelMap);
        total.put("totalEfficiency", efficiency);
        return new JSONObject().fluentPut("date", analysisViewDtoList).fluentPut("footerTotal", CollUtil.toList(total));
    }


    /**
     * @Description: 移动端车间生产排名
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @Override
    public List<YieldAnalysisViewDto> queryYieldRank(YieldAnalysisInfoQueryDto queryDto) {
        LocalDate now = LocalDate.now();
        LocalDate startDate = now;
        LocalDate endDate = now;
        if (queryDto.getDay() != null) {
            startDate = queryDto.getDay();
            endDate = queryDto.getDay();
        } else if (queryDto.getMonth() != null) {
            // 当月初到当月末
            startDate = queryDto.getMonth().withDayOfMonth(1);
            endDate = queryDto.getMonth().with(TemporalAdjusters.lastDayOfMonth());
        }

        List<String> allLineId = ClassRoom.getAllLineId();
        // 查询当天数据
        List<YieldDay> yieldDayList = biz.queryList(YieldDayQueryDto.builder().lineIdList(allLineId).startDayDate(startDate).endDayDate(endDate).eqProcessLibCode("J01").build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        List<YieldAnalysisViewDto> resultList = new ArrayList<>();
        List<YieldAnalysisViewDto> finalResultList = resultList;

        ProductionEfficiencyVo productionEfficiency = queryEfficiencyCondition(allLineId, startDate, endDate);
        // 出勤人数
        Map<String, List<KanbanMaintain>> kanbanMaintainByLineMap = productionEfficiency.getKanbanMaintainByLineMap();
        // 目标、SAH 按产线分组
        Map<String, List<KanbanMaintainDetail>> maintainDetailByLineMap = productionEfficiency.getMaintainDetailByLineMap();
        // 工作时间按产线分组与日期分组 <lineId,<day, workTime>>
        Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap = productionEfficiency.getByLineAndDayCalendarSettingMap();
        // SAH 按产线与款分组
        Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap = productionEfficiency.getMaintainDetailByLineAndModelMap();

        Map<String, List<YieldDay>> yieldMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDay::getLineId));

        yieldMap.forEach((lineId, list) -> {
            String lineName = list.iterator().next().getLineName();
            // 按照1-16产线查的产量数据不知道为什么会多个AT20产线的数据 故此加个判断
            if (!lineName.contains("20")) {
                YieldAnalysisViewDto resultVo = new YieldAnalysisViewDto();
                resultVo.setLineName(lineName);
                // 目标
                int targetQuantity = getTargetQuantity(lineId, maintainDetailByLineMap);
                resultVo.setDailyTargetQuantity(targetQuantity);
                // 产量
                Integer yieldQuantity = list.stream().mapToInt(YieldDay::getDayNum).sum();
                resultVo.setYieldQuantity(yieldQuantity);
                // 人数
                List<KanbanMaintain> kanbanMaintains = kanbanMaintainByLineMap.get(lineId);
                if (CollUtil.isNotEmpty(kanbanMaintains)) {
                    int sum = kanbanMaintains.stream().mapToInt(KanbanMaintain::getAttendance).sum();
                    int dayNum = kanbanMaintains.stream().collect(Collectors.groupingBy(KanbanMaintain::getMaintainDate)).keySet().size();
                    resultVo.setPeopleCount(dayNum == 0 ? 0 : sum / dayNum);
                }

                /** 效率*/
                // 产量按日期分组
                Map<LocalDate, List<YieldDay>> yieldByDayMap = list.stream().collect(Collectors.groupingBy(YieldDay::getDayDate));
                // 获取该产线的工作时间
                Map<LocalDate, CalendarSettingDeptViewDto> byLineCalendarSettingMap = byLineAndDayCalendarSettingMap.get(lineId);
                if (queryDto.getDay() != null) {
                    resultVo.setWorkHoursMaintenanceFlag(BooleanEnum.NO.getIntCode());
                    if (CollUtil.isNotEmpty(byLineCalendarSettingMap) && byLineCalendarSettingMap.containsKey(queryDto.getDay())) {
                        CalendarSettingDeptViewDto calendarSettingDeptViewDto = byLineCalendarSettingMap.get(queryDto.getDay());
                        if (calendarSettingDeptViewDto.getWorkStartTime() != null && calendarSettingDeptViewDto.getWorkEndTime() != null) {
//                            String startTime = calendarSettingDeptViewDto.getWorkStartTime().getHour() + ":" + calendarSettingDeptViewDto.getWorkStartTime().getMinute();
//                            String endTime = calendarSettingDeptViewDto.getWorkEndTime().getHour() + ":" + calendarSettingDeptViewDto.getWorkEndTime().getMinute();
//                            String startTime = LocalDateTimeUtil.formatTime(calendarSettingDeptViewDto.getWorkStartTime().atDate(LocalDate.now()), "HH:mm");
//                            String endTime = LocalDateTimeUtil.formatTime(calendarSettingDeptViewDto.getWorkEndTime().atDate(LocalDate.now()), "HH:mm");
                            resultVo.setWorkHours(String.valueOf(calendarSettingDeptViewDto.getWorkTime()));
                            resultVo.setWorkHoursMaintenanceFlag(BooleanEnum.YES.getIntCode());
                        }
                    } else {
                        resultVo.setWorkHours("8");
                        resultVo.setWorkHoursMaintenanceFlag(BooleanEnum.YES.getIntCode());
                    }
                }
                List<BigDecimal> efficiencyList = getEfficiencyList(lineId, yieldByDayMap, byLineCalendarSettingMap, maintainDetailByLineAndModelMap, resultVo);
                BigDecimal reduce = efficiencyList.stream().filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
                resultVo.setEfficiency(CollUtil.isEmpty(efficiencyList) ? BigDecimal.ZERO : NumberUtil.div(reduce, yieldByDayMap.size(), 0));
                finalResultList.add(resultVo);
            }
        });
        // 按效率倒序
        if (queryDto.getSort() == null || queryDto.getSort() == 1) {
            resultList = resultList.stream().sorted(Comparator.comparing(YieldAnalysisViewDto::getEfficiency).reversed()).collect(Collectors.toList());
        } else {
            // 按效率升序
            resultList = resultList.stream().sorted(Comparator.comparing(YieldAnalysisViewDto::getEfficiency)).collect(Collectors.toList());
        }
        return resultList;
    }

    private static int getTargetQuantity(String lineId, Map<String, List<KanbanMaintainDetail>> maintainDetailByLineMap) {
        int targetQuantity = 0;
        List<KanbanMaintainDetail> kanbanMaintainDetails = maintainDetailByLineMap.get(lineId);
        if (CollUtil.isNotEmpty(kanbanMaintainDetails)) {
            targetQuantity = kanbanMaintainDetails.stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
        }
        return targetQuantity;
    }

    private List<BigDecimal> getEfficiencyList(String lineId, Map<LocalDate, List<YieldDay>> yieldByDayMap, Map<LocalDate, CalendarSettingDeptViewDto> byLineCalendarSettingMap, Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap, YieldAnalysisViewDto resultVo) {
        List<BigDecimal> efficiencyList = new ArrayList<>();
        yieldByDayMap.forEach((day, yieldByDayList) -> {
            Map<String, List<YieldDay>> yieldByModelMap = yieldByDayList.stream().collect(Collectors.groupingBy(YieldDay::getModelId));

            // 获取该天的工作时间
            CalendarSettingDeptViewDto settingDeptViewDto;
            if (byLineCalendarSettingMap != null) {
                settingDeptViewDto = byLineCalendarSettingMap.get(day);
            } else {
                settingDeptViewDto = null;
            }
            List<BigDecimal> modelIdEfficiencyList = new ArrayList<>();
            yieldByModelMap.forEach((modelId, yieldByModelList) -> {
                if (maintainDetailByLineAndModelMap.containsKey(lineId)) {
                    Map<String, BigDecimal> stringBigDecimalMap = maintainDetailByLineAndModelMap.get(lineId);
                    if (stringBigDecimalMap.containsKey(modelId)) {
                        Integer thisModelYieldQuantity = yieldByModelList.stream().mapToInt(YieldDay::getDayNum).sum();
                        BigDecimal SAH = stringBigDecimalMap.get(modelId);
//                                efficiencyList.add(getEfficiencyNew(day, SAH, thisModelYieldQuantity, resultVo.getPeopleCount(), settingDeptViewDto));
                        modelIdEfficiencyList.add(getEfficiencyNewTwo(day, SAH, thisModelYieldQuantity, resultVo.getPeopleCount(), settingDeptViewDto));
                    }
                }
            });
            if (CollUtil.isNotEmpty(modelIdEfficiencyList)) {
                efficiencyList.add(modelIdEfficiencyList.stream().reduce(BigDecimal.ZERO, BigDecimal::add));
            } else {
                efficiencyList.add(BigDecimal.ZERO);
            }
        });
        return efficiencyList;
    }


    private BigDecimal getRate(Number v1, Number v2, Integer scale) {
        BigDecimal div = NumberUtil.div(v1, v2, scale);
        BigDecimal mul = NumberUtil.mul(div, 100).setScale(2);
        return mul;
    }


    private BigDecimal getCompletionRate(Number v1, Number v2, Integer scale) {
        BigDecimal div = NumberUtil.div(v1, v2, scale);
        return NumberUtil.mul(div, 100).setScale(0, RoundingMode.HALF_UP);
    }

    /**
     * @Description: 移动端车间产量分析本年报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisByYear() {
        LocalDate now = LocalDate.now();
        LocalDate firstDayOfYear = LocalDate.of(now.getYear(), 1, 1);
        // AT01-AT16的产线id
        List<String> lineIdList = ClassRoom.getAllLineId();
        // 获取本年的产量数据
        List<YieldDayViewDto> yieldDayList = biz.queryDayNumByDay(YieldDayQueryDto.builder().lineIdList(lineIdList)
                .startDayDate(firstDayOfYear).endDayDate(now)
                .eqProcessLibCode("J01").build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        List<YieldAnalysisViewDto> resultList = new ArrayList<>();
        // 获取本年的目标数据 按月分组
        Map<Month, List<KanbanMaintainDetail>> maintainDetailMap = new HashMap<>();
        // 获取本年的目标数据 按日分组
        Map<LocalDate, List<KanbanMaintainDetail>> maintainDetailByDayMap = new HashMap<>();
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryTargetNumByDay(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(firstDayOfYear).endMaintainDate(now).build());
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            maintainDetailMap = maintainDetailList.stream().collect(Collectors.groupingBy(item -> item.getMaintainDate().getMonth()));
            maintainDetailByDayMap = maintainDetailList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getMaintainDate));
        }
        Map<Month, List<YieldDayViewDto>> monthListMap = yieldDayList.stream().collect(Collectors.groupingBy(item -> item.getDayDate().getMonth()));
        Map<Month, List<KanbanMaintainDetail>> finalMaintainDetailMap = maintainDetailMap;
        List<YieldAnalysisViewDto> finalResultList = resultList;
        Map<LocalDate, List<KanbanMaintainDetail>> finalMaintainDetailByDayMap = maintainDetailByDayMap;
        monthListMap.forEach((month, list) -> {
            YieldAnalysisViewDto resultVo = new YieldAnalysisViewDto();
            resultVo.setDate(LocalDate.of(now.getYear(), month, 1));
            resultVo.setDateFormatter(LocalDate.of(now.getYear(), month, 1).format(DateTimeFormatter.ofPattern("M月")));
            // 产量
            int yieldQuantity = list.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            resultVo.setYieldQuantity(yieldQuantity);
            if (finalMaintainDetailMap.containsKey(month)) {
                // 目标
                int dailyTargetQuantity = finalMaintainDetailMap.get(month).stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
                resultVo.setDailyTargetQuantity(dailyTargetQuantity);
                resultVo.setFinishRate(dailyTargetQuantity == 0 ? BigDecimal.valueOf(100) : getRate(yieldQuantity, dailyTargetQuantity, 4));
                // 求月效率
                Map<LocalDate, List<YieldDayViewDto>> map = list.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate));
                List<BigDecimal> efficiencyList = new ArrayList<>();
                map.forEach((day, yieldTodayList) -> {
                    int daySum = yieldTodayList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
                    if (finalMaintainDetailByDayMap.containsKey(day)) {
                        int dailyTargetQuantityByDay = finalMaintainDetailByDayMap.get(day).stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
                        BigDecimal decimal = computeTodayEfficiency(day, daySum, dailyTargetQuantityByDay);
                        efficiencyList.add(decimal);
                    }
                });
                BigDecimal reduce = efficiencyList.stream().filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
                resultVo.setEfficiency(MapUtil.isEmpty(map) ? new BigDecimal("0") : reduce.divide(new BigDecimal(map.keySet().size()), 2));
            } else {
                resultVo.setDailyTargetQuantity(0);
                resultVo.setFinishRate(BigDecimal.valueOf(100));
            }
            finalResultList.add(resultVo);
        });
        resultList = resultList.stream().sorted(Comparator.comparing(YieldAnalysisViewDto::getDate).reversed()).collect(Collectors.toList());
        return resultList;
    }

    /**
     * @Description: 移动端车间产量分析本年报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public Object queryYieldAnalysisByYearV2(YieldAnalysisInfoQueryDto queryDto) {
        LocalDate firstDayOfYear = queryDto.getYear().with(TemporalAdjusters.firstDayOfYear());
        LocalDate lastDayOfYear = queryDto.getYear().with(TemporalAdjusters.lastDayOfYear());
        // AT01-AT16的产线id
        List<String> lineIdList = getLineIdList(queryDto);

        ProductionEfficiencyVo productionEfficiency = queryDayEfficiencyCondition(lineIdList, firstDayOfYear, lastDayOfYear);
        // 出勤人数
        Map<String, List<KanbanMaintain>> kanbanMaintainByLineMap = productionEfficiency.getKanbanMaintainByLineMap();
        // 工作时间按产线分组与日期分组 <lineId,<day, workTime>>
        Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap = productionEfficiency.getByLineAndDayCalendarSettingMap();
        // SAH 按产线与款分组
        Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap = productionEfficiency.getMaintainDetailByLineAndModelMap();


        // 获取当年的产量数据
        List<YieldDayViewDto> yieldDayList = biz.queryDayNumAndModelByDay(YieldDayQueryDto.builder()
                .lineIdList(lineIdList).startDayDate(firstDayOfYear).endDayDate(lastDayOfYear)
                .eqProcessLibCode(DefaultProcess.GROUP_CHECK.getCode()).build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        List<YieldAnalysisViewDto> resultList = new ArrayList<>();

        // 获取当年的目标数据 按日分组
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList)
                .startMaintainDate(firstDayOfYear).endMaintainDate(lastDayOfYear).build());
        Map<String, Integer> maintainDetailSumMap = new HashMap<>();
        Set<Month> monthSet = new HashSet<>();
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            for (KanbanMaintainDetail detail : maintainDetailList) {
                // 日期加时间
                String key = detail.getMaintainDate() + "-" + detail.getLineId();
                maintainDetailSumMap.merge(key, detail.getDailyTargetQuantity(), Integer::sum);
                monthSet.add(detail.getMaintainDate().getMonth());
            }
        }

        Map<Month, List<YieldDayViewDto>> monthListMap = yieldDayList.stream().collect(Collectors.groupingBy(item -> item.getDayDate().getMonth()));
        // 总目标数
        AtomicInteger totalTargetSum = new AtomicInteger();
        // 总产量
        AtomicInteger totalYieldSum = new AtomicInteger();
        // 效率列表
        List<BigDecimal> totalefficiencyList = new ArrayList<>();
        // 获取当前月份
        LocalDate now = LocalDate.now();
        monthListMap.forEach((month, list) -> {
            YieldAnalysisViewDto resultVo = new YieldAnalysisViewDto();
            resultVo.setDate(LocalDate.of(queryDto.getYear().getYear(), month, 1));
            resultVo.setDateFormatter(LocalDate.of(queryDto.getYear().getYear(), month, 1).format(DateTimeFormatter.ofPattern("M月")));
            // 产量
            int yieldQuantity = list.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            resultVo.setYieldQuantity(yieldQuantity);
            totalYieldSum.addAndGet(yieldQuantity);
            if (monthSet.contains(month)) {
                // 求月效率
                Map<LocalDate, List<YieldDayViewDto>> map = list.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate));
                AtomicInteger currentTargetSum = new AtomicInteger();

                List<BigDecimal> efficiencyList = new ArrayList<>();
                map.forEach((day, yieldTodayList) -> {

                    // 效率
                    BigDecimal efficiency = computingEfficiency(day, yieldTodayList, kanbanMaintainByLineMap, byLineAndDayCalendarSettingMap, maintainDetailByLineAndModelMap);
                    efficiencyList.add(efficiency);

                    // 计算达成率
                    Integer dailyTargetQuantity = getDailyTargetQuantity(day, yieldTodayList, maintainDetailSumMap, now, byLineAndDayCalendarSettingMap);
                    if (dailyTargetQuantity != null) {
                        currentTargetSum.addAndGet(dailyTargetQuantity);
                    }
                });
                // BigDecimal reduce = efficiencyList.stream().filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
               // BigDecimal efficiency = MapUtil.isEmpty(map) ? new BigDecimal("0") : NumberUtil.div(reduce, map.keySet().size(), 0);
                BigDecimal efficiency = getEfficiency(efficiencyList, MapUtil.isEmpty(map) ? 0 : map.keySet().size());
                resultVo.setEfficiency(efficiency);
                totalefficiencyList.add(efficiency);

                int currentTarget = currentTargetSum.get();
                resultVo.setDailyTargetQuantity(currentTarget);
                totalTargetSum.addAndGet(currentTarget);
                resultVo.setFinishRate(currentTarget == 0 ? BigDecimal.valueOf(100) : getCompletionRate(yieldQuantity, currentTarget, 2));
            } else {
                resultVo.setDailyTargetQuantity(0);
                resultVo.setFinishRate(BigDecimal.valueOf(100));
            }
            resultList.add(resultVo);
        });
        // 底部合计
        JSONObject total = new JSONObject();
        int totalTarget = totalTargetSum.get();
        int totalYield = totalYieldSum.get();
        total.put("total", "合计");
        // 总目标数
        total.put("totalTargetQuantitySum", totalTarget);
        // 总产量
        total.put("totalYieldSum", totalYield);
        // 总达成率
        total.put("totalFinishRate", totalTarget == 0 ? BigDecimal.valueOf(100) : getCompletionRate(totalYield, totalTarget, 2));
        // 总效率计算
        BigDecimal efficiency = getEfficiency(totalefficiencyList, monthListMap.keySet().size());
        total.put("totalEfficiency", efficiency);
        return new JSONObject().fluentPut("date", resultList.stream().sorted(Comparator.comparing(YieldAnalysisViewDto::getDate)
                .reversed()).collect(Collectors.toList())).fluentPut("footerTotal", CollUtil.toList(total));
    }

    /**
     *  获取日效率
     *
     * @param day 天
     * @param yieldTodayList 产量
     * @param now 当天日期
     * @param byLineAndDayCalendarSettingMap 日历数据
     * @return {@link Integer }
     */
    private Integer getDailyTargetQuantity(LocalDate day, List<YieldDayViewDto> yieldTodayList,
                                           Map<String, Integer> maintainDetailSumMap, LocalDate now,
                                           Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap) {
        int targetQuantitySum = yieldTodayList.stream().map(YieldDayViewDto::getLineId).distinct()
                .mapToInt(lineId -> maintainDetailSumMap.getOrDefault(day + "-" + lineId, 0)).sum();
        if (!Objects.equals(now, day)) {
            return targetQuantitySum;
        }

        String lineId = yieldTodayList.get(0).getLineId();
        double efficiencyNum = getEfficiencyNum(day, byLineAndDayCalendarSettingMap, lineId, targetQuantitySum);
        return (int) efficiencyNum;
    }

    private double getEfficiencyNum(LocalDate day, Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap, String lineId, int targetQuantitySum) {
        CalendarSettingDeptViewDto calendarSettingDeptViewDto = null;
        if (byLineAndDayCalendarSettingMap != null && byLineAndDayCalendarSettingMap.containsKey(lineId)) {
            Map<LocalDate, CalendarSettingDeptViewDto> byLineCalendarSettingMap = byLineAndDayCalendarSettingMap.get(lineId);
            if (byLineCalendarSettingMap != null && byLineCalendarSettingMap.containsKey(day)) {
                calendarSettingDeptViewDto = byLineCalendarSettingMap.get(day);
            }
        }
        // 获取当前目标分钟数
        return computeTodayEfficiencyNumNew(targetQuantitySum, calendarSettingDeptViewDto, day);
    }

    private static List<String> getLineIdList(YieldAnalysisInfoQueryDto queryDto) {
        List<String> lineIdList = null;
        if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            // 选中的产线
            lineIdList = queryDto.getLineIdList();
        } else if (CollUtil.isNotEmpty(queryDto.getClassRoomCodeList())) {
            // 选中的课室
            lineIdList = ClassRoom.getLineIdListByCodeList(queryDto.getClassRoomCodeList());
        } else {
            // AT01-AT16的产线id
            lineIdList = ClassRoom.getAllLineId();
        }
        return lineIdList;
    }


    /**
     * @Description: 移动端车间产量分析月报表明细(按课室维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisGroupByClassRoomByMonth(YieldAnalysisInfoQueryDto queryDto) {
        LocalDate firstDayOfMonth = queryDto.getMonth().withDayOfMonth(1);
        LocalDate lastDayOfMonth = queryDto.getMonth().with(TemporalAdjusters.lastDayOfMonth());
        // AT01-AT16的产线id
        List<String> lineIdList = ClassRoom.getAllLineId();
        // 月初至月末的产量信息
        List<YieldDay> yieldDayList = biz.queryList(YieldDayQueryDto.builder().lineIdList(lineIdList).eqProcessLibCode("J01").startDayDate(firstDayOfMonth).endDayDate(lastDayOfMonth).build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        // 月初至今的产量目标
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(firstDayOfMonth).endMaintainDate(lastDayOfMonth).build());
        List<YieldAnalysisViewDto> resultList = new ArrayList<>();
        // 按课室维度
        for (ClassRoom classRoom : ClassRoom.values()) {
            List<String> thisClassRoomLineIdList = classRoom.getLineIdList();
            // 目标
            List<KanbanMaintainDetail> thisKanbanMaintainDetailList = maintainDetailList.stream().filter(item -> thisClassRoomLineIdList.contains(item.getLineId())).collect(Collectors.toList());
            // 按日分组
            Map<LocalDate, List<KanbanMaintainDetail>> maintainDetailByDayMap = new HashMap<>();
            if (CollUtil.isNotEmpty(thisKanbanMaintainDetailList)) {
                maintainDetailByDayMap = thisKanbanMaintainDetailList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getMaintainDate));
            }
            int targetQuantitySum = thisKanbanMaintainDetailList.stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
            // 产量
            List<YieldDay> thisYieldDayList = yieldDayList.stream().filter(item -> thisClassRoomLineIdList.contains(item.getLineId())).toList();
            int yieldSum = thisYieldDayList.stream().mapToInt(YieldDay::getDayNum).sum();

            YieldAnalysisViewDto model = new YieldAnalysisViewDto();
            model.setClassRoomName(classRoom.getName());
            model.setClassRoomCode(classRoom.getCode());
            model.setDate(queryDto.getMonth());
            model.setDailyTargetQuantity(targetQuantitySum);
            model.setYieldQuantity(yieldSum);
            model.setFinishRate(targetQuantitySum == 0 ? BigDecimal.valueOf(100) : getRate(yieldSum, targetQuantitySum, 4));
            // 效率
            Map<LocalDate, List<YieldDay>> map = thisYieldDayList.stream().collect(Collectors.groupingBy(YieldDay::getDayDate));
            List<BigDecimal> efficiencyList = new ArrayList<>();
            Map<LocalDate, List<KanbanMaintainDetail>> finalMaintainDetailByDayMap = maintainDetailByDayMap;
            map.forEach((day, yieldTodayList) -> {
                int daySum = yieldTodayList.stream().mapToInt(YieldDay::getDayNum).sum();
                int dailyTargetQuantityByDay = finalMaintainDetailByDayMap.containsKey(day) ? finalMaintainDetailByDayMap.get(day).stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum() : 0;
                BigDecimal decimal = computeTodayEfficiency(day, daySum, dailyTargetQuantityByDay);
                efficiencyList.add(decimal);
            });
            BigDecimal reduce = efficiencyList.stream().filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            model.setEfficiency(MapUtil.isEmpty(map) ? new BigDecimal("0") : reduce.divide(new BigDecimal(map.keySet().size()), 2));
            resultList.add(model);
        }
        return resultList;
    }

    /**
     * @Description: 移动端车间产量分析月报表明细(按班组维度)
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisGroupByLineByMonth(YieldAnalysisInfoQueryDto queryDto) {
        // 选中的课室
        List<Integer> classRoomCodeList = queryDto.getClassRoomCodeList();
        // 月初到月末
        LocalDate firstDayOfMonth = queryDto.getMonth().withDayOfMonth(1);
        LocalDate lastDayOfMonth = queryDto.getMonth().with(TemporalAdjusters.lastDayOfMonth());

        // 选中的课室下的的产线id
        List<String> lineIdList = ClassRoom.getLineIdListByCodeList(classRoomCodeList);
        // 月初至月末的产量信息
        List<YieldDay> yieldDayList = biz.queryList(YieldDayQueryDto.builder().lineIdList(lineIdList).eqProcessLibCode("J01").startDayDate(firstDayOfMonth).endDayDate(lastDayOfMonth).build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        // 月初至今的产量目标
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(firstDayOfMonth).endMaintainDate(lastDayOfMonth).build());
        List<YieldAnalysisViewDto> resultList = new ArrayList<>();
        // 按班组分组
        Map<String, List<YieldDay>> yieldByLineMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDay::getLineId));
        List<YieldAnalysisViewDto> finalResultList = resultList;
        yieldByLineMap.forEach((lineId, list) -> {
            // 目标
            List<KanbanMaintainDetail> thisKanbanMaintainDetailList = maintainDetailList.stream().filter(item -> lineId.equals(item.getLineId())).collect(Collectors.toList());
            Map<LocalDate, List<KanbanMaintainDetail>> kanbanMaintainDetailByDayMap = thisKanbanMaintainDetailList.stream().collect(Collectors.groupingBy(KanbanMaintainDetail::getMaintainDate));
            int targetQuantitySum = thisKanbanMaintainDetailList.stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
            // 产量
            int yieldSum = list.stream().mapToInt(YieldDay::getDayNum).sum();
            YieldDay yieldDay = list.get(0);
            YieldAnalysisViewDto model = new YieldAnalysisViewDto();
            model.setLineId(lineId);
            model.setLineName(yieldDay.getLineName());
            model.setDate(queryDto.getMonth());
            model.setDailyTargetQuantity(targetQuantitySum);
            model.setYieldQuantity(yieldSum);
            model.setFinishRate(targetQuantitySum == 0 ? BigDecimal.valueOf(100) : getRate(yieldSum, targetQuantitySum, 4));
            // 本组该月效率
            Map<LocalDate, List<YieldDay>> map = list.stream().collect(Collectors.groupingBy(YieldDay::getDayDate));
            List<BigDecimal> efficiencyList = new ArrayList<>();
            map.forEach((day, yieldTodayList) -> {
                int daySum = yieldTodayList.stream().mapToInt(YieldDay::getDayNum).sum();
                int dailyTargetQuantityByDay = kanbanMaintainDetailByDayMap.containsKey(day) ? kanbanMaintainDetailByDayMap.get(day).stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum() : 0;
                BigDecimal decimal = computeTodayEfficiency(day, daySum, dailyTargetQuantityByDay);
                efficiencyList.add(decimal);
            });
            BigDecimal reduce = efficiencyList.stream().filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            model.setEfficiency(MapUtil.isEmpty(map) ? new BigDecimal("0") : reduce.divide(new BigDecimal(map.keySet().size()), 2));
            finalResultList.add(model);
        });
        // 按效率降序
        resultList = resultList.stream().sorted(Comparator.comparing(YieldAnalysisViewDto::getEfficiency).reversed()).collect(Collectors.toList());
        return resultList;
    }

    /**
     * @Description: 移动端车间产量分析月报表明细(按日期维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @Override
    public List<YieldAnalysisViewDto> queryYieldAnalysisGroupByDay(YieldAnalysisInfoQueryDto queryDto) {
        // 选中的课室
        List<String> lineIdList = queryDto.getLineIdList();
        // 月初到月末
        LocalDate firstDayOfMonth = queryDto.getMonth().withDayOfMonth(1);
        LocalDate lastDayOfMonth = queryDto.getMonth().with(TemporalAdjusters.lastDayOfMonth());

        // 月初至月末的产量信息
        List<YieldDay> yieldDayList = biz.queryList(YieldDayQueryDto.builder().lineIdList(lineIdList).eqProcessLibCode("J01").startDayDate(firstDayOfMonth).endDayDate(lastDayOfMonth).build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        // 月初至今的产量目标
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(firstDayOfMonth).endMaintainDate(lastDayOfMonth).build());
        List<YieldAnalysisViewDto> resultList = new ArrayList<>();
        // 按日期分组
        Map<LocalDate, List<YieldDay>> yieldByDayMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDay::getDayDate));
        List<YieldAnalysisViewDto> finalResultList = resultList;
        yieldByDayMap.forEach((day, list) -> {
            // 目标
            List<KanbanMaintainDetail> thisKanbanMaintainDetailList = maintainDetailList.stream().filter(item -> day.equals(item.getMaintainDate())).collect(Collectors.toList());
            int targetQuantitySum = thisKanbanMaintainDetailList.stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
            // 产量
            int yieldSum = list.stream().mapToInt(YieldDay::getDayNum).sum();
            YieldAnalysisViewDto model = new YieldAnalysisViewDto();
            model.setDate(day);
            model.setDateFormatter(day.format(DateTimeFormatter.ofPattern("M月d日")));
            model.setDailyTargetQuantity(targetQuantitySum);
            model.setYieldQuantity(yieldSum);
            model.setFinishRate(targetQuantitySum == 0 ? BigDecimal.valueOf(100) : getRate(yieldSum, targetQuantitySum, 4));
            // 效率
            BigDecimal decimal = computeTodayEfficiency(day, yieldSum, targetQuantitySum);
            model.setEfficiency(decimal);
            finalResultList.add(model);
        });
        // 按效率降序
        resultList = resultList.stream().sorted(Comparator.comparing(YieldAnalysisViewDto::getDate).reversed()).collect(Collectors.toList());
        return resultList;
    }


    /**
     * @Description: 移动端车间产量分析月报表明细(按日期维度)
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @Override
    public Object queryYieldAnalysisGroupByDayV2(YieldAnalysisInfoQueryDto queryDto) {
        List<String> lineIdList = getLineIdList(queryDto);
        // 月初到月末
        LocalDate firstDayOfMonth = queryDto.getMonth().withDayOfMonth(1);
        LocalDate lastDayOfMonth = queryDto.getMonth().with(TemporalAdjusters.lastDayOfMonth());

        // 月初至月末的产量信息
        List<YieldDayViewDto> yieldDayList = biz.queryDayNumAndModelByDay(YieldDayQueryDto.builder().lineIdList(lineIdList)
                .eqProcessLibCode(DefaultProcess.GROUP_CHECK.getCode()).startDayDate(firstDayOfMonth).endDayDate(lastDayOfMonth).build());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        ProductionEfficiencyVo productionEfficiency = queryDayEfficiencyCondition(lineIdList, firstDayOfMonth, lastDayOfMonth);
        // 出勤人数
        Map<String, List<KanbanMaintain>> kanbanMaintainByLineMap = productionEfficiency.getKanbanMaintainByLineMap();
        // 工作时间按产线分组与日期分组 <lineId,<day, workTime>>
        Map<String, Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap = productionEfficiency.getByLineAndDayCalendarSettingMap();
        // SAH 按产线与款分组
        Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap = productionEfficiency.getMaintainDetailByLineAndModelMap();

        // 月初至今的产量目标
        Map<String, Integer> maintainDetailMap = getMaintainDetailMap(lineIdList, firstDayOfMonth, lastDayOfMonth);
        List<YieldAnalysisViewDto> resultList = new ArrayList<>();
        // 按日期分组
        Map<LocalDate, List<YieldDayViewDto>> yieldByDayMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getDayDate));
        // 总目标数
        AtomicInteger totalTargetSum = new AtomicInteger();
        // 当前总目标数
        AtomicInteger currentTotalTargetSum = new AtomicInteger();
        // 总产量
        AtomicInteger totalYieldSum = new AtomicInteger();
        // 效率列表
        List<BigDecimal> efficiencyList = new ArrayList<>();
        yieldByDayMap.forEach((day, list) -> {
            // 目标
            int targetQuantitySum = list.stream().map(YieldDayViewDto::getLineId).distinct()
                    .mapToInt(lineId -> maintainDetailMap.getOrDefault(day + "-" + lineId, 0)).sum();
            // 产量
            int yieldSum = list.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
            YieldAnalysisViewDto model = new YieldAnalysisViewDto();
            model.setDate(day);
            model.setDateFormatter(day.format(DateTimeFormatter.ofPattern("M月d日")));
            model.setDailyTargetQuantity(targetQuantitySum);
            model.setYieldQuantity(yieldSum);
            totalTargetSum.addAndGet(targetQuantitySum);
            totalYieldSum.addAndGet(yieldSum);
            // 获取该产线的工作时间
            CalendarSettingDeptViewDto calendarSettingDeptViewDto = null;
            if (byLineAndDayCalendarSettingMap.containsKey(list.get(0).getLineId())) {
                Map<LocalDate, CalendarSettingDeptViewDto> byLineCalendarSettingMap = byLineAndDayCalendarSettingMap.get(list.get(0).getLineId());
                if (byLineCalendarSettingMap.containsKey(day)) {
                    calendarSettingDeptViewDto = byLineCalendarSettingMap.get(day);
                }
            }
            // 获取当前目标分钟数
            double efficiencyNum = computeTodayEfficiencyNumNew(targetQuantitySum, calendarSettingDeptViewDto, day);
            currentTotalTargetSum.addAndGet((int) efficiencyNum);
            // 达成率
            model.setFinishRate(efficiencyNum == 0 ? BigDecimal.valueOf(100) : getCompletionRate(yieldSum, efficiencyNum, 2));
            // 效率
//            BigDecimal decimal = computeTodayEfficiency(day, yieldSum, targetQuantitySum);
//            model.setEfficiency(decimal);
            // 效率
            BigDecimal efficiency = computingEfficiency(day, list, kanbanMaintainByLineMap, byLineAndDayCalendarSettingMap, maintainDetailByLineAndModelMap);
            efficiencyList.add(efficiency);
            model.setEfficiency(efficiency);
            resultList.add(model);
        });

        // 底部合计
        JSONObject total = new JSONObject();
        int totalTarget = totalTargetSum.get();
        int totalYield = totalYieldSum.get();
        int currentTotalTarget = currentTotalTargetSum.get();
        total.put("total", "合计");
        // 总目标数
        total.put("totalTargetQuantitySum", totalTarget);
        // 总产量
        total.put("totalYieldSum", totalYield);
        // 总达成率
        total.put("totalFinishRate", currentTotalTarget == 0 ? BigDecimal.valueOf(100) : getCompletionRate(totalYield, currentTotalTarget, 2));
        // 总效率计算
        BigDecimal efficiency = getEfficiency(efficiencyList, yieldByDayMap.keySet().size());
        total.put("totalEfficiency", efficiency);
        return new JSONObject().fluentPut("date", resultList.stream().sorted(Comparator.comparing(YieldAnalysisViewDto::getDate)
                        .reversed()).collect(Collectors.toList())).fluentPut("footerTotal", CollUtil.toList(total));
    }

    /**
     *  获取看板数据维护明细
     *
     * @param lineIdList 产线id列表
     * @param firstDayOfMonth 月末
     * @param lastDayOfMonth 月除
     * @return {@link Map }<{@link String }, {@link Integer }>
     */
    private Map<String, Integer> getMaintainDetailMap(List<String> lineIdList, LocalDate firstDayOfMonth, LocalDate lastDayOfMonth) {
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList)
                .startMaintainDate(firstDayOfMonth).endMaintainDate(lastDayOfMonth).build());
        if (CollUtil.isEmpty(maintainDetailList)) {
            return Collections.emptyMap();
        }

        return maintainDetailList.stream().collect(Collectors.groupingBy(kan -> kan.getMaintainDate() + "-" + kan.getLineId(),
                Collectors.summingInt(KanbanMaintainDetail::getDailyTargetQuantity)));

    }

    /**
     *  获取总效率
     *
     * @param efficiencyList 效率列表
     * @param size 条数
     * @return {@link BigDecimal }
     */
    private static BigDecimal getEfficiency(List<BigDecimal> efficiencyList, int size) {
        if (CollUtil.isEmpty(efficiencyList) || size <= 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal sum = efficiencyList.stream().filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        if (BigDecimal.ZERO.compareTo(sum) == 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal average = NumberUtil.div(sum, size, 2);
        return average.setScale(0, RoundingMode.HALF_UP);
    }

    /**
     * 计算效率
     *
     * @param day                             日期
     * @param list                            产量数据
     * @param kanbanMaintainByLineMap         看板维护数据 日期+班组
     * @param byLineAndDayCalendarSettingMap  上班时间数据  产线 ——> 日期
     * @param maintainDetailByLineAndModelMap 看板款式维护数据  日期+班组-> modelId
     * @author lifuhao
     * @date 2024/10/31 16:42:10
     */
    private BigDecimal computingEfficiency(LocalDate day, List<YieldDayViewDto> list, Map<String, List<KanbanMaintain>> kanbanMaintainByLineMap, Map<String,
            Map<LocalDate, CalendarSettingDeptViewDto>> byLineAndDayCalendarSettingMap, Map<String, Map<String, BigDecimal>> maintainDetailByLineAndModelMap) {
        // 效率总和
        List<BigDecimal> efficiencyList = new ArrayList<>();
        // 按产线分组
        Map<String, List<YieldDayViewDto>> yieldMap = list.stream().collect(Collectors.groupingBy(YieldDayViewDto::getLineId));

        yieldMap.forEach((lineId, lineYieldList) -> {
            // 人数
            Integer peopleCount;
            // 对应key值
            String key = day + "-" + lineId;
            List<KanbanMaintain> kanbanMaintains = kanbanMaintainByLineMap.get(key);
            if (CollUtil.isNotEmpty(kanbanMaintains)) {
                int sum = kanbanMaintains.stream().mapToInt(KanbanMaintain::getAttendance).sum();
                int dayNum = kanbanMaintains.stream().collect(Collectors.groupingBy(KanbanMaintain::getMaintainDate)).keySet().size();
                peopleCount = dayNum == 0 ? 0 : sum / dayNum;
            } else {
                peopleCount = 0;
            }

            // 获取该产线的工作时间
            CalendarSettingDeptViewDto calendarSettingDeptViewDto = null;
            if (byLineAndDayCalendarSettingMap.containsKey(lineId)) {
                Map<LocalDate, CalendarSettingDeptViewDto> byLineCalendarSettingMap = byLineAndDayCalendarSettingMap.get(lineId);
                calendarSettingDeptViewDto = byLineCalendarSettingMap.get(day);
            }

            // 按款分组 sah按照款维护的 所以要先按款分组
            Map<String, List<YieldDayViewDto>> yieldByModelMap = lineYieldList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getModelId));
            CalendarSettingDeptViewDto finalCalendarSettingDeptViewDto = calendarSettingDeptViewDto;
            List<BigDecimal> lineEfficiencyList = new ArrayList<>();
            yieldByModelMap.forEach((modelId, yieldByModelList) -> {
                if (maintainDetailByLineAndModelMap.containsKey(key)) {
                    Map<String, BigDecimal> stringBigDecimalMap = maintainDetailByLineAndModelMap.get(key);
                    if (stringBigDecimalMap.containsKey(modelId)) {
                        Integer thisModelYieldQuantity = yieldByModelList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
                        BigDecimal SAH = stringBigDecimalMap.get(modelId);
                        lineEfficiencyList.add(getEfficiencyNewTwo(day, SAH, thisModelYieldQuantity, peopleCount, finalCalendarSettingDeptViewDto));
                    }
                }
            });

            if (CollUtil.isNotEmpty(lineEfficiencyList)) {
                efficiencyList.add(lineEfficiencyList.stream().reduce(BigDecimal.ZERO, BigDecimal::add));
            } else {
                efficiencyList.add(BigDecimal.ZERO);
            }
        });

        // 效率平均值
        if (CollUtil.isEmpty(efficiencyList)) {
            return BigDecimal.ZERO;
        }
        BigDecimal reduce = efficiencyList.stream().filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        return NumberUtil.div(reduce, yieldMap.keySet().size(), 0);
    }


    /**
     * 计算分钟目标数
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

        // 1.计算分钟目标数据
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

    /**        ------------------------------------------以下是件资接口    ------------------------------------------------------*/

    /**
     * @Description: 移动端件资管理报表查询条件
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public Object querySalarySearchTree() {
        List<String> allLineIdList = ClassRoom.getAllLineId();
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(allLineIdList).build());
        lineList = lineList.stream().sorted(Comparator.comparing(Line::getLineName)).collect(Collectors.toList());
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(Line::getId, Line::getDeptId));
        List<String> deptIdList = lineList.stream().map(Line::getDeptId).collect(Collectors.toList());
        List<AccountUserViewDto> userViewDtoList = userClient.queryList(AccountUserQueryDto.builder().depatIdList(deptIdList).status(0).build());

        Map<String, List<AccountUserViewDto>> userMap = userViewDtoList.stream().collect(Collectors.groupingBy(AccountUserViewDto::getDeptId));
        Map<String, List<AccountUserViewDto>> lineTouserMap = new HashMap<>();
        lineMap.forEach((lineId, deptId) -> lineTouserMap.put(lineId, userMap.get(deptId)));

        JSONArray one = new JSONArray();
        for (ClassRoom classRoom : ClassRoom.values()) {
            JSONObject classJb = new JSONObject();
            classJb.put("classRoom", classRoom.getName());
            classJb.put("classCode", classRoom.getCode());
            one.add(classJb);

            List<String> lineIdList = ClassRoom.getLineIdListByCode(classRoom.getCode());
            if (CollUtil.isEmpty(lineIdList)) {
                continue;
            }
            JSONArray two = new JSONArray();
            List<Line> thisLine = lineList.stream().filter(item -> lineIdList.contains(item.getId())).collect(Collectors.toList());
            for (Line line : thisLine) {
                JSONObject lineJb = new JSONObject();
                lineJb.put("lineId", line.getId());
                lineJb.put("lineName", line.getLineName());
                two.add(lineJb);

                JSONArray three = new JSONArray();
                List<AccountUserViewDto> userByLine = lineTouserMap.get(line.getId());
                if (CollUtil.isNotEmpty(userByLine)) {
                    for (AccountUserViewDto user : userByLine) {
                        JSONObject userJb = new JSONObject();
                        userJb.put("userId", user.getId());
                        userJb.put("userName", user.getName());
                        three.add(userJb);
                    }
                }
                lineJb.put("list", three);
            }
            classJb.put("list", two);
        }
        return one;
    }


    /**
     * @Description: 移动端件资管理报表
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public SalaryManagementViewDto querySalaryByDate(SalaryManagementQueryDto queryDto) {
        // 1、组装查询参数
        List<YieldDay> yieldDayList = biz.queryList(initQuery(queryDto));
        log.info("查询yieldDay结果数量：{}", yieldDayList.size());
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        // 2、获取工价键值对  k:modelId+articleNo+processId
        Map<String, BigDecimal> processPriceMap = getProcessPrice(yieldDayList);
        // 3、计算组装
        List<SalaryByUserViewDto> salaryByUserList = new ArrayList<>();
        Map<String, List<YieldDay>> yieldByUserMap = yieldDayList.stream().collect(Collectors.groupingBy(YieldDay::getUserId));
        List<SalaryByUserViewDto> finalSalaryByUserList = salaryByUserList;
        yieldByUserMap.forEach((userId, list) -> {
            SalaryByUserViewDto model = new SalaryByUserViewDto();
            // 按日期分组
            Map<LocalDate, List<YieldDay>> yieldByDayMap = list.stream().collect(Collectors.groupingBy(YieldDay::getDayDate));
            YieldDay yieldDay = list.get(0);
            model.setClassName(ClassRoom.getClassRoomByLineId(yieldDay.getLineId()));
            model.setLineId(yieldDay.getLineId());
            model.setLineName(yieldDay.getLineName());
            model.setUserId(userId);
            model.setUserName(yieldDay.getUserName());
            model.setQuantity(list.stream().mapToInt(YieldDay::getDayNum).sum());
            // 件资
            BigDecimal processPriceMul = new BigDecimal("0.000");
            for (YieldDay item : list) {
                BigDecimal processPrice = processPriceMap.get(item.getModelId() + item.getArticleNo() + item.getProcessLibId());
                BigDecimal mul = NumberUtil.mul(item.getDayNum(), processPrice);
                processPriceMul = NumberUtil.add(processPriceMul, mul);
            }
            model.setSalary(processPriceMul);
            // 平均件资(件资/天数)
            model.setSalaryAvg(MapUtil.isEmpty(yieldByDayMap) ? new BigDecimal("0") : NumberUtil.div(processPriceMul, yieldByDayMap.keySet().size(), 3));
            // 查询平均件资低于140(1:是;0:否)
            if (queryDto.getQueryType() == 1 && model.getSalaryAvg().compareTo(new BigDecimal("140.000")) < 0) {
                finalSalaryByUserList.add(model);
            } else if (queryDto.getQueryType() == 0) {
                finalSalaryByUserList.add(model);
            }
        });
        if (CollUtil.isEmpty(salaryByUserList)) {
            return null;
        }
        // 按组升序
        salaryByUserList = salaryByUserList.stream().sorted(Comparator.comparing(SalaryByUserViewDto::getLineName)).collect(Collectors.toList());
        SalaryManagementViewDto resultDto = new SalaryManagementViewDto();
        resultDto.setSalaryByUserList(salaryByUserList);
        // 4、求合计
        Integer quantitySum = 0;
        BigDecimal salarySum = new BigDecimal("0.000");
        BigDecimal salaryAvgSum = new BigDecimal("0.000");
        for (SalaryByUserViewDto item : salaryByUserList) {
            quantitySum += item.getQuantity();
            salarySum = NumberUtil.add(salarySum, item.getSalary());
            salaryAvgSum = NumberUtil.add(salaryAvgSum, item.getSalaryAvg());
        }
        resultDto.setQuantitySum(quantitySum);
        resultDto.setSalarySum(salarySum);
        resultDto.setSalaryAvgSum(salaryAvgSum);
        // 5、求平均值(四舍五入)
        resultDto.setQuantitySumAvg(salaryByUserList.size() == 0 ? new BigDecimal("0.00") : new BigDecimal(quantitySum + ".00").divide(new BigDecimal(salaryByUserList.size()), 2));
        resultDto.setSalarySumAvg(salaryByUserList.size() == 0 ? new BigDecimal("0.00") : salarySum.divide(new BigDecimal(salaryByUserList.size()), 2));
        resultDto.setSalaryAvgSumAvg(salaryByUserList.size() == 0 ? new BigDecimal("0.00") : salaryAvgSum.divide(new BigDecimal(salaryByUserList.size()), 2));
        return resultDto;
    }


    /**
     * @Description: 移动端件资管理报表明细
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public SalaryManagementViewDto querySalaryInfoByDate(SalaryManagementQueryDto queryDto) {
        // 1、组装查询参数
        List<YieldDay> yieldDayList = biz.queryList(initQuery(queryDto));
        if (CollUtil.isEmpty(yieldDayList)) {
            return null;
        }
        // 2、获取工价键值对  k:modelId+articleNo+processId
        Map<String, BigDecimal> processPriceMap = getProcessPrice(yieldDayList);
        // 3、产量数据按日期加工序分组 k:day+processCode
        Map<String, List<YieldDay>> yieldDayMap = yieldDayList.stream().collect(Collectors.groupingBy(item -> item.getDayDate() + item.getProcessLibCode()));
        // 4、组装数据
        List<SalaryInfoByUserViewDto> salaryInfoByUserList = new ArrayList<>();
        List<SalaryInfoByUserViewDto> finalSalaryInfoByUserList = salaryInfoByUserList;
        yieldDayMap.forEach((Key, list) -> {
            SalaryInfoByUserViewDto model = new SalaryInfoByUserViewDto();
            YieldDay yieldDay = list.get(0);
            model.setDateFormat(yieldDay.getDayDate().format(DateTimeFormatter.ofPattern("M月d日")));
            model.setDate(yieldDay.getDayDate());
            model.setModelCode(yieldDay.getModelCode());
            model.setProcessName(yieldDay.getProcessLibName());
            // 该款式货号下工序的工价
            BigDecimal bigDecimal = processPriceMap.get(yieldDay.getModelId() + yieldDay.getArticleNo() + yieldDay.getProcessLibId());
            // 当日员工该工序数量
            int quantity = list.stream().mapToInt(YieldDay::getDayNum).sum();
            model.setQuantity(quantity);
            model.setSalary(NumberUtil.mul(bigDecimal, quantity));
            finalSalaryInfoByUserList.add(model);
        });
        if (CollUtil.isEmpty(salaryInfoByUserList)) {
            return null;
        }
        // 按日期降序
        salaryInfoByUserList = salaryInfoByUserList.stream().sorted(Comparator.comparing(SalaryInfoByUserViewDto::getDate).reversed()).collect(Collectors.toList());
        // 5、求合计
        SalaryManagementViewDto resultDto = new SalaryManagementViewDto();
        resultDto.setSalaryInfoByUserList(salaryInfoByUserList);
        // 产量合计
        int quantitySum = salaryInfoByUserList.stream().mapToInt(SalaryInfoByUserViewDto::getQuantity).sum();
        // 件资合计
        BigDecimal salarySum = salaryInfoByUserList.stream().map(SalaryInfoByUserViewDto::getSalary).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        resultDto.setQuantitySum(quantitySum);
        resultDto.setSalarySum(salarySum);
        // 6、求平均
        resultDto.setQuantitySumAvg(new BigDecimal(quantitySum + ".00").divide(new BigDecimal(salaryInfoByUserList.size()), 2));
        resultDto.setSalarySumAvg(salarySum.divide(new BigDecimal(salaryInfoByUserList.size()), 2));
        return resultDto;
    }


    /**
     * @Description: 移动端在产款式分页查询
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    @Override
    public PageInfo<YieldDayViewDto> queryProductionModelPage(YieldDayQueryDto yieldDayQueryDto) {
        return biz.queryProductionModelPage(yieldDayQueryDto);
    }

    /**
     * 查询转款效率报表
     *
     * @param queryYieldDayDto 查询转款效率报表dto
     * @return {@link Object }
     * @author lifuhao
     * @date 2024/08/19 14:57:16
     */
    @Override
    public ArrayNode queryModelTransferEfficiency(YieldDayQueryDto queryYieldDayDto) {

        // 初始化查询条件
        if (initQuery(queryYieldDayDto)) {
            return null;
        }

        CalendarSettingDeptQueryDto queryDto = CalendarSettingDeptQueryDto.builder()
                .startSolarCalendarTime(queryYieldDayDto.getStartDayDate())
                .endSolarCalendarTime(queryYieldDayDto.getEndDayDate()).build();
        if (StrUtil.isNotEmpty(queryYieldDayDto.getLineId())) {
            Line line = lineBiz.queryById(queryYieldDayDto.getLineId());
            queryDto.setAccountDeptId(line.getDeptId());
        }
        Map<String, String> lineDeptIdMap = new HashMap<>();
        List<Line> lines = lineBiz.queryList(HangerLineQueryDto.builder().build());
        if (CollUtil.isNotEmpty(lines)) {
            lineDeptIdMap = lines.stream().collect(Collectors.toMap(Line::getId, Line::getDeptId));
        }
        // 获取班组日历信息
        Map<String, List<CalendarSettingDeptViewDto>> calendarSettingDeptViewDtoMap = new HashMap<>();
        List<CalendarSettingDeptViewDto> calendarSettingDeptViewDtos = productCalendarSettingDeptClient.queryList(queryDto);
        if (CollUtil.isNotEmpty(calendarSettingDeptViewDtos)) {
            calendarSettingDeptViewDtoMap = calendarSettingDeptViewDtos.stream().collect(Collectors.groupingBy(s -> s.getAccountDeptId() + "-" + s.getSolarCalendarTime()));
        }

        // 查询每个款上线日期
        List<YieldDay> yieldDays = biz.queryModelTransferEfficiency(queryYieldDayDto);

        // 获取班组信息维护数据，和产量信息
        Map<String, List<KanbanMaintainDetail>> kanbanMaintainDetailMap = new HashMap<>();
        Map<String, List<KanbanMaintain>> kanbanMap = new HashMap<>();
        Map<String, List<YieldDay>> yielDayMap = new HashMap<>();
        if (CollUtil.isNotEmpty(yieldDays)) {
            List<String> lineIdList = yieldDays.stream().map(YieldDay::getLineId).distinct().collect(Collectors.toList());
            List<String> modelIdList = yieldDays.stream().map(YieldDay::getModelId).distinct().collect(Collectors.toList());
            yielDayMap = getYieldDayMap(lineIdList, modelIdList, yielDayMap);
            if (CollUtil.isNotEmpty(lineIdList) && CollUtil.isNotEmpty(modelIdList)) {
                kanbanMap = getKanbanMap(lineIdList, kanbanMap);
                kanbanMaintainDetailMap = getKanbanMaintainDetailMap(lineIdList, modelIdList, kanbanMaintainDetailMap);
            }
        }

        ArrayNode detailArray = JsonUtils.createArrayJson();

        // 定制表格头
        List<TransferEfficiencySpecifyTime> transferEfficiencySpecifyTimes = transferEfficiencyBiz.queryList(TransferEfficiencySpecifyTimeQueryDto.builder().build());

        // 筛选出指定天数据
        List<TransferEfficiencySpecifyTime> recordDaysTimeList = transferEfficiencySpecifyTimes.stream()
                .filter(s -> TransferEfficiencyTime.DAY.getCode().equals(s.getTimeType())).collect(Collectors.toList());

        Map<String, TransferEfficiencySpecifyTime> recordDaysMap = getRecordDaysMap(recordDaysTimeList);

        // 筛选出指定时间范围数据
        List<TransferEfficiencySpecifyTime> rangeDaysTimeList = transferEfficiencySpecifyTimes.stream()
                .filter(s -> TransferEfficiencyTime.RANGE.getCode().equals(s.getTimeType())).collect(Collectors.toList());

        // 指定时间范围数据键值对
        Map<String, TransferEfficiencySpecifyTime> rangeDaysMap = getRangeDaysMap(rangeDaysTimeList);

        // 定制表格头
        encapsulationHeader(recordDaysMap, rangeDaysMap, detailArray);

        // 报表数据封装集合
        encapsulatingData(yieldDays, kanbanMaintainDetailMap, yielDayMap, kanbanMap, recordDaysMap, rangeDaysMap, detailArray, calendarSettingDeptViewDtoMap, lineDeptIdMap);

        return detailArray;
    }

    /**
     * 转款效率报表导出
     *
     * @param queryYieldDayDto 查询收益日dto
     * @param response         响应
     * @author lifuhao
     * @date 2025/04/09 09:34:45
     */
    @Override
    public void exportModelTransferEfficiency(YieldDayQueryDto queryYieldDayDto, HttpServletResponse response) {
        // 基础表头
        String[] headTitle = {"季度", "上线年份", "上线日期", "班组", "款号", "分配数量", "是否小单", "SAH"};
        String[] headCode = {"quarter", "yearOfLaunch", "dateOfLaunch", "teams", "modelCode", "assignedAmount", "isSmallOrder", "sah"};

        // 固定子表头
        String[] childHeadTitle = {"上班工时", "产出工时", "效率"};
        String[] childHeadCode = {"workingHours", "outputWorkingHours", "efficiency"};

        // 定制表格头
        List<TransferEfficiencySpecifyTime> transferEfficiencySpecifyTimes = transferEfficiencyBiz.queryList(TransferEfficiencySpecifyTimeQueryDto.builder().build());

        // 筛选出指定天数据
        List<TransferEfficiencySpecifyTime> recordDaysTimeList = transferEfficiencySpecifyTimes.stream()
                .filter(s -> TransferEfficiencyTime.DAY.getCode().equals(s.getTimeType())).collect(Collectors.toList());

        // 单选天数据
        List<String> recordDaysKeys = new ArrayList<>(getRecordDaysMap(recordDaysTimeList).keySet());

        // 筛选出指定时间范围数据
        List<TransferEfficiencySpecifyTime> rangeDaysTimeList = transferEfficiencySpecifyTimes.stream()
                .filter(s -> TransferEfficiencyTime.RANGE.getCode().equals(s.getTimeType())).collect(Collectors.toList());

        // 天数区间数据
        List<String> rangeDaysKeys = new ArrayList<>(getRangeDaysMap(rangeDaysTimeList).keySet());

        // 封装表头
        List<ExcelExportEntity> headList = getExcelExportEntities(headTitle, headCode, recordDaysKeys, childHeadTitle, childHeadCode, rangeDaysKeys);

        // 封装数据
        List<Map<String, Object>> list = getMaps(queryYieldDayDto, headCode, recordDaysKeys, childHeadCode, rangeDaysKeys);

        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, list);
            Sheet sheet = workbook.sheetIterator().next();
            //所有行设置自适应行高
            Iterator<Row> it = sheet.rowIterator();
            while (it.hasNext()) {
                Row row = it.next();
                row.setHeight((short) -1);
                CellStyle cellStyle = workbook.createCellStyle();
                cellStyle.setWrapText(true);
                row.setRowStyle(cellStyle);
            }

            String fileName = "转款效率报表.xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            throw new ServiceException("导出文件异常");
        }
    }

    /**
     * 从选区创建新的临时文件
     *
     * @param queryYieldDayVo 查询参数
     * @return
     */
    @Override
    public List<JSONObject> queryYieldBalanceRating(YieldDayQueryVo queryYieldDayVo) {

        //查询产线进行排序
        HangerLineQueryDto lineQueryDto = HangerLineQueryDto.builder().build();
        if (StrUtil.isNotBlank(queryYieldDayVo.getLineId())) {
            lineQueryDto.setId(queryYieldDayVo.getLineId());
        } else {
            lineQueryDto.setIdList(ClassRoom.getLineIdList());
        }
        lineQueryDto.setSortColumn("+sortNum,+lineCode");
        List<Line> lineList = lineBiz.queryList(lineQueryDto);
        //返回数据
        List<JSONObject> returnList = new ArrayList<>();

        //查询时间
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = LocalDate.now();
        if (CollUtil.isNotEmpty(queryYieldDayVo.getDayDates())) {
            startDate = LocalDate.parse(queryYieldDayVo.getDayDates().get(0));
            endDate = LocalDate.parse(queryYieldDayVo.getDayDates().get(1));
        }
        // 查询产量数据
        Map<String, List<YieldDay>> lineIdDayGroup = getLineIdDayGroup(queryYieldDayVo, startDate, endDate);

        //遍历产线处理
        Map<String, List<YieldDay>> finalLineIdDayGroup = lineIdDayGroup;
        LocalDate finalStartDate = startDate;
        LocalDate finalEndDate = endDate;
        lineList.forEach(line -> {
            JSONObject parseObject = new JSONObject();
            returnList.add(parseObject);
            parseObject.put("lineId", line.getId());
            parseObject.put("lineCode", line.getLineCode());
            parseObject.put("lineName", line.getLineName());
            parseObject.put("dayDates", List.of(finalStartDate, finalEndDate));

            List<YieldDay> dayList = finalLineIdDayGroup.get(line.getId());
            if (CollUtil.isNotEmpty(dayList)) {
                //按照款的维度再次进行分组
                Map<String, List<YieldDay>> listMap = dayList.stream().collect(Collectors.groupingBy(YieldDay::getModelCode));
                //平衡率汇总
                AtomicReference<BigDecimal> balanceRatingAtomic = new AtomicReference<>(BigDecimal.ZERO);
                //平衡率最小
                AtomicReference<BigDecimal> minBalanceRatingAtomic = new AtomicReference<>(null);
                //计算平衡率
                handleBalanceRatingDetail(listMap, parseObject, minBalanceRatingAtomic, balanceRatingAtomic);
                //产量总和
                parseObject.put("yieldSum", dayList.stream().mapToLong(YieldDay::getDayNum).sum());

            } else {
                parseObject.put("yieldSum", 0);
                parseObject.put("balanceRating", "0%");
                parseObject.put("balanceRatingInt", 0);
            }
        });

        //平衡率从低到高
        return returnList.stream().sorted(Comparator.comparing(o -> o.getInteger("balanceRatingInt"))).toList();
    }

    private Map<String, List<YieldDay>> getLineIdDayGroup(YieldDayQueryVo queryYieldDayVo, LocalDate startDate, LocalDate endDate) {
        YieldDayQueryDto dayQueryDto = YieldDayQueryDto.builder()
                .startDayDate(startDate)
                .endDayDate(endDate)
                .rankLineId(queryYieldDayVo.getLineId())
//                .neProcessLibCodeList(List.of(DefaultProcess.HANGING_PIECE.getCode(), DefaultProcess.GROUP_CHECK.getCode(), DefaultProcess.MID_CHECK.getCode(), DefaultProcess.FINAL_CHECK.getCode()))
                .build();
        List<YieldDay> yieldDays = biz.queryList(dayQueryDto);
        Map<String, List<YieldDay>> lineIdDayGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(yieldDays)) {
            //查询对于的产线去除这些工序校验
            List<String> processCodeList = Arrays.stream(DefaultProcess.values()).map(DefaultProcess::getCode).toList();
            List<YieldDay> fileterProcessCodeList = yieldDays.stream().filter(y -> !processCodeList.contains(y.getProcessLibCode())).toList();
            if (CollUtil.isNotEmpty(fileterProcessCodeList)) {
                lineIdDayGroup = fileterProcessCodeList.stream().collect(Collectors.groupingBy(YieldDay::getRankLineId));
            }
        }
        return lineIdDayGroup;
    }

    private static void handleBalanceRatingDetail(Map<String, List<YieldDay>> listMap, JSONObject parseObject, AtomicReference<BigDecimal> minBalanceRatingAtomic, AtomicReference<BigDecimal> balanceRatingAtomic) {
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

            String minProcessName = "";
            if (processMinDaynumMap != null) {
                //工序代码
                String processCode = processMinDaynumMap.getKey();
                //匹配工序名称
                minProcessName = modelDayList.stream().filter(yieldDay -> yieldDay.getProcessLibCode().equals(processCode)).map(YieldDay::getProcessLibName).findFirst().orElse(processCode);
            }

            //工序产量汇总最小的产量
            int minDayNumSum = processMinDaynumMap == null ? 0 : processMinDaynumMap.getValue();
            //平衡率 (100%)，按照款式累计
            BigDecimal divided = BigDecimal.valueOf(minDayNumSum * processCodeCount * 100).divide(BigDecimal.valueOf(modelCodeYieldSum), 2, RoundingMode.HALF_UP);
            //最小的平衡率设置为上面,瓶颈工序名称
            if (minBalanceRatingAtomic.get() == null) {
                minBalanceRatingAtomic.set(divided);
                parseObject.put("processName", minProcessName);
            } else if (minBalanceRatingAtomic.get().compareTo(divided) > 0) {
                minBalanceRatingAtomic.set(divided);
                parseObject.put("processName", minProcessName);
            }

            //平衡率汇总
            balanceRatingAtomic.getAndAccumulate(divided, BigDecimal::add);
        });
        //平衡率按照款式计算
        BigDecimal balanceRating = balanceRatingAtomic.get().divide(BigDecimal.valueOf(listMap.size()), 0, RoundingMode.HALF_UP);
        parseObject.put("balanceRating", balanceRating + "%");
        parseObject.put("balanceRatingInt", balanceRating);
    }

    /**
     * 获取转款效率报表详情
     *
     * @param queryYieldDayVo
     * @return
     */
    @Override
    public List<JSONObject> queryYieldBalanceRatingDetail(YieldDayQueryVo queryYieldDayVo) {

        // 查询产量数据(因为查询条件在行里面，这里不需要校验了)
        YieldDayQueryDto dayQueryDto = YieldDayQueryDto.builder()
                .startDayDate(LocalDate.parse(queryYieldDayVo.getDayDates().get(0)))
                .endDayDate(LocalDate.parse(queryYieldDayVo.getDayDates().get(1)))
                .rankLineId(queryYieldDayVo.getLineId())
//                .neProcessLibCodeList(List.of(DefaultProcess.HANGING_PIECE.getCode(), DefaultProcess.GROUP_CHECK.getCode(), DefaultProcess.MID_CHECK.getCode(), DefaultProcess.FINAL_CHECK.getCode()))
                .build();
        dayQueryDto.setSortColumn("+dayDate");
        List<YieldDay> yieldDays = biz.queryList(dayQueryDto);
        if (CollUtil.isEmpty(yieldDays)) {
            return List.of();
        }
        //查询对于的产线去除这些工序校验
        List<String> processCodeList = Arrays.stream(DefaultProcess.values()).map(DefaultProcess::getCode).toList();
        List<YieldDay> fileterProcessCodeList = yieldDays.stream().filter(y -> !processCodeList.contains(y.getProcessLibCode())).toList();
        if (CollUtil.isEmpty(fileterProcessCodeList)) {
            return List.of();
        }

        Map<String, BigDecimal> modelSahMap = getMaintainDetailsSahMap(queryYieldDayVo, fileterProcessCodeList);
        //查询工序单价对的数据(按照款式查询工价)
        Map<String, BigDecimal> processPrice = getModelProcessPrice(fileterProcessCodeList);
        //按照款式，工序分组
        Map<String, Map<String, List<YieldDay>>> modelIdeGroup = fileterProcessCodeList.stream().collect(Collectors.groupingBy(YieldDay::getModelId, Collectors.groupingBy(YieldDay::getProcessLibCode)));
        //查询工序排序
        List<String> modelIdList = fileterProcessCodeList.stream().map(YieldDay::getModelId).distinct().toList();

        RankProcessFlowQueryDto flowQueryDto = RankProcessFlowQueryDto.builder().lineType(LineType.IN_LINE.getCode().byteValue()).modelIdList(modelIdList).build();
        flowQueryDto.setSortColumn("+sortNum");
        List<RankProcessFlow> rankProcessFlows = rankProcessFlowBiz.queryList(flowQueryDto);
        if (CollUtil.isEmpty(rankProcessFlows)) {
            throw new ServiceException("未找到对应的工序排序");
        }
        Map<String, List<String>> modelIdToProcessCodeListGroup = rankProcessFlows.stream().collect(Collectors.groupingBy(RankProcessFlow::getModelId, Collectors.mapping(RankProcessFlow::getProcessCode, Collectors.toList())));


        //组装数据 （按照款式分组，再按照人机排位顺序进行顺序号处理）
        List<JSONObject> returnList = new ArrayList<>();
        modelIdeGroup.forEach((modelId, processCodeMap) -> {
            List<String> processLibCodeList = modelIdToProcessCodeListGroup.get(modelId);
            if (processLibCodeList == null) {
                return;
            }
            List<String> list = processLibCodeList.stream().distinct().toList();
            list.forEach(processLibCode -> {
                List<YieldDay> v = processCodeMap.get(processLibCode);
                if (v == null) {
                    return;
                }
                YieldDay yieldDay = v.get(0);
                JSONObject parseObject = new JSONObject();
                returnList.add(parseObject);
                //组装数据
                parseObject.put("lineId", yieldDay.getLineId());
                parseObject.put("lineName", yieldDay.getLineName());
                parseObject.put("lineCode", yieldDay.getLineCode());
                parseObject.put("modelCode", yieldDay.getModelCode());
                parseObject.put("dayDate", yieldDay.getDayDate());
                parseObject.put("processLibId", yieldDay.getProcessLibId());
                parseObject.put("processLibCode", yieldDay.getProcessLibCode());
                parseObject.put("processLibName", yieldDay.getProcessLibName());
                //工序单价
                parseObject.put("wages", processPrice.getOrDefault(yieldDay.getModelId() + yieldDay.getArticleNo() + yieldDay.getProcessLibId(), BigDecimal.ZERO));
                //sah
                parseObject.put("sah", modelSahMap.getOrDefault(yieldDay.getLineId() + "-" + yieldDay.getDayDate() + "-" + yieldDay.getModelId(), BigDecimal.ZERO));
                parseObject.put("workNo", v.stream().map(YieldDay::getWorkNo).distinct().collect(Collectors.joining(",")));
                parseObject.put("userName", v.stream().map(YieldDay::getUserName).distinct().collect(Collectors.joining(",")));
                parseObject.put("dayNum", v.stream().mapToInt(YieldDay::getDayNum).sum());
                //员工分别产量
                Map<String, Integer> userDayNumMap = v.stream().collect(Collectors.groupingBy(g -> g.getWorkNo() + "/" + g.getUserName(), Collectors.summingInt(YieldDay::getDayNum)));
                parseObject.put("userDayNum", JSON.toJSONString(userDayNumMap));


            });


        });

        return returnList;
    }

    private Map<String, BigDecimal> getMaintainDetailsSahMap(YieldDayQueryVo queryYieldDayVo, List<YieldDay> fileterProcessCodeList) {
        List<LocalDate> maintainDateList = fileterProcessCodeList.stream().map(YieldDay::getDayDate).distinct().toList();
        //查询产线对应的看板，查看SAH数据
        KanbanMaintainDetailQueryDto detailQueryDto = KanbanMaintainDetailQueryDto.builder()
                .maintainDateList(maintainDateList)
                .lineId(queryYieldDayVo.getLineId())
                .build();
        List<KanbanMaintainDetail> maintainDetails = kanbanDetailBiz.queryList(detailQueryDto);
        Map<String, BigDecimal> modelSahMap;
        if (CollUtil.isNotEmpty(maintainDetails)) {
            modelSahMap = maintainDetails.stream()
                    .map(m -> m.setPieceMinute(m.getPieceMinute() == null ? BigDecimal.ZERO : m.getPieceMinute()))
                    .collect(Collectors.toMap(m -> m.getLineId() + "-" + m.getMaintainDate() + "-" + m.getModelId(), KanbanMaintainDetail::getPieceMinute, (old, newVal) -> old));
        } else {
            modelSahMap = new HashMap<>();
        }
        return modelSahMap;
    }

    /**
     * 效率报表详情导出
     *
     * @param queryYieldDayVo 查询参数
     * @param response        响应
     */
    @Override
    public void yieldBalanceRatingDetailExport(YieldDayQueryVo queryYieldDayVo, HttpServletResponse response) {

        List<JSONObject> objectList = this.queryYieldBalanceRatingDetail(queryYieldDayVo);
        if (CollUtil.isEmpty(objectList)) {
            throw new CheckedException("没有可以导出的数据");
        }

        //获取表头
        List<ExcelExportEntity> headList = new ArrayList<>();
        headList.add(new ExcelExportEntity("组别", "lineName"));
        headList.add(new ExcelExportEntity("组别代码", "lineCode"));
        headList.add(new ExcelExportEntity("款号", "modelCode"));
        headList.add(new ExcelExportEntity("日期", "dayDate"));
        headList.add(new ExcelExportEntity("工序代码", "processLibCode"));
        headList.add(new ExcelExportEntity("工序名称", "processLibName"));
        headList.add(new ExcelExportEntity("单价", "wages"));
        headList.add(new ExcelExportEntity("SAH", "sah"));
        headList.add(new ExcelExportEntity("(操作人)工号", "workNo"));
        headList.add(new ExcelExportEntity("姓名", "userName"));
        headList.add(new ExcelExportEntity("工序产量", "dayNum"));
        headList.add(new ExcelExportEntity("员工产量", "userDayNum"));

        try {
            ExportParams exportParams = new ExportParams();
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, objectList);
            // 设置响应头
            String fileName = "平衡率效率明细导出" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            try {
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter pw = response.getWriter();
                pw.write("导出文件异常！");
            } catch (IOException ex) {
            }

        }

    }


    private List<Map<String, Object>> getMaps(YieldDayQueryDto queryYieldDayDto, String[] headCode, List<String> recordDaysKeys, String[] childHeadCode, List<String> rangeDaysKeys) {
        ArrayNode jsonNodes = queryModelTransferEfficiency(queryYieldDayDto);
        // 去除前两条数据
        jsonNodes.remove(0);
        jsonNodes.remove(0);
        List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
        for (int i = 0; i < jsonNodes.size(); i++) {
            Map<String, Object> valMap = new HashMap<String, Object>();
            JsonNode jsonNode = jsonNodes.get(i);

            for (int j = 0; j < jsonNode.size(); j++) {
                if (j < headCode.length) {
                    valMap.put(headCode[j], String.valueOf(jsonNode.get(j).get("text").asText()));
                }
            }

            int index = 7;
            // 索引7 之后 开始填充子数据
            // 单选天数据封装
            for (String day : recordDaysKeys) {
                Map<String, Object> deliValMap = new HashMap<String, Object>();
                List<Map<String, Object>> deliDetailList = new ArrayList<Map<String, Object>>();
                for (int i1 = 0; i1 < childHeadCode.length; i1++) {
                    if (index + 1 < jsonNode.size()) {
                        JsonNode childNode = jsonNode.get(index + 1);
                        deliValMap.put(childHeadCode[i1] + day, String.valueOf(childNode.get("text").asText()));
                    } else {
                        deliValMap.put(childHeadCode[i1] + day, "");
                    }
                    index += 1;
                }
                deliDetailList.add(deliValMap);
                valMap.put("day" + day, deliDetailList);
            }

            // 区间范围数据封装
            for (String rangeDaysKey : rangeDaysKeys) {
                List<Map<String, Object>> deliDetailList = new ArrayList<Map<String, Object>>();
                Map<String, Object> deliValMap = new HashMap<String, Object>();
                for (int i1 = 0; i1 < childHeadCode.length; i1++) {
                    if (index + 1 < jsonNode.size()) {
                        JsonNode childNode = jsonNode.get(index + 1);
                        deliValMap.put(childHeadCode[i1] + rangeDaysKey, String.valueOf(childNode.get("text").asText()));
                    } else {
                        deliValMap.put(childHeadCode[i1] + rangeDaysKey, "");
                    }
                    index += 1;
                }
                deliDetailList.add(deliValMap);
                valMap.put("rangeDaysKey" + rangeDaysKey, deliDetailList);
            }
            list.add(valMap);
        }
        return list;
    }

    private static List<ExcelExportEntity> getExcelExportEntities(String[] headTitle, String[] headCode, List<String> recordDaysKeys, String[] childHeadTitle, String[] childHeadCode, List<String> rangeDaysKeys) {
        List<ExcelExportEntity> headList = new ArrayList<>();
        for (int i = 0; i < headTitle.length; i++) {
            ExcelExportEntity exportEntity = new ExcelExportEntity(headTitle[i], headCode[i]);
            exportEntity.setWidth(14);
//            if (i < 6){
//                exportEntity.setNeedMerge(true);
//            }
            headList.add(exportEntity);
        }
        for (String day : recordDaysKeys) {
            ExcelExportEntity exportEntity = new ExcelExportEntity("第" + day + "天", "day" + day);
            exportEntity.setWidth(14);
            List<ExcelExportEntity> deliColList = new ArrayList<ExcelExportEntity>();
            for (int i = 0; i < childHeadTitle.length; i++) {
                deliColList.add(new ExcelExportEntity(childHeadTitle[i], childHeadCode[i] + day));
            }
            exportEntity.setList(deliColList);
            headList.add(exportEntity);
        }
        for (String rangeDaysKey : rangeDaysKeys) {
            ExcelExportEntity exportEntity = new ExcelExportEntity("第" + rangeDaysKey + "天", "rangeDaysKey" + rangeDaysKey);
            exportEntity.setWidth(14);
            List<ExcelExportEntity> deliColList = new ArrayList<ExcelExportEntity>();
            for (int i = 0; i < childHeadTitle.length; i++) {
                deliColList.add(new ExcelExportEntity(childHeadTitle[i], childHeadCode[i] + rangeDaysKey));
            }
            exportEntity.setList(deliColList);
            headList.add(exportEntity);
        }
        return headList;
    }

    /**
     * 封装数据
     *
     * @param yieldDays               产量天数
     * @param kanbanMaintainDetailMap 看板维护详细地图
     * @param yielDayMap              伊尔日地图
     * @param kanbanMap               看板图
     * @param recordDaysMap           记录日地图
     * @param rangeDaysMap            范围日图
     * @param detailArray             细节阵列
     * @author lifuhao
     * @date 2025/01/13 10:29:03
     */
    private void encapsulatingData(List<YieldDay> yieldDays, Map<String, List<KanbanMaintainDetail>> kanbanMaintainDetailMap,
                                   Map<String, List<YieldDay>> yielDayMap, Map<String, List<KanbanMaintain>> kanbanMap,
                                   Map<String, TransferEfficiencySpecifyTime> recordDaysMap, Map<String, TransferEfficiencySpecifyTime> rangeDaysMap,
                                   ArrayNode detailArray, Map<String, List<CalendarSettingDeptViewDto>> calendarSettingDeptViewDtoMap,
                                   Map<String, String> lineDeptIdMap) {
        if (CollUtil.isEmpty(yieldDays)) {
            return;
        }
        // 获取款式数据
        List<String> modelIdList = yieldDays.stream().map(YieldDay::getModelId).distinct().collect(Collectors.toList());
        List<String> modelCodeList = yieldDays.stream().map(YieldDay::getModelCode).distinct().collect(Collectors.toList());

        List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).build());
        Map<String, List<ModelViewDto>> modelViewDtoMap = new HashMap<>();
        Map<String, DataStyleClassifyViewDto> dataStyleClassifyViewDtoMap = new HashMap<>();
        Map<String, List<OrderViewDto>> orderViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.groupingBy(ModelViewDto::getModelCode));
            List<String> styleClassifyIdList = modelViewDtos.stream().map(ModelViewDto::getStyleClassifyId).distinct().collect(Collectors.toList());
            if (CollUtil.isNotEmpty(styleClassifyIdList)) {
                orderViewDtoMap = getOrderViewDtoMap(modelIdList, orderViewDtoMap);
                dataStyleClassifyViewDtoMap = getStringDataStyleClassifyViewDtoMap(styleClassifyIdList, dataStyleClassifyViewDtoMap);
            }
        }

        // 遍历列表 封装数据
        for (YieldDay yieldDay : yieldDays) {
            ArrayNode detailLineDataArray = JsonUtils.createArrayJson();
            // 季度
            ObjectNode valueJb = JsonUtils.createJson();
            ModelViewDto modelViewDto = null;
            modelViewDto = initQuarterNode(yieldDay, modelViewDtoMap, modelViewDto, valueJb);
            detailLineDataArray.add(valueJb);

            // 上线年份
            valueJb = JsonUtils.createJson();
            valueJb.put("text", yieldDay.getDayDate().getYear());
            detailLineDataArray.add(valueJb);

            // 上线日期
            valueJb = JsonUtils.createJson();
            valueJb.put("text", yieldDay.getDayDate().format(DateTimeFormatter.ofPattern("MM-dd")));
            detailLineDataArray.add(valueJb);

            // 班组
            valueJb = JsonUtils.createJson();
            valueJb.put("text", yieldDay.getLineName());
            detailLineDataArray.add(valueJb);

            // 款号
            valueJb = JsonUtils.createJson();
            valueJb.put("text", yieldDay.getModelCode());
            detailLineDataArray.add(valueJb);

            // 分配数量
            valueJb = JsonUtils.createJson();
            String sah = initKanbanDetailInfo(yieldDay, kanbanMaintainDetailMap, valueJb);
            detailLineDataArray.add(valueJb);

            //  先写死 后面款式分类要改造 就能获取到 是否小单
            valueJb = JsonUtils.createJson();
            initOrderQualityInfo(modelViewDto, dataStyleClassifyViewDtoMap, orderViewDtoMap, valueJb, yieldDay, kanbanMaintainDetailMap);
            detailLineDataArray.add(valueJb);

            // SAH
            valueJb = JsonUtils.createJson();
            valueJb.put("text", sah);
            detailLineDataArray.add(valueJb);

            List<YieldDay> yieldDayList;
            if (yielDayMap.containsKey(yieldDay.getLineId() + "-" + yieldDay.getModelId())) {
                yieldDayList = yielDayMap.get(yieldDay.getLineId() + "-" + yieldDay.getModelId());
            } else {
                yieldDayList = new ArrayList<>();
            }
            Map<LocalDate, List<YieldDay>> dayDateYieldDayMap = new TreeMap<>();
            if (CollUtil.isNotEmpty(yieldDayList)) {
                dayDateYieldDayMap = yieldDayList.stream().sorted(Comparator.comparing(YieldDay::getDayDate)).collect(Collectors.groupingBy(YieldDay::getDayDate));
            }
            // 创建一个新的TreeMap，它会自动按照日期排序
            List<Map.Entry<LocalDate, List<YieldDay>>> sortedEntries = new ArrayList<>(dayDateYieldDayMap.entrySet());

            // 按照日期正序排序
            Collections.sort(sortedEntries, (o1, o2) -> o1.getKey().compareTo(o2.getKey()));

            // 再遍历定制单选天表头
            Map<String, List<KanbanMaintainDetail>> finalKanbanMaintainDetailMap = kanbanMaintainDetailMap;
            Map<String, List<KanbanMaintain>> finalKanbanMap = kanbanMap;
            List<Map.Entry<LocalDate, List<YieldDay>>> finalDayDateYieldDayMap = sortedEntries;

            //遍历单选天的数据
            singleDay(recordDaysMap, finalDayDateYieldDayMap, detailLineDataArray, finalKanbanMaintainDetailMap, finalKanbanMap, calendarSettingDeptViewDtoMap, lineDeptIdMap);

            // 遍历区间范围的数据
            intervalRange(rangeDaysMap, finalDayDateYieldDayMap, finalKanbanMaintainDetailMap, finalKanbanMap, detailLineDataArray, calendarSettingDeptViewDtoMap, lineDeptIdMap);
            detailArray.add(detailLineDataArray);
        }
    }

    /**
     * 处理单选天的数据
     *
     * @param recordDaysMap                记录日地图
     * @param finalDayDateYieldDayMap      最后一天日期收益日图
     * @param detailLineDataArray          细节线数据阵列
     * @param finalKanbanMaintainDetailMap 最终看板维护详细图
     * @param finalKanbanMap               最终看板图
     * @author lifuhao
     * @date 2025/01/13 15:02:43
     */
    private void singleDay(Map<String, TransferEfficiencySpecifyTime> recordDaysMap, List<Map.Entry<LocalDate,
            List<YieldDay>>> finalDayDateYieldDayMap, ArrayNode detailLineDataArray, Map<String, List<KanbanMaintainDetail>> finalKanbanMaintainDetailMap,
                           Map<String, List<KanbanMaintain>> finalKanbanMap, Map<String,
            List<CalendarSettingDeptViewDto>> calendarSettingDeptViewDtoMap, Map<String, String> lineDeptIdMap) {

        List<BigDecimal> efficiencyTotalList = new ArrayList<>();
        recordDaysMap.forEach((key, value) -> {
            int day = Integer.parseInt(key);
            if (finalDayDateYieldDayMap.size() < day) {
                initDetailLineDateArray(value, detailLineDataArray);
                // 三日平均和五日平均赋值
                putAverage(detailLineDataArray, key, efficiencyTotalList);
            } else {
                List<YieldDay> yieldDayList1 = finalDayDateYieldDayMap.get(day - 1).getValue();
                YieldDay yieldDayInfo = yieldDayList1.get(0);
                Integer dayNumAll = yieldDayList1.stream().filter(s -> s.getDayNum() != null).map(YieldDay::getDayNum).reduce(Integer::sum).orElse(0);
                String k = yieldDayInfo.getLineId() + "-" + yieldDayInfo.getModelId();

                // 产量
                BigDecimal dayNum = new BigDecimal(dayNumAll);
                // 出勤人数
                BigDecimal pepleSum = BigDecimal.ZERO;
                // sah值
                BigDecimal sahSum = BigDecimal.ZERO;
                // 天数
                BigDecimal daySum = new BigDecimal(1);
                // 上班时间
                BigDecimal workHoursSum = new BigDecimal(11);

                sahSum = initSahSum(finalKanbanMaintainDetailMap, k, sahSum);
                pepleSum = initPepleSum(finalKanbanMap, yieldDayInfo, pepleSum);

                workHoursSum = initWorkHours(calendarSettingDeptViewDtoMap, yieldDayInfo, workHoursSum, lineDeptIdMap);
                countData(value, workHoursSum, pepleSum, daySum, detailLineDataArray, dayNum, sahSum,efficiencyTotalList);

                // 三日平均和五日平均赋值
                putAverage(detailLineDataArray, key, efficiencyTotalList);
            }
        });
    }

    private static void putAverage(ArrayNode detailLineDataArray, String key, List<BigDecimal> efficiencyTotalList) {
        if ("3".equals(key) || "5".equals(key)) {
            BigDecimal average = BigDecimal.ZERO;
            if (CollUtil.isNotEmpty(efficiencyTotalList)) {
                BigDecimal efficiencyTotal = efficiencyTotalList.stream().reduce(BigDecimal::add).get();
                if (efficiencyTotal.compareTo(BigDecimal.ZERO) > 0) {
                    average = efficiencyTotal.divide(new BigDecimal(key), 2, RoundingMode.HALF_UP);
                }
            }
            ObjectNode valueJb = JsonUtils.createJson();
            valueJb.put("text", average.toPlainString()+"%");
            detailLineDataArray.add(valueJb);
        }
    }

    /**
     * 处理间隔范围的数据
     *
     * @param rangeDaysMap                 范围日图
     * @param finalDayDateYieldDayMap      最后一天日期收益日图
     * @param finalKanbanMaintainDetailMap 最终看板维护详细图
     * @param finalKanbanMap               最终看板图
     * @param detailLineDataArray          细节线数据阵列
     * @author lifuhao
     * @date 2025/01/13 14:59:49
     */
    private void intervalRange(Map<String, TransferEfficiencySpecifyTime> rangeDaysMap, List<Map.Entry<LocalDate, List<YieldDay>>> finalDayDateYieldDayMap,
                               Map<String, List<KanbanMaintainDetail>> finalKanbanMaintainDetailMap,
                               Map<String, List<KanbanMaintain>> finalKanbanMap,
                               ArrayNode detailLineDataArray, Map<String, List<CalendarSettingDeptViewDto>> calendarSettingDeptViewDtoMap, Map<String, String> lineDeptIdMap) {
        rangeDaysMap.forEach((key, value) -> {
            if (key.contains("-")) {
                String[] days = key.split("-");
                int start = Integer.parseInt(days[0]);
                int end = Integer.parseInt(days[1]);
                // 获取两数的区间
                List<Integer> rangeDays = new ArrayList<>();

                // 获取时间区间的 上班公式合计，产出公式合计
                // 上班工时
                BigDecimal dayHoursTotal = BigDecimal.ZERO;
                // 产出工时
                BigDecimal workHoursTotal = BigDecimal.ZERO;
                for (int i = start; i <= end; i++) {
                    rangeDays.add(i);
                    if (finalDayDateYieldDayMap.size() > i - 1) {
                        List<YieldDay> yieldDayList1 = finalDayDateYieldDayMap.get(i - 1).getValue();
                        YieldDay yieldDayInfo = yieldDayList1.get(0);
                        Integer dayNumAll = yieldDayList1.stream().filter(s -> s.getDayNum() != null).map(YieldDay::getDayNum).reduce(Integer::sum).orElse(0);
                        String k = yieldDayInfo.getLineId() + "-" + yieldDayInfo.getModelId();

                        // 产量
                        BigDecimal dayNum = new BigDecimal(dayNumAll);
                        // 出勤人数
                        BigDecimal pepleSum = BigDecimal.ZERO;
                        // sah值
                        BigDecimal sahSum = BigDecimal.ZERO;
                        // 天数
                        BigDecimal daySum = new BigDecimal(1);
                        // 上班时间
                        BigDecimal workHoursSum = new BigDecimal(10);

                        sahSum = initSahSum(finalKanbanMaintainDetailMap, k, sahSum);
                        pepleSum = initPepleSum(finalKanbanMap, yieldDayInfo, pepleSum);
                        workHoursSum = initWorkHours(calendarSettingDeptViewDtoMap, yieldDayInfo, workHoursSum, lineDeptIdMap);

                        // 上班工时
                        if (workHoursSum.compareTo(BigDecimal.ZERO) > 0 && pepleSum.compareTo(BigDecimal.ZERO) > 0) {
                            dayHoursTotal = dayHoursTotal.add(workHoursSum.multiply(pepleSum).divide(daySum, 2, BigDecimal.ROUND_HALF_UP));
                        }
                        // 产出工时
                        if (dayNum.compareTo(BigDecimal.ZERO) > 0 && sahSum.compareTo(BigDecimal.ZERO) > 0) {
                            workHoursTotal = workHoursTotal.add(dayNum.multiply(sahSum).divide(daySum, 2, BigDecimal.ROUND_HALF_UP));
                        }
                    }
                }
                // 例：1-3天上班工时=第一天到第三天的上班工时相加
                if (value.getWorkingHoursShow()) {
                    ObjectNode valueJbVal = JsonUtils.createJson();
                    valueJbVal.put("text", dayHoursTotal);
                    detailLineDataArray.add(valueJbVal);
                }
                // 例：1-3天产出工时=第一天到第三天产出工时相加
                if (value.getOutputHoursShow()) {
                    ObjectNode valueJbVal = JsonUtils.createJson();
                    valueJbVal.put("text", workHoursTotal);
                    detailLineDataArray.add(valueJbVal);
                }
                // 效率=产出工时/上班工时
                if (value.getEfficiencyShow()) {
                    ObjectNode valueJbVal = JsonUtils.createJson();
                    if (workHoursTotal.compareTo(BigDecimal.ZERO) > 0 && dayHoursTotal.compareTo(BigDecimal.ZERO) > 0) {
                        valueJbVal.put("text", workHoursTotal.divide(dayHoursTotal, 2, BigDecimal.ROUND_HALF_UP) + "%");
                    } else {
                        valueJbVal.put("text", "0%");
                    }
                    detailLineDataArray.add(valueJbVal);
                }
            }
        });
    }

    /**
     * 封装表头
     *
     * @param recordDaysMap 记录日地图
     * @param rangeDaysMap  范围日图
     * @param detailArray   细节阵列
     * @author lifuhao
     * @date 2025/01/13 10:29:34
     */
    private static void encapsulationHeader(Map<String, TransferEfficiencySpecifyTime> recordDaysMap, Map<String, TransferEfficiencySpecifyTime> rangeDaysMap, ArrayNode detailArray) {
        // 基础表头
        String[] headTitle = {"季度", "上线年份", "上线日期", "班组", "款号", "分配数量", "是否小单", "SAH"};

        // 表头封装集合
        ArrayNode detailLineTitleArray = JsonUtils.createArrayJson();
        // 先遍历基础的表头
        for (String value : headTitle) {
            ObjectNode valueJb = JsonUtils.createJson();
            valueJb.put("text", value);
            valueJb.put("rowspan", 2);
            valueJb.put("style", "min-width:100px");
            detailLineTitleArray.add(valueJb);
        }

        // 再遍历定制单选天表头
        // ！ 这里需要判断是否有重复的天 先随机取一个
        recordDaysMap.forEach((key, value) -> {
            // 判断有几个子列
            int subColumn = getSubColumn(value);
            ObjectNode valueJb = JsonUtils.createJson();
            valueJb.put("text", "第" + key + "天");
            valueJb.put("colspan", subColumn);
            valueJb.put("style", "min-width:100px");
            detailLineTitleArray.add(valueJb);

            if ("3".equals(key)){
                // 增加 "三日平均效率"
                valueJb = JsonUtils.createJson();
                valueJb.put("text", "三日平均效率");
                valueJb.put("rowspan", 2);
                valueJb.put("style", "min-width:100px");
                detailLineTitleArray.add(valueJb);

            }
            if ("5".equals(key)){
                // 增加 "五日平均效率"
                valueJb = JsonUtils.createJson();
                valueJb.put("text", "五日平均效率");
                valueJb.put("rowspan", 2);
                valueJb.put("style", "min-width:100px");
                detailLineTitleArray.add(valueJb);
            }

        });

        // 再遍历定制时间段表头
        rangeDaysMap.forEach((key, value) -> {
            // 判断有几个子列
            int subColumn = getSubColumn(value);
            if (key.contains("-")) {
                String[] days = key.split("-");
                ObjectNode valueJb = JsonUtils.createJson();
                valueJb.put("text", days[0] + "-" + days[1] + "天");
                valueJb.put("colspan", subColumn);
                valueJb.put("style", "min-width:100px");
                detailLineTitleArray.add(valueJb);
            }
        });
        detailArray.add(detailLineTitleArray);

        // 遍历第二行表头
        ArrayNode detailLineTitleTwoArray = JsonUtils.createArrayJson();
        recordDaysMap.forEach((key, value) -> {
            // 判断有几个子表头
            transferLineTitleTwo(value, detailLineTitleTwoArray);
        });
        rangeDaysMap.forEach((key, value) -> {
            // 判断有几个子表头
            transferLineTitleTwo(value, detailLineTitleTwoArray);
        });
        detailArray.add(detailLineTitleTwoArray);
    }

    /**
     * 初始化查询条件
     *
     * @param queryYieldDayDto 查询收益日dto
     * @return boolean
     * @author lifuhao
     * @date 2025/01/13 09:52:05
     */
    private boolean initQuery(YieldDayQueryDto queryYieldDayDto) {
        // 日期格式化
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD);
        if (CollUtil.isNotEmpty(queryYieldDayDto.getDayDates())) {
            queryYieldDayDto.setStartDayDate(LocalDate.parse(queryYieldDayDto.getDayDates().get(0), dateTimeFormatter));
            queryYieldDayDto.setEndDayDate(LocalDate.parse(queryYieldDayDto.getDayDates().get(1), dateTimeFormatter));
        } else {
            // 默认查询当月
            queryYieldDayDto.setStartDayDate(LocalDate.now().withDayOfMonth(1));
            queryYieldDayDto.setEndDayDate(LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth()));
        }

        // 接收季度的查询
        if (StrUtil.isNotBlank(queryYieldDayDto.getQuarterDictionaryDetailCode())) {
            List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder()
                    .eqQuarterDictionaryDetailCode(queryYieldDayDto.getQuarterDictionaryDetailCode()).build());
            if (CollUtil.isEmpty(modelViewDtos)) {
                return true;
            }
            List<String> modelIdList = modelViewDtos.stream().map(ModelViewDto::getId).distinct().collect(Collectors.toList());
            queryYieldDayDto.setModelIdList(modelIdList);
        }
        if (StrUtil.isBlank(queryYieldDayDto.getLineId())) {
            queryYieldDayDto.setLineIdList(ClassRoom.getAllLineId());
        } else {
            queryYieldDayDto.setLineIdList(Arrays.asList(queryYieldDayDto.getLineId()));
        }
        return false;
    }

    private static BigDecimal initWorkHours(Map<String,
            List<CalendarSettingDeptViewDto>> calendarSettingDeptViewDtoMap, YieldDay yieldDayInfo, BigDecimal workHoursSum, Map<String, String> lineDeptIdMap) {
//        KanbanMaintain kanbanMaintain;
//        if (finalKanbanMap.containsKey(yieldDayInfo.getLineId() + "-" + yieldDayInfo.getDayDate())) {
//            kanbanMaintain = finalKanbanMap.get(yieldDayInfo.getLineId() + "-" + yieldDayInfo.getDayDate()).get(0);
//            workHoursSum = new BigDecimal(Duration.between(kanbanMaintain.getWorkStartTime(), kanbanMaintain.getWorkEndTime()).toHours());
//        }
        if (lineDeptIdMap.containsKey(yieldDayInfo.getLineId())) {
            String deptId = lineDeptIdMap.get(yieldDayInfo.getLineId());
            if (calendarSettingDeptViewDtoMap.containsKey(deptId + "-" + yieldDayInfo.getDayDate())) {
                CalendarSettingDeptViewDto calendarSettingDeptViewDto = calendarSettingDeptViewDtoMap.get(deptId + "-" + yieldDayInfo.getDayDate()).get(0);
                if (calendarSettingDeptViewDto.getWorkTime() != null) {
                    workHoursSum = new BigDecimal(calendarSettingDeptViewDto.getWorkTime());
                }
            }
        }
        return workHoursSum;
    }

    /**
     * 初始值
     *
     * @param finalKanbanMap 最终看板图
     * @param yieldDayInfo   收益日信息
     * @param pepleSum       Peple sum
     * @return {@link BigDecimal }
     */
    private BigDecimal initPepleSum(Map<String, List<KanbanMaintain>> finalKanbanMap, YieldDay yieldDayInfo, BigDecimal pepleSum) {
        KanbanMaintain kanbanMaintain;
        if (finalKanbanMap.containsKey(yieldDayInfo.getLineId() + "-" + yieldDayInfo.getDayDate())) {
            kanbanMaintain = finalKanbanMap.get(yieldDayInfo.getLineId() + "-" + yieldDayInfo.getDayDate()).get(0);
            if (kanbanMaintain.getAttendance() != null) {
                pepleSum = pepleSum.add(new BigDecimal(kanbanMaintain.getAttendance()));
            }
        }
        return pepleSum;
    }

    /**
     * 初始金额
     *
     * @param finalKanbanMaintainDetailMap 最终看板维护详细图
     * @param k                            k
     * @param sahSum                       撒和
     * @return {@link BigDecimal }
     */
    private BigDecimal initSahSum(Map<String, List<KanbanMaintainDetail>> finalKanbanMaintainDetailMap, String k, BigDecimal sahSum) {
        KanbanMaintainDetail kanbanMaintainDetail;
        if (finalKanbanMaintainDetailMap.containsKey(k)) {
            List<KanbanMaintainDetail> maintainDetails = finalKanbanMaintainDetailMap.get(k)
                    .stream().filter(s -> s.getPieceMinute() != null).sorted(Comparator.comparing(KanbanMaintainDetail::getMaintainDate).reversed()).toList();
            if (CollUtil.isNotEmpty(maintainDetails)) {
                kanbanMaintainDetail = maintainDetails.get(0);
                if (kanbanMaintainDetail.getPieceMinute() != null) {
                    sahSum = sahSum.add(kanbanMaintainDetail.getPieceMinute());
                }
            }
        }
        return sahSum;
    }

    /**
     * init细节行日期数组
     *
     * @param value               价值
     * @param detailLineDataArray 细节线数据阵列
     */
    private void initDetailLineDateArray(TransferEfficiencySpecifyTime value, ArrayNode detailLineDataArray) {
        //设置的大于实际生产天数的话  直接为空
        if (value.getWorkingHoursShow()) {
            ObjectNode valueJbVal = JsonUtils.createJson();
            valueJbVal.put("text", "0");
            detailLineDataArray.add(valueJbVal);
        }
        if (value.getOutputHoursShow()) {
            ObjectNode valueJbVal = JsonUtils.createJson();
            valueJbVal.put("text", "0");
            detailLineDataArray.add(valueJbVal);

        }
        if (value.getEfficiencyShow()) {
            ObjectNode valueJbVal = JsonUtils.createJson();
            valueJbVal.put("text", "0%");
            detailLineDataArray.add(valueJbVal);
        }
    }

    /**
     * 初始化订单质量信息
     *
     * @param modelViewDto                模型视图dto
     * @param dataStyleClassifyViewDtoMap 数据样式分类视图dto-map
     * @param orderViewDtoMap             按顺序查看数据到地图
     * @param valueJb                     值jb
     */
    private void initOrderQualityInfo(ModelViewDto modelViewDto, Map<String, DataStyleClassifyViewDto> dataStyleClassifyViewDtoMap,
                                      Map<String, List<OrderViewDto>> orderViewDtoMap, ObjectNode valueJb,
                                      YieldDay yieldDay, Map<String, List<KanbanMaintainDetail>> kanbanMaintainDetailMap) {
        if (modelViewDto != null) {
            if (dataStyleClassifyViewDtoMap.containsKey(modelViewDto.getStyleClassifyId())) {
                DataStyleClassifyViewDto dataStyleClassifyViewDto = dataStyleClassifyViewDtoMap.get(modelViewDto.getStyleClassifyId());
                Integer allotmentQuantity = 0;
                String key = yieldDay.getLineId() + "-" + yieldDay.getModelId();
                if (kanbanMaintainDetailMap.containsKey(key)) {
                    KanbanMaintainDetail kanbanMaintainDetail = kanbanMaintainDetailMap.get(key)
                            .stream().sorted(Comparator.comparing(KanbanMaintainDetail::getMaintainDate).reversed()).toList().get(0);
                    allotmentQuantity = kanbanMaintainDetail.getAllotmentQuantity();
                }
                if (dataStyleClassifyViewDto.getStyleOrientation() != null && allotmentQuantity < dataStyleClassifyViewDto.getStyleOrientation()) {
                    valueJb.put("text", "是");
                } else {
                    valueJb.put("text", "否");
                }
            }
        }
    }

    /**
     * init看板详细信息
     *
     * @param yieldDay                产量日
     * @param kanbanMaintainDetailMap 看板维护详细地图
     * @param valueJb                 值jb
     * @return {@link String }
     */
    private String initKanbanDetailInfo(YieldDay yieldDay, Map<String, List<KanbanMaintainDetail>> kanbanMaintainDetailMap, ObjectNode valueJb) {
        String sah = "0";
        String key = yieldDay.getLineId() + "-" + yieldDay.getModelId();
        if (kanbanMaintainDetailMap.containsKey(key)) {
            KanbanMaintainDetail kanbanMaintainDetail = kanbanMaintainDetailMap.get(key)
                    .stream().sorted(Comparator.comparing(KanbanMaintainDetail::getMaintainDate).reversed()).toList().get(0);
            if (kanbanMaintainDetail.getPieceMinute() != null) {
                sah = kanbanMaintainDetail.getPieceMinute().toString();
            }
            valueJb.put("text", kanbanMaintainDetail.getAllotmentQuantity());
        } else {
            valueJb.put("text", "");
        }
        return sah;
    }

    /**
     * init季度节点
     *
     * @param yieldDay        产量日
     * @param modelViewDtoMap 模型视图dto映射
     * @param modelViewDto    模型视图dto
     * @param valueJb         值jb
     * @return {@link ModelViewDto }
     */
    private ModelViewDto initQuarterNode(YieldDay yieldDay, Map<String, List<ModelViewDto>> modelViewDtoMap, ModelViewDto modelViewDto, ObjectNode valueJb) {
        if (modelViewDtoMap.containsKey(yieldDay.getModelCode())) {
            modelViewDto = modelViewDtoMap.get(yieldDay.getModelCode()).get(0);
            valueJb.put("text", modelViewDto.getQuarterDictionaryDetailName());
        } else {
            valueJb.put("text", "");
        }
        return modelViewDto;
    }

    /**
     * 获取字符串数据样式分类视图dto映射
     *
     * @param styleClassifyIdList         样式分类id列表
     * @param dataStyleClassifyViewDtoMap 数据样式分类视图dto-map
     * @return {@link Map }<{@link String }, {@link DataStyleClassifyViewDto }>
     */
    private Map<String, DataStyleClassifyViewDto> getStringDataStyleClassifyViewDtoMap(List<String> styleClassifyIdList, Map<String, DataStyleClassifyViewDto> dataStyleClassifyViewDtoMap) {
        List<DataStyleClassifyViewDto> dataStyleClassifyViewDtos = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto.builder().idList(styleClassifyIdList).build());
        if (CollUtil.isNotEmpty(dataStyleClassifyViewDtos)) {
            dataStyleClassifyViewDtoMap = dataStyleClassifyViewDtos.stream().collect(Collectors.toMap(DataStyleClassifyViewDto::getId, Function.identity()));
        }
        return dataStyleClassifyViewDtoMap;
    }

    /**
     * 获取订单视图数据到地图
     *
     * @param modelIdList     型号id列表
     * @param orderViewDtoMap 按顺序查看数据到地图
     * @return {@link Map }<{@link String }, {@link List }<{@link OrderViewDto }>>
     */
    private Map<String, List<OrderViewDto>> getOrderViewDtoMap(List<String> modelIdList, Map<String, List<OrderViewDto>> orderViewDtoMap) {
        List<OrderViewDto> orderViewDtos = orderClient.queryList(OrderQueryDto.builder().styleIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(orderViewDtos)) {
            orderViewDtoMap = orderViewDtos.stream().collect(Collectors.groupingBy(OrderViewDto::getModelCode, Collectors.toList()));
        }
        return orderViewDtoMap;
    }

    /**
     * 获取记录日地图
     *
     * @param recordDaysTimeList 记录天数时间列表
     * @return {@link Map }<{@link String }, {@link TransferEfficiencySpecifyTime }>
     */
    private Map<String, TransferEfficiencySpecifyTime> getRecordDaysMap(List<TransferEfficiencySpecifyTime> recordDaysTimeList) {
        Map<String, TransferEfficiencySpecifyTime> recordDaysMap = new HashMap<>();
        List<String> recordDaysList = new ArrayList<>();
        for (TransferEfficiencySpecifyTime transferEfficiencySpecifyTime : recordDaysTimeList) {
            String recordDays = transferEfficiencySpecifyTime.getRecordDays();
            if (StrUtil.isNotBlank(recordDays) && recordDays.contains(",")) {
                String[] days = recordDays.split(",");
                for (String day : days) {
                    //  ！这里需要会有重复的天 重复的先随机取一个
                    recordDaysMap.put(day, transferEfficiencySpecifyTime);
                    recordDaysList.add(day);
                }
            }
        }
        return recordDaysMap;
    }

    /**
     * 获取范围日图
     *
     * @param rangeDaysTimeList 范围天数时间列表
     * @return {@link Map }<{@link String }, {@link TransferEfficiencySpecifyTime }>
     */
    private Map<String, TransferEfficiencySpecifyTime> getRangeDaysMap(List<TransferEfficiencySpecifyTime> rangeDaysTimeList) {
        Map<String, TransferEfficiencySpecifyTime> rangeDaysMap = new HashMap<>();
        for (TransferEfficiencySpecifyTime transferEfficiencySpecifyTime : rangeDaysTimeList) {
            if (transferEfficiencySpecifyTime.getStartDay() != null && transferEfficiencySpecifyTime.getEndDay() != null) {
                rangeDaysMap.put(transferEfficiencySpecifyTime.getStartDay() + "-" + transferEfficiencySpecifyTime.getEndDay(), transferEfficiencySpecifyTime);
            }
        }
        return rangeDaysMap;
    }

    /**
     * 获取看板维护详细地图
     *
     * @param lineIdList              行id列表
     * @param modelIdList             型号id列表
     * @param kanbanMaintainDetailMap 看板维护详细地图
     * @return {@link Map }<{@link String }, {@link List }<{@link KanbanMaintainDetail }>>
     */
    private Map<String, List<KanbanMaintainDetail>> getKanbanMaintainDetailMap(List<String> lineIdList, List<String> modelIdList, Map<String, List<KanbanMaintainDetail>> kanbanMaintainDetailMap) {
        List<KanbanMaintainDetail> kanbanMaintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder()
                .lineIdList(lineIdList).modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(kanbanMaintainDetailList)) {
            kanbanMaintainDetailList.stream().filter(s -> s.getMaintainDate() != null);
            kanbanMaintainDetailMap = kanbanMaintainDetailList.stream().collect(Collectors.groupingBy(s -> s.getLineId() + "-" + s.getModelId()));
        }
        return kanbanMaintainDetailMap;
    }

    /**
     * 获取看板图
     *
     * @param lineIdList 行id列表
     * @param kanbanMap  看板图
     * @return {@link Map }<{@link String }, {@link List }<{@link KanbanMaintain }>>
     */
    private Map<String, List<KanbanMaintain>> getKanbanMap(List<String> lineIdList, Map<String, List<KanbanMaintain>> kanbanMap) {
        List<KanbanMaintain> kanbanMaintains = kanbanBiz.queryList(KanbanMaintainQueryDto.builder().lineIdList(lineIdList).build());
        if (CollUtil.isNotEmpty(kanbanMaintains)) {
            kanbanMap = kanbanMaintains.stream().collect(Collectors.groupingBy(k -> k.getLineId() + "-" + k.getMaintainDate()));
        }
        return kanbanMap;
    }

    /**
     * 获取产量日图
     *
     * @param lineIdList  行id列表
     * @param modelIdList 型号id列表
     * @param yielDayMap  伊尔日地图
     * @return {@link Map }<{@link String }, {@link List }<{@link YieldDay }>>
     */
    private Map<String, List<YieldDay>> getYieldDayMap(List<String> lineIdList, List<String> modelIdList, Map<String, List<YieldDay>> yielDayMap) {
        List<YieldDay> yieldDayList = biz.queryList(YieldDayQueryDto.builder()
                .lineIdList(lineIdList).modelIdList(modelIdList).processLibCode("J01")
                .isDateSearch(Boolean.FALSE).build());
        if (CollUtil.isNotEmpty(yieldDayList)) {
            yieldDayList.sort(Comparator.comparing(YieldDay::getDayDate));
            yielDayMap = yieldDayList.stream().collect(Collectors.groupingBy(s -> s.getLineId() + "-" + s.getModelId()));
        }
        return yielDayMap;
    }

    /**
     * 计数数据
     *
     * @param value               价值
     * @param workHoursSum        工作时间总和
     * @param pepleSum            Peple sum
     * @param daySum              日总和
     * @param detailLineDataArray 细节线数据阵列
     * @param dayNum              今天
     * @param sahSum              撒和
     * @author lifuhao
     * @date 2024/08/20 10:38:21
     */
    private static void countData(TransferEfficiencySpecifyTime value, BigDecimal workHoursSum,
                                  BigDecimal pepleSum, BigDecimal daySum, ArrayNode detailLineDataArray,
                                  BigDecimal dayNum, BigDecimal sahSum,List<BigDecimal> efficiencyTotal) {
        // 上班工时= 上班时间*计效率人数/天数
        // 对应日期上班人数*上班时长（看板中维护的数据）
        if (value.getWorkingHoursShow()) {
            ObjectNode valueJbVal = JsonUtils.createJson();
            if (workHoursSum.compareTo(BigDecimal.ZERO) > 0 && pepleSum.compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal val = workHoursSum.multiply(pepleSum).divide(daySum, 2, BigDecimal.ROUND_HALF_UP);
                valueJbVal.put("text", val.toPlainString());
            } else {
                valueJbVal.put("text", "0");
            }
            detailLineDataArray.add(valueJbVal);

        }
        // 产出工时 =产量*SAH值/天数
        if (value.getOutputHoursShow()) {
            ObjectNode valueJbVal = JsonUtils.createJson();
            if (dayNum.compareTo(BigDecimal.ZERO) > 0 && sahSum.compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal val = dayNum.multiply(sahSum).divide(daySum, 2, BigDecimal.ROUND_HALF_UP);
                valueJbVal.put("text", val.toPlainString());
            } else {
                valueJbVal.put("text", "0");
            }
            detailLineDataArray.add(valueJbVal);
        }
        // 效率 =（产量*SAH）/（出勤人数*出勤时间*出勤天数）
        if (value.getEfficiencyShow()) {
            ObjectNode valueJbVal = JsonUtils.createJson();
            if (dayNum.compareTo(BigDecimal.ZERO) > 0 && sahSum.compareTo(BigDecimal.ZERO) > 0 && pepleSum.compareTo(BigDecimal.ZERO) > 0) {
                BigDecimal val = dayNum.multiply(sahSum)
                        .divide(pepleSum.multiply(workHoursSum).multiply(daySum), 2, BigDecimal.ROUND_HALF_UP).multiply(BigDecimal.valueOf(100));
                valueJbVal.put("text", val.toPlainString() + "%");
                efficiencyTotal.add(val);
            } else {
                valueJbVal.put("text", "0%");
            }
            detailLineDataArray.add(valueJbVal);
        }
    }

    /**
     * 传输线标题二
     *
     * @param value                   价值
     * @param detailLineTitleTwoArray 细节行标题两个数组
     * @author lifuhao
     * @date 2024/08/20 09:06:56
     */
    private static void transferLineTitleTwo(TransferEfficiencySpecifyTime value, ArrayNode detailLineTitleTwoArray) {
        if (value.getWorkingHoursShow()) {
            ObjectNode valueJb = JsonUtils.createJson();
            valueJb.put("text", "上班工时");
            valueJb.put("style", "min-width:100px");
            detailLineTitleTwoArray.add(valueJb);
        }
        if (value.getOutputHoursShow()) {
            ObjectNode valueJb = JsonUtils.createJson();
            valueJb.put("text", "产出工时");
            valueJb.put("style", "min-width:100px");
            detailLineTitleTwoArray.add(valueJb);
        }
        if (value.getEfficiencyShow()) {
            ObjectNode valueJb = JsonUtils.createJson();
            valueJb.put("text", "效率");
            valueJb.put("style", "min-width:100px");
            detailLineTitleTwoArray.add(valueJb);
        }
    }


    /**
     * 获取子列
     *
     * @param value 价值
     * @return int
     * @author lifuhao
     * @date 2024/08/19 19:43:22
     */
    private static int getSubColumn(TransferEfficiencySpecifyTime value) {
        int subColumn = 0;
        if (value.getWorkingHoursShow()) {
            subColumn++;
        }
        if (value.getOutputHoursShow()) {
            subColumn++;
        }
        if (value.getEfficiencyShow()) {
            subColumn++;
        }
        return subColumn;
    }


    /**
     * @Description: 移动端车间产量管理今日或或本月产量总计
     * @Author: sxm
     * @Date: 2024/4/3 13:27
     */
    @Override
    public Object queryYieldAnalysisTotal() {
        JSONObject resultJb = new JSONObject();
        // AT01-AT16的产线id
        List<String> lineIdList = ClassRoom.getAllLineId();
        // 月初到月末
        LocalDate firstDayOfMonth = LocalDate.now().withDayOfMonth(1);
        LocalDate lastDayOfMonth = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());

        // 月初至月末的产量信息
        List<YieldDayViewDto> todayDayNumList = biz.queryDayNumByDay(YieldDayQueryDto.builder().lineIdList(lineIdList)
                .eqProcessLibCode("J01").startDayDate(firstDayOfMonth).endDayDate(lastDayOfMonth).build());
        if (CollUtil.isEmpty(todayDayNumList)) {
            return null;
        }
        JSONObject nearlySevenDaysJb = new JSONObject();
        Integer yieldQuantity = todayDayNumList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
        // 产量
        nearlySevenDaysJb.put("yieldQuantity", yieldQuantity);
        // 目标
        List<KanbanMaintainDetail> maintainDetailList = kanbanDetailBiz.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(firstDayOfMonth).endMaintainDate(lastDayOfMonth).build());
        Integer targetQuantity = maintainDetailList.stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
        nearlySevenDaysJb.put("dailyTargetQuantity", targetQuantity);
        // 达成率
        nearlySevenDaysJb.put("finishRate", targetQuantity == 0 ? BigDecimal.valueOf(100) : getRate(yieldQuantity, targetQuantity, 4));

        /** 今日的*/
        JSONObject todayJb = new JSONObject();
        List<YieldDayViewDto> todayYieldDayList = todayDayNumList.stream().filter(item -> LocalDate.now().equals(item.getDayDate())).collect(Collectors.toList());
        Integer todayYieldQuantity = 0;
        if (CollUtil.isNotEmpty(todayYieldDayList)) {
            todayYieldQuantity = todayYieldDayList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
        }
        List<KanbanMaintainDetail> todayMaintainDetailList = maintainDetailList.stream().filter(item -> LocalDate.now().equals(item.getMaintainDate())).collect(Collectors.toList());
        Integer todayTargetQuantity = 0;
        if (CollUtil.isNotEmpty(todayMaintainDetailList)) {
            todayTargetQuantity = todayMaintainDetailList.stream().mapToInt(KanbanMaintainDetail::getDailyTargetQuantity).sum();
        }
        todayJb.put("yieldQuantity", todayYieldQuantity);
        todayJb.put("dailyTargetQuantity", todayTargetQuantity);
        todayJb.put("finishRate", todayTargetQuantity == 0 ? BigDecimal.valueOf(100) : getRate(todayYieldQuantity, todayTargetQuantity, 4));

        resultJb.put("today", todayJb);
        resultJb.put("nearlySevenDays", nearlySevenDaysJb);
        return resultJb;
    }


    /**
     * @Description: 获取工价键值对
     * @Author: sxm
     * @Date: 2024/4/12 16:31
     */
    private Map<String, BigDecimal> getProcessPrice(List<YieldDay> yieldDayList) {
        List<String> modelIdList = yieldDayList.stream().map(YieldDay::getModelId).distinct().collect(Collectors.toList());

        List<ModelAnalysisProcessViewDto> analysisProcessViewDtoList = analysisProcessClient.queryList(modelIdList);
        if (CollUtil.isEmpty(analysisProcessViewDtoList)) {
            throw new ServiceException("未找到工价创建阶段的工序,无法计算件资");
        }
        Map<String, BigDecimal> map = analysisProcessViewDtoList.stream().collect(Collectors.toMap(item -> item.getModelId() + item.getArticleNo() + item.getProcessId(), item -> item.getWages(), (k1, k2) -> k2));
        return map;
    }


    /**
     * @Description: 获取工价键值对 (没有返回空)
     * @Author: sxm
     * @Date: 2024/4/12 16:31
     */
    private Map<String, BigDecimal> getModelProcessPrice(List<YieldDay> yieldDayList) {
        List<String> modelIdList = yieldDayList.stream().map(YieldDay::getModelId).distinct().collect(Collectors.toList());

        List<ModelAnalysisProcessViewDto> analysisProcessViewDtoList = analysisProcessClient.queryList(modelIdList);
        if (CollUtil.isEmpty(analysisProcessViewDtoList)) {
            return new HashMap<>();
        }
        return analysisProcessViewDtoList.stream()
                .map(m -> m.setWages(m.getWages() == null ? BigDecimal.ZERO : m.getWages()))
                .collect(Collectors.toMap(item -> item.getModelId() + item.getArticleNo() + item.getProcessId(), ModelAnalysisProcessViewDto::getWages, (k1, k2) -> k2));
    }

    /**
     * @Description: 组装查询条件
     * @Author: sxm
     * @Date: 2024/4/12 15:54
     */
    private YieldDayQueryDto initQuery(SalaryManagementQueryDto queryDto) {
        log.info("组装参数前：{}", queryDto);
        YieldDayQueryDto queryModel = new YieldDayQueryDto();
        if (CollUtil.isNotEmpty(queryDto.getUserIdList())) {
            queryModel.setUserIdList(queryDto.getUserIdList());
        } else if (CollUtil.isNotEmpty(queryDto.getLineIdList())) {
            queryModel.setLineIdList(queryDto.getLineIdList());
        } else if (CollUtil.isNotEmpty(queryDto.getClassRoomList())) {
            List<String> lineIdList = ClassRoom.getLineIdListByCodeList(queryDto.getClassRoomList());
            queryModel.setLineIdList(lineIdList);
        } else {
            // 没有查询条件就只查AT01-AT16组的数据
            queryModel.setLineIdList(ClassRoom.getAllLineId());
        }
        // 明细报表的条件
        queryModel.setUserId(queryDto.getUserId());
        queryModel.setEqModelCode(queryDto.getModelCode());
        if (queryDto.getDay() != null) {
            queryModel.setStartDayDate(queryDto.getDay());
            queryModel.setEndDayDate(queryDto.getDay());
        } else {
            // 时间周期
            LocalDate startDate = null;
            LocalDate endDate = null;
            LocalDate now = LocalDate.now();
            // 昨日
            if (queryDto.getRepostType() == 1) {
                LocalDate yesterday = now.minusDays(1);
                startDate = yesterday;
                endDate = yesterday;
            } else if (queryDto.getRepostType() == 2) {
                // 本周一至现在
                startDate = now.with(DayOfWeek.MONDAY);
                endDate = now;
            } else if (queryDto.getRepostType() == 3) {
                // 月初至月末
                startDate = now.withDayOfMonth(1);
                endDate = now.with(TemporalAdjusters.lastDayOfMonth());
            }
            queryModel.setStartDayDate(startDate);
            queryModel.setEndDayDate(endDate);
        }
        log.info("组装参数后：{}", queryModel);
        return queryModel;
    }
}

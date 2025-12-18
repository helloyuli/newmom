package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.third.YearProductionReportType;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.client.KanbanMaintainClient;
import com.cnatii.mom.common.hanger.client.KanbanMaintainDetailClient;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.report.client.YearProductionClient;
import com.cnatii.mom.common.report.client.YearProductionDetailClient;
import com.cnatii.mom.common.report.dto.add.YearProductionAddDto;
import com.cnatii.mom.common.report.dto.add.YearProductionDetailAddDto;
import com.cnatii.mom.common.report.dto.query.YearProductionQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionViewDto;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Description: 年度生产每周统计任务
 * @Author: sxm
 * @Date: 2024/4/22 11:09
 */
@Component
@Slf4j
public class YearProductionJob {
    @Resource
    YearProductionClient yearProductionClient;
    @Resource
    YearProductionDetailClient yearProductionDetailClient;
    @Resource
    YieldDayClient yieldDayClient;
    @Resource
    HangerLineClient hangerLineClient;
    @Resource
    AccountUserClient userClient;
    @Resource
    ModelAnalysisProcessClient analysisProcessClient;
    @Resource
    KanbanMaintainClient maintainClient;
    @Resource
    KanbanMaintainDetailClient maintainDetailClient;


    /**
     * 每天晚00点01分统计昨日数据
     * 样例：{"month":"2024-01-01"}
     *
     * @author sxm
     * @date 2024/4/22 11:09
     **/
    @XxlJob("statisticsYearProductionJobHandler")
    public void statisticsYearProductionJobHandler() {

        ParamDataDay result = getParamDataDay();
        if (result == null) {
            return;
        }

        int year = result.startDay().getYear();
        int month = result.startDay().getMonthValue();
        
        // 获取主表信息，如果没有则插入且返回
        List<YearProductionViewDto> yearProductionList = getParentDataList(year, month);
        Map<String, String> yearProductionMap = yearProductionList.stream().collect(Collectors.toMap(item -> item.getReportType() + "" + item.getClassRoom(), item -> item.getId()));
        // AT01-AT16的产线id
        List<String> lineIdList = ClassRoom.getAllLineId();
        ParamMap paramMap = getParamMap(lineIdList, result);

        List<YearProductionDetailAddDto> addDtoList = new ArrayList<>();
        // i = 月初day,条件：<=月末
        int startDayOfMonth = result.startDay().getDayOfMonth();
        int endDayOfMonth = result.endDay().getDayOfMonth();
        for (int i = startDayOfMonth; i <= endDayOfMonth; i++) {
            // 当天
            LocalDate thatVeryDay = LocalDate.of(year, month, i);
            // 该天的产量信息
            List<YieldDayViewDto> j01YieldToDayList = paramMap.j01YieldMap().get(i);
            // 该天的看板明细
            List<KanbanMaintainDetailViewDto> maintainDetaiToDaylList = paramMap.maintainDetailMap().get(i);
            // 该天的看板
            List<KanbanMaintainViewDto> maintainToDaylList = paramMap.maintainMap().get(i);
            for (ClassRoom classRoom : ClassRoom.values()) {
                /** 生产效率 */
                setEfficiency(yearProductionMap, addDtoList, thatVeryDay, j01YieldToDayList, maintainDetaiToDaylList, classRoom);

                /** 产出工时 先不做涉及到hanger_done_log表 数据量太大*/

                /** 出勤工时 */
                int attendance = setAndGetAttendance(yearProductionMap, addDtoList, thatVeryDay, maintainToDaylList, classRoom);

                /** 人员保有量 */
                BigDecimal userCount = setAndGetUserCount(yearProductionMap, paramMap, addDtoList, thatVeryDay, classRoom);

                /** 人均产值 */
                setAndGetAverageWage(yearProductionMap, paramMap, addDtoList, i, thatVeryDay, classRoom);


                /** 出勤率 */
                BigDecimal attendance_rate = userCount.compareTo(BigDecimal.ZERO) == 0 ? BigDecimal.ZERO : getRate(attendance, userCount, 4);
                String parentId_6 = yearProductionMap.get(YearProductionReportType.ATTENDANCE_RATE.getCode() + "" + classRoom.getCode());
                addDtoList.add(YearProductionDetailAddDto.builder().reportYearProductionId(parentId_6).data(attendance_rate).day(thatVeryDay).build());
                /** 生产产量 */
                setAndGetYieldQuantity(yearProductionMap, addDtoList, thatVeryDay, j01YieldToDayList, classRoom);
            }
        }
        yearProductionDetailClient.batchAdd(addDtoList);
    }

    private void setAndGetAverageWage(Map<String, String> yearProductionMap, ParamMap paramMap, List<YearProductionDetailAddDto> addDtoList, int i, LocalDate thatVeryDay, ClassRoom classRoom) {
        List<YieldDayViewDto> allYieldToDayList = paramMap.allYieldMap().get(i);
        BigDecimal per_capita_output = BigDecimal.ZERO;
        /** 平均工资 */
        BigDecimal average_wage = BigDecimal.ZERO;
        if (CollUtil.isNotEmpty(allYieldToDayList)) {
            // 该课室的产量信息
            List<YieldDayViewDto> thisClassRoomYieldList = allYieldToDayList.stream().filter(item -> classRoom.getLineIdList().contains(item.getLineId())).collect(Collectors.toList());
            Map<String, BigDecimal> processPriceMap = getProcessPrice(thisClassRoomYieldList);
            if (MapUtil.isNotEmpty(processPriceMap)) {
                Map<String, List<YieldDayViewDto>> yieldByUserMap = thisClassRoomYieldList.stream().collect(Collectors.groupingBy(YieldDayViewDto::getUserId));
                for (String userId : yieldByUserMap.keySet()) {
                    List<YieldDayViewDto> list = yieldByUserMap.get(userId);
                    for (YieldDayViewDto item : list) {
                        BigDecimal processPrice = processPriceMap.get(item.getModelId() + item.getArticleNo() + item.getProcessLibId());
                        BigDecimal mul = NumberUtil.mul(item.getDayNum(), processPrice);
                        per_capita_output = NumberUtil.add(per_capita_output, mul);
                        average_wage = NumberUtil.add(average_wage, mul);
                    }
                }
                per_capita_output = NumberUtil.div(per_capita_output, yieldByUserMap.keySet().size(), 2);
                average_wage = NumberUtil.div(average_wage, yieldByUserMap.keySet().size(), 2);
            }
        }
        String parentId_4 = yearProductionMap.get(YearProductionReportType.PER_CAPITA_OUTPUT.getCode() + "" + classRoom.getCode());
        addDtoList.add(YearProductionDetailAddDto.builder().reportYearProductionId(parentId_4).data(per_capita_output).day(thatVeryDay).build());
        String parentId_5 = yearProductionMap.get(YearProductionReportType.AVERAGE_WAGE.getCode() + "" + classRoom.getCode());
        addDtoList.add(YearProductionDetailAddDto.builder().reportYearProductionId(parentId_5).data(average_wage).day(thatVeryDay).build());
    }

    private void setAndGetYieldQuantity(Map<String, String> yearProductionMap, List<YearProductionDetailAddDto> addDtoList, LocalDate thatVeryDay, List<YieldDayViewDto> j01YieldToDayList, ClassRoom classRoom) {
        BigDecimal yieldQuantity = BigDecimal.ZERO;
        if (CollUtil.isNotEmpty(j01YieldToDayList)) {
            // 该课室的产量信息
            List<YieldDayViewDto> thisClassRoomYieldList = j01YieldToDayList.stream().filter(item -> classRoom.getLineIdList().contains(item.getLineId())).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(thisClassRoomYieldList)) {
                int yieldSum = thisClassRoomYieldList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
                yieldQuantity = NumberUtil.add(yieldQuantity, yieldSum);
            }
        }
        String parentId_7 = yearProductionMap.get(YearProductionReportType.PRODUCTION.getCode() + "" + classRoom.getCode());
        addDtoList.add(YearProductionDetailAddDto.builder().reportYearProductionId(parentId_7).data(yieldQuantity).day(thatVeryDay).build());
    }

    private BigDecimal setAndGetUserCount(Map<String, String> yearProductionMap, ParamMap paramMap, List<YearProductionDetailAddDto> addDtoList, LocalDate thatVeryDay, ClassRoom classRoom) {
        BigDecimal userCount = BigDecimal.ZERO;
        for (String lineId : classRoom.getLineIdList()) {
            if (paramMap.lineTouserMap().containsKey(lineId) && paramMap.lineTouserMap().get(lineId) != null) {
                userCount = NumberUtil.add(userCount, paramMap.lineTouserMap().get(lineId).size());
            }
        }
        String parentId_3 = yearProductionMap.get(YearProductionReportType.NUMBER_OF_PERSONNEL.getCode() + "" + classRoom.getCode());
        addDtoList.add(YearProductionDetailAddDto.builder().reportYearProductionId(parentId_3).data(userCount).day(thatVeryDay).build());
        return userCount;
    }

    private int setAndGetAttendance(Map<String, String> yearProductionMap, List<YearProductionDetailAddDto> addDtoList, LocalDate thatVeryDay, List<KanbanMaintainViewDto> maintainToDaylList, ClassRoom classRoom) {
        BigDecimal attendanceHoures = BigDecimal.ZERO;
        // 出勤人数
        int attendance = 0;
        if (CollUtil.isNotEmpty(maintainToDaylList)) {
            List<KanbanMaintainViewDto> thisMaintainList = maintainToDaylList.stream().filter(item -> classRoom.getLineIdList().contains(item.getLineId())).collect(Collectors.toList());
            attendance = thisMaintainList.stream().mapToInt(KanbanMaintainViewDto::getAttendance).sum();
            // 每天7:30-21:30固定14个小时
            attendanceHoures = BigDecimal.valueOf(NumberUtil.mul(attendance, 14));
        }
        String parentId_2 = yearProductionMap.get(YearProductionReportType.ATTENDANCE_TIME.getCode() + "" + classRoom.getCode());
        addDtoList.add(YearProductionDetailAddDto.builder().reportYearProductionId(parentId_2).data(attendanceHoures).day(thatVeryDay).build());
        return attendance;
    }

    private void setEfficiency(Map<String, String> yearProductionMap, List<YearProductionDetailAddDto> addDtoList, LocalDate thatVeryDay, List<YieldDayViewDto> j01YieldToDayList, List<KanbanMaintainDetailViewDto> maintainDetaiToDaylList, ClassRoom classRoom) {
        BigDecimal efficiency = BigDecimal.ZERO;
        if (CollUtil.isNotEmpty(j01YieldToDayList) && CollUtil.isNotEmpty(maintainDetaiToDaylList)) {
            // 该课室的产量信息 和 计划信息
            List<YieldDayViewDto> thisClassRoomYieldList = j01YieldToDayList.stream().filter(item -> classRoom.getLineIdList().contains(item.getLineId())).collect(Collectors.toList());
            List<KanbanMaintainDetailViewDto> thisMaintainDetailList = maintainDetaiToDaylList.stream().filter(item -> classRoom.getLineIdList().contains(item.getLineId())).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(thisClassRoomYieldList) && CollUtil.isNotEmpty(thisMaintainDetailList)) {
                int yieldSum = thisClassRoomYieldList.stream().mapToInt(YieldDayViewDto::getDayNum).sum();
                int targetSum = thisMaintainDetailList.stream().mapToInt(KanbanMaintainDetailViewDto::getDailyTargetQuantity).sum();
                efficiency = targetSum == 0 ? BigDecimal.ZERO : getRate(yieldSum, targetSum, 4);
            }
        }
        String parentId_1 = yearProductionMap.get(YearProductionReportType.PRODUCTION_EFFICIENCY.getCode() + "" + classRoom.getCode());
        addDtoList.add(YearProductionDetailAddDto.builder().reportYearProductionId(parentId_1).data(efficiency).day(thatVeryDay).build());
    }

    private ParamMap getParamMap(List<String> lineIdList, ParamDataDay result) {
        // 所有工序产量信息
        Map<Integer, List<YieldDayViewDto>> allYieldMap = new HashMap<>();
        Map<Integer, List<YieldDayViewDto>> j01YieldMap = new HashMap<>();
        List<YieldDayViewDto> yieldDayList = yieldDayClient.queryList(YieldDayQueryDto.builder().lineIdList(lineIdList)/*.eqProcessLibCode("J01")*/.startDayDate(result.startDay()).endDayDate(result.endDay()).build());
        if (CollUtil.isNotEmpty(yieldDayList)) {
            // 组检的数据
            List<YieldDayViewDto> j01YieldDayList = yieldDayList.stream().filter(item -> "J01".equals(item.getProcessLibCode())).collect(Collectors.toList());
            if (CollUtil.isNotEmpty(j01YieldDayList)) {
                j01YieldMap = j01YieldDayList.stream().collect(Collectors.groupingBy(item -> item.getDayDate().getDayOfMonth()));
            }
            allYieldMap = yieldDayList.stream().collect(Collectors.groupingBy(item -> item.getDayDate().getDayOfMonth()));
        }
        // 产量目标
        Map<Integer, List<KanbanMaintainDetailViewDto>> maintainDetailMap = new HashMap<>();
        List<KanbanMaintainDetailViewDto> maintainDetailList = maintainDetailClient.queryList(KanbanMaintainDetailQueryDto.builder().lineIdList(lineIdList).startMaintainDate(result.startDay()).endMaintainDate(result.endDay()).build());
        if (CollUtil.isNotEmpty(maintainDetailList)) {
            maintainDetailMap = maintainDetailList.stream().collect(Collectors.groupingBy(item -> item.getMaintainDate().getDayOfMonth()));
        }
        // 各组出勤人数
        Map<Integer, List<KanbanMaintainViewDto>> maintainMap = new HashMap<>();
        List<KanbanMaintainViewDto> maintainList = maintainClient.queryList(KanbanMaintainQueryDto.builder().lineIdList(lineIdList).startMaintainDate(result.startDay()).endMaintainDate(result.endDay()).build());
        if (CollUtil.isNotEmpty(maintainList)) {
            maintainMap = maintainList.stream().collect(Collectors.groupingBy(item -> item.getMaintainDate().getDayOfMonth()));
        }
        // 人员数据
        List<HangerLineViewDto> lineList = hangerLineClient.queryList(HangerLineQueryDto.builder().idList(ClassRoom.getAllLineId()).build());
        Map<String, String> lineMap = lineList.stream().collect(Collectors.toMap(HangerLineViewDto::getId, HangerLineViewDto::getDeptId));
        List<String> deptIdList = lineList.stream().map(HangerLineViewDto::getDeptId).distinct().collect(Collectors.toList());
        List<AccountUserViewDto> userViewDtoList = userClient.queryList(AccountUserQueryDto.builder().depatIdList(deptIdList).status(0).build());
        Map<String, List<AccountUserViewDto>> userMap = userViewDtoList.stream().collect(Collectors.groupingBy(AccountUserViewDto::getDeptId));
        Map<String, List<AccountUserViewDto>> lineTouserMap = new HashMap<>();
        lineMap.forEach((lineId, deptId) -> lineTouserMap.put(lineId, userMap.get(deptId)));
        ParamMap paramMap = new ParamMap(allYieldMap, j01YieldMap, maintainDetailMap, maintainMap, lineTouserMap);
        return paramMap;
    }

    private record ParamMap(Map<Integer, List<YieldDayViewDto>> allYieldMap, Map<Integer, List<YieldDayViewDto>> j01YieldMap, Map<Integer, List<KanbanMaintainDetailViewDto>> maintainDetailMap, Map<Integer, List<KanbanMaintainViewDto>> maintainMap, Map<String, List<AccountUserViewDto>> lineTouserMap) {
    }

    private ParamDataDay getParamDataDay() {
        LocalDate endDay;
        LocalDate startDay;
        // xxlJob条件参数
        String param = XxlJobHelper.getJobParam();
        if (StrUtil.isNotBlank(param)) {
            JSONObject paramJb = JSON.parseObject(param);
            if (!paramJb.containsKey("month")) {
                XxlJobHelper.handleFail("执行月份month不能为空");
                return null;
            }
            LocalDate date = LocalDate.parse(paramJb.getString("month"), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate now = LocalDate.now();
            // 如果是本月
            if (date.getYear() == now.getYear() && date.getMonthValue() == now.getMonthValue()) {
                // 本月第一天则直接结束
                if (now.getDayOfMonth() == 1) {
                    log.info("本月第一天无数据统计");
                    return null;
                }
                // 月初
                startDay = date.withDayOfMonth(1);
                // endDay为当天的前一天
                endDay = now.minusDays(1);
            } else {
                // 月初
                startDay = date.withDayOfMonth(1);
                // 月末
                endDay = date.with(TemporalAdjusters.lastDayOfMonth());
            }
            // 防止重复执行生成脏数据 手动执行时先删除当月历史数据
            int year = startDay.getYear();
            int month = startDay.getMonthValue();
            // 删除历史主次表数据
            List<YearProductionViewDto> oldParentList = yearProductionClient.queryList(YearProductionQueryDto.builder().year(year).month(month).build());
            if (CollUtil.isNotEmpty(oldParentList)) {
                yearProductionClient.batchDel(oldParentList);
            }
        } else {
            // 默认昨天
            LocalDate date = LocalDate.now().minusDays(1);
            startDay = date;
            endDay = date;
        }
        ParamDataDay result = new ParamDataDay(startDay, endDay);
        return result;
    }

    private record ParamDataDay(LocalDate startDay, LocalDate endDay) {
    }


    /**
     * @Description: 获取主表信息，如果没有则插入且返回
     * @Author: sxm
     * @Date: 2024/4/22 16:34
     */
    private List<YearProductionViewDto> getParentDataList(int year, int month) {
        List<YearProductionViewDto> productionViewDtoList = yearProductionClient.queryList(YearProductionQueryDto.builder().year(year).month(month).build());
        Map<Integer, List<YearProductionViewDto>> map = new HashMap<>();
        if (CollUtil.isNotEmpty(productionViewDtoList)) {
            map = productionViewDtoList.stream().collect(Collectors.groupingBy(item -> item.getReportType() + item.getClassRoom()));
        }
        List<YearProductionAddDto> addDtoList = new ArrayList<>();
        for (YearProductionReportType type : YearProductionReportType.values()) {
            for (ClassRoom classRoom : ClassRoom.values()) {
                if (CollUtil.isEmpty(productionViewDtoList) || !map.containsKey(type.getCode() + classRoom.getCode())) {
                    addDtoList.add(YearProductionAddDto.builder().reportType(type.getCode()).year(year).month(month).classRoom(classRoom.getCode()).build());
                }
            }
        }
        if (CollUtil.isNotEmpty(addDtoList)) {
            yearProductionClient.batchAdd(addDtoList);
        }
        return yearProductionClient.queryList(YearProductionQueryDto.builder().year(year).month(month).build());
    }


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
        Map<String, BigDecimal> map = analysisProcessViewDtoList.stream().filter(item -> item.getWages() != null).collect(Collectors.toMap(item -> item.getModelId() + item.getArticleNo() + item.getProcessId(), item -> item.getWages(), (k1, k2) -> k2));
        return map;
    }


    private BigDecimal getRate(Number v1, Number v2, Integer scale) {
        if (v2.intValue() == 0) {
            return BigDecimal.valueOf(100);
        }
        BigDecimal div = NumberUtil.div(v1, v2, scale);
        BigDecimal mul = NumberUtil.mul(div, 100).setScale(2);
        return mul;
    }

}

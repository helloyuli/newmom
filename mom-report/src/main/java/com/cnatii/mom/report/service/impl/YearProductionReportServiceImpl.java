package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.enums.third.YearProductionReportType;
import com.cnatii.mom.common.report.dto.query.YearProductionDetailQueryDto;
import com.cnatii.mom.common.report.dto.query.YearProductionQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionDetailViewDto;
import com.cnatii.mom.common.report.dto.view.YearProductionViewDto;
import com.cnatii.mom.report.biz.YearProductionBiz;
import com.cnatii.mom.report.biz.YearProductionDetailBiz;
import com.cnatii.mom.report.entity.YearProduction;
import com.cnatii.mom.report.entity.YearProductionDetail;
import com.cnatii.mom.report.mapper.YearProductionDetailMapper;
import com.cnatii.mom.report.mapper.YearProductionMapper;
import com.cnatii.mom.report.service.YearProductionReportService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.stream.Collectors;


/**
 * @Description: 裁剪配套报表
 * @Author: sxm
 * @Date: 2024/4/10 14:55
 */
@Slf4j
@Service
public class YearProductionReportServiceImpl implements YearProductionReportService {

    @Resource
    YearProductionBiz biz;
    @Resource
    YearProductionDetailBiz detailBiz;

    /**
     * @Description: 年度生产总结报表
     * @Author: sxm
     * @Date: 2024/4/10 14:55
     */
    @Override
    public JSONArray summaryReport(Integer year) {
        List<YearProductionViewDto> productionViewDtoList = queryList(year);
        if (CollUtil.isEmpty(productionViewDtoList)) {
            return new JSONArray();
        }
        // 是否本年
        boolean isThisYear = year.equals(LocalDate.now().getYear());
        // 按报表类型分组
//        Map<Integer, List<YearProductionViewDto>> productionGroupByTypeMap = productionViewDtoList.stream().collect(Collectors.groupingBy(item -> item.getReportType()));
        // 按报表类型和课室分组
        Map<String, List<YearProductionViewDto>> yearProductionMap = productionViewDtoList.stream().collect(Collectors.groupingBy(item -> item.getReportType() + "" + item.getClassRoom()));

        JSONArray result = new JSONArray();

        for (YearProductionReportType reportType : YearProductionReportType.values()) {
            JSONArray tableDataJa = new JSONArray();
            JSONObject tableDataJb = new JSONObject();
            JSONArray body = new JSONArray();
            // 组装表头
            JSONArray headJa = initTableHead(year, isThisYear, reportType);
            body.add(headJa);
            // 组装三个课室的数据
            for (ClassRoom classRoom : ClassRoom.values()) {
                List<YearProductionViewDto> productionViewDtos = yearProductionMap.get(reportType.getCode() + "" + classRoom.getCode());
                //防止后续报错
                if (CollUtil.isEmpty(productionViewDtos)){
                    productionViewDtos = new ArrayList<>();
                }
                // 课室
                JSONArray jsonArray = new JSONArray();
                jsonArray.add(initJb(classRoom.getName()));
                //设置年度平均
                setYearAvg(reportType, productionViewDtos, jsonArray);
                // 每个月
                JSONArray monthAvg = getMonthAvg(reportType, productionViewDtos);
                jsonArray.addAll(monthAvg);
                // 本年 并且不是出勤工时与人员保有量报表才显示上周、本周列、环比上周
                if (isThisYear && reportType != YearProductionReportType.ATTENDANCE_TIME && reportType != YearProductionReportType.NUMBER_OF_PERSONNEL) {
                    JSONArray weekJa = getLastAndThisWeek(reportType, productionViewDtos);
                    jsonArray.addAll(weekJa);
                }
                // 环比上月
                if (isThisYear && (reportType == YearProductionReportType.ATTENDANCE_TIME || reportType == YearProductionReportType.NUMBER_OF_PERSONNEL)) {
                    JSONArray monthJa = getLastAndThisMonth(productionViewDtos);
                    jsonArray.addAll(monthJa);
                }
                body.add(jsonArray);
            }
            tableDataJb.put("type", "excel");
            tableDataJb.put("body", body);
            tableDataJa.add(tableDataJb);

            JSONObject one = new JSONObject();
            one.put("type", "table");
            one.put("title", reportType.getName());
            one.put("tableData", tableDataJa);
            result.add(one);
            // 总计 暂时不做
        }
        return result;
    }

    /**
     * 设置年度平均
     * @param reportType
     * @param productionViewDtos
     * @param jsonArray
     */
    private void setYearAvg(YearProductionReportType reportType, List<YearProductionViewDto> productionViewDtos, JSONArray jsonArray) {
        // 年度平均
        if (reportType == YearProductionReportType.PRODUCTION_EFFICIENCY || reportType == YearProductionReportType.PER_CAPITA_OUTPUT
                || reportType == YearProductionReportType.AVERAGE_WAGE || reportType == YearProductionReportType.ATTENDANCE_RATE) {
            BigDecimal yearAvg = getYearAvg(productionViewDtos);
            if (reportType == YearProductionReportType.PRODUCTION_EFFICIENCY || reportType == YearProductionReportType.ATTENDANCE_RATE) {
                jsonArray.add(initJb(yearAvg + "%"));
            } else {
                jsonArray.add(initJb(yearAvg));
            }
        }
    }


    /**
     * @Description:
     * @Author: sxm
     * @Date: 2024/4/23 18:18
     */
    @Override
    public List<YearProductionViewDto> queryList(Integer year) {
        List<YearProduction> yearProductionList = biz.queryList(YearProductionQueryDto.builder().year(year).build());
        if (CollUtil.isEmpty(yearProductionList)) {
            return null;
        }
        List<String> yearProductionIdList = yearProductionList.stream().map(YearProduction::getId).collect(Collectors.toList());
        List<YearProductionDetail> productionDetailList = detailBiz.queryList(YearProductionDetailQueryDto.builder().reportYearProductionIdList(yearProductionIdList).build());
        List<YearProductionViewDto> productionViewDtoList = YearProductionMapper.INSTANCE.entityList2ViewDtoList(yearProductionList);
        List<YearProductionDetailViewDto> productionDetailViewDtoList = YearProductionDetailMapper.INSTANCE.entityList2ViewDtoList(productionDetailList);

        Map<String, List<YearProductionDetailViewDto>> detailMap;
        if (CollUtil.isNotEmpty(productionDetailViewDtoList)){
            detailMap = productionDetailViewDtoList.stream().collect(Collectors.groupingBy(YearProductionDetailViewDto::getReportYearProductionId));
        }else {
            detailMap = new HashMap<>();
        }
        // 子表赋值到对应的主表中
        productionViewDtoList.forEach(item -> {
            if (detailMap.containsKey(item.getId())){
                item.setSonList(detailMap.get(item.getId()));
            }
        });
        return productionViewDtoList;
    }

    @Override
    public void batchDel(List<YearProductionViewDto> oldParentList) {
        List<String> parentIdList = oldParentList.stream().map(YearProductionViewDto::getId).collect(Collectors.toList());
        detailBiz.batchDel(parentIdList);
        biz.removeBatchByIds(parentIdList);
    }

    /**
     * @Description: 年度平均
     * @Author: sxm
     * @Date: 2024/4/23 14:56
     */
    private BigDecimal getYearAvg(List<YearProductionViewDto> productionViewDtos) {
        if (CollUtil.isEmpty(productionViewDtos) || productionViewDtos.isEmpty()){
            return BigDecimal.ZERO;
        }
        List<YearProductionDetailViewDto> sonList = getYearProductionDetailViewDtos(productionViewDtos);
        if(CollUtil.isEmpty(sonList)){
            return BigDecimal.ZERO;
        }
        BigDecimal reduce = sonList.stream().map(YearProductionDetailViewDto::getData).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        return NumberUtil.div(reduce, sonList.size(), 2);
    }



    /**
     * @Description: 求该月平均
     * @Author: sxm
     * @Date: 2024/4/23 14:56
     */
    private JSONArray getMonthAvg(YearProductionReportType reportType, List<YearProductionViewDto> productionViewDtos) {
        // 按月份升序s
        List<YearProductionViewDto> productionSorts = productionViewDtos.stream().sorted(Comparator.comparing(YearProductionViewDto::getMonth)).collect(Collectors.toList());
        Map<Integer, List<YearProductionViewDto>> groupByMonthMap = productionSorts.stream().collect(Collectors.groupingBy(YearProductionViewDto::getMonth));
        JSONArray jsonArray = new JSONArray();
        groupByMonthMap.forEach((month, list) -> {
            List<YearProductionDetailViewDto> sonList = getYearProductionDetailViewDtos(list);
            BigDecimal reduce = sonList.stream().map(YearProductionDetailViewDto::getData).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            Object value = null;
            // 出勤工时、产量和工资是按月累计
            if (reportType == YearProductionReportType.ATTENDANCE_TIME || reportType == YearProductionReportType.PRODUCTION || reportType == YearProductionReportType.AVERAGE_WAGE) {
                value = reduce;
            } else if (reportType == YearProductionReportType.NUMBER_OF_PERSONNEL) {
                // 人员保有量是每月最大的一天的值
                YearProductionDetailViewDto dto = sonList.stream().max(Comparator.comparing(YearProductionDetailViewDto::getDay)).orElse(null);
                reduce = dto != null ? dto.getData() : BigDecimal.ZERO;
                value = reduce.intValue();
            } else if (CollUtil.isNotEmpty(sonList)){
                reduce = NumberUtil.div(reduce, sonList.size(), 2);
                value = reduce;
            }
            if (reportType == YearProductionReportType.PRODUCTION_EFFICIENCY || reportType == YearProductionReportType.ATTENDANCE_RATE) {
                value = value + "%";
            }
            jsonArray.add(initJb(value));
        });
        return jsonArray;
    }

    /**
     * @Description: 上周本周数据
     * @Author: sxm
     * @Date: 2024/4/23 16:32
     */
    private JSONArray getLastAndThisWeek(YearProductionReportType reportType, List<YearProductionViewDto> productionViewDtos) {
        JSONArray jsonArray = new JSONArray();
        LocalDate now = LocalDate.now();
        LocalDate lastWeekStart = getStartOrEndDayOfWeek(now, -1, true);
        LocalDate lastWeekEnd = getStartOrEndDayOfWeek(now, -1, false);
        LocalDate thisWeekStart = getStartOrEndDayOfWeek(now, 0, true);
        LocalDate thisWeekEnd = getStartOrEndDayOfWeek(now, 0, false);

        List<YearProductionDetailViewDto> sonList = getYearProductionDetailViewDtos(productionViewDtos);
        // 上周
        BigDecimal lastWeek = BigDecimal.ZERO;
        // 本周
        BigDecimal thisWeek = BigDecimal.ZERO;
        List<YearProductionDetailViewDto> lastWeekList = sonList.stream().filter(item -> item.getDay().compareTo(lastWeekStart) >= 0 && item.getDay().compareTo(lastWeekEnd) <= 0).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(lastWeekList)) {
            BigDecimal reduce = lastWeekList.stream().map(YearProductionDetailViewDto::getData).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            lastWeek = NumberUtil.div(reduce, lastWeekList.size(), 2);
        }
        List<YearProductionDetailViewDto> thisWeekList = sonList.stream().filter(item -> item.getDay().compareTo(thisWeekStart) >= 0 && item.getDay().compareTo(thisWeekEnd) <= 0).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(thisWeekList)) {
            BigDecimal reduce = thisWeekList.stream().map(YearProductionDetailViewDto::getData).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
            thisWeek = NumberUtil.div(reduce, thisWeekList.size(), 2);
        }
        if (reportType == YearProductionReportType.PRODUCTION_EFFICIENCY || reportType == YearProductionReportType.ATTENDANCE_RATE) {
            jsonArray.add(initJb(lastWeek + "%"));
            jsonArray.add(initJb(thisWeek + "%"));
            // 环比上周
            jsonArray.add(initJb(NumberUtil.sub(thisWeek, lastWeek) + "%"));
        } else {
            jsonArray.add(initJb(lastWeek));
            jsonArray.add(initJb(thisWeek));
            // 环比上周
            jsonArray.add(initJb(NumberUtil.sub(thisWeek, lastWeek)));
        }
        return jsonArray;
    }


    /**
     * @Description: 环比上月
     * @Author: sxm
     * @Date: 2024/4/23 17:30
     */
    private JSONArray getLastAndThisMonth(List<YearProductionViewDto> productionViewDtos) {
        JSONArray jsonArray = new JSONArray();
        LocalDate now = LocalDate.now();
        // 上个月初
        LocalDate firstDayOfLastMonth = now.minusMonths(1).withDayOfMonth(1);
        // 上个月末
        LocalDate lastDayOfLastMonth = now.minusMonths(1).with(TemporalAdjusters.lastDayOfMonth());
        // 本月初
        LocalDate firstDayOfThisMonth = now.withDayOfMonth(1);
        // 本月末
        LocalDate lastDayOfThisMonth = now.with(TemporalAdjusters.lastDayOfMonth());

        List<YearProductionDetailViewDto> sonList = getYearProductionDetailViewDtos(productionViewDtos);
        // 上月
        BigDecimal lastMonth = BigDecimal.ZERO;
        // 本月
        BigDecimal thisMonth = BigDecimal.ZERO;
        List<YearProductionDetailViewDto> lastMonthList = sonList.stream().filter(item -> item.getDay().compareTo(firstDayOfLastMonth) >= 0 && item.getDay().compareTo(lastDayOfLastMonth) <= 0).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(lastMonthList)) {
            lastMonth = lastMonthList.stream().map(YearProductionDetailViewDto::getData).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        List<YearProductionDetailViewDto> thisMonthList = sonList.stream().filter(item -> item.getDay().compareTo(firstDayOfThisMonth) >= 0 && item.getDay().compareTo(lastDayOfThisMonth) <= 0).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(thisMonthList)) {
            thisMonth = thisMonthList.stream().map(YearProductionDetailViewDto::getData).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);
        }
        // 环比上月
        jsonArray.add(initJb(NumberUtil.sub(thisMonth, lastMonth)));
        return jsonArray;
    }

    private static List<YearProductionDetailViewDto> getYearProductionDetailViewDtos(List<YearProductionViewDto> productionViewDtos) {
        List<YearProductionDetailViewDto> sonList = new ArrayList<>();
        productionViewDtos.forEach(item -> {
            if (item.getSonList() != null){
                sonList.addAll(item.getSonList());
            }
        });
        return sonList;
    }

    private JSONObject initJb(Object object) {
        JSONObject jb = new JSONObject();
        jb.put("text", object);
        return jb;
    }

    /**
     * @param year 查询年度
     * @Description: 组装年度报表表头
     * @Author: sxm
     * @Date: 2024/4/19 10:50
     */
    private JSONArray initTableHead(Integer year, boolean isThisYear, YearProductionReportType reportType) {
        //haveYearAvgColumn    是否包含年平均列
        //haveWeekColumn       是否包含年上周与本周列
        //haveWeekBasisColumn  是否包含年环比上周列
        //haveMonthBasisColumn 是否包含环比上月列
        boolean haveYearAvgColumn = false;
        boolean haveWeekColumn = true;
        boolean haveWeekBasisColumn = true;
        boolean haveMonthBasisColumn = false;
        if (reportType == YearProductionReportType.PRODUCTION_EFFICIENCY || reportType == YearProductionReportType.PER_CAPITA_OUTPUT
                || reportType == YearProductionReportType.AVERAGE_WAGE || reportType == YearProductionReportType.ATTENDANCE_RATE) {
            haveYearAvgColumn = true;
        }
        if (reportType == YearProductionReportType.ATTENDANCE_TIME || reportType == YearProductionReportType.NUMBER_OF_PERSONNEL) {
            haveWeekColumn = false;
            haveWeekBasisColumn = false;
            haveMonthBasisColumn = true;
        }

        return getObjects(year, isThisYear, haveYearAvgColumn, haveWeekColumn, haveWeekBasisColumn, haveMonthBasisColumn);
    }

    private JSONArray getObjects(Integer year, boolean isThisYear, Boolean haveYearAvgColumn, Boolean haveWeekColumn, Boolean haveWeekBasisColumn, Boolean haveMonthBasisColumn) {
        JSONArray headJa = new JSONArray();
        LocalDate now = LocalDate.now();
        headJa.add(initJb("生产课室"));
        // 是否包含年平均列
        if (haveYearAvgColumn) {
            headJa.add(initJb(year + "年全年平均"));
        }
        int monthNum = 12;
        if (isThisYear) {
            monthNum = now.getMonthValue();
        }
        for (int month = 1; month <= monthNum; month++) {
            headJa.add(initJb(month + "月"));
        }
        // 是否包含上周与本周列
        if (haveWeekColumn && isThisYear) {
            headJa.add(initJb(getLastOrThisWeek(now, true)));
            headJa.add(initJb(getLastOrThisWeek(now, false)));
        }
        // 是否包含环比上周
        if (haveWeekBasisColumn && isThisYear) {
            headJa.add(initJb("环比上周"));
        }
        // 是否包含环比上月
        if (haveMonthBasisColumn && isThisYear) {
            headJa.add(initJb("环比上月"));
        }
        return headJa;
    }


    /**
     * @Description: 格式化日期
     * @Author: sxm
     * @Date: 2024/4/19 14:55
     */
    private String getLastOrThisWeek(LocalDate now, Boolean isLastWeek) {
        LocalDate weekStart;
        LocalDate weekEnd;
        if (isLastWeek) {
            weekStart = getStartOrEndDayOfWeek(now, -1, true);
            weekEnd = getStartOrEndDayOfWeek(now, -1, false);
        } else {
            weekStart = getStartOrEndDayOfWeek(now, 0, true);
            weekEnd = getStartOrEndDayOfWeek(now, 0, false);
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M.d");
        return weekStart.format(formatter) + "-" + weekEnd.format(formatter);
    }


    /**
     * @param weeks   0本周，1下周，-1上周 以此类推
     * @param isFirst true获取开始时间 false获取结束时间
     * @Description: 获取周 第一天或最后一天
     * @Author: sxm
     * @Date: 2024/4/19 15:00
     */
    public LocalDate getStartOrEndDayOfWeek(LocalDate time, long weeks, Boolean isFirst) {
        LocalDate resDate = time.plusWeeks(weeks);
        DayOfWeek week = resDate.getDayOfWeek();
        int value = week.getValue();
        LocalDate date;
        if (isFirst) {
            date = resDate.minusDays(value);
        } else {
            date = resDate.plusDays(6 - value);
        }
        return date;
    }
}

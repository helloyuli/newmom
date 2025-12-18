package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataCalendarSettingClient;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.common.enums.product.WeekEnum;
import com.cnatii.mom.common.pdm.dto.add.DevelopCalendarAddDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopCalendarQueryDto;
import com.cnatii.mom.pdm.biz.DevelopCalendarBiz;
import com.cnatii.mom.pdm.entity.DevelopCalendar;
import com.cnatii.mom.pdm.service.DevelopCalendarService;
import com.cnatii.mom.pdm.vo.input.DevelopCalendarPostVo;
import com.cnatii.mom.pdm.vo.output.DevelopCalendarSettingGetVo;
import com.cnatii.mom.pdm.vo.query.DevelopCalendarQueryVo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 开发日历 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Service
@RequiredArgsConstructor
public class DevelopCalendarServiceImpl implements DevelopCalendarService {
    private final DevelopCalendarBiz developCalendarBiz;

    @Resource
    private DataCalendarSettingClient calendarSettingClient;

    /**
     * 按照条件-查询班组下面的日历-查询整个月
     * @param queryVo
     * @return
     */
    @Override
    public List<DevelopCalendarSettingGetVo> queryDeptCalendarMonth(DevelopCalendarQueryVo queryVo) {



        LocalDate localDate = LocalDate.now();
        if (queryVo.getYearNum() != null && queryVo.getMonthNum() != null){
            localDate = LocalDate.of(queryVo.getYearNum(), queryVo.getMonthNum(), 1);
        }else {
            queryVo.setYearNum(localDate.getYear());
            queryVo.setMonthNum(localDate.getMonthValue());
        }

        //查询日历设置数据
        CalendarSettingQueryDto settingQueryDto = CalendarSettingQueryDto.builder().build();
        settingQueryDto.setYearNum(queryVo.getYearNum());
        settingQueryDto.setMonthNum(queryVo.getMonthNum());

        List<CalendarSettingViewDto> calendarSettingViewDtos = calendarSettingClient.queryCalendarMonth(settingQueryDto);
        if (CollUtil.isEmpty(calendarSettingViewDtos)) {
            return null;
        }

        //计算查询-->班组设置数据
        //当前月份第一天
        LocalDate firstDayOfMonthDate = localDate.with(TemporalAdjusters.firstDayOfMonth());
        //第一天是周几
        int firstDayWeek = firstDayOfMonthDate.getDayOfWeek().getValue();
        //需要向前推送几天 周一 - 当前周几
        int forwardDay = WeekEnum.MONDAY.getCode() - firstDayWeek;
        LocalDate startSolarCalendarTime = firstDayOfMonthDate.plusDays(forwardDay);

        //当前月份最后一天
        LocalDate lastDayOfMonthDate = localDate.with(TemporalAdjusters.lastDayOfMonth());
        //最后一天是周几
        int lastDayWeek = lastDayOfMonthDate.getDayOfWeek().getValue();
        //需要向后推送几天 周七 - 当前周几 + 额外加上七天 （作为向后参考）
        int backwardDay = WeekEnum.SUNDAY.getCode() - lastDayWeek + 7;
        LocalDate endSolarCalendarTime = lastDayOfMonthDate.plusDays(backwardDay);

        //按照条件查询 班组部门-日历设置表
        DevelopCalendarQueryDto deptQueryDto = DevelopCalendarQueryDto.builder().build();
        deptQueryDto.setStartSolarCalendarTime(startSolarCalendarTime);
        deptQueryDto.setEndSolarCalendarTime(endSolarCalendarTime);

        Map<String, List<String>> calendarSettingIdMap = new HashMap<>();
        List<DevelopCalendar> developCalendars = developCalendarBiz.queryList(deptQueryDto);
        if (CollUtil.isNotEmpty(developCalendars)) {
            calendarSettingIdMap.putAll(developCalendars.stream().collect(Collectors.groupingBy(DevelopCalendar::getDataCalendarSettingId, Collectors.mapping(DevelopCalendar::getModelCode, Collectors.toList()))));
        }


        List<DevelopCalendarSettingGetVo> settingGetVos = new ArrayList<>();
        calendarSettingViewDtos.forEach(f -> {
            DevelopCalendarSettingGetVo settingGetVo = DevelopCalendarSettingGetVo.builder().build();
            settingGetVo.setDataCalendarSettingId(f.getId());
            settingGetVo.setSolarCalendarTime(f.getSolarCalendarTime());
            List<String> modelCodeList = calendarSettingIdMap.get(f.getId());
            if (CollUtil.isNotEmpty(modelCodeList)) {
                List<HashMap<String, String>> modelCodeMapList = modelCodeList.stream().map(m -> {
                    HashMap<String, String> hashMap = new HashMap<>();
                    hashMap.put("modelCode", m);
                    return hashMap;
                }).toList();
                settingGetVo.setModelCodeList(modelCodeMapList);
            }
            settingGetVos.add(settingGetVo);
        });

        return settingGetVos;

    }

    /**
     * 按照条件-查询班组下面的日历-查询单个月
     * @param postVo
     * @return
     */
    @Override
    public boolean saveCalendarSettingDept(DevelopCalendarPostVo postVo) {

        if (StrUtil.isBlank(postVo.getDataCalendarSettingId()) || postVo.getSolarCalendarTime() == null){
            throw new ServiceException("日历设置主键为空");
        }

        List<DevelopCalendar> developCalendars = developCalendarBiz.queryList(DevelopCalendarQueryDto.builder().dataCalendarSettingId(postVo.getDataCalendarSettingId()).build());
        if (CollUtil.isNotEmpty(developCalendars)){
            boolean batchByIds = developCalendarBiz.removeBatchByIds(developCalendars);
            if (!batchByIds){
                throw new ServiceException("保存失败");
            }
        }

        if (CollUtil.isNotEmpty(postVo.getModelCodeList())){
            postVo.getModelCodeList().forEach(m -> {
                String modelCode = m.get("modelCode");
                developCalendarBiz.add(DevelopCalendarAddDto.builder().dataCalendarSettingId(postVo.getDataCalendarSettingId()).solarCalendarTime(postVo.getSolarCalendarTime()).modelId(modelCode).build());
            });
        }

        return true;
    }
}

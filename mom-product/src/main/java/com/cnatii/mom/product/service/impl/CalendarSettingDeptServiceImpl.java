package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataCalendarSettingClient;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.common.enums.product.WeekEnum;
import com.cnatii.mom.common.enums.product.WorkTimeEnum;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.product.biz.CalendarSettingDeptBiz;
import com.cnatii.mom.product.entity.CalendarSettingDept;
import com.cnatii.mom.product.mapper.CalendarSettingDeptMapper;
import com.cnatii.mom.product.service.CalendarSettingDeptService;
import com.cnatii.mom.product.vo.output.DataCalendarSettingGetVo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 班组部门-日历设置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-10
 */
@Service
public class CalendarSettingDeptServiceImpl implements CalendarSettingDeptService {

    private final CalendarSettingDeptBiz calendarSettingDeptBiz;

    @Resource
    private DataCalendarSettingClient calendarSettingClient;

    @Resource
    private AccountDeptClient accountDeptClient;

    @Autowired
    public CalendarSettingDeptServiceImpl(CalendarSettingDeptBiz calendarSettingDeptBiz) {
        this.calendarSettingDeptBiz = calendarSettingDeptBiz;
    }


    /**
     * 按照条件-查询班组下面的日历-查询整个月
     *
     * @param deptQueryDto
     * @return
     */
    @Override
    public List<DataCalendarSettingGetVo> queryDeptCalendarMonth(CalendarSettingDeptQueryDto deptQueryDto) {
        LocalDate localDate = checkQueryDto(deptQueryDto);
        //没有正常查询返回空即可
        if (localDate == null) {
            return null;
        }

        //查询日历设置数据
        CalendarSettingQueryDto settingQueryDto = CalendarSettingQueryDto.builder().build();
        settingQueryDto.setYearNum(deptQueryDto.getYearNum());
        settingQueryDto.setMonthNum(deptQueryDto.getMonthNum());
        settingQueryDto.setSolarCalendarTime(deptQueryDto.getSolarCalendarTime());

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
        CalendarSettingDeptQueryDto settingDeptQueryDto = CalendarSettingDeptQueryDto.builder().build();
        settingDeptQueryDto.setStartSolarCalendarTime(startSolarCalendarTime);
        settingDeptQueryDto.setEndSolarCalendarTime(endSolarCalendarTime);
        settingDeptQueryDto.setEqAccountDeptId(deptQueryDto.getAccountDeptId());

        Map<String, CalendarSettingDept> productCalendarSettingIdMap = new HashMap<>();
        List<CalendarSettingDept> calendarSettingDepts = calendarSettingDeptBiz.queryList(settingDeptQueryDto);
        if (CollUtil.isNotEmpty(calendarSettingDepts)) {
            productCalendarSettingIdMap = calendarSettingDepts.stream().collect(Collectors.toMap(CalendarSettingDept::getDataCalendarSettingId, Function.identity()));
        }

        List<DataCalendarSettingGetVo> settingGetVos = new ArrayList<>();
        Map<String, CalendarSettingDept> finalProductCalendarSettingIdMap = productCalendarSettingIdMap;
        calendarSettingViewDtos.forEach(f -> {
            DataCalendarSettingGetVo calendarSettingGetVo = CalendarSettingDeptMapper.INSTANCE.dataView2DataGetVo(f);
            calendarSettingGetVo.setDataCalendarSettingId(f.getId());

            CalendarSettingDept settingDept = finalProductCalendarSettingIdMap.get(f.getId());
            if (ObjectUtil.isNotEmpty(settingDept)) {
                calendarSettingGetVo.setWorkStatus(settingDept.getWorkStatus());
                calendarSettingGetVo.setAccountDeptId(settingDept.getAccountDeptId());
                calendarSettingGetVo.setCalendarSettingDeptId(settingDept.getId());
                calendarSettingGetVo.setWorkStartTime(settingDept.getWorkStartTime());
                calendarSettingGetVo.setWorkEndTime(settingDept.getWorkEndTime());
                calendarSettingGetVo.setTimeCode(WorkTimeEnum.getWorkTimeCodeByTime(settingDept.getWorkStartTime(), settingDept.getWorkEndTime()));
                calendarSettingGetVo.setWorkTime(WorkTimeEnum.getWorkTimeByTime(settingDept.getWorkStartTime(), settingDept.getWorkEndTime()));
            } else {
                // 默认这个时间段
                calendarSettingGetVo.setTimeCode(WorkTimeEnum.ELEVEN.getCode());
                calendarSettingGetVo.setWorkTime(WorkTimeEnum.ELEVEN.getWorkTime());
                calendarSettingGetVo.setWorkStartTime(WorkTimeEnum.ELEVEN.getStartTime());
                calendarSettingGetVo.setWorkEndTime(WorkTimeEnum.ELEVEN.getEndTime());
            }
            //字符串前端要求
            if (calendarSettingGetVo.getWorkStatus()) {
                calendarSettingGetVo.setWorkStatusStr(BooleanEnum.YES.getCode().toString());
            } else {
                calendarSettingGetVo.setWorkStatusStr(BooleanEnum.NO.getCode().toString());
            }

            settingGetVos.add(calendarSettingGetVo);
        });

        return settingGetVos;
    }

    /**
     * 根据传入的时间区间过滤当前班组上班日期
     *
     * @param deptQueryDto
     */
    @Override
    public List<LocalDate> filterDeptCalendar(CalendarSettingDeptQueryDto deptQueryDto) {
        CalendarSettingQueryDto settingQueryDto = getCalendarSettingQueryDto(deptQueryDto);
        List<CalendarSettingViewDto> settingViewDtos = calendarSettingClient.queryList(settingQueryDto);
        if (CollUtil.isEmpty(settingViewDtos)) {
            throw new ServiceException("所选区间在日历设置中未设置");
        }

        List<String> calendarSettingIdList = settingViewDtos.stream().map(CalendarSettingViewDto::getId).toList();

        //只查上班数据
        deptQueryDto.setDataCalendarSettingIdList(calendarSettingIdList);
        deptQueryDto.setWorkStatus(Boolean.FALSE);
        List<CalendarSettingDept> calendarSettingDepts = calendarSettingDeptBiz.queryList(deptQueryDto);

        Map<String, CalendarSettingDept> calendarSettingDeptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(calendarSettingDepts)) {
            calendarSettingDeptMap = calendarSettingDepts.stream().collect(Collectors.toMap(CalendarSettingDept::getDataCalendarSettingId, Function.identity(),(k1,k2)->k2));
        }

        List<LocalDate> workArrayList = new ArrayList<>();
        //循环处理需要返回的日期数据
        for (CalendarSettingViewDto settingViewDto : settingViewDtos) {
            CalendarSettingDept calendarSettingDept = calendarSettingDeptMap.get(settingViewDto.getId());
            if (ObjectUtil.isNotEmpty(calendarSettingDept)) {
                //上班状态
                if (!calendarSettingDept.getWorkStatus()) {
                    workArrayList.add(settingViewDto.getSolarCalendarTime());
                }
            } else if (!settingViewDto.getWorkStatus()) {
                workArrayList.add(settingViewDto.getSolarCalendarTime());
            }
        }

        return workArrayList;
    }


    private CalendarSettingQueryDto getCalendarSettingQueryDto(CalendarSettingDeptQueryDto deptQueryDto) {
        //校验
        List<LocalDate> deptWorkDateInterval = deptQueryDto.getDeptWorkDateInterval();
        if (StrUtil.isBlank(deptQueryDto.getAccountDeptId()) && CollUtil.isEmpty(deptQueryDto.getAccountDeptIdList())) {
            throw new ServiceException("班组传入为空");
        }
        if (CollUtil.isEmpty(deptWorkDateInterval) || deptWorkDateInterval.size() != 2) {
            throw new ServiceException("查询部门上班时间区间有误");
        }

        //开始时间
        LocalDate startLocalDate = deptWorkDateInterval.get(0);
        //结束时间
        LocalDate endLocalDate = deptWorkDateInterval.get(1);
        //当前时间
//        LocalDate now = LocalDate.now();

        //当前时间比计划开始时间大
//        if (now.compareTo(startLocalDate) > 0){
//            throw new ServiceException("当前时间为"+now+"比计划开始时间大");
//        }
        //区间时间差值 暂定30天
        int diffDays = Period.between(startLocalDate, endLocalDate).getDays();
        if (diffDays > 35) {
            throw new ServiceException("时间区间大于35天");
        }


        CalendarSettingQueryDto settingQueryDto = CalendarSettingQueryDto.builder().build();
        settingQueryDto.setStartSolarCalendarTime(startLocalDate);
        settingQueryDto.setEndSolarCalendarTime(endLocalDate);
        settingQueryDto.setSortColumn("+solarCalendarTime");
        return settingQueryDto;
    }


    private LocalDate checkQueryDto(CalendarSettingDeptQueryDto deptQueryDto) {
        LocalDate localDate = LocalDate.now();

        if (StrUtil.isBlank(deptQueryDto.getAccountDeptId())) {
            throw new ServiceException("班组传入为空");
        }

        //查询条件校验
        if (deptQueryDto.getSolarCalendarTime() != null) {
            //按照日期查询一个月的数据
            localDate = deptQueryDto.getSolarCalendarTime();
            deptQueryDto.setYearNum(localDate.getYear());
        } else if (deptQueryDto.getYearNum() != null && deptQueryDto.getMonthNum() != null) {
            //校验年份是否合理
            int nowYear = localDate.getYear();
            //差异年份
            int diffYear = deptQueryDto.getYearNum() - nowYear;
            //查询未来数据判断校验
            if (deptQueryDto.getYearNum() > nowYear) {
                //大于未来一年的直接不处理数据
                if (diffYear > 1) {
                    return null;
                }
            }
            localDate = LocalDate.of(deptQueryDto.getYearNum(), deptQueryDto.getMonthNum(), 1);
        } else {
            throw new ServiceException("查询日历条件(今日 或者 (年和月) 条件不能同时没有");
        }

        //校验查询日期作为一个合理范围 2023-1-1
        if (localDate.compareTo(LocalDate.of(2023, 1, 1)) < 0) {
            return null;
        }
        return localDate;
    }

}

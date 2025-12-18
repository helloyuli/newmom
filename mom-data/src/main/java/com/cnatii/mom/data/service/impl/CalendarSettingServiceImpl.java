package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.ChineseDate;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.CalendarSettingAddDto;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.enums.product.WeekEnum;
import com.cnatii.mom.data.biz.CalendarSettingBiz;
import com.cnatii.mom.data.entity.CalendarSetting;
import com.cnatii.mom.data.service.CalendarSettingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * <p>
 * 日历设置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-09
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class CalendarSettingServiceImpl implements CalendarSettingService {

    private final CalendarSettingBiz biz;

    public CalendarSettingServiceImpl(CalendarSettingBiz biz) {
        this.biz = biz;
    }


    /**
     * 按照条件初始化日期数据
     * @param initDateStr
     * @return
     */
    @Override
    public Boolean initCalendarSetting(String initDateStr) {
        //默认当前数据 (默认新增当前时候的往后一年)
        LocalDate localDate = LocalDate.now().plusYears(1);

        if (StrUtil.isNotBlank(initDateStr)){
            localDate = LocalDate.parse(initDateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }

        //查询是否有数据，有则不用处理了
        long count = biz.count(CalendarSettingQueryDto.builder().yearNum(localDate.getYear() +1).build());
        if (count > 0){
            //有数据返回即可
            return true;
        }

        //获取本年第一天
        LocalDate firstDayOfYearDate = localDate.with(TemporalAdjusters.firstDayOfYear());
        int dateYear = firstDayOfYearDate.getYear();
        int dateMonth = firstDayOfYearDate.getMonthValue();
        int dateDay = firstDayOfYearDate.getDayOfMonth();

        //默认是当前日期
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR,dateYear);
        calendar.set(Calendar.MONTH,dateMonth-1);
        calendar.set(Calendar.DAY_OF_MONTH,dateDay);

        List<CalendarSettingAddDto> settingAddDtos = new ArrayList<>();
        //十二个月 (其实这里是默认初始化一整年的)
        int initNum = Calendar.DECEMBER + 1 - calendar.get(Calendar.MONTH);

        for (int i = 0; i < initNum; i++) {

            //当前月份最大的日期
            int actualMaximum = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
            //当前月份
            int month = calendar.get(Calendar.MONTH) + 1;

            for (int i1 = 1; i1 < actualMaximum + 1; i1++) {
                calendar.set(Calendar.DAY_OF_MONTH,i1);

                //当前月的第一天
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);

                LocalDate solarCalendarTime = LocalDate.of(dateYear, month, dayOfMonth);
                ChineseDate chineseDate =new ChineseDate(solarCalendarTime);

                CalendarSettingAddDto settingAddDto = CalendarSettingAddDto.builder().build();
                //阳历日期
                settingAddDto.setSolarCalendarTime(solarCalendarTime);
                //阳历年份 数字 如 2024
                settingAddDto.setYearNum(solarCalendarTime.getYear());
                //阳历月份 数字 如 1
                settingAddDto.setMonthNum(solarCalendarTime.getMonthValue());
                //阳历日 数字 如 1
                settingAddDto.setDayNum(solarCalendarTime.getDayOfMonth());
                //工作上班状态(0-上班 1-假期  默认0)
                DayOfWeek dayOfWeek = solarCalendarTime.getDayOfWeek();
                if (dayOfWeek.getValue() == WeekEnum.SUNDAY.getCode()){
                    settingAddDto.setWorkStatus(Boolean.TRUE);
                }else {
                    settingAddDto.setWorkStatus(Boolean.FALSE);
                }
                //农历年份 数字 如 2024
                settingAddDto.setChineseYearNum(chineseDate.getChineseYear());
                //农历月份 数字 如 1
                settingAddDto.setChineseMonthNum(chineseDate.getMonth());
                //农历日 数字 如 1
                settingAddDto.setChineseDayNum(chineseDate.getDay());
                //是否闰月(0-否 1-是  默认0)
                settingAddDto.setLeapMonthStatus(chineseDate.isLeapMonth());
                //农历月份（中文，例如二月，十二月，或者润一月）
                settingAddDto.setChineseMonth(chineseDate.getChineseMonth());
                //农历月称呼（中文，例如二月，腊月，或者润正月）
                settingAddDto.setChineseMonthName(chineseDate.getChineseMonthName());
                //农历日 如:初一
                settingAddDto.setChineseDayName(chineseDate.getChineseDay());
                //标准的日期格式来表示农历日期
                settingAddDto.setChineseCalendar(chineseDate.toStringNormal());
                //节气
                settingAddDto.setTerm(chineseDate.getTerm());


                settingAddDtos.add(settingAddDto);
            }

            //每次月份之后重置
            calendar.set(Calendar.YEAR,dateYear);
            calendar.set(Calendar.MONTH,i+1);
            calendar.set(Calendar.DAY_OF_MONTH,dateDay);
        }

        return biz.batchAdd(settingAddDtos);
    }

    /**
     * 按照条件查询日历设置
     * @param queryDto
     */
    @Override
    public List<CalendarSetting> queryCalendarMonth(CalendarSettingQueryDto queryDto) {

        //校验初始化数据
        LocalDate localDate = checkInitQuery(queryDto);
        if (localDate == null){
            return null;
        }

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

        //查询条件
        CalendarSettingQueryDto settingQueryDto = CalendarSettingQueryDto.builder().build();
        settingQueryDto.setStartSolarCalendarTime(startSolarCalendarTime);
        settingQueryDto.setEndSolarCalendarTime(endSolarCalendarTime);
        //按照阳历时间正序排序
        settingQueryDto.setSortColumn("+solarCalendarTime");

        List<CalendarSetting> calendarSettingList = biz.queryList(settingQueryDto);
        if (CollUtil.isEmpty(calendarSettingList)){
            return null;
        }
        
        return calendarSettingList;
    }

    /**
     * 校验初始化数据
     * @param queryDto
     * @return
     */
    private LocalDate checkInitQuery(CalendarSettingQueryDto queryDto) {
//        LocalDate localDate = LocalDate.now().with(TemporalAdjusters.firstDayOfYear());
        LocalDate localDate = LocalDate.now();
        //校验历史机制
        int monthValue = localDate.getMonthValue();
        //大于 6 月 (下半年开始同步明年的数据)
        if (monthValue > 6){
            //同步明年的数据
            long count = biz.count(CalendarSettingQueryDto.builder().yearNum(localDate.getYear() +1).build());
            //没数据，开始初始化同步
            if (count <= 0 ){
                //初始化 未来一年数据
                this.initCalendarSetting(localDate.plusYears(1).toString());
            }
        }



        //查询条件校验
        if (queryDto.getSolarCalendarTime() != null){
           //按照日期查询一个月的数据
            localDate = queryDto.getSolarCalendarTime();
            queryDto.setYearNum(localDate.getYear());
        }else if (queryDto.getYearNum() != null && queryDto.getMonthNum() != null){
            //校验年份是否合理
            int nowYear = localDate.getYear();
            //差异年份
            int diffYear = queryDto.getYearNum() - nowYear;

            //查询未来数据判断校验
            if (queryDto.getYearNum() > nowYear){
                //多校验几次，防止定时任务未跑
                if (diffYear > 1){
                    return null;
//                    throw new ServiceException("只能查询处理大于当前时间年份的一年数据!");
                }
            }
            localDate = LocalDate.of(queryDto.getYearNum(), queryDto.getMonthNum(),1);
        }else {
            throw new ServiceException("查询日历条件(今日 或者 (年和月) 条件不能同时没有");
        }


        //校验查询日期作为一个合理范围 2023-1-1(只处理23年之后的数据，后面就不处理了)
        if (localDate.compareTo(LocalDate.of(2023,1,1)) < 0){
            return null;
//            throw new ServiceException("只能大于或者等于2023年的数据");
        }
        //只处理上下一年的数据，其他的不做处理
        if (localDate.getYear() - LocalDate.now().getYear() >= 2){
            return null;
        }



        //如果有人查就把数据初始化一下
        long count = biz.count(CalendarSettingQueryDto.builder().yearNum(queryDto.getYearNum()).build());
        //没数据，开始初始化同步
        if (count <= 0 ){
            //初始化往年数据
            this.initCalendarSetting((queryDto.getYearNum()) +"-01-01");
        }




        return localDate;
    }
}

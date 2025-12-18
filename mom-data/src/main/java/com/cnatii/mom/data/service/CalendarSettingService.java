package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.CalendarSettingAddDto;
import com.cnatii.mom.common.data.dto.modify.CalendarSettingModifyDto;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.data.entity.CalendarSetting;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 日历设置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-09
 */
public interface CalendarSettingService {

    /**
     * 初始化日期
     * @return
     */
    Boolean initCalendarSetting(String initDateStr);

    /**
     * 按照条件查询日期设置
     * @param queryDto
     */
    List<CalendarSetting> queryCalendarMonth(CalendarSettingQueryDto queryDto);
}

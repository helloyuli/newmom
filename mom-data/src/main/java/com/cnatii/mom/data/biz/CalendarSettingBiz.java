package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.CalendarSetting;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.CalendarSettingAddDto;
import com.cnatii.mom.common.data.dto.modify.CalendarSettingModifyDto;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 日历设置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-09
 */
public interface CalendarSettingBiz extends IService<CalendarSetting> {

    /**
     * 新增日历设置表信息
     *
     * @param addCalendarSettingDto 新增日历设置表信息
     * @return 新增日历设置表信息
     */
    Boolean add(CalendarSettingAddDto addCalendarSettingDto);


    /**
     * 批量新增日历设置表信息
     *
     * @param addCalendarSettingDtoList 批量新增日历设置表信息
     * @return 批量新增日历设置表信息
     */
    Boolean batchAdd(List<CalendarSettingAddDto> addCalendarSettingDtoList);


    /**
     * 更新日历设置表信息
     *
     * @param modifyCalendarSettingDto 更新日历设置表信息
     * @return 更新日历设置表信息
     */
    Boolean update(CalendarSettingModifyDto modifyCalendarSettingDto);


    /**
     * 删除日历设置表信息
     *
     * @param id 日历设置表Id
     * @return 删除日历设置表信息
     */
    Boolean delete(String id);


    /**
     * 根据日历设置表ID查询日历设置表信息
     *
     * @param id 日历设置表ID
     * @return 根据日历设置表ID查询日历设置表信息
     */
    CalendarSetting queryById(String id);


    /**
     * 根据条件查询日历设置表 信息
     *
     * @param queryCalendarSettingDto 查询日历设置表dto
     * @return 日历设置表 信息
     */
    CalendarSetting queryByModel(CalendarSettingQueryDto queryCalendarSettingDto);


    /**
     * 查询日历设置表列表（不分页）
     *
     * @param queryCalendarSettingDto 查询日历设置表dto
     * @return 日历设置表列表
     */
    List<CalendarSetting> queryList(CalendarSettingQueryDto queryCalendarSettingDto);


    /**
     * 分页查询日历设置表列表
     *
     * @param queryCalendarSettingDto 查询日历设置表dto
     * @return 日历设置表列表
     */
    PageInfo<CalendarSettingViewDto> queryCalendarSettingPage(CalendarSettingQueryDto queryCalendarSettingDto);

    /**
     * 根据条件统计数量
     * @param queryDto
     * @return
     */
    Long count(CalendarSettingQueryDto queryDto);

}

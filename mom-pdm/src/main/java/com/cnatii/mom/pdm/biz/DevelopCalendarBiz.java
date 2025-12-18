package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.DevelopCalendar;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.DevelopCalendarAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopCalendarModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopCalendarQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopCalendarViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 开发日历 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
public interface DevelopCalendarBiz extends IService<DevelopCalendar> {

    /**
     * 新增开发日历信息
     *
     * @param addDevelopCalendarDto 新增开发日历信息
     * @return 新增开发日历信息
     */
    Boolean add(DevelopCalendarAddDto addDevelopCalendarDto);


    /**
     * 批量新增开发日历信息
     *
     * @param addDevelopCalendarDtoList 批量新增开发日历信息
     * @return 批量新增开发日历信息
     */
    Boolean batchAdd(List<DevelopCalendarAddDto> addDevelopCalendarDtoList);


    /**
     * 更新开发日历信息
     *
     * @param modifyDevelopCalendarDto 更新开发日历信息
     * @return 更新开发日历信息
     */
    Boolean update(DevelopCalendarModifyDto modifyDevelopCalendarDto);


    /**
     * 删除开发日历信息
     *
     * @param id 开发日历Id
     * @return 删除开发日历信息
     */
    Boolean delete(String id);


    /**
     * 根据开发日历ID查询开发日历信息
     *
     * @param id 开发日历ID
     * @return 根据开发日历ID查询开发日历信息
     */
    DevelopCalendar queryById(String id);


    /**
     * 根据条件查询开发日历 信息
     *
     * @param queryDevelopCalendarDto 查询开发日历dto
     * @return 开发日历 信息
     */
    DevelopCalendar queryByModel(DevelopCalendarQueryDto queryDevelopCalendarDto);


    /**
     * 查询开发日历列表（不分页）
     *
     * @param queryDevelopCalendarDto 查询开发日历dto
     * @return 开发日历列表
     */
    List<DevelopCalendar> queryList(DevelopCalendarQueryDto queryDevelopCalendarDto);


    /**
     * 分页查询开发日历列表
     *
     * @param queryDevelopCalendarDto 查询开发日历dto
     * @return 开发日历列表
     */
    PageInfo<DevelopCalendarViewDto> queryDevelopCalendarPage(DevelopCalendarQueryDto queryDevelopCalendarDto);

}

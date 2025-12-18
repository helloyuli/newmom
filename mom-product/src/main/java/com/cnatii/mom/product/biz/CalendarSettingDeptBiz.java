package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.CalendarSettingDept;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.CalendarSettingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.CalendarSettingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 班组部门-日历设置表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-10
 */
public interface CalendarSettingDeptBiz extends IService<CalendarSettingDept> {

    /**
     * 新增班组部门-日历设置表信息
     *
     * @param addCalendarSettingDeptDto 新增班组部门-日历设置表信息
     * @return 新增班组部门-日历设置表信息
     */
    Boolean add(CalendarSettingDeptAddDto addCalendarSettingDeptDto);


    /**
     * 批量新增班组部门-日历设置表信息
     *
     * @param addCalendarSettingDeptDtoList 批量新增班组部门-日历设置表信息
     * @return 批量新增班组部门-日历设置表信息
     */
    Boolean batchAdd(List<CalendarSettingDeptAddDto> addCalendarSettingDeptDtoList);


    /**
     * 更新班组部门-日历设置表信息
     *
     * @param modifyCalendarSettingDeptDto 更新班组部门-日历设置表信息
     * @return 更新班组部门-日历设置表信息
     */
    Boolean update(CalendarSettingDeptModifyDto modifyCalendarSettingDeptDto);


    /**
     * 删除班组部门-日历设置表信息
     *
     * @param id 班组部门-日历设置表Id
     * @return 删除班组部门-日历设置表信息
     */
    Boolean delete(String id);


    /**
     * 根据班组部门-日历设置表ID查询班组部门-日历设置表信息
     *
     * @param id 班组部门-日历设置表ID
     * @return 根据班组部门-日历设置表ID查询班组部门-日历设置表信息
     */
    CalendarSettingDept queryById(String id);


    /**
     * 根据条件查询班组部门-日历设置表 信息
     *
     * @param queryCalendarSettingDeptDto 查询班组部门-日历设置表dto
     * @return 班组部门-日历设置表 信息
     */
    CalendarSettingDept queryByModel(CalendarSettingDeptQueryDto queryCalendarSettingDeptDto);


    /**
     * 查询班组部门-日历设置表列表（不分页）
     *
     * @param queryCalendarSettingDeptDto 查询班组部门-日历设置表dto
     * @return 班组部门-日历设置表列表
     */
    List<CalendarSettingDept> queryList(CalendarSettingDeptQueryDto queryCalendarSettingDeptDto);


    /**
     * 分页查询班组部门-日历设置表列表
     *
     * @param queryCalendarSettingDeptDto 查询班组部门-日历设置表dto
     * @return 班组部门-日历设置表列表
     */
    PageInfo<CalendarSettingDeptViewDto> queryCalendarSettingDeptPage(CalendarSettingDeptQueryDto queryCalendarSettingDeptDto);

}

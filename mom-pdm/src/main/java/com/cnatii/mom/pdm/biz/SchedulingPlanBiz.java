package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SchedulingPlan;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SchedulingPlanQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 排产计划主表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
public interface SchedulingPlanBiz extends IService<SchedulingPlan> {

    /**
     * 新增排产计划主表信息
     *
     * @param addSchedulingPlanDto 新增排产计划主表信息
     * @return 新增排产计划主表信息
     */
    String add(SchedulingPlanAddDto addSchedulingPlanDto);


    /**
     * 批量新增排产计划主表信息
     *
     * @param addSchedulingPlanDtoList 批量新增排产计划主表信息
     * @return 批量新增排产计划主表信息
     */
    Boolean batchAdd(List<SchedulingPlanAddDto> addSchedulingPlanDtoList);


    /**
     * 更新排产计划主表信息
     *
     * @param modifySchedulingPlanDto 更新排产计划主表信息
     * @return 更新排产计划主表信息
     */
    Boolean update(SchedulingPlanModifyDto modifySchedulingPlanDto);


    /**
     * 删除排产计划主表信息
     *
     * @param id 排产计划主表Id
     * @return 删除排产计划主表信息
     */
    Boolean delete(String id);


    /**
     * 根据排产计划主表ID查询排产计划主表信息
     *
     * @param id 排产计划主表ID
     * @return 根据排产计划主表ID查询排产计划主表信息
     */
    SchedulingPlan queryById(String id);


    /**
     * 根据条件查询排产计划主表 信息
     *
     * @param querySchedulingPlanDto 查询排产计划主表dto
     * @return 排产计划主表 信息
     */
    SchedulingPlan queryByModel(SchedulingPlanQueryDto querySchedulingPlanDto);


    /**
     * 查询排产计划主表列表（不分页）
     *
     * @param querySchedulingPlanDto 查询排产计划主表dto
     * @return 排产计划主表列表
     */
    List<SchedulingPlan> queryList(SchedulingPlanQueryDto querySchedulingPlanDto);


    /**
     * 分页查询排产计划主表列表
     *
     * @param querySchedulingPlanDto 查询排产计划主表dto
     * @return 排产计划主表列表
     */
    PageInfo<SchedulingPlanViewDto> querySchedulingPlanPage(SchedulingPlanQueryDto querySchedulingPlanDto);

}

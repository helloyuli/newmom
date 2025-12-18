package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlan;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前计划 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
public interface PrePlanBiz extends IService<PrePlan> {

    /**
     * 新增产前计划信息
     *
     * @param addPrePlanDto 新增产前计划信息
     * @return 新增产前计划信息
     */
    Boolean add(PrePlanAddDto addPrePlanDto);


    /**
     * 批量新增产前计划信息
     *
     * @param addPrePlanDtoList 批量新增产前计划信息
     * @return 批量新增产前计划信息
     */
    Boolean batchAdd(List<PrePlanAddDto> addPrePlanDtoList);


    /**
     * 更新产前计划信息
     *
     * @param modifyPrePlanDto 更新产前计划信息
     * @return 更新产前计划信息
     */
    Boolean update(PrePlanModifyDto modifyPrePlanDto);


    /**
     * 删除产前计划信息
     *
     * @param id 产前计划Id
     * @return 删除产前计划信息
     */
    Boolean delete(String id);


    /**
     * 根据产前计划ID查询产前计划信息
     *
     * @param id 产前计划ID
     * @return 根据产前计划ID查询产前计划信息
     */
    PrePlan queryById(String id);


    /**
     * 根据条件查询产前计划 信息
     *
     * @param queryPrePlanDto 查询产前计划dto
     * @return 产前计划 信息
     */
    PrePlan queryByModel(PrePlanQueryDto queryPrePlanDto);


    /**
     * 查询产前计划列表（不分页）
     *
     * @param queryPrePlanDto 查询产前计划dto
     * @return 产前计划列表
     */
    List<PrePlan> queryList(PrePlanQueryDto queryPrePlanDto);


    /**
     * 分页查询产前计划列表
     *
     * @param queryPrePlanDto 查询产前计划dto
     * @return 产前计划列表
     */
    PageInfo<PrePlanViewDto> queryPrePlanPage(PrePlanQueryDto queryPrePlanDto);

}

package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanViewDto;
import com.cnatii.mom.product.entity.BiweeklyPlan;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 双周计划表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
public interface BiweeklyPlanBiz extends IService<BiweeklyPlan> {

    /**
     * 新增双周计划表信息
     *
     * @param addBiweeklyPlanDto 新增双周计划表信息
     * @return 新增双周计划表信息
     */
    Boolean add(BiweeklyPlanAddDto addBiweeklyPlanDto);


    /**
     * 批量新增双周计划表信息
     *
     * @param addBiweeklyPlanDtoList 批量新增双周计划表信息
     * @return 批量新增双周计划表信息
     */
    Boolean batchAdd(List<BiweeklyPlanAddDto> addBiweeklyPlanDtoList);


    /**
     * 更新双周计划表信息
     *
     * @param modifyBiweeklyPlanDto 更新双周计划表信息
     * @return 更新双周计划表信息
     */
    Boolean update(BiweeklyPlanModifyDto modifyBiweeklyPlanDto);


    /**
     * 删除双周计划表信息
     *
     * @param id 双周计划表Id
     * @return 删除双周计划表信息
     */
    Boolean delete(String id);


    /**
     * 根据双周计划表ID查询双周计划表信息
     *
     * @param id 双周计划表ID
     * @return 根据双周计划表ID查询双周计划表信息
     */
    BiweeklyPlan queryById(String id);


    /**
     * 根据条件查询双周计划表 信息
     *
     * @param queryBiweeklyPlanDto 查询双周计划表dto
     * @return 双周计划表 信息
     */
    BiweeklyPlan queryByModel(BiweeklyPlanQueryDto queryBiweeklyPlanDto);


    /**
     * 查询双周计划表列表（不分页）
     *
     * @param queryBiweeklyPlanDto 查询双周计划表dto
     * @return 双周计划表列表
     */
    List<BiweeklyPlan> queryList(BiweeklyPlanQueryDto queryBiweeklyPlanDto);


    /**
     * 分页查询双周计划表列表
     *
     * @param queryBiweeklyPlanDto 查询双周计划表dto
     * @return 双周计划表列表
     */
    PageInfo<BiweeklyPlanViewDto> queryBiweeklyPlanPage(BiweeklyPlanQueryDto queryBiweeklyPlanDto);

    PageInfo<BiweeklyPlan> queryBiweeklyPlanEntityPage(BiweeklyPlanQueryDto planQueryDto);
}

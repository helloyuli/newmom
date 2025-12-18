package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.BiweeklyPlanDate;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanDateModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanDateQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanDateViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 双周计划日期关联表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-17
 */
public interface BiweeklyPlanDateBiz extends IService<BiweeklyPlanDate> {

    /**
     * 新增双周计划日期关联表信息
     *
     * @param addBiweeklyPlanDateDto 新增双周计划日期关联表信息
     * @return 新增双周计划日期关联表信息
     */
    String add(BiweeklyPlanDateAddDto addBiweeklyPlanDateDto);


    /**
     * 批量新增双周计划日期关联表信息
     *
     * @param addBiweeklyPlanDateDtoList 批量新增双周计划日期关联表信息
     * @return 批量新增双周计划日期关联表信息
     */
    Boolean batchAdd(List<BiweeklyPlanDateAddDto> addBiweeklyPlanDateDtoList);


    /**
     * 更新双周计划日期关联表信息
     *
     * @param modifyBiweeklyPlanDateDto 更新双周计划日期关联表信息
     * @return 更新双周计划日期关联表信息
     */
    Boolean update(BiweeklyPlanDateModifyDto modifyBiweeklyPlanDateDto);


    /**
     * 删除双周计划日期关联表信息
     *
     * @param id 双周计划日期关联表Id
     * @return 删除双周计划日期关联表信息
     */
    Boolean delete(String id);


    /**
     * 根据双周计划日期关联表ID查询双周计划日期关联表信息
     *
     * @param id 双周计划日期关联表ID
     * @return 根据双周计划日期关联表ID查询双周计划日期关联表信息
     */
    BiweeklyPlanDate queryById(String id);


    /**
     * 根据条件查询双周计划日期关联表 信息
     *
     * @param queryBiweeklyPlanDateDto 查询双周计划日期关联表dto
     * @return 双周计划日期关联表 信息
     */
    BiweeklyPlanDate queryByModel(BiweeklyPlanDateQueryDto queryBiweeklyPlanDateDto);


    /**
     * 查询双周计划日期关联表列表（不分页）
     *
     * @param queryBiweeklyPlanDateDto 查询双周计划日期关联表dto
     * @return 双周计划日期关联表列表
     */
    List<BiweeklyPlanDate> queryList(BiweeklyPlanDateQueryDto queryBiweeklyPlanDateDto);


    /**
     * 分页查询双周计划日期关联表列表
     *
     * @param queryBiweeklyPlanDateDto 查询双周计划日期关联表dto
     * @return 双周计划日期关联表列表
     */
    PageInfo<BiweeklyPlanDateViewDto> queryBiweeklyPlanDatePage(BiweeklyPlanDateQueryDto queryBiweeklyPlanDateDto);

}

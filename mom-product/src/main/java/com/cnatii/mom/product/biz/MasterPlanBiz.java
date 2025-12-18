package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.product.dto.view.MasterPlanItemViewDto;
import com.cnatii.mom.product.entity.MasterPlan;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.MasterPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanViewDto;
import com.cnatii.mom.product.entity.MasterPlanItem;
import com.cnatii.mom.product.vo.output.MasterPlanIAllocationVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
public interface MasterPlanBiz extends IService<MasterPlan> {

    /**
     * 新增主计划表信息
     *
     * @param addMasterPlanDto 新增主计划表信息
     * @return 新增主计划表信息
     */
    Boolean add(MasterPlanAddDto addMasterPlanDto);


    /**
     * 批量新增主计划表信息
     *
     * @param addMasterPlanDtoList 批量新增主计划表信息
     * @return 批量新增主计划表信息
     */
    Boolean batchAdd(List<MasterPlanAddDto> addMasterPlanDtoList);


    /**
     * 更新主计划表信息
     *
     * @param modifyMasterPlanDto 更新主计划表信息
     * @return 更新主计划表信息
     */
    Boolean update(MasterPlanModifyDto modifyMasterPlanDto);


    /**
     * 删除主计划表信息
     *
     * @param id 主计划表Id
     * @return 删除主计划表信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划表ID查询主计划表信息
     *
     * @param id 主计划表ID
     * @return 根据主计划表ID查询主计划表信息
     */
    MasterPlan queryById(String id);


    /**
     * 根据条件查询主计划表 信息
     *
     * @param queryMasterPlanDto 查询主计划表dto
     * @return 主计划表 信息
     */
    MasterPlan queryByModel(MasterPlanQueryDto queryMasterPlanDto);


    /**
     * 查询主计划表列表（不分页）
     *
     * @param queryMasterPlanDto 查询主计划表dto
     * @return 主计划表列表
     */
    List<MasterPlan> queryList(MasterPlanQueryDto queryMasterPlanDto);


    /**
     * 分页查询主计划表列表
     *
     * @param queryMasterPlanDto 查询主计划表dto
     * @return 主计划表列表
     */
    PageInfo<MasterPlanViewDto> queryMasterPlanPage(MasterPlanQueryDto queryMasterPlanDto);

    List<MasterPlanIAllocationVo> queryAllocationData(MasterPlanQueryDto masterPlanQueryDto);

    List<MasterPlan> queryByWrapper(QueryWrapper<MasterPlan> planQueryWrapper);
}

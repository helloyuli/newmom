package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.product.dto.add.MasterPlanQuarterSizeAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterSizeModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterSizeQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterSizeViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarterSize;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划-季度计划尺码 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
public interface MasterPlanQuarterSizeBiz extends IService<MasterPlanQuarterSize> {

    /**
     * 新增主计划-季度计划尺码信息
     *
     * @param addMasterPlanQuarterSizeDto 新增主计划-季度计划尺码信息
     * @return 新增主计划-季度计划尺码信息
     */
    Boolean add(MasterPlanQuarterSizeAddDto addMasterPlanQuarterSizeDto);


    /**
     * 批量新增主计划-季度计划尺码信息
     *
     * @param addMasterPlanQuarterSizeDtoList 批量新增主计划-季度计划尺码信息
     * @return 批量新增主计划-季度计划尺码信息
     */
    Boolean batchAdd(List<MasterPlanQuarterSizeAddDto> addMasterPlanQuarterSizeDtoList);


    /**
     * 更新主计划-季度计划尺码信息
     *
     * @param modifyMasterPlanQuarterSizeDto 更新主计划-季度计划尺码信息
     * @return 更新主计划-季度计划尺码信息
     */
    Boolean update(MasterPlanQuarterSizeModifyDto modifyMasterPlanQuarterSizeDto);


    /**
     * 删除主计划-季度计划尺码信息
     *
     * @param id 主计划-季度计划尺码Id
     * @return 删除主计划-季度计划尺码信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划-季度计划尺码ID查询主计划-季度计划尺码信息
     *
     * @param id 主计划-季度计划尺码ID
     * @return 根据主计划-季度计划尺码ID查询主计划-季度计划尺码信息
     */
    MasterPlanQuarterSize queryById(String id);


    /**
     * 根据条件查询主计划-季度计划尺码 信息
     *
     * @param queryMasterPlanQuarterSizeDto 查询主计划-季度计划尺码dto
     * @return 主计划-季度计划尺码 信息
     */
    MasterPlanQuarterSize queryByModel(MasterPlanQuarterSizeQueryDto queryMasterPlanQuarterSizeDto);


    /**
     * 查询主计划-季度计划尺码列表（不分页）
     *
     * @param queryMasterPlanQuarterSizeDto 查询主计划-季度计划尺码dto
     * @return 主计划-季度计划尺码列表
     */
    List<MasterPlanQuarterSize> queryList(MasterPlanQuarterSizeQueryDto queryMasterPlanQuarterSizeDto);


    /**
     * 分页查询主计划-季度计划尺码列表
     *
     * @param queryMasterPlanQuarterSizeDto 查询主计划-季度计划尺码dto
     * @return 主计划-季度计划尺码列表
     */
    PageInfo<MasterPlanQuarterSizeViewDto> queryMasterPlanQuarterSizePage(MasterPlanQuarterSizeQueryDto queryMasterPlanQuarterSizeDto);

}

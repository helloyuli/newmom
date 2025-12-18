package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.product.dto.add.MasterPlanQuarterSizeDetailAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterSizeDetailModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterSizeDetailQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterSizeDetailViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarterSizeDetail;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划-季度计划尺码明细 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
public interface MasterPlanQuarterSizeDetailBiz extends IService<MasterPlanQuarterSizeDetail> {

    /**
     * 新增主计划-季度计划尺码明细信息
     *
     * @param addMasterPlanQuarterSizeDetailDto 新增主计划-季度计划尺码明细信息
     * @return 新增主计划-季度计划尺码明细信息
     */
    Boolean add(MasterPlanQuarterSizeDetailAddDto addMasterPlanQuarterSizeDetailDto);


    /**
     * 批量新增主计划-季度计划尺码明细信息
     *
     * @param addMasterPlanQuarterSizeDetailDtoList 批量新增主计划-季度计划尺码明细信息
     * @return 批量新增主计划-季度计划尺码明细信息
     */
    Boolean batchAdd(List<MasterPlanQuarterSizeDetailAddDto> addMasterPlanQuarterSizeDetailDtoList);


    /**
     * 更新主计划-季度计划尺码明细信息
     *
     * @param modifyMasterPlanQuarterSizeDetailDto 更新主计划-季度计划尺码明细信息
     * @return 更新主计划-季度计划尺码明细信息
     */
    Boolean update(MasterPlanQuarterSizeDetailModifyDto modifyMasterPlanQuarterSizeDetailDto);


    /**
     * 删除主计划-季度计划尺码明细信息
     *
     * @param id 主计划-季度计划尺码明细Id
     * @return 删除主计划-季度计划尺码明细信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划-季度计划尺码明细ID查询主计划-季度计划尺码明细信息
     *
     * @param id 主计划-季度计划尺码明细ID
     * @return 根据主计划-季度计划尺码明细ID查询主计划-季度计划尺码明细信息
     */
    MasterPlanQuarterSizeDetail queryById(String id);


    /**
     * 根据条件查询主计划-季度计划尺码明细 信息
     *
     * @param queryMasterPlanQuarterSizeDetailDto 查询主计划-季度计划尺码明细dto
     * @return 主计划-季度计划尺码明细 信息
     */
    MasterPlanQuarterSizeDetail queryByModel(MasterPlanQuarterSizeDetailQueryDto queryMasterPlanQuarterSizeDetailDto);


    /**
     * 查询主计划-季度计划尺码明细列表（不分页）
     *
     * @param queryMasterPlanQuarterSizeDetailDto 查询主计划-季度计划尺码明细dto
     * @return 主计划-季度计划尺码明细列表
     */
    List<MasterPlanQuarterSizeDetail> queryList(MasterPlanQuarterSizeDetailQueryDto queryMasterPlanQuarterSizeDetailDto);


    /**
     * 分页查询主计划-季度计划尺码明细列表
     *
     * @param queryMasterPlanQuarterSizeDetailDto 查询主计划-季度计划尺码明细dto
     * @return 主计划-季度计划尺码明细列表
     */
    PageInfo<MasterPlanQuarterSizeDetailViewDto> queryMasterPlanQuarterSizeDetailPage(MasterPlanQuarterSizeDetailQueryDto queryMasterPlanQuarterSizeDetailDto);

}

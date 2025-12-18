package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.product.dto.add.MasterPlanMonthlyItemSizeAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanMonthlyItemSizeModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyItemSizeQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyItemSizeViewDto;
import com.cnatii.mom.product.entity.MasterPlanMonthlyItemSize;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划-月度计划明细尺码 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
public interface MasterPlanMonthlyItemSizeBiz extends IService<MasterPlanMonthlyItemSize> {

    /**
     * 新增主计划-月度计划明细尺码信息
     *
     * @param addMasterPlanMonthlyItemSizeDto 新增主计划-月度计划明细尺码信息
     * @return 新增主计划-月度计划明细尺码信息
     */
    Boolean add(MasterPlanMonthlyItemSizeAddDto addMasterPlanMonthlyItemSizeDto);


    /**
     * 批量新增主计划-月度计划明细尺码信息
     *
     * @param addMasterPlanMonthlyItemSizeDtoList 批量新增主计划-月度计划明细尺码信息
     * @return 批量新增主计划-月度计划明细尺码信息
     */
    Boolean batchAdd(List<MasterPlanMonthlyItemSizeAddDto> addMasterPlanMonthlyItemSizeDtoList);


    /**
     * 更新主计划-月度计划明细尺码信息
     *
     * @param modifyMasterPlanMonthlyItemSizeDto 更新主计划-月度计划明细尺码信息
     * @return 更新主计划-月度计划明细尺码信息
     */
    Boolean update(MasterPlanMonthlyItemSizeModifyDto modifyMasterPlanMonthlyItemSizeDto);


    /**
     * 删除主计划-月度计划明细尺码信息
     *
     * @param id 主计划-月度计划明细尺码Id
     * @return 删除主计划-月度计划明细尺码信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划-月度计划明细尺码ID查询主计划-月度计划明细尺码信息
     *
     * @param id 主计划-月度计划明细尺码ID
     * @return 根据主计划-月度计划明细尺码ID查询主计划-月度计划明细尺码信息
     */
    MasterPlanMonthlyItemSize queryById(String id);


    /**
     * 根据条件查询主计划-月度计划明细尺码 信息
     *
     * @param queryMasterPlanMonthlyItemSizeDto 查询主计划-月度计划明细尺码dto
     * @return 主计划-月度计划明细尺码 信息
     */
    MasterPlanMonthlyItemSize queryByModel(MasterPlanMonthlyItemSizeQueryDto queryMasterPlanMonthlyItemSizeDto);


    /**
     * 查询主计划-月度计划明细尺码列表（不分页）
     *
     * @param queryMasterPlanMonthlyItemSizeDto 查询主计划-月度计划明细尺码dto
     * @return 主计划-月度计划明细尺码列表
     */
    List<MasterPlanMonthlyItemSize> queryList(MasterPlanMonthlyItemSizeQueryDto queryMasterPlanMonthlyItemSizeDto);


    /**
     * 分页查询主计划-月度计划明细尺码列表
     *
     * @param queryMasterPlanMonthlyItemSizeDto 查询主计划-月度计划明细尺码dto
     * @return 主计划-月度计划明细尺码列表
     */
    PageInfo<MasterPlanMonthlyItemSizeViewDto> queryMasterPlanMonthlyItemSizePage(MasterPlanMonthlyItemSizeQueryDto queryMasterPlanMonthlyItemSizeDto);

}

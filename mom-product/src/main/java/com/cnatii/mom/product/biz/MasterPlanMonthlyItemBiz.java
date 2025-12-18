package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.product.dto.add.MasterPlanMonthlyItemAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanMonthlyItemModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanMonthlyItemQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyItemListViewDto;
import com.cnatii.mom.product.dto.view.MasterPlanMonthlyItemViewDto;
import com.cnatii.mom.product.entity.MasterPlanMonthlyItem;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划-月度计划明细 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
public interface MasterPlanMonthlyItemBiz extends IService<MasterPlanMonthlyItem> {

    /**
     * 新增主计划-月度计划明细信息
     *
     * @param addMasterPlanMonthlyItemDto 新增主计划-月度计划明细信息
     * @return 新增主计划-月度计划明细信息
     */
    Boolean add(MasterPlanMonthlyItemAddDto addMasterPlanMonthlyItemDto);


    /**
     * 批量新增主计划-月度计划明细信息
     *
     * @param addMasterPlanMonthlyItemDtoList 批量新增主计划-月度计划明细信息
     * @return 批量新增主计划-月度计划明细信息
     */
    Boolean batchAdd(List<MasterPlanMonthlyItemAddDto> addMasterPlanMonthlyItemDtoList);


    /**
     * 更新主计划-月度计划明细信息
     *
     * @param modifyMasterPlanMonthlyItemDto 更新主计划-月度计划明细信息
     * @return 更新主计划-月度计划明细信息
     */
    Boolean update(MasterPlanMonthlyItemModifyDto modifyMasterPlanMonthlyItemDto);


    /**
     * 删除主计划-月度计划明细信息
     *
     * @param id 主计划-月度计划明细Id
     * @return 删除主计划-月度计划明细信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划-月度计划明细ID查询主计划-月度计划明细信息
     *
     * @param id 主计划-月度计划明细ID
     * @return 根据主计划-月度计划明细ID查询主计划-月度计划明细信息
     */
    MasterPlanMonthlyItem queryById(String id);


    /**
     * 根据条件查询主计划-月度计划明细 信息
     *
     * @param queryMasterPlanMonthlyItemDto 查询主计划-月度计划明细dto
     * @return 主计划-月度计划明细 信息
     */
    MasterPlanMonthlyItem queryByModel(MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto);


    /**
     * 查询主计划-月度计划明细列表（不分页）
     *
     * @param queryMasterPlanMonthlyItemDto 查询主计划-月度计划明细dto
     * @return 主计划-月度计划明细列表
     */
    List<MasterPlanMonthlyItem> queryList(MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto);


    /**
     * 分页查询主计划-月度计划明细列表
     *
     * @param queryMasterPlanMonthlyItemDto 查询主计划-月度计划明细dto
     * @return 主计划-月度计划明细列表
     */
    PageInfo<MasterPlanMonthlyItemViewDto> queryMasterPlanMonthlyItemPage(MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto);


    /**
     * 分页查询主计划-月度计划明细列表
     *
     * @param queryMasterPlanMonthlyItemDto 查询主计划-月度计划明细dto
     * @return 主计划-月度计划明细列表
     */
    PageInfo<MasterPlanMonthlyItemListViewDto> queryMasterPlanMonthlyItemListPage(MasterPlanMonthlyItemQueryDto queryMasterPlanMonthlyItemDto);
}

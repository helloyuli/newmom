package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.product.dto.add.MasterPlanQuarterItemAddDto;
import com.cnatii.mom.product.dto.modify.MasterPlanQuarterItemModifyDto;
import com.cnatii.mom.product.dto.query.MasterPlanQuarterItemQueryDto;
import com.cnatii.mom.product.dto.view.MasterPlanQuarterItemViewDto;
import com.cnatii.mom.product.entity.MasterPlanQuarterItem;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划-季度计划明细 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
public interface MasterPlanQuarterItemBiz extends IService<MasterPlanQuarterItem> {

    /**
     * 新增主计划-季度计划明细信息
     *
     * @param addMasterPlanQuarterItemDto 新增主计划-季度计划明细信息
     * @return 新增主计划-季度计划明细信息
     */
    Boolean add(MasterPlanQuarterItemAddDto addMasterPlanQuarterItemDto);


    /**
     * 批量新增主计划-季度计划明细信息
     *
     * @param addMasterPlanQuarterItemDtoList 批量新增主计划-季度计划明细信息
     * @return 批量新增主计划-季度计划明细信息
     */
    Boolean batchAdd(List<MasterPlanQuarterItemAddDto> addMasterPlanQuarterItemDtoList);


    /**
     * 更新主计划-季度计划明细信息
     *
     * @param modifyMasterPlanQuarterItemDto 更新主计划-季度计划明细信息
     * @return 更新主计划-季度计划明细信息
     */
    Boolean update(MasterPlanQuarterItemModifyDto modifyMasterPlanQuarterItemDto);


    /**
     * 删除主计划-季度计划明细信息
     *
     * @param id 主计划-季度计划明细Id
     * @return 删除主计划-季度计划明细信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划-季度计划明细ID查询主计划-季度计划明细信息
     *
     * @param id 主计划-季度计划明细ID
     * @return 根据主计划-季度计划明细ID查询主计划-季度计划明细信息
     */
    MasterPlanQuarterItem queryById(String id);


    /**
     * 根据条件查询主计划-季度计划明细 信息
     *
     * @param queryMasterPlanQuarterItemDto 查询主计划-季度计划明细dto
     * @return 主计划-季度计划明细 信息
     */
    MasterPlanQuarterItem queryByModel(MasterPlanQuarterItemQueryDto queryMasterPlanQuarterItemDto);


    /**
     * 查询主计划-季度计划明细列表（不分页）
     *
     * @param queryMasterPlanQuarterItemDto 查询主计划-季度计划明细dto
     * @return 主计划-季度计划明细列表
     */
    List<MasterPlanQuarterItem> queryList(MasterPlanQuarterItemQueryDto queryMasterPlanQuarterItemDto);


    /**
     * 分页查询主计划-季度计划明细列表
     *
     * @param queryMasterPlanQuarterItemDto 查询主计划-季度计划明细dto
     * @return 主计划-季度计划明细列表
     */
    PageInfo<MasterPlanQuarterItemViewDto> queryMasterPlanQuarterItemPage(MasterPlanQuarterItemQueryDto queryMasterPlanQuarterItemDto);

    /**
     * 根据团队ID查询团队最新下线时间
     *
     * @param teamIdList 团队ID列表
     * @return 团队最新下线时间
     */
    List<MasterPlanQuarterItem> queryLatestPlanOfflineDateByTeamIds(List<String> teamIdList);
}

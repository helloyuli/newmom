package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.MasterPlanItem;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.MasterPlanItemAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.MasterPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanItemViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主计划表订单明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
public interface MasterPlanItemBiz extends IService<MasterPlanItem> {

    /**
     * 新增主计划表订单明细表信息
     *
     * @param addMasterPlanItemDto 新增主计划表订单明细表信息
     * @return 新增主计划表订单明细表信息
     */
    Boolean add(MasterPlanItemAddDto addMasterPlanItemDto);


    /**
     * 批量新增主计划表订单明细表信息
     *
     * @param addMasterPlanItemDtoList 批量新增主计划表订单明细表信息
     * @return 批量新增主计划表订单明细表信息
     */
    Boolean batchAdd(List<MasterPlanItemAddDto> addMasterPlanItemDtoList);


    /**
     * 更新主计划表订单明细表信息
     *
     * @param modifyMasterPlanItemDto 更新主计划表订单明细表信息
     * @return 更新主计划表订单明细表信息
     */
    Boolean update(MasterPlanItemModifyDto modifyMasterPlanItemDto);


    /**
     * 删除主计划表订单明细表信息
     *
     * @param id 主计划表订单明细表Id
     * @return 删除主计划表订单明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据主计划表订单明细表ID查询主计划表订单明细表信息
     *
     * @param id 主计划表订单明细表ID
     * @return 根据主计划表订单明细表ID查询主计划表订单明细表信息
     */
    MasterPlanItem queryById(String id);


    /**
     * 根据条件查询主计划表订单明细表 信息
     *
     * @param queryMasterPlanItemDto 查询主计划表订单明细表dto
     * @return 主计划表订单明细表 信息
     */
    MasterPlanItem queryByModel(MasterPlanItemQueryDto queryMasterPlanItemDto);


    /**
     * 查询主计划表订单明细表列表（不分页）
     *
     * @param queryMasterPlanItemDto 查询主计划表订单明细表dto
     * @return 主计划表订单明细表列表
     */
    List<MasterPlanItem> queryList(MasterPlanItemQueryDto queryMasterPlanItemDto);


    /**
     * 分页查询主计划表订单明细表列表
     *
     * @param queryMasterPlanItemDto 查询主计划表订单明细表dto
     * @return 主计划表订单明细表列表
     */
    PageInfo<MasterPlanItemViewDto> queryMasterPlanItemPage(MasterPlanItemQueryDto queryMasterPlanItemDto);

}

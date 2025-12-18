package com.cnatii.mom.wms.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.FabricPickingDetailItemAddDto;
import com.cnatii.mom.common.wms.dto.modify.FabricPickingDetailItemModifyDto;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailItemViewDto;
import com.cnatii.mom.wms.entity.FabricPickingDetailItem;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 发货单明细 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
public interface FabricPickingDetailItemBiz extends IService<FabricPickingDetailItem> {

    /**
     * 新增发货单明细信息
     *
     * @param addFabricPickingDetailItemDto 新增发货单明细信息
     * @return 新增发货单明细信息
     */
    Boolean add(FabricPickingDetailItemAddDto addFabricPickingDetailItemDto);


    /**
     * 批量新增发货单明细信息
     *
     * @param addFabricPickingDetailItemDtoList 批量新增发货单明细信息
     * @return 批量新增发货单明细信息
     */
    Boolean batchAdd(List<FabricPickingDetailItemAddDto> addFabricPickingDetailItemDtoList);


    /**
     * 更新发货单明细信息
     *
     * @param modifyFabricPickingDetailItemDto 更新发货单明细信息
     * @return 更新发货单明细信息
     */
    Boolean update(FabricPickingDetailItemModifyDto modifyFabricPickingDetailItemDto);


    /**
     * 删除发货单明细信息
     *
     * @param id 发货单明细Id
     * @return 删除发货单明细信息
     */
    Boolean delete(String id);


    /**
     * 根据发货单明细ID查询发货单明细信息
     *
     * @param id 发货单明细ID
     * @return 根据发货单明细ID查询发货单明细信息
     */
    FabricPickingDetailItem queryById(String id);


    /**
     * 根据条件查询发货单明细 信息
     *
     * @param queryFabricPickingDetailItemDto 查询发货单明细dto
     * @return 发货单明细 信息
     */
    FabricPickingDetailItem queryByModel(FabricPickingDetailItemQueryDto queryFabricPickingDetailItemDto);


    /**
     * 查询发货单明细列表（不分页）
     *
     * @param queryFabricPickingDetailItemDto 查询发货单明细dto
     * @return 发货单明细列表
     */
    List<FabricPickingDetailItem> queryList(FabricPickingDetailItemQueryDto queryFabricPickingDetailItemDto);


    /**
     * 分页查询发货单明细列表
     *
     * @param queryFabricPickingDetailItemDto 查询发货单明细dto
     * @return 发货单明细列表
     */
    PageInfo<FabricPickingDetailItemViewDto> queryFabricPickingDetailItemPage(FabricPickingDetailItemQueryDto queryFabricPickingDetailItemDto);

}

package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PurchaseOrderDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PurchaseOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseOrderDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 采购订单明细表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
public interface PurchaseOrderDetailBiz extends IService<PurchaseOrderDetail> {

    /**
     * 新增采购订单明细表信息
     *
     * @param addPurchaseOrderDetailDto 新增采购订单明细表信息
     * @return 新增采购订单明细表信息
     */
    Boolean add(PurchaseOrderDetailAddDto addPurchaseOrderDetailDto);


    /**
     * 批量新增采购订单明细表信息
     *
     * @param addPurchaseOrderDetailDtoList 批量新增采购订单明细表信息
     * @return 批量新增采购订单明细表信息
     */
    Boolean batchAdd(List<PurchaseOrderDetailAddDto> addPurchaseOrderDetailDtoList);


    /**
     * 更新采购订单明细表信息
     *
     * @param modifyPurchaseOrderDetailDto 更新采购订单明细表信息
     * @return 更新采购订单明细表信息
     */
    Boolean update(PurchaseOrderDetailModifyDto modifyPurchaseOrderDetailDto);

    /**
     * 批量更新采购订单明细表信息
     *
     * @param modifyPurchaseOrderDetailDtos 批量更新采购订单明细表信息
     * @return 批量更新采购订单明细表信息
     */
    Boolean batchUpdate(List<PurchaseOrderDetailModifyDto> modifyPurchaseOrderDetailDtos);

    /**
     * 删除采购订单明细表信息
     *
     * @param id 采购订单明细表Id
     * @return 删除采购订单明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据采购订单明细表ID查询采购订单明细表信息
     *
     * @param id 采购订单明细表ID
     * @return 根据采购订单明细表ID查询采购订单明细表信息
     */
    PurchaseOrderDetail queryById(String id);


    /**
     * 根据条件查询采购订单明细表 信息
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单明细表dto
     * @return 采购订单明细表 信息
     */
    PurchaseOrderDetail queryByModel(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto);


    /**
     * 查询采购订单明细表列表（不分页）
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单明细表dto
     * @return 采购订单明细表列表
     */
    List<PurchaseOrderDetail> queryList(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto);


    /**
     * 分页查询采购订单明细表列表
     *
     * @param queryPurchaseOrderDetailDto 查询采购订单明细表dto
     * @return 采购订单明细表列表
     */
    PageInfo<PurchaseOrderDetailViewDto> queryPurchaseOrderDetailPage(PurchaseOrderDetailQueryDto queryPurchaseOrderDetailDto);

}

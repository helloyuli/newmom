package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PurchaseDetailRate;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PurchaseDetailRateAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseDetailRateModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseDetailRateQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseDetailRateViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 采购订单详情料率表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-16
 */
public interface PurchaseDetailRateBiz extends IService<PurchaseDetailRate> {

    /**
     * 新增采购订单详情料率表信息
     *
     * @param addPurchaseDetailRateDto 新增采购订单详情料率表信息
     * @return 新增采购订单详情料率表信息
     */
    Boolean add(PurchaseDetailRateAddDto addPurchaseDetailRateDto);


    /**
     * 批量新增采购订单详情料率表信息
     *
     * @param addPurchaseDetailRateDtoList 批量新增采购订单详情料率表信息
     * @return 批量新增采购订单详情料率表信息
     */
    Boolean batchAdd(List<PurchaseDetailRateAddDto> addPurchaseDetailRateDtoList);


    /**
     * 更新采购订单详情料率表信息
     *
     * @param modifyPurchaseDetailRateDto 更新采购订单详情料率表信息
     * @return 更新采购订单详情料率表信息
     */
    Boolean update(PurchaseDetailRateModifyDto modifyPurchaseDetailRateDto);


    /**
     * 删除采购订单详情料率表信息
     *
     * @param id 采购订单详情料率表Id
     * @return 删除采购订单详情料率表信息
     */
    Boolean delete(String id);

    /**
     * 删除采购订单详情料率表信息
     *
     * @param idList 采购订单详情料率表Id
     * @return 删除采购订单详情料率表信息
     */
    Boolean deleteBatch(List<String> idList);

    /**
     * 根据采购订单详情料率表ID查询采购订单详情料率表信息
     *
     * @param id 采购订单详情料率表ID
     * @return 根据采购订单详情料率表ID查询采购订单详情料率表信息
     */
    PurchaseDetailRate queryById(String id);


    /**
     * 根据条件查询采购订单详情料率表 信息
     *
     * @param queryPurchaseDetailRateDto 查询采购订单详情料率表dto
     * @return 采购订单详情料率表 信息
     */
    PurchaseDetailRate queryByModel(PurchaseDetailRateQueryDto queryPurchaseDetailRateDto);


    /**
     * 查询采购订单详情料率表列表（不分页）
     *
     * @param queryPurchaseDetailRateDto 查询采购订单详情料率表dto
     * @return 采购订单详情料率表列表
     */
    List<PurchaseDetailRate> queryList(PurchaseDetailRateQueryDto queryPurchaseDetailRateDto);


    /**
     * 分页查询采购订单详情料率表列表
     *
     * @param queryPurchaseDetailRateDto 查询采购订单详情料率表dto
     * @return 采购订单详情料率表列表
     */
    PageInfo<PurchaseDetailRateViewDto> queryPurchaseDetailRatePage(PurchaseDetailRateQueryDto queryPurchaseDetailRateDto);

}

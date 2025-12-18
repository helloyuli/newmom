package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.modify.PurchaseRequestModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseRequestQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseRequestViewDto;
import com.cnatii.mom.product.entity.PurchaseOrderDetail;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 采购申请 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
public interface PurchaseRequestService {

    /**
     * 采购申请查询 分页
     * @param queryPurchaseRequestDto
     * @return
     */
    PageInfo<PurchaseRequestViewDto> queryPurchaseRequestPage(PurchaseRequestQueryDto queryPurchaseRequestDto);

    /**
     * 采购申请通过
     * @param modifyDto
     * @return
     */
    Boolean pass(PurchaseRequestModifyDto modifyDto);

    /**
     * 采购申请驳回
     * @param modifyDto
     * @return
     */
    Boolean reject(PurchaseRequestModifyDto modifyDto);

    /**
     * 采购申请取消
     * @param modifyDto
     * @return
     */
    Boolean cancel(PurchaseRequestModifyDto modifyDto);

    /**
     * 批量通过采购申请
     *
     * @param purchaseRequestModifyDto
     * @return
     */
    Boolean batchPass(PurchaseRequestModifyDto purchaseRequestModifyDto);

    /**
     * 批量驳回采购申请
     * @param purchaseRequestModifyDto
     * @return
     */
    Boolean batchReject(PurchaseRequestModifyDto purchaseRequestModifyDto);

    /**
     * 查询采购申请详情
     * @param id
     * @return
     */
    List<PurchaseOrderDetail> queryById(String id);

    /**
     * 查询特殊采购申请页面
     *
     * @param queryPurchaseRequestDto 查询采购申请数据
     * @return {@link PageInfo }<{@link PurchaseRequestViewDto }>
     * @author lifuhao
     * @date 2024/09/09 19:56:50
     */
    PageInfo<PurchaseRequestViewDto> querySpecialPurchaseRequestPage(PurchaseRequestQueryDto queryPurchaseRequestDto);

    /**
     * 特殊采购申请通过
     *
     * @param modifyDto 修改数据
     * @return boolean
     * @author lifuhao
     * @date 2024/09/10 09:49:02
     */
    boolean specialPass(PurchaseRequestModifyDto modifyDto);

    /**
     * 特出采购申请驳回
     *
     * @param modifyDto 修改数据
     * @return boolean
     * @author lifuhao
     * @date 2024/09/10 10:21:30
     */
    boolean specialReject(PurchaseRequestModifyDto modifyDto);
}

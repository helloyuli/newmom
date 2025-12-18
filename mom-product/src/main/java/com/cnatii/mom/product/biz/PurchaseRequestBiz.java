package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PurchaseRequest;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PurchaseRequestAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseRequestModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseRequestQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseRequestViewDto;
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
public interface PurchaseRequestBiz extends IService<PurchaseRequest> {

    /**
     * 新增采购申请信息
     *
     * @param addPurchaseRequestDto 新增采购申请信息
     * @return 新增采购申请信息
     */
    Boolean add(PurchaseRequestAddDto addPurchaseRequestDto);


    /**
     * 批量新增采购申请信息
     *
     * @param addPurchaseRequestDtoList 批量新增采购申请信息
     * @return 批量新增采购申请信息
     */
    Boolean batchAdd(List<PurchaseRequestAddDto> addPurchaseRequestDtoList);


    /**
     * 更新采购申请信息
     *
     * @param modifyPurchaseRequestDto 更新采购申请信息
     * @return 更新采购申请信息
     */
    Boolean update(PurchaseRequestModifyDto modifyPurchaseRequestDto);


    /**
     * 删除采购申请信息
     *
     * @param id 采购申请Id
     * @return 删除采购申请信息
     */
    Boolean delete(String id);


    /**
     * 根据采购申请ID查询采购申请信息
     *
     * @param id 采购申请ID
     * @return 根据采购申请ID查询采购申请信息
     */
    PurchaseRequest queryById(String id);


    /**
     * 根据条件查询采购申请 信息
     *
     * @param queryPurchaseRequestDto 查询采购申请dto
     * @return 采购申请 信息
     */
    PurchaseRequest queryByModel(PurchaseRequestQueryDto queryPurchaseRequestDto);


    /**
     * 查询采购申请列表（不分页）
     *
     * @param queryPurchaseRequestDto 查询采购申请dto
     * @return 采购申请列表
     */
    List<PurchaseRequest> queryList(PurchaseRequestQueryDto queryPurchaseRequestDto);


    /**
     * 分页查询采购申请列表
     *
     * @param queryPurchaseRequestDto 查询采购申请dto
     * @return 采购申请列表
     */
    PageInfo<PurchaseRequestViewDto> queryPurchaseRequestPage(PurchaseRequestQueryDto queryPurchaseRequestDto);

}

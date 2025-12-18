package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.modify.PurchaseDetailRateModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseDetailRateQueryDto;
import com.cnatii.mom.product.entity.PurchaseDetailRate;

import java.util.List;

/**
 * <p>
 * 采购订单详情料率表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-16
 */
public interface PurchaseDetailRateService {

    /**
     * 查询删除列表
     *
     * @param queryPurchaseDetailRateDto 查询采购明细费率dto
     * @return {@link List }<{@link PurchaseDetailRate }>
     * @author lifuhao
     * @date 2024/09/18 14:39:43
     */
    List<PurchaseDetailRate> queryDeleteList(PurchaseDetailRateQueryDto queryPurchaseDetailRateDto);

    /**
     * 删除
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/18 14:51:38
     */
    Boolean delete(PurchaseDetailRateModifyDto modifyDto);
}

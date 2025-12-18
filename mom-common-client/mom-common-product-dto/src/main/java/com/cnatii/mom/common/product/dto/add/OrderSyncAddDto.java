package com.cnatii.mom.common.product.dto.add;

import lombok.Data;

/**
 * 订单同步请求对象
 *
 * @author WangY
 * @date 2023/10/26
 */
@Data
public class OrderSyncAddDto {

    /**
     * 季度
     */
    private String quarter;

    /**
     * 阶段
     */
    private String stage;

    /**
     * 品牌
     */
    private String brandId;

    /**
     * 订单批次
     */
    private String orderBatch;
    /**
     * 款号
     */
    private String modelCode;

    /**
     * 是否为数据更新
     * */
    private Boolean updateFlag;
}

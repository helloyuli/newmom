package com.cnatii.mom.common.third.dto.zzmes;

import lombok.Data;

/**
 * @className: ThirdZZMesPlanOrderSizeDetailDto
 * @description: plan_order_size_detail[下单明细尺码明细]
 * @author: wang-msh
 * @date: 2021/10/09
 **/
@Data
public class ThirdZZMesPlanOrderSizeDetailDto {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 外键，订单明细ID
     */
    private Long detailId;

    /**
     * 外键，尺码ID
     */
    private Long sizeId;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 工厂编号
     */
    private String factoryCode;

    /**
     * sap同步时间
     */
    private Long sapSyncTime;
    /**
     * 标准码
     */
    private String size;
    /**
     * 特体
     */
    private String sizeSpec;

    private Long createDatetime;
    private Long updateDatetime;

}
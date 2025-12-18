package com.cnatii.mom.third.entity.zzmes;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

/**
 * @className: ThirdZZMesPlanOrderSizeDetailDto
 * @description: plan_order_size_detail[下单明细尺码明细]
 * @author: wang-msh
 * @date: 2021/10/09
 **/
@Data
@TableName("plan_order_size_detail")
public class PlanOrderSizeDetailEntity {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 外键，订单明细ID
     */
    @TableField("detail_id")
    private Long detailId;

    /**
     * 外键，尺码ID
     */
    @TableField("size_id")
    private Long sizeId;

    /**
     * 数量
     */
    @TableField(value = "quantity", updateStrategy = FieldStrategy.IGNORED)
    private Integer quantity;

    /**
     * 工厂编号
     */
    @TableField("factory_code")
    private String factoryCode;

    /**
     * sap同步时间
     */
    @TableField("sap_sync_time")
    private Long sapSyncTime;
    /**
     * 标准码
     */
    @TableField(exist = false)
    private String size;
    /**
     * 特体
     */
    @TableField(exist = false)
    private String sizeSpec;
}
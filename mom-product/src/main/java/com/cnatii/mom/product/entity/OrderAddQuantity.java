package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 销售订单加数表
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class OrderAddQuantity extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 销售订单加数表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 订单主键
     */
    private String productionOrderId;

    /**
     * 生产订单号
     */
    private String productionOrderNumber;

    /**
     * 款式主键
     */
    private String styleId;

    /**
     * 型号代码
     */
    private String modelCode;

    /**
     * 开发款号
     * */
    private String developmentStyleNo;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;


    /**
     * 套装货号拼接(T1-1,T2-1)
     */
    private String articleNoSuitJoint;


    /**
     * 颜色
     */
    private String colour;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 数量
     */
    private Long number;


}

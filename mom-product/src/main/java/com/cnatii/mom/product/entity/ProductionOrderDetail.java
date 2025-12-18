package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 生产订单详情表
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ProductionOrderDetail extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 生产订单号
     */
    private String productionNumber;


    /**
     * 生产订单主键
     */
    private String productionOrderId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;


    /**
     * 货号(款号+色组)
     */
    private String articleNo;


    /**
     * 预订单数量
     */
    private Integer preOrderQuantity;


    /**
     * 初订单数量
     */
    private Integer firstOrderQuantity;


    /**
     * 最终订单数量
     */
    private Integer finalOrderQuantity;


    /**
     * 正式订单数量
     */
    private Integer confirmOrderQuantity;

    /**
     * 备料数
     */
    private Integer prepareMaterialCount;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}

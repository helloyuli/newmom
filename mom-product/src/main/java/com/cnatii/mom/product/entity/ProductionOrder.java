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
 * 生产订单表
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
public class ProductionOrder extends TenantEntity implements Serializable {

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
     * 款式主键
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 套装款号
     */
    private String suitModelCode;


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
     * 订单数量
     */
    private Integer orderQuantity;


    /**
     * 生产状态
     */
    private Integer productionStatus;

    /**
     * 翻单状态(0-否,1-是)
     * */
    private Integer replicationStatus;

    /**
     * 季度代码
     * */
    private String quarterCode;

    /**
     * 季度名称
     * */
    private String quarterName;


    /**
     * 最后订单批次
     */
    private String lastOrderBatch;


    /**
     * 最后订单批次名称
     */
    private String lastOrderBatchName;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * SAP主生产订单号
     */
    private String fshMprodOrd;
    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;
}

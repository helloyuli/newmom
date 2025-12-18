package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * 采购订单详情料率表
 * </p>
 *
 * @author WangY
 * @since 2024-05-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PurchaseDetailRate extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 采购订单详情料率主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 待采订单主键
     * */
    private String procurementOrderId;

    /**
     * 待采订单货号主键
     * */
    private String purchaseOrderArticleId;

    /**
     * 采购订单明细表主键
     */
    private String purchaseDetailId;

    /**
     * 货号
     * */
    private String articleNo;

    /**
     * 料率名称
     */
    private String passRateName;

    /**
     * 料率代码
     * */
    private String passRateCode;

    /**
     * 料率
     */
    private BigDecimal passRate;

    /**
     * 下单数
     */
    private BigDecimal singleQuantity;

    /**
     * 差值
     */
    private BigDecimal different;

    /**
     * 是否选择(0-启用,1-禁用)
     * */
    private Integer chooseFlag;

    /**
     * 尺码区间
     */
    private String sizeRange;

    /**
     * 料率值拼接
     */
    private String passRateMontage;

}

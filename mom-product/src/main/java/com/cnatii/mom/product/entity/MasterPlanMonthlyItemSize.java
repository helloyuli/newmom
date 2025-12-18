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
 * 主计划-月度计划明细尺码
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MasterPlanMonthlyItemSize extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主计划表主键id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 生产订单号
     */
    private String productionNumber;
    /**
     * 季度计划ID
     */
    private String masterPlanQuarterId;

    /**
     * 月度计划ID
     */
    private String masterPlanMonthlyId;

    /**
     * 季度尺码ID
     */
    private String masterPlanQuarterSizeId;
    
    /**
     * 月度计划明细ID
     */
    private String masterPlanMonthlyItemId;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 数量
     */
    private Integer quantity;


}

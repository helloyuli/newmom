package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 主计划-季度计划尺码明细
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MasterPlanQuarterSizeDetail extends TenantEntity implements Serializable {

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
     * 季度计划尺码ID
     */
    private String masterPlanQuarterSizeId;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 总数量
     */
    private Integer totalNum;


    /**
     * 剩余数量
     */
    private Integer remainingNum;

}

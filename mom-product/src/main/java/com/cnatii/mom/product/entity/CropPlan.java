package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * <p>
 * 裁剪计划主表
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CropPlan extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 裁剪计划主表
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 工作指令单主键
     */
    private String instructFormId;

    /**
     * 工作指令单号
     */
    private String instructFormCode;

    /**
     * 通用损耗
     */
    private BigDecimal generalLoss;

    /**
     * 状态(0-待处理,1-待下发,2-已下发,3-已撤回)
     */
    private Integer status;

    /**
     * 裁剪类型(0常规裁|1补裁)
     */
    private Boolean cropType;

    /**
     * 补裁状态(0部分补裁|1全部补裁)
     */
    private Boolean restockStatus;

    /**
     * 原计划主键
     */
    private String originPlanId;

    /**
     * 下发数量
     * */
    private Integer distributeQuality;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}

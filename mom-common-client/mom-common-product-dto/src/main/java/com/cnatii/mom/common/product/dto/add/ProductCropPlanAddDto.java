package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪计划主表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductCropPlanAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 原计划主键
     */
    private String originPlanId;

    /**
     * 补裁状态(0部分补裁|1全部补裁)
     */
    private Boolean restockStatus;

    /**
     * 下发数量
     * */
    private Integer distributeQuality;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建人名称
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}

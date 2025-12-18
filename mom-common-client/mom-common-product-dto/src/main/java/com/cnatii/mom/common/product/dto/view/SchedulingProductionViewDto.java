package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * <p>
 * 预排产数量DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SchedulingProductionViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 预排产数量主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 订单数
     */
    private Integer productionQuantityGt;

    /**
     * 预增数量
     */
    private Integer preIncreaseQuantity;

    /**
     * 限制是否可编辑
     *
     */
    private transient Map<String, Boolean> productionQuantityGt_cellConfig;

    /**
     * 限制是否可显示按钮
     */
    private Integer btnsStatus;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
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
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;

}

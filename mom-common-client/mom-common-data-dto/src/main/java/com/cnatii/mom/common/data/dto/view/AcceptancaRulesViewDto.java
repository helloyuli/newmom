package com.cnatii.mom.common.data.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 仓储允收规则DTO
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AcceptancaRulesViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 仓储允收规则主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 物料档案主键
     */
    private String materialId;

    /**
     * 订单数量大于等于
     */
    private BigDecimal orderQuantityGeEt;

    /**
     * 订单数量小于
     */
    private BigDecimal orderQuantityLt;

    /**
     * 数量组合
     */
    private String orderQuantity;

    /**
     * 单位
     */
    private String unitName;

    /**
     * 计量单位主键
     */
    private String unitId;

    /**
     * 固定值
     */
    private BigDecimal fixedValue;

    /**
     * 接收范围(%)
     */
    private BigDecimal receivingRange;

    /**
     * 不超过
     */
    private BigDecimal notMoreThan;

    /**
     * 是否启用(1-启用,0-禁用)
     */
    private Boolean enebleFlag;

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

    /**
     * 订单数组合数据
     */
    private String orderQuantityCombination;

    /**
     * 接收规则组合数据
     */
    private String receivingRulesCombination;

}

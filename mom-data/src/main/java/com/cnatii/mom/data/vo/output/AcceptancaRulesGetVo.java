package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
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
 * 仓储允收规则VO
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "仓储允收规则VO")
public class AcceptancaRulesGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "仓储允收规则主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "物料档案主键")
    private String materialId;

    @Schema(description = "订单数量大于等于")
    private BigDecimal orderQuantityGeEt;

    @Schema(description = "订单数量小于")
    private BigDecimal orderQuantityLt;

    @Schema(description = "数量组合")
    private String orderQuantity;

    @Schema(description = "单位")
    private String unitName;

    @Schema(description = "计量单位主键")
    private String unitId;

    @Schema(description = "固定值")
    private BigDecimal fixedValue;

    @Schema(description = "接收范围(%)")
    private BigDecimal receivingRange;

    @Schema(description = "不超过")
    private BigDecimal notMoreThan;

    @Schema(description = "是否启用(1-启用,0-禁用)")
    private Boolean enebleFlag;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "订单数组合数据")
    private String orderQuantityCombination;

    @Schema(description = "接收规则组合数据")
    private String receivingRulesCombination;

}

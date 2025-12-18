package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新VO")
public class LossPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "损耗主键")
    @NotBlank(message = "损耗主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "损耗规则id")
    private String lossesRuleId;

    @Schema(description = "订单数")
    @NotBlank(message = "订单数不能为空")
    private Integer orderQuantityGt;

    @Schema(description = "损耗值")
    @NotBlank(message = "损耗值不能为空")
    private BigDecimal lossValue;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}

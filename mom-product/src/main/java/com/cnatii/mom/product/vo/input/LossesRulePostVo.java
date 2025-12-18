package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 面料采购损耗VO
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
@Schema(description = "新增面料采购损耗VO")
public class LossesRulePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "规则名称")
    @NotBlank(message = "规则名称不能为空")
    private String ruleName;

    @Schema(description = "面料类型")
    @NotBlank(message = "面料类型不能为空")
    private String fabricType;

    @Schema(description = "状态(0:未启用 1:已启用)")
    private Boolean status;

    @Schema(description = "耗损明细集合")
    private List<LossPostVo> lossPostVoList;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "品牌名称")
    private String brandId;

    @Schema(description = "品牌名称集合")
    private List<String> brandIdList;

}

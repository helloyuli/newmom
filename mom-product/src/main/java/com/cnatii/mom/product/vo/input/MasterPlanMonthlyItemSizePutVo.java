package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 主计划-月度计划明细尺码VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新主计划-月度计划明细尺码VO")
public class MasterPlanMonthlyItemSizePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主计划表主键id")
    @NotBlank(message = "主计划表主键id不能为空")
    private String id;

    @Schema(description = "生产订单号")
    private String productionNumber;

    @Schema(description = "月度计划明细ID")
    private String masterPlanMonthlyItemId;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "数量")
    private Long number;

}

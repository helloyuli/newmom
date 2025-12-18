package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 主计划-月度计划VO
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
@Schema(description = "主计划-月度计划VO")
public class MasterPlanMonthlyAllocationQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotNull(message = "月度计划记录ID不能为空")
    @Schema(description = "月度计划记录ID")
    private String masterPlanMonthlyId;


    @Schema(description = "月度计划明细记录ID（非必传）")
    private String masterPlanMonthlyItemId;

    @Schema(description = "计算理论下线日期参数集合（非必传）")
    private List<MasterPlanMonthlyAllocationCalculateVo> calculateVoList;
    
}

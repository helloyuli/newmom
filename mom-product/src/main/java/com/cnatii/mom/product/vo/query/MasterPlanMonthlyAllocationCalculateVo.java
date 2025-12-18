package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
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
public class MasterPlanMonthlyAllocationCalculateVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "月度计划明细记录ID（非必传）")
    private String masterPlanMonthlyItemId;

    @Schema(description = "分配的尺码列")
    private List<MasterPlanMonthlyAllocationSizeVo> allocationSizeList;

    @Schema(description = "计划开始时间")
    private LocalDate planLaunchDate;

}

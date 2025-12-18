package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class MasterPlanMonthlyAllocationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotEmpty(message = "月度尺码明细ID不能为空")
    @Schema(description = "月度尺码明细ID")
    private String masterPlanMonthlyItemId;


    @NotNull(message = "计划开始日期不能为空")
    @Schema(description = "计划开始日期")
    private LocalDate planLaunchDate;

    @NotNull(message = "计划结束日期不能为空")
    @NotNull(message = "计划结束日期不能为空")
    private LocalDate planOfflineDate;

    @Size(min = 1, message = "分配的尺码列表不能为空")
    @Schema(description = "分配的尺码列表")
    private List<MasterPlanMonthlyAllocationSizeVo> allocationSizeList;

}

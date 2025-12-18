package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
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
public class MasterPlanMonthlyAllocationPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @NotEmpty(message = "月度计划记录ID不能为空")
    @Schema(description = "月度计划记录ID")
    private String masterPlanMonthlyId;

    @Size(min = 1, message = "排产记录集合不能为空")
    @Schema(description = "排产记录集合")
    private List<MasterPlanMonthlyAllocationVo> allocationList;
}

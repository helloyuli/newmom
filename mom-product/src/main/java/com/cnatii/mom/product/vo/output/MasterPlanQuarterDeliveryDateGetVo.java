package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 主计划-季度计划VO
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
@Schema(description = "主计划-季度计划VO")
public class MasterPlanQuarterDeliveryDateGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "交期")
    private LocalDate deliveryTime;

    @Schema(description = "数量")
    private Integer totalNum;

    @Schema(description = "生产周期")
    private Integer productionCycle;

    @Schema(description = "计划下线日期")
    private LocalDate planOfflineDate;

}

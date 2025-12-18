package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 主计划-季度计划尺码VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增主计划-季度计划尺码VO")
public class MasterPlanQuarterSizePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "生产订单号")
    @NotBlank(message = "生产订单号不能为空")
    private String productionNumber;

    @Schema(description = "季度计划ID")
    @NotBlank(message = "季度计划ID不能为空")
    private String masterPlanQuarterId;

    @Schema(description = "关联尺码业务类型：1-普通尺码 2-加数尺码")
    @NotNull(message = "关联尺码业务类型：1-普通尺码 2-加数尺码不能为空")
    private Integer sizeBizType;

    @Schema(description = "关联尺码业务ID")
    @NotBlank(message = "关联尺码业务ID不能为空")
    private String sizeBizId;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "数量")
    @NotNull(message = "数量不能为空")
    private Long number;

}

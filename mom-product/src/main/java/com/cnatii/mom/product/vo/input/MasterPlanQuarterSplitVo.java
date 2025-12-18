package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "更新主计划-季度计划VO")
public class MasterPlanQuarterSplitVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 班组主键
     */
    @NotBlank(message = "班组主键不能为空")
    @Schema(description = "班组主键")
    private String teamId;

    /**
     * 班组名称
     */
    @NotBlank(message = "班组名称不能为空")
    @Schema(description = "班组名称")
    private String teamName;

    /**
     * 班组分配数量
     */
    @NotNull(message = "班组分配数量不能为空")
    @Schema(description = "班组分配数量")
    private Integer teamAllocationNum;

    /**
     * 计划上线日期
     */
    @NotNull(message = "计划上线日期不能为空")
    @Schema(description = "计划上线日期")
    private LocalDate planLaunchDate;

}

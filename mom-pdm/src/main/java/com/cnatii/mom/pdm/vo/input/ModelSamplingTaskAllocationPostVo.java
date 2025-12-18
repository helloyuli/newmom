package com.cnatii.mom.pdm.vo.input;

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

/**
 * <p>
 * 款式打样任务缝制分配VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式打样任务缝制分配VO")
public class ModelSamplingTaskAllocationPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;


    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;
//    private String modelCode;


    @Schema(description = "打样任务id")
    @NotBlank(message = "打样任务id不能为空")
    private String sampleingTaskId;

    @Schema(description = "班组主键")
    @NotBlank(message = "班组主键不能为空")
    private String workTeamId;

//    @Schema(description = "班组名称")
//    @NotBlank(message = "班组名称不能为空")
//    private String workTeamName;

    @Schema(description = "人均日产量")
    @NotNull(message = "人均日产量不能为空")
    private BigDecimal dailyProduction;

    @Schema(description = "分配数量")
    @NotNull(message = "分配数量不能为空")
    private Integer allocationQuantity;

//
    @Schema(description = "计划日产量")
//    @NotNull(message = "计划日产量不能为空")
    private BigDecimal planDailyProduction;

    @Schema(description = "计划天数")
//    @NotNull(message = "计划天数不能为空")
    private Integer planDays;


}

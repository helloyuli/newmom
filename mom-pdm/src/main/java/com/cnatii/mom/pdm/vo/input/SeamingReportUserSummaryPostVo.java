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
 * 缝制报工用户汇总表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增缝制报工用户汇总表VO")
public class SeamingReportUserSummaryPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式id")
    @NotBlank(message = "款式id不能为空")
    private String modelId;

    @Schema(description = "款式编码")
    @NotBlank(message = "款式编码不能为空")
    private String modelCode;

    @Schema(description = "打样任务id")
    @NotBlank(message = "打样任务id不能为空")
    private String sampleingTaskId;

    @Schema(description = "班组主键")
    @NotBlank(message = "班组主键不能为空")
    private String workTeamId;

    @Schema(description = "班组名称")
    @NotBlank(message = "班组名称不能为空")
    private String workTeamName;

    @Schema(description = "报工人id")
    @NotBlank(message = "报工人id不能为空")
    private String reportPersonId;

    @Schema(description = "工号")
    @NotBlank(message = "工号不能为空")
    private String reportPersonWorkNo;

    @Schema(description = "报工人名称")
    @NotBlank(message = "报工人名称不能为空")
    private String reportPersonName;

    @Schema(description = "报工数量")
    @NotNull(message = "报工数量不能为空")
    private Integer reportNum;

}

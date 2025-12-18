package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 任务质检款式尺寸尺码表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增任务质检款式尺寸尺码表VO")
public class ModelSamplingTaskQualityMeasurePostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "打样任务id")
    @NotBlank(message = "打样任务id不能为空")
    private String sampleingTaskId;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measure;

    @Schema(description = "样衣编号")
    private String sampleNo;

    @Schema(description = "样衣报工人")
    private String seamingReportPersonId;

    @Schema(description = "样衣报工人name")
    private String seamingReportPersonName;

    @Schema(description = "质检报工人")
    private String qualityReportPersonId;

    @Schema(description = "质检报工人name")
    private String qualityReportPersonName;

    @Schema(description = "质检报工时间")
    private LocalDate qualityReportDate;

    @Schema(description = "打印状态(0:待打印|1:已打印)")
    private Boolean samplePrintStatus;

    @Schema(description = "备注")
    private String memo;
}

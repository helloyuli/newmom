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
 * 缝制报工用户特殊工时表VO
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
@Schema(description = "新增缝制报工用户特殊工时表VO")
public class SeamingReportUserSummaryHoursWagesPostVo implements Serializable {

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

    @Schema(description = "缝制报工用户汇总主键")
    @NotBlank(message = "缝制报工用户汇总主键不能为空")
    private String seamingReportUserSummaryId;

    @Schema(description = "工时类型(1:协助|2-异常)")
    @NotNull(message = "工时类型(1:协助|2-异常)不能为空")
    private Integer wagesType;

    @Schema(description = "协助人")
    @NotBlank(message = "协助人不能为空")
    private String assistUserId;

    @Schema(description = "协助人name")
    @NotBlank(message = "协助人name不能为空")
    private String assistUserName;

    @Schema(description = "异常类型问题code")
    @NotBlank(message = "异常类型问题code不能为空")
    private String problemTypeCode;

    @Schema(description = "异常类型问题name")
    @NotBlank(message = "异常类型问题name不能为空")
    private String problemTypeName;

    @Schema(description = "工时")
    @NotNull(message = "工时不能为空")
    private BigDecimal hours;

    @Schema(description = "工价")
    @NotNull(message = "工价不能为空")
    private BigDecimal wages;

    @Schema(description = "目标用户ID")
    private String targetUserId;

    @Schema(description = "目标用户名称")
    private String targetUserName;

    
}

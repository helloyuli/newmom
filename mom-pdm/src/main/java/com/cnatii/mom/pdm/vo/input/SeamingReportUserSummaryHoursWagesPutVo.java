package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "更新缝制报工用户特殊工时表VO")
public class SeamingReportUserSummaryHoursWagesPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "缝制报工用户汇总主键")
    private String seamingReportUserSummaryId;

    @Schema(description = "工时类型(1:协助|2-异常)")
    private Integer wagesType;

    @Schema(description = "协助人")
    private String assistUserId;

    @Schema(description = "协助人name")
    private String assistUserName;

    @Schema(description = "异常类型问题code")
    private String problemTypeCode;

    @Schema(description = "异常类型问题name")
    private String problemTypeName;

    @Schema(description = "工时")
    private BigDecimal hours;

    @Schema(description = "工价")
    private BigDecimal wages;

    @Schema(description = "目标用户ID")
    private String targetUserId;

    @Schema(description = "目标用户名称")
    private String targetUserName;


    @Schema(description = "套装标识单个")
    private String suit;
    
}

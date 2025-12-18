package com.cnatii.mom.product.vo.input;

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
 * 报工记录表VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新报工记录表VO")
public class PrePlanReportRecordPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产前计划主键")
    private String planId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "计划尺码主键")
    private String planSizeId;

    @Schema(description = "计划配置表主键")
    private String planConfId;

    @Schema(description = "流程编码")
    private String processCode;

    @Schema(description = "流程名称")
    private String processName;

    @Schema(description = "计划菲票表主键")
    private String planConfPrintId;

    @Schema(description = "报工时间")
    private LocalDateTime reportTime;

    @Schema(description = "报工用户主键")
    private String reportUserId;

    @Schema(description = "报工用户名称")
    private String reportUserName;

    @Schema(description = "报工数量")
    private Integer reorptCount;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}

package com.cnatii.mom.hanger.vo.input;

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
 * 吊挂产线月计划产值表VO
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新吊挂产线月计划产值表VO")
public class LineMonthlyProductionPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产线id")
    private String lineId;

    @Schema(description = "月产值(万元)")
    private BigDecimal monthlyProduction;

    @Schema(description = "年份")
    private Integer yearName;

    @Schema(description = "月份")
    private Integer monthName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "部门班组id")
    private String deptId;

    @Schema(description = "计划产量'")
    private BigDecimal plannedProduction;

    @Schema(description = "款式id'")
    private String modelId;

    @Schema(description = "款号'")
    private String modelCode;

}

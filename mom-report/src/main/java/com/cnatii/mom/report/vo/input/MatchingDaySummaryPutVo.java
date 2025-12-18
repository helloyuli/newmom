package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 配套日产量报表VO
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新配套日产量报表VO")
public class MatchingDaySummaryPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "配套日产量报表主键")
    @NotBlank(message = "配套日产量报表主键不能为空")
    private String id;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "部门id")
    private String deptId;

    @Schema(description = "日期")
    private LocalDate dayDate;

    @Schema(description = "车缝WIP")
    private Integer sewingWip;

    @Schema(description = "配套WIP")
    private Integer supportingWip;

    @Schema(description = "裁剪WIP")
    private Integer cuttingWip;

    @Schema(description = "车缝WIP天数")
    private BigDecimal sewingWipDays;

    @Schema(description = "配送数")
    private Integer deliveryQuantity;

    @Schema(description = "总配套数")
    private Integer totalDeliveryQuantity;

    @Schema(description = "车缝完成数")
    private Integer sewingCompleted;

    @Schema(description = "裁剪完成数")
    private Integer cropCompleted;

    @Schema(description = "日目标量")
    private Integer solarScalar;

}

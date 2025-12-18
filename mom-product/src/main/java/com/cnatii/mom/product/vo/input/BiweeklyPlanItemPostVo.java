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
import java.time.LocalDate;

/**
 * <p>
 * 双周计划明细表VO
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增双周计划明细表VO")
public class BiweeklyPlanItemPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "双周计划主键")
    @NotBlank(message = "双周计划主键不能为空")
    private String productBiweeklyPlanId;

    @Schema(description = "车缝班组主键(产线主键)")
    @NotBlank(message = "车缝班组主键(产线主键)不能为空")
    private String hangerLineId;

    @Schema(description = "车缝班组code")
    @NotBlank(message = "车缝班组code不能为空")
    private String hangerLineCode;

    @Schema(description = "车缝班组name")
    @NotBlank(message = "车缝班组name不能为空")
    private String hangerLineName;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式code")
    @NotBlank(message = "款式code不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色(货号颜色)")
    @NotBlank(message = "颜色(货号颜色)不能为空")
    private String colour;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer serialNumber;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "计划总件数")
    @NotNull(message = "计划总件数不能为空")
    private Integer number;

    @Schema(description = "计划时间")
    @NotNull(message = "计划时间不能为空")
    private LocalDate plantTime;

    @Schema(description = "星期 1,2..,7")
    @NotNull(message = "星期 1,2..,7不能为空")
    private Integer week;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "模板配送时间(同模板配送状态)")
    private LocalDate templateDeliveryTime;

    @Schema(description = "实际配送时间(车间配送时间)")
    private LocalDate realityDeliveryTime;
}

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
 * 双周计划表VO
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
@Schema(description = "新增双周计划表VO")
public class BiweeklyPlanPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "车缝班组主键(产线主键)")
    @NotBlank(message = "车缝班组主键(产线主键)不能为空")
    private String hangerLineId;

    @Schema(description = "车缝班组code")
    @NotBlank(message = "车缝班组code不能为空")
    private String hangerLineCode;

    @Schema(description = "车缝班组name")
    @NotBlank(message = "车缝班组name不能为空")
    private String hangerLineName;

    @Schema(description = "计划总件数")
    @NotNull(message = "计划总件数不能为空")
    private Integer plantNumber;

    @Schema(description = "计划创建(更新)时间")
    @NotNull(message = "计划创建(更新)时间不能为空")
    private LocalDate plantRefreshTime;

    @Schema(description = "已排计划截止日期")
    @NotNull(message = "已排计划截止日期不能为空")
    private LocalDate plantEndTime;

    @Schema(description = "计划类型  1-双周计划")
    @NotNull(message = "计划类型  1-双周计划不能为空")
    private Integer plantType;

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

    @Schema(description = "部门班组id")
    private String deptId;

    @Schema(description = "部门班组名称")
    private String deptName;

}

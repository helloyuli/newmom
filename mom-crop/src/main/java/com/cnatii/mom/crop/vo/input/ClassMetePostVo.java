package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪班组分配VO
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪班组分配VO")
public class ClassMetePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String itemColour;

    @Schema(description = "数量")
    @NotNull(message = "数量不能为空")
    private Integer number;

    @Schema(description = "裁剪计划id")
    @NotBlank(message = "裁剪计划id不能为空")
    private String cropPlanId;

    @Schema(description = "裁剪计划单号")
    @NotBlank(message = "裁剪计划单号不能为空")
    private String cropPlanNo;

    @Schema(description = "裁次数量")
    @NotNull(message = "裁次数量不能为空")
    private Integer cropNumber;

    @Schema(description = "上市时间")
    @NotNull(message = "上市时间不能为空")
    private LocalDateTime launchTime;

    @Schema(description = "裁片需求时间")
    @NotNull(message = "裁片需求时间不能为空")
    private LocalDateTime cropNeedTime;

    @Schema(description = "状态:0待分配,1已分配")
    @NotNull(message = "状态:0待分配,1已分配不能为空")
    private Byte status;

    @Schema(description = "部门主键")
    @NotBlank(message = "部门主键不能为空")
    private String deptId;

    @Schema(description = "部门名字")
    @NotBlank(message = "部门名字不能为空")
    private String deptName;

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

}

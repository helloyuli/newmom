package com.cnatii.mom.product.vo.input;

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
 * 工序派工员工表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工序派工员工表VO")
public class ModelAnalysisDispatchProcessPersonPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "派工主键")
    @NotBlank(message = "派工主键不能为空")
    private String dispatchId;

    @Schema(description = "派工工序主键")
    @NotBlank(message = "派工工序主键不能为空")
    private String dispatchProcessId;

    @Schema(description = "启用标识(0-关闭,1-启用)")
    @NotNull(message = "启用标识(0-关闭,1-启用)不能为空")
    private Boolean openFlag;

    @Schema(description = "部门主键")
    @NotBlank(message = "部门主键不能为空")
    private String deptId;

    @Schema(description = "部门名称")
    @NotBlank(message = "部门名称不能为空")
    private String deptName;

    @Schema(description = "员工主键")
    @NotBlank(message = "员工主键不能为空")
    private String userId;

    @Schema(description = "员工名称")
    @NotBlank(message = "员工名称不能为空")
    private String userName;

    @Schema(description = "员工工号")
    @NotBlank(message = "员工工号不能为空")
    private String userWorkNo;

    @Schema(description = "分配比例")
    @NotNull(message = "分配比例不能为空")
    private BigDecimal allocationRatio;

}

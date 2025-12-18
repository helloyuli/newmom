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
 * 补裁计划明细表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增补裁计划明细表VO")
public class RestockPlanDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划主键")
    @NotBlank(message = "裁剪计划主键不能为空")
    private String cropPlanId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "班组主键")
    private String deptId;

    @Schema(description = "班组名称")
    private String deptName;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer sortNumber;

    @Schema(description = "编号")
    @NotBlank(message = "编号不能为空")
    private String code;

    @Schema(description = "补裁数量")
    private Integer restockNum;

    @Schema(description = "是否新增辅料(0否|是)")
    private Boolean isAddAccessory;

    @Schema(description = "责任人名称")
    private String responsiblePersonName;

    @Schema(description = "备注")
    private String remark;

}

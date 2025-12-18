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
import java.math.BigDecimal;

/**
 * <p>
 * 裁剪计划主表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪计划主表VO")
public class CropPlanRestockDetailsPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "序号")
    private Integer number;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer serialNumber;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "补裁数量")
    @NotNull(message = "补裁数量不能为空")
    private Integer restockNum;

    @Schema(description = "开始编号")
    @NotNull(message = "编号不能为空")
    private Integer startNum;

    @Schema(description = "结束编号")
    @NotNull(message = "编号不能为空")
    private Integer endNum;

    @Schema(description = "编号")
    private String code;

    @Schema(description = "责任人")
    private String responsiblePersonName;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "是否新增辅料(0否|是)")
    private Boolean isAddAccessory;

    @Schema(description = "班组主键")
    private String deptId;

    @Schema(description = "班组名称")
    private String deptName;
}

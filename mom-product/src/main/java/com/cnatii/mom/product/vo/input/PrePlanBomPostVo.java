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
 * 产前计划-bomVO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增产前计划-bomVO")
public class PrePlanBomPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "产前计划主键")
    @NotBlank(message = "产前计划主键不能为空")
    private String planId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "bom主键")
    @NotBlank(message = "bom主键不能为空")
    private String bomId;

    @Schema(description = "使用部位")
    @NotBlank(message = "使用部位不能为空")
    private String usedPart;

    @Schema(description = "材料名称(基础数据-物料name)")
    @NotBlank(message = "材料名称(基础数据-物料name)不能为空")
    private String materialName;

    @Schema(description = "单耗")
    @NotNull(message = "单耗不能为空")
    private BigDecimal singleConsump;

    @Schema(description = "单位")
    @NotBlank(message = "单位不能为空")
    private String unit;

    @Schema(description = "数量")
    @NotNull(message = "数量不能为空")
    private Integer quantity;

    @Schema(description = "实际领料")
    @NotNull(message = "实际领料不能为空")
    private BigDecimal actureMaterialConsump;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String memo;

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

    @Schema(description = "成衣色")
    private String readyToWearColor;

    @Schema(description = "类别")
    private String category;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "幅宽")
    private String width;

    @Schema(description = "克重")
    private String weight;

    @Schema(description = "布料颜色")
    private String colourDetails;

    @Schema(description = "规格")
    private String specs;

}

package com.cnatii.mom.pdm.vo.input;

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
 * pdm物料档案VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增pdm物料档案VO")
public class MaterialPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "物料id")
    @NotBlank(message = "物料id不能为空")
    private String dataMaterialId;

    @Schema(description = "物料代码")
//    @NotBlank(message = "物料代码不能为空")
    private String materialCode;

    @Schema(description = "物料名称")
//    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "供应商主键")
//    @NotBlank(message = "供应商主键不能为空")
    private String customerId;

    @Schema(description = "供应商名称")
//    @NotBlank(message = "供应商名称不能为空")
    private String customerName;

    @Schema(description = "颜色")
//    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "库存数量")
    @NotNull(message = "库存数量不能为空")
    private Integer inventoryNumber;

    @Schema(description = "计量单位")
//    @NotBlank(message = "计量单位不能为空")
    private String unit;

    @Schema(description = "计量单位名称")
//    @NotBlank(message = "计量单位名称不能为空")
    private String unitName;

    @Schema(description = "采购单位")
    private String purchaseUnit;

    @Schema(description = "规格")
//    @NotBlank(message = "规格不能为空")
    private String specs;

    @Schema(description = "入库来源类型(1-采购入库 5-其他)")
    private Integer sourceType;
//
//    @Schema(description = "大类名称")
////    @NotBlank(message = "大类名称不能为空")
//    private String bigCategoryName;

    @Schema(description = "备注")
//    @NotBlank(message = "备注不能为空")
    private String memo;


}

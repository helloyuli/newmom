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
 * 物料领料明细VO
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
@Schema(description = "新增物料领料明细VO")
public class MaterialPickingDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;



    @Schema(description = "物料单明细主键")
    @NotBlank(message = "物料单明细主键不能为空")
    private String pdmMaterialId;

    @Schema(description = "物料编码")
//    @NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料名称")
//    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "领料人")
    @NotBlank(message = "领料人不能为空")
    private String picker;

//    @Schema(description = "领料人名称")
//    @NotBlank(message = "领料人名称不能为空")
//    private String pickerName;

    @Schema(description = "库存数量")
    @NotNull(message = "库存数量不能为空")
    private Integer inventoryNumber;

    @Schema(description = "出库数量")
    @NotNull(message = "出库数量不能为空")
    private Integer outboundNumber;

    @Schema(description = "剩余数量")
//    @NotNull(message = "剩余数量不能为空")
    private Integer surplusNumber;

//    @Schema(description = "创建人")
//    @NotBlank(message = "创建人不能为空")
//    private String creator;
//
//    @Schema(description = "创建人名称")
//    @NotBlank(message = "创建人名称不能为空")
//    private String createName;
//
//    @Schema(description = "修改人")
//    @NotBlank(message = "修改人不能为空")
//    private String updater;
//
//    @Schema(description = "修改人名称")
//    @NotBlank(message = "修改人名称不能为空")
//    private String updateName;

}

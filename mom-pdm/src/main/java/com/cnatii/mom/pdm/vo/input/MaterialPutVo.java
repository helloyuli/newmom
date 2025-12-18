package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "更新pdm物料档案VO")
public class MaterialPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "物料档案主键")
    @NotBlank(message = "物料档案主键不能为空")
    private String id;

    @Schema(description = "租户主键")
    private String tenantId;

    @Schema(description = "物料id")
    private String dataMaterialId;

    @Schema(description = "物料代码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "供应商主键")
    private String customerId;

    @Schema(description = "供应商名称")
    private String customerName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "库存数量")
    private Integer inventoryNumber;

    @Schema(description = "计量单位")
    private String unit;

    @Schema(description = "计量单位名称")
    private String unitName;

    @Schema(description = "采购单位")
    private String purchaseUnit;

    @Schema(description = "规格")
    private String specs;

    @Schema(description = "入库来源类型(1-采购入库 5-其他)")
    private Integer sourceType;

    @Schema(description = "大类名称")
    private String bigCategoryName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}

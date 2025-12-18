package com.cnatii.mom.wms.vo.input;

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
 * WMS库存表VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增WMS库存表VO")
public class StockReceiptPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "仓库id")
    @NotBlank(message = "仓库id不能为空")
    private String warehouseId;

    @Schema(description = "库区id")
    @NotBlank(message = "库区id不能为空")
    private String areaId;

    @Schema(description = "库位id")
    @NotBlank(message = "库位id不能为空")
    private String locationId;

    @Schema(description = "最低库存")
    @NotNull(message = "最低库存不能为空")
    private BigDecimal minStock;

    @Schema(description = "库存数量")
    @NotNull(message = "库存数量不能为空")
    private BigDecimal stockQuantity;

    @Schema(description = "最高库存")
    @NotNull(message = "最高库存不能为空")
    private BigDecimal maxStock;

    @Schema(description = "入库人")
    @NotBlank(message = "入库人不能为空")
    private String inputUserName;

    @Schema(description = "入库人id")
    @NotBlank(message = "入库人id不能为空")
    private String inputUserId;

    @Schema(description = "入库时间")
    @NotNull(message = "入库时间不能为空")
    private LocalDateTime inputTime;

    @Schema(description = "物料编号")
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;

    @Schema(description = "物料名称")
    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remarks;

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

package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 成品仓装箱区表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增成品仓装箱区表VO")
public class PackingAreaPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "色域信息")
    @NotBlank(message = "色域信息不能为空")
    private String colourDetails;

    @Schema(description = "箱码状态")
    @NotBlank(message = "箱码状态不能为空")
    private String caseCodeStatus;

    @Schema(description = "装箱类型")
    @NotBlank(message = "装箱类型不能为空")
    private String packingType;

    @Schema(description = "箱码")
    @NotBlank(message = "箱码不能为空")
    private String caseCode;

    @Schema(description = "采购订单号")
    @NotBlank(message = "采购订单号不能为空")
    private String poNum;

    @Schema(description = "行号")
    @NotBlank(message = "行号不能为空")
    private String rowNo;

    @Schema(description = "箱号")
    @NotNull(message = "箱号不能为空")
    private Integer caseNo;

    @Schema(description = "品名主键")
    @NotBlank(message = "品名主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品名")
    @NotBlank(message = "品名不能为空")
    private String styleClassifyName;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "箱规")
    @NotBlank(message = "箱规不能为空")
    private String boxGauge;

    @Schema(description = "装箱量")
    @NotNull(message = "装箱量不能为空")
    private Integer packingQuantity;

    @Schema(description = "总装箱量")
    @NotNull(message = "总装箱量不能为空")
    private Integer totalPackingQuantity;

    @Schema(description = "衣服条形码")
    @NotBlank(message = "衣服条形码不能为空")
    private String clothingBarcode;

    @Schema(description = "重量")
    @NotNull(message = "重量不能为空")
    private BigDecimal weight;

    @Schema(description = "装箱日期")
    @NotNull(message = "装箱日期不能为空")
    private LocalDate packingDate;

    @Schema(description = "入库状态(0-未入库|1-待入库|2-已入库)")
    @NotNull(message = "入库状态(0-未入库|1-待入库|2-已入库)不能为空")
    private Integer stockStatus;

    @Schema(description = "出库状态(0-待出库|1-已出库)")
    @NotNull(message = "出库状态(0-待出库|1-已出库)不能为空")
    private Boolean outStatus;

    @Schema(description = "出货状态(0-待出货|1-已出货)")
    private Boolean shippingStatus;


    @Schema(description = "出库件数")
    @NotNull(message = "出库件数不能为空")
    private Integer outQuantity;

    @Schema(description = "库区主键")
    private String warehouseAreaId;

    @Schema(description = "库区名称")
    private String warehouseAreaName;

    @Schema(description = "出货日期")
    private LocalDate shippingDate;

    @Schema(description = "入库日期")
    private LocalDate receiptDate;

}

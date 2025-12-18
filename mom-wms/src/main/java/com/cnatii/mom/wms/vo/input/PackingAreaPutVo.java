package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "更新成品仓装箱区表VO")
public class PackingAreaPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "箱码状态")
    private String caseCodeStatus;

    @Schema(description = "装箱类型")
    private String packingType;

    @Schema(description = "箱码")
    private String caseCode;

    @Schema(description = "采购订单号")
    private String poNum;

    @Schema(description = "行号")
    private String rowNo;

    @Schema(description = "箱号")
    private Integer caseNo;

    @Schema(description = "品名主键")
    private String styleClassifyId;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "箱规")
    private String boxGauge;

    @Schema(description = "装箱量")
    private Integer packingQuantity;

    @Schema(description = "总装箱量")
    private Integer totalPackingQuantity;

    @Schema(description = "衣服条形码")
    private String clothingBarcode;

    @Schema(description = "重量")
    private BigDecimal weight;

    @Schema(description = "装箱日期")
    private LocalDate packingDate;

    @Schema(description = "入库状态(0-未入库|1-待入库|2-已入库)")
    private Integer stockStatus;

    @Schema(description = "出库状态(0-待出库|1-已出库)")
    private Boolean outStatus;

    @Schema(description = "出货状态(0-待出货|1-已出货)")
    private Boolean shippingStatus;

    @Schema(description = "出库件数")
    private Integer outQuantity;

    @Schema(description = "库区主键")
    private String warehouseAreaId;

    @Schema(description = "库区名称")
    private String warehouseAreaName;

}

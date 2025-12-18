package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "WMS库存表VO")
public class StockReceiptGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "库存id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "仓库id")
    private String warehouseId;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "库区id")
    private String areaId;

    @Schema(description = "库区名称")
    private String areaName;

    @Schema(description = "库位id")
    private String locationId;

    @Schema(description = "库位名称")
    private String locationName;

    @Schema(description = "最低库存")
    private BigDecimal minStock;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "最高库存")
    private BigDecimal maxStock;

    @Schema(description = "入库人")
    private String inputUserName;

    @Schema(description = "入库人id")
    private String inputUserId;

    @Schema(description = "入库时间")
    private LocalDateTime inputTime;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款式id")
    private String modelId;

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
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "出库数量")
    private BigDecimal outboundQuantity;

    @Schema(description = "调拨数量")
    private BigDecimal transferQuantity;

    @Schema(description = "库存年龄")
    private long stockAge;

    @Schema(description = "盘点人名称")
    private String stockTakingName;

    @Schema(description = "盘点时间")
    private LocalDateTime stockTakingTime;

    @Schema(description = "盘点库存")
    private BigDecimal stocktakingQuantity;

}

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
 * 库存详情表VO
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "库存详情表VO")
public class StockDetailsReceiptGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "库存详情id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "库存主表id")
    private String stockReceiptId;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "入库单id")
    private String inReceiptId;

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

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "调拨数量")
    private BigDecimal transferQuantity;

    @Schema(description = "关联采购行号")
    private String procureBatchCode;

    @Schema(description = "出库数量")
    private BigDecimal outboundQuantity;

    @Schema(description = "品名")
    private String styleClassifyName;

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

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "供应商")
    private String customer;

    @Schema(description = "外观检验结果(1:合格2:不合格3:让步接收)")
    private String appearanceQualityResult;

    @Schema(description = "外观处理方式")
    private String appearanceQualityDispose;

    @Schema(description = "异常分类(来源:数据字典)1,2,3")
    private String abnormalClassification;

    @Schema(description = "外观处理方式")
    private String abnormalDescription;

    @Schema(description = "理化检验结果(1:合格2:不合格)")
    private String chemicalQualityResult;

    @Schema(description = "理化处理方式")
    private String chemicalQualityDispose;

    @Schema(description = "关联采购订单编号")
    private String procureCode;

    @Schema(description = "是否生成退货标识(0:否 1:是)")
    private Integer returnStatus;
}

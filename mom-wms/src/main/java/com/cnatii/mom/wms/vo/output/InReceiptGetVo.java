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
 * WMS入库单主表VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS入库单主表VO")
public class InReceiptGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "入库单id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "收货单主键")
    private String deliveryId;

    @Schema(description = "入库单编号")
    private String inReceiptCode;

    @Schema(description = "入库类型")
    private String inReceiptType;

    @Schema(description = "入库类型Name")
    private String inReceiptTypeName;

    @Schema(description = "入库数量")
    private BigDecimal inQuantity;

    @Schema(description = "免费入库数量")
    private BigDecimal freeInQuantity;

    @Schema(description = "仓库主键")
    private String warehouseId;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "库区主键")
    private String areaId;

    @Schema(description = "库区名称")
    private String areaName;

    @Schema(description = "库位主键")
    private String locationId;

    @Schema(description = "库位名称")
    private String locationName;

    @Schema(description = "入库状态")
    private Integer inStatus;

    @Schema(description = "入库状态Name")
    private String inStatusName;

    @Schema(description = "入库时间")
    private LocalDateTime inTime;

    @Schema(description = "入库人")
    private String inUserName;

    @Schema(description = "入库人id")
    private String inUserId;

    @Schema(description = "关联采购订单编号")
    private String procureCode;

    @Schema(description = "关联采购订单批次号")
    private String procureBatchCode;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "收货数量")
    private BigDecimal deliverySum;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "包装信息")
    private String packaging;

    @Schema(description = "等级(ABCD)")
    private String grade;

    @Schema(description = "价格")
    private BigDecimal price;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "物料类型Name (1:面料 2:辅料)")
    private String materialTypeName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "检验按钮状态(1:可用 0:不可用)")
    private Integer btnsStatus;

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

    @Schema(description = "发货人")
    private String deliveryShipper;

    @Schema(description = "发货时间")
    private LocalDateTime deliveryTime;

    @Schema(description = "发货单id")
    private String shippingOrderId;

    @Schema(description = "收货单号")
    private String deliveryNo;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "外观检验结果Name(1:合格2:不合格3:让步接收)")
    private String appearanceQualityResultName;

    @Schema(description = "外观检验状态Name(1:已检验0:未检验)")
    private String appearanceQualityStatusName;

    @Schema(description = "理化检验状态Name(1:已检验0:未检验)")
    private String chemicalQualityStatusName;

    @Schema(description = "理化检验结果Name(1:合格2:不合格)")
    private String chemicalQualityResultName;

}

package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * WMS收货单主表VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS收货单主表VO")
public class DeliveryReceiptGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "收货单id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "收货单号")
    private String deliveryNo;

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

    @Schema(description = "物料类型Name")
    private String materialTypeName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "收货状态(1:已收货|0:待收货)")
    private Boolean deliveryStatus;

    @Schema(description = "收货状态Name(1:已收货|0:待收货)")
    private String deliveryStatusName;
    private String deliveryStatusName_color;

    @Schema(description = "检验状态(1:合格2:不合格3:让步接收)")
    private Integer qualityStatus;

    @Schema(description = "检验状态Name(1:合格2:不合格3:让步接收)")
    private String qualityStatusName;

    @Schema(description = "处理方式")
    private String qualityDispose;

    @Schema(description = "是否松布(1:是 0:否)")
    private Boolean relaxClothStatus;

    @Schema(description = "是否松布Name(1:是 0:否)")
    private String relaxClothStatusName;

    @Schema(description = "松布天数")
    private Integer relaxClothDays;

    @Schema(description = "收货人")
    private String deliveryUser;

    @Schema(description = "收货日期")
    private LocalDate deliveryDate;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "确认收货按钮状态(1:可用 0:不可用)")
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

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "发货人")
    private String deliveryShipper;

    @Schema(description = "发货时间")
    private LocalDateTime deliveryTime;

    @Schema(description = "发货单编号")
    private String shippingOrderNumber;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "发货单id")
    private String shippingOrderId;

    @Schema(description = "采购数量")
    private BigDecimal purchaseQuantity;

    @Schema(description = "剩余数量")
    private BigDecimal residueQuantity;

    @Schema(description = "入库数量")
    private BigDecimal inQuantity;

    @Schema(description = "物料二维码")
    private String materialQrCode;

    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;

    @Schema(description = "到货日期")
    private LocalDate arrivalDate;

    @Schema(description = "卷数")
    private Integer numberOfVolumes;

    @Schema(description = "栈板编号")
    private String palletNumber;

    @Schema(description = "栈板分配人")
    private String allocationPersonnel;

    @Schema(description = "栈板分配时间")
    private LocalDateTime allocationTime;
}

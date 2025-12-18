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
@Schema(description = "更新WMS收货单主表VO")
public class DeliveryReceiptPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "收货单id")
    private String id;

    @Schema(description = "收货单id集合")
    private List<String> idList;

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

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "收货状态(1:已收货|0:待收货)")
    private Boolean deliveryStatus;

    @Schema(description = "检验状态(1:合格2:不合格3:让步接收)")
    private Integer qualityStatus;

    @Schema(description = "处理方式")
    private String qualityDispose;

    @Schema(description = "是否松布(1:是 0:否)")
    private Boolean relaxClothStatus;

    @Schema(description = "松布天数")
    private Integer relaxClothDays;

    @Schema(description = "收货人")
    private String deliveryUser;

    @Schema(description = "收货日期")
    private LocalDate deliveryDate;

    @Schema(description = "确认收货按钮状态(1:可用 0:不可用)")
    private Integer btnsStatus;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "发货单详情id集合")
    private List<String> shippingOrderDetailsIds;

    @Schema(description = "发货单id")
    private String shippingOrderId;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "是否急单(1-是,0-否)")
    private Boolean urgentFlag;

    @Schema(description = "栈板编号")
    private String palletNumber;

    @Schema(description = "栈板分配人")
    private String allocationPersonnel;

    @Schema(description = "栈板分配时间")
    private LocalDateTime allocationTime;

}

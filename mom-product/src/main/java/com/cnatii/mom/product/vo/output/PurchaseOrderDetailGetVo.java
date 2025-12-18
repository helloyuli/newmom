package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.PurchaseDetailRateViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 采购订单明细表VO
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "采购订单明细表VO")
public class PurchaseOrderDetailGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "采购订单明细主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "订单主键")
    private String orderId;

    @Schema(description = "销售订单号")
    private String salesOrderNo;

    @Schema(description = "采购销售单主键")
    private String procurementOrderId;

    @Schema(description = "待采订单货号主键")
    private String purchaseOrderArticleId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "行号")
    private Integer rowNo;

    @Schema(description = "预估数量")
    private Long estimatedQuantity;

    @Schema(description = "预下单数量")
    private Long preOrderQuantity;

    @Schema(description = "精准数量")
    private Long accurateQuantity;

    @Schema(description = "合计数量")
    private Long sumQuantity;

    @Schema(description = "库存数量")
    private Long stockQuantity;

    @Schema(description = "扣减库存数量")
    private Long deductStockQuantity;

    @Schema(description = "材料厂")
    private String materialsFactory;

    @Schema(description = "商品编号")
    private String productCode;

    @Schema(description = "材料名称")
    private String materialName;

    @Schema(description = "颜色部位")
    private String colorPart;

    @Schema(description = "对色标准")
    private String colorComparisonStandard;

    @Schema(description = "撞色信息")
    private String clashingColorInformation;

    @Schema(description = "用法部位")
    private String usePart;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "单价")
    private BigDecimal price;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "成分")
    private String ingredient;

    @Schema(description = "纱支")
    private String yarnCount;

    @Schema(description = "幅宽")
    private BigDecimal fabricWidth;

    @Schema(description = "克重")
    private BigDecimal grammage;

    @Schema(description = "密度")
    private String density;

    @Schema(description = "面料功能性")
    private String fabricFunctionality;

    @Schema(description = "面料后整理")
    private String fabricFinish;

    @Schema(description = "印绣花性质")
    private String printProperties;

    @Schema(description = "印绣花温度")
    private Integer printTemperature;

    @Schema(description = "面料评审意见")
    private String fabricCheckMemo;

    @Schema(description = "面料匹配颜色")
    private String fabricColorMatch;

    @Schema(description = "原款号")
    private String originalModelCode;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "批板信息")
    private String batchBoardInformation;

    @Schema(description = "条件")
    private String orderCondition;

    @Schema(description = "损耗")
    private BigDecimal wastage;

    @Schema(description = "订单状态")
    private Byte orderStatus;

    @Schema(description = "缸号")
    private Integer vatNumber;

    @Schema(description = "结算方式代码")
    private String paymentMethodCode;

    @Schema(description = "结算方式中文")
    private String paymentMethodStr;

    @Schema(description = "采购时间")
    private LocalDateTime purchaseTime;

    @Schema(description = "采购人")
    private String purchasePerson;

    @Schema(description = "采购人名称")
    private String purchasePersonName;

    @Schema(description = "国家")
    private String countryName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "品名")
    private String styleClassifyName;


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

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "物料编号")
    private String materialNo;

    @Schema(description = "下单料率")
    private BigDecimal orderConverRate;

    @Schema(description = "料率(系统)")
    private BigDecimal systemRate;

    @Schema(description = "料率(OK)")
    private BigDecimal tureRate;

    @Schema(description = "料率列表")
    private List<PurchaseDetailRateViewDto> rateList;

    @Schema(description = "成衣数")
    private Long finishQuantity;

    @Schema(description = "材料要求配套期")
    private LocalDateTime materialSyncDeadline;

    @Schema(description = "材料配套交货期")
    private LocalDateTime coordinateMaterialDeliveryDate;

    @Schema(description = "首回交期")
    private LocalDateTime firstDeliveryDate;

    @Schema(description = "跟进交期")
    private LocalDateTime deliveryScheduleTracking;

    @Schema(description = "要求最晚材料配套期")
    private LocalDateTime latestMaterialDate;

    @Schema(description = "采购订单编号")
    private String purchaseOrderNumber;

    @Schema(description = "采购申请单号")
    private String requestNumber;

    @Schema(description = "采购申请单主键")
    private String requestOrderId;

    @Schema(description = "下单数")
    private BigDecimal orderConverNumber;

    @Schema(description = "成衣厂复期")
    private String clothesFacDate;

    @Schema(description = "成衣厂复材料期")
    private String fabricFacDate;

    @Schema(description = "是否免费")
    private String freeFlag;

    @Schema(description = "订单状态名称")
    private String orderStatusName;

    @Schema(description = "驳回状态")
    private Integer rejectFlag;

    @Schema(description = "邮件发送次数")
    private Integer frequency;

    @Schema(description = "入库回传SAP所需凭证字段EBELN,EBELP")
    private String ebelnEbelp;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "订单类型")
    private String requestType;

}

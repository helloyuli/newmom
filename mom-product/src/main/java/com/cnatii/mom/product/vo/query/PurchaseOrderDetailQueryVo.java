package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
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
public class PurchaseOrderDetailQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "采购订单明细主键")
    private String id;

    @Schema(description = "采购订单明细主键列表")
    private List<String> idList;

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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "销售单主键列表")
    private List<String> orderIdList;

    @Schema(description = "采购销售单主键")
    private String procurementOrderId;

    @Schema(description = "采购销售单主键列表")
    private List<String> procurementOrderIdList;

    @Schema(description = "采购订单编号")
    private String purchaseOrderNumber;

    @Schema(description = "采购申请单号")
    private String requestNumber;

    @Schema(description = "采购申请单主键")
    private String requestOrderId;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailCode;

    @Schema(description = "采购时间查询区间")
    private List<String> sendingTimeList;

    @Schema(description = "品牌主键列表")
    private List<String> brandIdList;

    @Schema(description = "阶段")
    private List<String> stageDictionaryDetailCodeList;
}

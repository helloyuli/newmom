package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * 采购订单明细表
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PurchaseOrderDetail extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 采购订单明细主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 采购销售单主键
     * */
    private String procurementOrderId;

    /**
     * 待采订单货号主键
     * */
    private String purchaseOrderArticleId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 行号
     */
    private Integer rowNo;

    /**
     * 库存数量
     */
    private Long stockQuantity;

    /**
     * 扣减库存数量
     */
    private Long deductStockQuantity;

    /**
     * 材料厂
     */
    private String materialsFactory;

    /**
     * 商品编号
     */
    private String productCode;

    /**
     * 材料名称
     */
    private String materialName;

    /**
     * 颜色部位
     */
    private String colorPart;

    /**
     * 对色标准
     */
    private String colorComparisonStandard;

    /**
     * 撞色信息
     */
    private String clashingColorInformation;

    /**
     * 用法部位
     */
    private String usePart;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 单价
     */
    private BigDecimal price;

    /**
     * 单位
     */
    private String unit;

    /**
     * 成分
     */
    private String ingredient;

    /**
     * 纱支
     */
    private String yarnCount;

    /**
     * 幅宽
     */
    private BigDecimal fabricWidth;

    /**
     * 克重
     */
    private BigDecimal grammage;

    /**
     * 密度
     */
    private String density;

    /**
     * 面料功能性
     */
    private String fabricFunctionality;

    /**
     * 面料后整理
     */
    private String fabricFinish;

    /**
     * 印绣花性质
     */
    private String printProperties;

    /**
     * 印绣花温度
     */
    private Integer printTemperature;

    /**
     * 面料评审意见
     */
    private String fabricCheckMemo;

    /**
     * 面料匹配颜色
     */
    private String fabricColorMatch;

    /**
     * 原款号
     */
    private String originalModelCode;

    /**
     * 备注
     */
    private String memo;

    /**
     * 批板信息
     */
    private String batchBoardInformation;

    /**
     * 条件
     */
    private String orderCondition;

    /**
     * 损耗
     */
    private BigDecimal wastage;

    /**
     * 订单状态
     */
    private Byte orderStatus;

    /**
     * 缸号
     */
    private Integer vatNumber;

    /**
     * 结算方式代码
     */
    private String paymentMethodCode;

    /**
     * 结算方式中文
     */
    private String paymentMethodStr;

    /**
     * 采购时间
     */
    private LocalDateTime purchaseTime;

    /**
     * 采购人
     */
    private String purchasePerson;

    /**
     * 采购人名称
     */
    private String purchasePersonName;


    /**
     * 物料类型
     * */
    private String materialType;

    /**
     * 物料编号
     * */
    private String materialNo;

    /**
     * 下单料率
     * */
    private BigDecimal orderConverRate;

    /**
     * 成衣数
     * */
    private Long finishQuantity;

    /**
     * 材料要求配套期
     * */
    private LocalDateTime materialSyncDeadline;

    /**
     * 材料配套交货期
     * */
    private LocalDateTime coordinateMaterialDeliveryDate;

    /**
     * 首回交期
     * */
    private LocalDateTime firstDeliveryDate;

    /**
     * 跟进交期
     * */
    private LocalDateTime deliveryScheduleTracking;

    /**
     * 要求最晚材料配套期
     * */
    private LocalDateTime latestMaterialDate;

    /**
     * 采购订单编号
     * */
    private String purchaseOrderNumber;

    /**
     * 采购申请单号
     * */
    private String requestNumber;

    /**
     * 采购申请单主键
     * */
    private String requestOrderId;

    /**
     * 下单数
     * */
    private BigDecimal orderConverNumber;

    /**
     * 驳回状态
     * */
    private Integer rejectFlag;

    /**
     * 入库回传SAP所需凭证字段EBELN,EBELP
     */
    private String ebelnEbelp;
}

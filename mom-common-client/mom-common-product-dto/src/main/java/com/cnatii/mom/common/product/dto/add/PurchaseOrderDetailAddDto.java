package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 采购订单明细表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PurchaseOrderDetailAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     * */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 订单主键
     */
    private String orderId;

    /**
     * 销售订单号
     */
    private String salesOrderNo;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 行号
     */
    private Integer rowNo;

    /**
     * 预估数量
     */
    private Long estimatedQuantity;

    /**
     * 预下单数量
     */
    private Long preOrderQuantity;

    /**
     * 精准数量
     */
    private Long accurateQuantity;

    /**
     * 合计数量
     */
    private Long sumQuantity;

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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 采购销售单主键
     * */
    private String procurementOrderId;

    /**
     * 采购销售单主键列表
     * */
    private List<String> procurementOrderIdList;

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
     * 待采订单货号主键
     * */
    private String purchaseOrderArticleId;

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

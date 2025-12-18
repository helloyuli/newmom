package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 采购订单明细表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PurchaseOrderDetailQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 采购订单明细主键
     */
    private String id;

    /**
     * 采购订单明细主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款号
     */
    private String modelCode;


    /**
     * 款号
     */
    private List<String> modelCodeList;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 销售订单号
     */
    private String salesOrderNo;
    /**
     * 精准匹配
     */
    private String eqSalesOrderNo;

    /**
     * 采购销售单主键
     */
    private String procurementOrderId;
    /**
     * 采购销售单主键
     */
    private String eqProcurementOrderId;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 货号集合
     */
    private List<String> articleNoList;


    /**
     * 行号
     */
    private Integer rowNo;

    /**
     * 行号集合
     */
    private List<Integer> rowNoList;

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
     * 精准匹配
     */
    private String eqMaterialsFactory;
    /**
     * 材料厂集合
     */
    private List<String> materialsFactoryList;

    /**
     * 商品编号
     */
    private String productCode;
    /**
     * 精准匹配
     */
    private String eqProductCode;

    /**
     * 材料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 面料编号集合
     */
    private List<String> materialNoList;

    /**
     * 颜色部位
     */
    private String colorPart;
    /**
     * 精准匹配
     */
    private String eqColorPart;

    /**
     * 对色标准
     */
    private String colorComparisonStandard;
    /**
     * 精准匹配
     */
    private String eqColorComparisonStandard;

    /**
     * 撞色信息
     */
    private String clashingColorInformation;
    /**
     * 精准匹配
     */
    private String eqClashingColorInformation;

    /**
     * 用法部位
     */
    private String usePart;
    /**
     * 精准匹配
     */
    private String eqUsePart;

    /**
     * 部位代码
     */
    private String partCode;
    /**
     * 精准匹配
     */
    private String eqPartCode;

    /**
     * 单价
     */
    private BigDecimal price;

    /**
     * 单位
     */
    private String unit;
    /**
     * 精准匹配
     */
    private String eqUnit;

    /**
     * 成分
     */
    private String ingredient;
    /**
     * 精准匹配
     */
    private String eqIngredient;

    /**
     * 纱支
     */
    private String yarnCount;
    /**
     * 精准匹配
     */
    private String eqYarnCount;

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
     * 精准匹配
     */
    private String eqFabricFunctionality;

    /**
     * 面料后整理
     */
    private String fabricFinish;
    /**
     * 精准匹配
     */
    private String eqFabricFinish;

    /**
     * 印绣花性质
     */
    private String printProperties;
    /**
     * 精准匹配
     */
    private String eqPrintProperties;

    /**
     * 印绣花温度
     */
    private Integer printTemperature;

    /**
     * 面料匹配颜色
     */
    private String fabricColorMatch;
    /**
     * 精准匹配
     */
    private String eqFabricColorMatch;

    /**
     * 原款号
     */
    private String originalModelCode;
    /**
     * 精准匹配
     */
    private String eqOriginalModelCode;

    /**
     * 批板信息
     */
    private String batchBoardInformation;
    /**
     * 精准匹配
     */
    private String eqBatchBoardInformation;

    /**
     * 条件
     */
    private String orderCondition;
    /**
     * 精准匹配
     */
    private String eqOrderCondition;

    /**
     * 损耗
     */
    private BigDecimal wastage;

    /**
     * 订单状态
     */
    private Byte orderStatus;

    /**
     * 订单状态集合
     */
    private List<Byte> orderStatusList;


    /**
     * 缸号
     */
    private Integer vatNumber;

    /**
     * 结算方式代码
     */
    private String paymentMethodCode;
    /**
     * 精准匹配
     */
    private String eqPaymentMethodCode;

    /**
     * 结算方式中文
     */
    private String paymentMethodStr;
    /**
     * 精准匹配
     */
    private String eqPaymentMethodStr;

    /**
     * 采购时间
     */
    private LocalDateTime purchaseTime;

    /**
     * 采购时间起
     */
    private LocalDateTime startPurchaseTime;

    /**
     * 采购时间止
     */
    private LocalDateTime endPurchaseTime;

    /**
     * 采购人
     */
    private String purchasePerson;
    /**
     * 精准匹配
     */
    private String eqPurchasePerson;

    /**
     * 采购人名称
     */
    private String purchasePersonName;
    /**
     * 精准匹配
     */
    private String eqPurchasePersonName;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 采购销售单主键列表
     */
    private List<String> procurementOrderIdList;

    /**
     * 采购订单编号
     */
    @QueryWrapperConfig(field = "purchase_order_number", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String purchaseOrderNumber;
    /**
     * 精准匹配
     */
    private String eqPurchaseOrderNumber;
    /**
     * 采购订单编号集合
     */
    private List<String> purchaseOrderNumberList;

    /**
     * 采购申请单号
     */
    private String requestNumber;
    /**
     * 精准匹配
     */
    private String eqRequestNumber;

    /**
     * 采购申请单主键
     */
    private String requestOrderId;
    /**
     * 精准匹配
     */
    private String eqRequestOrderId;

    /**
     * 采购申请主键列表
     */
    private List<String> requestOrderIdList;

    /**
     * 对外订单查询状态
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean outOrderInfoFlag;

    /**
     * 品名
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyName;

    /**
     * 季度
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * 采购时间查询区间
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> sendingTimeList;

    /**
     * 面料类型
     */
    private String materialType;

    /**
     * 品牌主键列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> brandIdList;

    /**
     * 阶段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> stageDictionaryDetailCodeList;

    /**
     * 供应商id
     */
    @QueryWrapperConfig(ignore = true)
    private String appId;
}

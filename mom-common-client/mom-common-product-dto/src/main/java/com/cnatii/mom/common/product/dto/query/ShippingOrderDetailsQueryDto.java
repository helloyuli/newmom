package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 发货单详情DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ShippingOrderDetailsQueryDto extends CommonQueryDto implements Serializable {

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
     * 发货单详情表主键
     */
    private String id;

    /**
     * 发货单详情表主键列表
     */
    private List<String> idList;

    /**
     * 订单编号
     */
    private String orderNumber;

    /**
     * 订单编号
     */
    private List<String> orderNumberList;

    /**
     * 订单行号
     */
    private Integer orderDetailRowNo;

    /**
     * 订单行号
     */
    private List<Integer> orderDetailRowNoList;

    /**
     * 品名
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

    /**
     * 大货款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 大货款号集合
     */
    private List<String> modelCodeList;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 缸号
     */
    private String deliveryDyelot;
    /**
     * 精准匹配
     */
    private String eqDeliveryDyelot;

    /**
     * 缸号集合
     */
    private List<String> deliveryDyelotList;

    /**
     * 物料类型
     */
    private String materialType;
    /**
     * 精准匹配
     */
    private String eqMaterialType;

    /**
     * 商品编号
     */
    private String productCode;

    /**
     * 物料编号
     */
    private String materialCode;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 用法部位
     */
    private String usePart;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 对色标准
     */
    private String colorComparisonStandard;

    /**
     * 撞色信息
     */
    private String clashingColorInformation;

    /**
     * 采购单价
     */
    private BigDecimal price;

    /**
     * 计量单位
     */
    private String unit;

    /**
     * 采购数量
     */
    private BigDecimal purchaseQuantity;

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
     * 面料匹配颜色
     */
    private String fabricColorMatch;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 发货单主表主键
     */
    private String shippingOrderId;

    /**
     * 发货单主表主键集合
     */
    private List<String> shippingOrderIdList;

    /**
     * 发货单编号
     */
    private String shippingOrderNumber;

    /**
     * 收货状态(1:已收货|0:待收货)
     */
    private Integer deliveryStatus;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 卷号集合
     */
    private List<String> volumeNumberList;

    /**
     * 发货人
     */
    private String deliveryShipper;

    /**
     * 发货时间开始
     */
    private LocalDateTime startDeliveryTime;

    /**
     * 发货时间区间结束
     */
    private LocalDateTime endDeliveryTime;

    /**
     * 查询时间区间
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> authTime;

    /**
     * 到货日期
     */
    private LocalDate arrivalDate;

    /**
     * 到货日期开始
     */
    private LocalDate startArrivalDate;

    /**
     * 到货日期结束
     */
    private LocalDate endArrivalDate;

    /**
     * 供应商物料二维码
     */
    private String supplierQrcode;


    /**
     * 供应商物料二维码集合
     */
    private List<String> supplierQrcodeList;

    /**
     * 供应商id
     */
    @QueryWrapperConfig(ignore = true)
    private String appId;


}

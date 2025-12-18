package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
public class ShippingOrderDetailsModifyDto implements Serializable {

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
     * 发货单详情表主键
     */
    private String id;

    /**
     * 发货单详情表主键集合
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 订单编号
     */
    private String orderNumber;

    /**
     * 订单行号
     */
    private Integer orderDetailRowNo;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 大货款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 缸号
     */
    private String deliveryDyelot;

    /**
     * 物料类型
     */
    private String materialType;

    /**
     * 商品编号
     */
    private String productCode;

    /**
     * 物料编号
     */
    private String materialCode;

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
     * 备注
     */
    private String remark;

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
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 季度
     */
    private String quarterDictionaryDetailName;

    /**
     * 料率ok
     */
    private String materialRateOk;

    /**
     * 发货单主表主键
     */
    private String shippingOrderId;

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
     * 发货人
     */
    private String deliveryShipper;

    /**
     * 发货时间
     */
    private LocalDateTime deliveryTime;

    /**
     * 打印次数
     */
    private Integer printingFrequency;

    /**
     * 到货日期
     */
    private LocalDate arrivalDate;

    /**
     * 供应商物料二维码
     */
    private String supplierQrcode;

    /**
     * 供应商appid
     */
    private String appId;

}

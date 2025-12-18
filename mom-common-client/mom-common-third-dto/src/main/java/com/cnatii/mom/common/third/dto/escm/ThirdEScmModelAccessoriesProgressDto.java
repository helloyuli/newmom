package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ThirdEScmModelAccessoriesProgressDto {
    /**
     * 款号bom主表主键Key
     */
    @JSONField(name = "EscmId")
    private String escmId;
    /**
     * 品牌
     */
    @JSONField(name = "BRAND")
    private String brand;
    /**
     * 季节
     */
    @JSONField(name = "Season")
    private String season;
    /**
     * 阶段
     */
    @JSONField(name = "Stage")
    private String stage;
    /**
     * 业务板块
     */
    @JSONField(name = "Business")
    private String business;
    /**
     * 系列
     */
    @JSONField(name = "Series")
    private String series;
    /**
     * 品名
     */
    @JSONField(name = "ProductName")
    private String productName;
    /**
     * 款号
     */
    @JSONField(name = "Style_No")
    private String Style_no;
    /**
     * 货号
     */
    @JSONField(name = "Style_Num")
    private String articleNo;

    /**
     * 辅料工厂
     */
    @JSONField(name = "Supplier_no")
    private String Supplier;

    /**
     * 辅料编号
     */
    @JSONField(name = "AccNO")
    private String accNO;
    /**
     * 辅料名称
     */
    @JSONField(name = "AccName")
    private String accName;
    /**
     * 辅料类型
     */
    @JSONField(name = "textureNo")
    private String textureNo;

    /**
     * 颜色
     */
    @JSONField(name = "ColorNum")
    private String colorName;
    /**
     * 部位
     */
    @JSONField(name = "AppPart")
    private String appPart;

    /**
     * 下单日期
     */
    @JSONField(name = "Single_Date")
    private String orderDate;

    /**
     * 下单数量
     */
    @JSONField(name = "Order_Qty2")
    private BigDecimal totalNum;

    /**
     * 单位
     */
    @JSONField(name = "Unit")
    private String unit;

    /**
     * 原始复期
     */
    @JSONField(name = "Ori_ComDate")
    private String oriComDate;
    /**
     * 最新复期
     */
    @JSONField(name = "New_Comdate")
    private String newComdate;

    /**
     * 尺寸
     */
    @JSONField(name = "BomAccSize")
    private String bomAccSize;

    /**
     * 收货数量
     */
    @JSONField(name = "GarFac_Rec_Qty")
    private BigDecimal factoryGetNum;
    /**
     * 收货日期
     */
    @JSONField(name = "GarFac_Rec_Date")
    private String factoryGetDate;

}

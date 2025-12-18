package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ThirdEScmAntaModelFabricProgressDto {
    /**
     * 款号bom主表主键Key
     */
    @JSONField(name = "EscmId")
    private String escmId;
    /**
     * 品牌
     */
    @JSONField(name = "Brand")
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
     * 针梭织
     */
    @JSONField(name = "Wove")
    private String wove;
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
     * 故事主题
     */
    @JSONField(name = "Story_topics")
    private String storyTopics;
//    /**
//     * 品名
//     */
//    @JSONField(name = "ProductName")
//    private String productName;
    /**
     * 款号
     */
    @JSONField(name = "StyleNo")
    private String Style_no;
    /**
     * 货号
     */
    @JSONField(name = "StyleNum")
    private String articleNo;

    /**
     * 面料厂
     */
    @JSONField(name = "Supplier")
    private String Supplier;
    /**
     * 商品编号
     */
    @JSONField(name = "MaterialTexture")
    private String materialTexture;
    /**
     * 材料编号
     */
    @JSONField(name = "MaterialsNo")
    private String materialsNo;
    /**
     * 材料名称
     */
    @JSONField(name = "MaterialsName")
    private String materialsName;
//    /**
//     * 后整理
//     */
//    @JSONField(name = "FinishingWay")
//    private String finishingWay;
//    /**
//     * 面料功能性
//     */
//    @JSONField(name = "FunctionalDesc")
//    private String functionalDesc;
    /**
     * 颜色
     */
    @JSONField(name = "ColorName")
    private String colorName;
//    /**
//     * 部位
//     */
//    @JSONField(name = "AppPart")
//    private String appPart;
    /**
     * 部位代码
     */
    @JSONField(name = "PartCode")
    private String partCode;

    /**
     * 下单数量
     */
    @JSONField(name = "PurchaseAmount")
    private BigDecimal purchaseAmount;

    /**
     * 当阶段取数
     */
    @JSONField(name = "StageNum")
    private BigDecimal stageNum;

    /**
     * 发货日期
     */
    @JSONField(name = "SendDate")
    private String sendDate;
    /**
     * 发货数量
     */
    @JSONField(name = "SendNum")
    private String sendNum;
    /**
     * 收货数量
     */
    @JSONField(name = "GetNum")
    private BigDecimal getNum;
    /**
     * 收货日期
     */
    @JSONField(name = "GetNumDate")
    private String getNumDate;
    /**
     * 收货数量
     */
    @JSONField(name = "FactoryGetNum")
    private BigDecimal factoryGetNum;
    /**
     * 收货日期
     */
    @JSONField(name = "FactoryGetDate")
    private String factoryGetDate;

    /**
     * 原始复期
     */
    @JSONField(name = "OriginalDate")
    private String oriComDate;
    /**
     * 最新复期
     */
    @JSONField(name = "NewCheckDate")
    private String newComdate;



}

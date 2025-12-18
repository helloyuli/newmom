package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ThirdEScmModelFabricProgressDto {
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
    /**
     * 后整理
     */
    @JSONField(name = "FinishingWay")
    private String finishingWay;
    /**
     * 面料功能性
     */
    @JSONField(name = "FunctionalDesc")
    private String functionalDesc;
    /**
     * 颜色
     */
    @JSONField(name = "ColorName")
    private String colorName;
    /**
     * 部位
     */
    @JSONField(name = "AppPart")
    private String appPart;
    /**
     * 部位代码
     */
    @JSONField(name = "PartCode")
    private String partCode;

    /**
     * 下单日期
     */
    @JSONField(name = "OrderDate")
    private String orderDate;



    /**
     * 当阶段取数
     */
    @JSONField(name = "StageNum")
    private BigDecimal stageNum;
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
     * 发货缸号
     */
    @JSONField(name = "SendBatchNo")
    private String sendBatchNo;
    /**
     * 材料成分
     */
    @JSONField(name = "Yarn_proportion")
    private String yarn_proportion;
    /**
     * 纱支
     */
    @JSONField(name = "Yarn_period")
    private String yarnPeriod;
    /**
     * 门幅
     */
    @JSONField(name = "Width1")
    private BigDecimal width1;
    /**
     * 克重
     */
    @JSONField(name = "Weight")
    private BigDecimal weight;
    /**
     * 下单数量
     */
    @JSONField(name = "TotalNum")
    private BigDecimal totalNum;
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

}

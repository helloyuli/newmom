package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * ESCM面料信息
 */
@Data
public class ThirdEScmFabricDto {

    /**
     * 品牌
     */
    @JSONField(name = "Brand")
    private String brand;
    /**
     * 阶段
     */
    @JSONField(name = "Stage")
    private String stage;
    /**
     * 季节
     */
    @JSONField(name = "Season")
    private String season;
    /**
     * 品名
     */
    @JSONField(name = "ProductName")
    private String productName;
    /**
     * 系列
     */
    @JSONField(name = "Series")
    private String series;
    /**
     * 货号
     */
    @JSONField(name = "PreStyle_NoNum")
    private String preStyleNoNum;
    /**
     * 大货成衣厂
     */
    @JSONField(name = "PreFactory")
    private String preFactory;
    /**
     * 面料厂
     */
    @JSONField(name = "Fabric_factory")
    private String fabricFactory;
    /**
     * 材料类别
     */
    @JSONField(name = "MaterialsType")
    private String materialsType;
    /**
     * 面料面好
     */
    @JSONField(name = "Fabric_No")
    private String fabricNo;
    /**
     * 面料名称
     */
    @JSONField(name = "Fabric_Name")
    private String fabricName;
    /**
     * 商品编号/质地编号
     */
    @JSONField(name = "texture_No")
    private String textureNo;
    /**
     * 颜色
     */
    @JSONField(name = "PreColorName")
    private String preColorName;
    /**
     * 使用部位
     */
    @JSONField(name = "PartNo")
    private String partNo;
    /**
     * 部位名称
     */
    @JSONField(name = "PartName")
    private String partName;
    /**
     * 质量专项标准
     */
    @JSONField(name = "Quality_Sta")
    private String qualitySta;
    /**
     * 成分
     */
    @JSONField(name = "Yarn_proportion")
    private String yarnProportion;
    /**
     * 纱织
     */
    @JSONField(name = "Yarn_period")
    private String yarnPeriod;
    /**
     * 幅宽
     */
    @JSONField(name = "Width")
    private String width;
    /**
     * 克重
     */
    @JSONField(name = "Weight")
    private String weight;
    /**
     * 功能性
     */
    @JSONField(name = "Functional")
    private String functional;
    /**
     * 面料订单量（打折）
     */
    @JSONField(name = "FabricQty")
    private String fabricQty;
    /**
     * 报价料率
     */
    @JSONField(name = "Urate")
    private String urate;
    /**
     * 报价单位
     */
    @JSONField(name = "PriceUnit")
    private String priceUnit;
    /**
     * 对色标准
     */
    @JSONField(name = "FabricColor_Sta")
    private String fabricColor_Sta;
    /**
     * 材料使用描述
     */
    @JSONField(name = "MaterialDes")
    private String materialDes;
    /**
     * 顺撞色
     */
    @JSONField(name = "DyeColor")
    private String dyeColor;
    /**
     * 后整理方式
     */
    @JSONField(name = "Finishing_way")
    private String finishingWay;
    /**
     * 报价备注
     */
    @JSONField(name = "MemoPriceDl")
    private String memoPriceDl;
    /**
     * 面料匹印颜色
     */
    @JSONField(name = "FMatchColor")
    private String matchColor;
    /**
     * 面料交期
     */
    @JSONField(name = "PlanFabricDate")
    private String planFabricDate;
    /**
     * 密度
     */
    @JSONField(name = "Density")
    private String density;
    /**
     * 面料评审意见
     */
    @JSONField(name = "GroupView_ML")
    private String groupViewML;

    /**
     * 单价
     */
    @JSONField(name = "Price")
    private String price;

    /**
     * 印绣花性质
     */
    @JSONField(name = "IndEmpDlPro")
    private String indEmpDlPro;

    /**
     * 过炉温度
     */
    @JSONField(name = "PrintedOvertem")
    private String printedOvertem;

    /**
     * 面料类型
     */
    @JSONField(name = "MaterialType")
    private String materialType;
}

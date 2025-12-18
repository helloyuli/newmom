package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class ThirdEScmBomMaterialDto {
    /**
     * 单件用量
     */
    @JSONField(name = "menge")
    private String menge;
    /**
     * 开发采购用量
     */
    @JSONField(name = "PurchaseAmount")
    private String purchaseAmount;
    /**
     * 后整理名称
     */
    @JSONField(name = "FinishingWay")
    private String finishingWay;
    /**
     * 后整理编号
     */
    @JSONField(name = "FinishingNo")
    private String finishingNo;
    /**
     * 颜色
     */
    @JSONField(name = "ColorNo")
    private String colorNo;
    /**
     * 物料分类
     */
    @JSONField(name = "MaterialsType")
    private String materialsType;
    /**
     * 商品编号
     */
    @JSONField(name = "MaterialTexture")
    private String materialTexture;
    /**
     * 材料名称
     */
    @JSONField(name = "MaterialName")
    private String materialName;
    /**
     * 材料编号
     */
    @JSONField(name = "MaterialNo")
    private String materialNo;
    /**
     * 材料SAP编号
     */
    @JSONField(name = "MaterialSapCode")
    private String materialSapCode;
    /**
     * 材料使用说明
     */
    @JSONField(name = "MaterialsDesc")
    private String materialsDesc;
    /**
     * 材料厂编码
     */
    @JSONField(name = "SupplierSapCode")
    private String supplierSapCode;
    /**
     * 材料厂
     */
    @JSONField(name = "Supplier")
    private String supplier;
    /**
     * 克重
     */
    @JSONField(name = "Weight")
    private String weight;
    /**
     * 使用部位
     */
    @JSONField(name = "AppPart")
    private String appPart;
    /**
     * 部位代码
     */
    @JSONField(name = "PartCode")
    private String partCode;
    /**
     * 单位
     */
    @JSONField(name = "Unit")
    private String unit;
    /**
     * 幅宽
     */
    @JSONField(name = "MarkWidth")
    private String markWidth;
    /**
     * 成分
     */
    @JSONField(name = "Yarn_period")
    private String yarnPeriod;
    /**
     * 材料的颜色色组
     */
    @JSONField(name = "ColorItems")
    private List<ThirdEScmBomMaterialColorDto> colorItems;
    /**
     * Guid
     */
    @JSONField(name = "Guid")
    private String guid;
    /**
     * 修改时间
     */
    @JSONField(name = "ETime")
    private String eTime;
    /**
     * 功能性名称
     */
    @JSONField(name = "FunctionalNo")
    private String functionalNo;
    /**
     * 功能性编号
     */
    @JSONField(name = "FunctionalDesc")
    private String functionalDesc;
    /**
     * 面料功能性
     */
    @JSONField(name = "MLFunctionalDesc")
    private String fabricFunctionality;

    /**
     * 面料后整理
     */
    @JSONField(name = "MLFinishingWay")
    private String fabricFinish;
}

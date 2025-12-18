package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * ESCM辅料信息
 */
@Data
public class ThirdEScmAccessoriesDto {
    /**
     * 产前款号
     */
    @JSONField(name = "PreStyle_No")
    private String preStyleNo;
    /**
     * 行号
     */
    @JSONField(name = "Rowid")
    private String rowid;
    /**
     * 产前货号序号
     */
    @JSONField(name = "PreStyle_Num")
    private String preStyleNum;
    /**
     * 季节
     */
    @JSONField(name = "PreSeason")
    private String preSeason;
    /**
     * 阶段
     */
    @JSONField(name = "Stage")
    private String stage;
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
     * 开发成衣厂
     */
    @JSONField(name = "Dev_factory")
    private String devFactory;
    /**
     * 大货成衣厂
     */
    @JSONField(name = "Lar_factory")
    private String larFactory;
    /**
     * 产前货号(组合)
     */
    @JSONField(name = "PreStyle_NoNum")
    private String preStyleNoNum;
    /**
     * 产前辅料编号
     */
    @JSONField(name = "Acc_No")
    private String accNo;
    /**
     * 产前辅料名称
     */
    @JSONField(name = "Acc_Name")
    private String accName;
    /**
     * 辅料产前颜色
     */
    @JSONField(name = "PreColor")
    private String preColor;
    /**
     * 采购料率
     */
    @JSONField(name = "PurWaiMaterial")
    private String purWaiMaterial;
    /**
     * 报价料率
     */
    @JSONField(name = "QuoWaiMaterial")
    private String quoWaiMaterial;

    /**
     * 供应商简称
     */
    @JSONField(name = "LSupplier")
    private String lSupplier;

    /**
     * 单价
     */
    @JSONField(name = "PriceX")
    private String priceX;

    /**
     * 部位名称
     */
    @JSONField(name = "PartName")
    private String partName;

    /**
     * 部位代码
     */
    @JSONField(name = "PartNo")
    private String partNo;
}

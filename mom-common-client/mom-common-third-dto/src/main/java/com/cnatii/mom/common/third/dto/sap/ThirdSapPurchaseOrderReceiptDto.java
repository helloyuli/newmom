package com.cnatii.mom.common.third.dto.sap;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;


/**
 * 描述：创建采购订单入库 回传SAP - 采购订单入库回传DTO
 * 创建人: lifuhao
 * 创建时间: 2024/06/29 17:17:34
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdSapPurchaseOrderReceiptDto {
    /**
     * MES单号
     */
    @JSONField(name = "MES_NO")
    private String mesNo;

    /**
     * 采购凭证编号
     */
    @JSONField(name = "EBELN")
    private String ebeln;

    /**
     * 采购凭证的项目编号
     */
    @JSONField(name = "EBELP")
    private String ebelp;

    /**
     * MES采购订单号
     */
    @JSONField(name = "MES_EBELN")
    private String mesEbeln;

    /**
     * MES采购订单行号
     */
    @JSONField(name = "MES_EBELP")
    private String mesEbelp;

    /**
     * 供应商或债权人的帐号
     */
    @JSONField(name = "LIFNR")
    private String lifnr;

    /**
     * 名称 1
     */
    @JSONField(name = "NAME1")
    private String name1;

    /**
     * 物料编号
     */
    @JSONField(name = "MATNR")
    private String matnr;

    /**
     * 物料描述
     */
    @JSONField(name = "MAKTX")
    private String maktx;

    /**
     * 数量
     */
    @JSONField(name = "MENGE")
    private String menge;

    /**
     * 基本计量单位
     */
    @JSONField(name = "MEINS")
    private String meins;

    /**
     * 工厂
     */
    @JSONField(name = "WERKS")
    private String werks;

    /**
     * 库存地点
     */
    @JSONField(name = "LGORT")
    private String lgort;

    /**
     * 移动类型(库存管理)
     */
    @JSONField(name = "BWART")
    private String bwart;

    /**
     * 备注
     */
    @JSONField(name = "BEIZU")
    private String beizu;

    /**
     * 凭证中的过账日期
     */
    @JSONField(name = "BUDAT")
    private String budat;

    /**
     * 凭证中的凭证日期
     */
    @JSONField(name = "BLDAT")
    private String bldat;
}

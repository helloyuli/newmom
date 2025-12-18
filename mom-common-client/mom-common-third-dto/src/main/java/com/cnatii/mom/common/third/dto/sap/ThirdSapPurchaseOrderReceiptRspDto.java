package com.cnatii.mom.common.third.dto.sap;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;


/**
 * 描述：采购订单入库回传-返回参数
 * 创建人: lifuhao
 * 创建时间: 2024/06/29 17:28:40
 */
@Data
public class ThirdSapPurchaseOrderReceiptRspDto {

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
     * 物料凭证编号
     */
    @JSONField(name = "MBLNR")
    private String mblnr;

    /**
     * 物料凭证的年份
     */
    @JSONField(name = "MJAHR")
    private String mjahr;

    /**
     * 物料凭证中的项目
     */
    @JSONField(name = "ZEILE")
    private String zeile;

    /**
     * 消息状态
     */
    @JSONField(name = "MSG_TYPE")
    private String msgType;

    /**
     * 物料凭证中的项目
     */
    @JSONField(name = "MSG_TEXT")
    private String msgText;
}

package com.cnatii.mom.common.third.dto.sap;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;


/**
 * 描述：创建采购订单-返回参数
 * 创建人: lifuhao
 * 创建时间: 2024/06/29 16:11:40
 */
@Data
public class ThirdSapPurchaseOrderRspDto {

    /**
     * 消息状态-S002成功，S003失败
     */
    @JSONField(name = "MSG_TYPE")
    private String msgType;

    /**
     * 消息文本
     */
    @JSONField(name = "MSG_TEXT")
    private String msgText;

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
     * 上传文件ID
     */
    @JSONField(name = "UPLID")
    private String uplid;

    /**
     * 行号
     */
    @JSONField(name = "LINEID")
    private String lineid;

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
}

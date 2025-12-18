package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 生产订单同步SAP返回对象
 * 对应推送同安生产订单到SAP后的返回结果
 *
 * @author WangY
 * @date 2024/06/29
 */
@Data
public class ThirdSapSyncProductionOrderDto {

    /**
     * 工厂
     * 字段名: WERKS
     * 类型: CHAR
     * 长度: 4
     * 说明: 工厂代码
     */
    @JSONField(name = "WERKS")
    private String werks;

    /**
     * 季度
     * 字段名: FSH_MG_AT3
     * 类型: CHAR
     * 长度: 6
     * 说明: 季度信息
     */
    @JSONField(name = "FSH_MG_AT3")
    private String fshMgAt3;

    /**
     * 款号
     * 字段名: FSH_MG_AT1
     * 类型: CHAR
     * 长度: 70
     * 说明: 产品款号
     */
    @JSONField(name = "FSH_MG_AT1")
    private String fshMgAt1;

    /**
     * 物料编码
     * 字段名: MATNR
     * 类型: CHAR
     * 长度: 40
     * 说明: 物料编码
     */
    @JSONField(name = "MATNR")
    private String matnr;

    /**
     * 销售订单
     * 字段名: VBELN
     * 类型: CHAR
     * 长度: 10
     * 说明: 销售订单号
     */
    @JSONField(name = "VBELN")
    private String vbeln;

    /**
     * 尺码
     * 字段名: ZSIZE
     * 类型: CHAR
     * 长度: 30
     * 说明: 产品尺码
     */
    @JSONField(name = "ZSIZE")
    private String zsize;

    /**
     * 计划行日期
     * 字段名: EDATU
     * 类型: DATS
     * 长度: 8
     * 说明: 计划行日期
     */
    @JSONField(name = "EDATU")
    private String edatu;

    /**
     * 主生产订单号
     * 字段名: FSH_MPROD_ORD
     * 类型: CHAR
     * 长度: 12
     * 说明: 主生产订单编号
     */
    @JSONField(name = "FSH_MPROD_ORD")
    private String fshMprodOrd;

    /**
     * 数量
     * 字段名: WMENG
     * 类型: QUAN
     * 长度: 13
     * 说明: 数量
     */
    @JSONField(name = "WMENG")
    private String wmeng;

    /**
     * 单位
     * 字段名: MEINS
     * 类型: UNIT
     * 长度: 3
     * 说明: 计量单位
     */
    @JSONField(name = "MEINS")
    private String meins;

    /**
     * 总数量
     * 字段名: WMENG_ALL
     * 类型: QUAN
     * 长度: 13
     * 说明: 总数量
     */
    @JSONField(name = "WMENG_ALL")
    private String wmengAll;

    /**
     * 需求细分
     * 字段名: SGT_RCAT
     * 类型: CHAR
     * 长度: 40
     * 说明: 需求细分代码
     */
    @JSONField(name = "SGT_RCAT")
    private String sgtRcat;

    /**
     * 物料编号
     * 字段名: MATNR_SKU
     * 类型: CHAR
     * 长度: 100
     * 说明: 物料SKU编号
     */
    @JSONField(name = "MATNR_SKU")
    private String matnrSku;

    /**
     * 阶段/项目
     * 字段名: ZSTAGE
     * 类型: CHAR
     * 长度: 70
     * 说明: 阶段或项目信息
     */
    @JSONField(name = "ZSTAGE")
    private String zstage;

    /**
     * 生产订单
     * 字段名: AUFNR
     * 类型: CHAR
     * 长度: 12
     * 说明: 生产订单号
     */
    @JSONField(name = "AUFNR")
    private String aufnr;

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

}

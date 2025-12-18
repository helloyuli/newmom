package com.cnatii.mom.common.third.dto.sap;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;


/**
 * 描述：创建采购订单 回传SAP - 采购订单回传DTO
 * 创建人: lifuhao
 * 创建时间: 2024/06/29 11:28:34
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdSapPurchaseOrderDto {
    /**
     * MES采购订单号
     */
    @JSONField(name = "MES_EBELN")
    private String mesEbeln;

    /**
     * MES采购订单行
     */
    @JSONField(name = "MES_EBELP")
    private String mesEbelp;

    /**
     * 赛事/阶段
     */
    @JSONField(name = "ZSS")
    private String zss;

    /**
     * 款号
     */
    @JSONField(name = "ZKHZZ")
    private String zkhzz;

    /**
     * 物料
     */
    @JSONField(name = "MATNR")
    private String matnr;

    /**
     * 基础物料编码
     */
    @JSONField(name = "ZBASIC")
    private String zbasic;

    /**
     * 物料描述
     */
    @JSONField(name = "MATNR_NAME")
    private String matnrName;

    /**
     * 颜色
     */
    @JSONField(name = "ZCOLOR")
    private String zcolor;

    /**
     * 使用部位
     */
    @JSONField(name = "EKPOF33")
    private String ekpof33;

    /**
     * 数量
     */
    @JSONField(name = "MENGE")
    private String menge;

    /**
     * 物料单位
     */
    @JSONField(name = "KPEIN")
    private String kpein;

    /**
     * 单价
     */
    @JSONField(name = "KBETR")
    private String kbetr;

    /**
     * 供应商名称
     */
    @JSONField(name = "LIFNR_NAME1")
    private String lifnrName1;

    /**
     * 供应商编码
     */
    @JSONField(name = "LIFNR")
    private String lifnr;

    /**
     * 交货日期
     */
    @JSONField(name = "EINDT")
    private String eindt;

    /**
     * 送检方
     */
    @JSONField(name = "EKPOF32")
    private String ekpof32;

    /**
     * 对色标准 默认:标准色
     */
    @JSONField(name = "EKPOF31")
    private String ekpof31;

    /**
     * 框架合同号
     */
    @JSONField(name = "ZKJHT")
    private String zkjht;

    /**
     * 订单类型
     * 默认:Z001
     */
    @JSONField(name = "BSART")
    private String bsart;

    /**
     * 采购组织
     * 默认:1051
     */
    @JSONField(name = "EKORG")
    private String ekorg;

    /**
     * 采购组
     * 默认:H10
     */
    @JSONField(name = "EKGRP")
    private String ekgrp;

    /**
     * 采购订单日期
     */
    @JSONField(name = "BEDAT")
    private String bedat;

    /**
     * 项目类别
     */
    @JSONField(name = "PSTYP")
    private String pstyp;

    /**
     * 工厂
     * 默认：1601
     */
    @JSONField(name = "WERKS")
    private String werks;

    /**
     * 库存地点
     * 默认:1001
     */
    @JSONField(name = "LGORT")
    private String lgort;

    /**
     * 发货存储地点
     */
    @JSONField(name = "RESLO")
    private String reslo;

    /**
     * 物料组
     */
    @JSONField(name = "MATKL")
    private String matkl;

    /**
     * 库存细分
     */
    @JSONField(name = "SGT_SCAT")
    private String sgtScat;

    /**
     * 条件类型
     * 默认:PB00
     */
    @JSONField(name = "KSCHL")
    private String kschl;

    /**
     * 货币
     * 默认:CNY
     */
    @JSONField(name = "WAERS")
    private String waers;

    /**
     * 免费
     */
    @JSONField(name = "UMSON")
    private String umson;

    /**
     * 税码
     * 默认:J2
     */
    @JSONField(name = "MWSKZ")
    private String mwskz;

    /**
     * 溢装 默认:10
     */
    @JSONField(name = "UEBTO")
    private String uebto;

    /**
     * 科目分配类别
     */
    @JSONField(name = "KNTTP")
    private String knttp;

    /**
     * 总帐科目
     */
    @JSONField(name = "SAKNR")
    private String saknr;

    /**
     * 成本中心
     */
    @JSONField(name = "KOSTL")
    private String kostl;

    /**
     * 退货项目
     */
    @JSONField(name = "RETPO")
    private String retpo;

    /**
     *采购申请
     */
    @JSONField(name = "BANFN")
    private String banfn;

    /**
     * 申请的项目
     */
    @JSONField(name = "BNFPO")
    private String bnfpo;

    /**
     * 条件类型1
     */
    @JSONField(name = "KSCHL_01")
    private String kschl01;

    /**
     * 条件金额或百分比1
     */
    @JSONField(name = "KBETR_01")
    private String kbetr01;

    /**
     * 条件定价单位1
     */
    @JSONField(name = "KPEIN_01")
    private String kpein01;

    /**
     * 货币码1
     */
    @JSONField(name = "WAERS_01")
    private String waers01;

    /**
     * 条件类型2
     */
    @JSONField(name = "KSCHL_02")
    private String kschl02;

    /**
     * 条件金额或百分比2
     */
    @JSONField(name = "KBETR_02")
    private String kbetr02;

    /**
     * 条件定价单位2
     */
    @JSONField(name = "KPEIN_02")
    private String kpein02;

    /**
     * 货币码2
     */
    @JSONField(name = "WAERS_02")
    private String waers02;

    /**
     * 汇总号
     */
    @JSONField(name = "SUBMI")
    private String submi;

    /**
     * 备注
     */
    @JSONField(name = "EKPOF01")
    private String ekpof01;
}

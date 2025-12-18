package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 同安销售订单同步sap三方接口参数类
 *
 * @author zyj
 * @date 2024/06/29
 */
@Data
public class ThirdSapSyncTaOrderParam {
    /**
     * 模式  U:更新模式  I:插入模式
     * */
    @JSONField(name = "TYPE")
    private String type;
    /**
     * MES销售订单号
     * */
    @JSONField(name = "MES_VBELN")
    private String mesVbeln;
    /**
     * 子表主键（行ID)
     * */
    @JSONField(name = "MES_VBELP")
    private String mesVbelp;
    /**
     * 款号
     * */
    @JSONField(name = "FSH_MG_AT1")
    private String fshMgAt1;
    /**
     * 物料
     * */
    @JSONField(name = "MATNR")
    private String matnr;
    /**
     * 销售凭证类型
     * */
    @JSONField(name = "AUART")
    private String auart;
    /**
     * 销售组织
     * */
    @JSONField(name = "VKORG")
    private String vkorg;
    /**
     * 工厂
     * */
    @JSONField(name = "WERKS")
    private String werks;
    /**
     * 分销渠道
     * */
    @JSONField(name = "VTWEG")
    private String vtweg;
    /**
     * 产品组
     * */
    @JSONField(name = "SPART")
    private String spart;
    /**
     * 客户
     * */
    @JSONField(name = "KUNNR")
    private String kunnr;
    /**
     * 送达方
     * */
    @JSONField(name = "KUNWE")
    private String kunwe;
    /**
     * 状态
     * */
    @JSONField(name = "KVGR3")
    private String kvgr3;
    /**
     * 分类
     * */
    @JSONField(name = "KVGR1")
    private String kvgr1;
    /**
     * 品牌
     * */
    @JSONField(name = "KVGR2")
    private String kvgr2;
    /**
     * 国家
     * */
    @JSONField(name = "ZNATION")
    private String znation;

    /**
     * 阶段/项目
     * */
    @JSONField(name = "ZSTAGE")
    private String zstage;
    /**
     * 客户参考
     * */
    @JSONField(name = "BSTNK")
    private String bstnk;
    /**
     * 交货日期
     * */
    @JSONField(name = "EDATU")
    private String edatu;
    /**
     * 订单属性
     * */
    @JSONField(name = "IHREZ_E")
    private String ihrezE;
    /**
     * 免费
     * */
    @JSONField(name = "UMSON")
    private String umson;

    /**
     * 条件类型
     * */
    @JSONField(name = "KSCHL")
    private String kschl;

    /**
     * 金额
     * */
    @JSONField(name = "KBETR")
    private String kbetr;

    /**
     * 成本中心
     */
    @JSONField(name = "KOSTL")
    private String kostl;

    /**
     * 会计科目
     * */
    @JSONField(name = "ZUONR")
    private String zuonr;

    /**
     * 尺码组
     * */
    @JSONField(name = "KVGR22")
    private String kvgr22;

    /**
     * 凭证日期
     * */
    @JSONField(name = "AUDAT")
    private String audat;
    /**
     * 数量
     * */
    @JSONField(name = "KWMENG")
    private String kwmeng;
    /**
     * 销售单位
     * */
    @JSONField(name = "VRKME")
    private String vrkme;
    /**
     * 需求细分
     * */
    @JSONField(name = "SGT_RCAT")
    private String sgtRcat;

    /**
     * 库存地点
     * */
    @JSONField(name = "LGORT")
    private String lgort;
    /**
     * 货币
     * */
    @JSONField(name = "WAERS")
    private String waers;
    /**
     * 开发日期
     * */
    @JSONField(name = "ZDEVDT")
    private String zdevdt;
    /**
     * 预排组员
     * */
    @JSONField(name = "ZPREDE")
    private String zprede;
    /**
     * 跟单员
     * */
    @JSONField(name = "ZOPERA")
    private String zopera;
    /**
     * 品牌订单号
     * */
    @JSONField(name = "BSTKD_E")
    private String bstkdE;
    /**
     * 品牌订单行项目号
     * */
    @JSONField(name = "POSEX_E")
    private String posexE;

    /**
     * 尺码1
     * */
    @JSONField(name = "SIZE01")
    private String size01;
    /**
     * 尺码2
     * */
    @JSONField(name = "SIZE02")
    private String size02;
    /**
     * 尺码3
     * */
    @JSONField(name = "SIZE03")
    private String size03;
    /**
     * 尺码4
     * */
    @JSONField(name = "SIZE04")
    private String size04;
    /**
     * 尺码5
     * */
    @JSONField(name = "SIZE05")
    private String size05;
    /**
     * 尺码6
     * */
    @JSONField(name = "SIZE06")
    private String size06;
    /**
     * 尺码7
     * */
    @JSONField(name = "SIZE07")
    private String size07;
    /**
     * 尺码8
     * */
    @JSONField(name = "SIZE08")
    private String size08;
    /**
     * 尺码9
     * */
    @JSONField(name = "SIZE09")
    private String size09;
    /**
     * 尺码10
     * */
    @JSONField(name = "SIZE10")
    private String size10;
    /**
     * 尺码11
     * */
    @JSONField(name = "SIZE11")
    private String size11;
    /**
     * 尺码12
     * */
    @JSONField(name = "SIZE12")
    private String size12;
    /**
     * 尺码13
     * */
    @JSONField(name = "SIZE13")
    private String size13;
    /**
     * 尺码14
     * */
    @JSONField(name = "SIZE14")
    private String size14;
    /**
     * 尺码15
     * */
    @JSONField(name = "SIZE15")
    private String size15;
    /**
     * 尺码16
     * */
    @JSONField(name = "SIZE16")
    private String size16;
    /**
     * 尺码17
     * */
    @JSONField(name = "SIZE17")
    private String size17;
    /**
     * 尺码18
     * */
    @JSONField(name = "SIZE18")
    private String size18;
    /**
     * 尺码19
     * */
    @JSONField(name = "SIZE19")
    private String size19;
    /**
     * 尺码20
     * */
    @JSONField(name = "SIZE20")
    private String size20;
    /**
     * 尺码21
     * */
    @JSONField(name = "SIZE21")
    private String size21;
    /**
     * 尺码22
     * */
    @JSONField(name = "SIZE22")
    private String size22;
    /**
     * 尺码23
     * */
    @JSONField(name = "SIZE23")
    private String size23;
    /**
     * 尺码24
     * */
    @JSONField(name = "SIZE24")
    private String size24;
    /**
     * 尺码25
     * */
    @JSONField(name = "SIZE25")
    private String size25;
    /**
     * 尺码26
     * */
    @JSONField(name = "SIZE26")
    private String size26;
    /**
     * 尺码27
     * */
    @JSONField(name = "SIZE27")
    private String size27;
    /**
     * 尺码28
     * */
    @JSONField(name = "SIZE28")
    private String size28;
    /**
     * 尺码29
     * */
    @JSONField(name = "SIZE29")
    private String size29;
    /**
     * 尺码30
     * */
    @JSONField(name = "SIZE30")
    private String size30;
    /**
     * 尺码31
     * */
    @JSONField(name = "SIZE31")
    private String size31;
    /**
     * 尺码32
     * */
    @JSONField(name = "SIZE32")
    private String size32;
    /**
     * 尺码33
     * */
    @JSONField(name = "SIZE33")
    private String size33;
    /**
     * 尺码34
     * */
    @JSONField(name = "SIZE34")
    private String size34;
    /**
     * 尺码35
     * */
    @JSONField(name = "SIZE35")
    private String size35;

    /**
     * sap销售订单号
     * */
    @JSONField(name = "VBELN_CR")
    private String vbelnCr;
    /**
     * sap销售订单行
     * */
    @JSONField(name = "POSNR_CR")
    private String posnrCr;

}

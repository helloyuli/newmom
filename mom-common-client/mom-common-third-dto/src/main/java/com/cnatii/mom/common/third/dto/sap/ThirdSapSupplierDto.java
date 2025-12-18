package com.cnatii.mom.common.third.dto.sap;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 获取FMS供应商主数据-返回参数
 * @author: zhuangwj
 * @date: 2023/10/19
 */
@Data
public class ThirdSapSupplierDto {

    /**
     * 供应商
     */
    @JSONField(name = "LIFNR")
    private String lifnr;

    /**
     * 供应商科目组
     */
    @JSONField(name = "KTOKK")
    private String ktokk;

    /**
     * 供应商名称
     */
    @JSONField(name = "NAME")
    private String name;

    /**
     * 排序字段
     */
    @JSONField(name = "SORTL")
    private String sortl;

    /**
     * 语言代码
     */
    @JSONField(name = "STRAS")
    private String stras;

    /**
     * 邮政编码
     */
    @JSONField(name = "PSTLZ")
    private String pstlz;

    /**
     * 城市
     */
    @JSONField(name = "ORT01")
    private String ort01;

    /**
     * 国家/地区代码
     */
    @JSONField(name = "LAND1")
    private String land1;

    /**
     * 地区
     */
    @JSONField(name = "REGIO")
    private String regio;

    /**
     * 第一个电话号
     */
    @JSONField(name = "TELF1")
    private String telf1;

    /**
     * 第二个电话号
     */
    @JSONField(name = "TELF2")
    private String telf2;

    /**
     * 电子邮件地址
     */
    @JSONField(name = "SMTP_ADDR")
    private String smtpAddr;

    /**
     * 行业代码
     */
    @JSONField(name = "BRSCH")
    private String brsch;

    /**
     * 税率
     */
    @JSONField(name = "TAXRATE")
    private String taxrate;

    /**
     * 税号
     */
    @JSONField(name = "STCD5")
    private String stcd5;

    /**
     * 供应商实收资本
     */
    @JSONField(name = "BAHNS")
    private String bahns;

    /**
     * 供应商注册资本
     */
    @JSONField(name = "ESRNR")
    private String esrnr;

    /**
     * 营业执行有效起始日期
     */
    @JSONField(name = "EMNFR")
    private String emnfr;

    /**
     * 营业执照截止日
     */
    @JSONField(name = "PROFS")
    private String profs;

    /**
     * 法人代表
     */
    @JSONField(name = "J_1KFREPRE")
    private String j1KFREPRE;

    /**
     * 业务伙伴的集中冻结
     */
    @JSONField(name = "XBLCK")
    private String xblck;

    /**
     * 银行所属国家/地区代码
     */
    @JSONField(name = "BANKS")
    private String banks;

    /**
     * 分行
     */
    @JSONField(name = "BRNCH")
    private String brnch;

    /**
     * 银行账户号码
     */
    @JSONField(name = "BANKN")
    private String bankn;

    /**
     * 帐户持有人姓名
     */
    @JSONField(name = "KOINH")
    private String koinh;

    /**
     * 订单货币
     */
    @JSONField(name = "WAERS")
    private String waers;

    /**
     * 付款条件代码
     */
    @JSONField(name = "ZTERM")
    private String zterm;

    /**
     * 省份名称
     */
    @JSONField(name = "BEZI")
    private String bezi;

    /**
     * 合作品牌
     */
    @JSONField(name = "BRAND_OF_COOP")
    private String brandOfCoop;

    /**
     * 准入日期
     */
    @JSONField(name = "DATE_OF_ACC")
    private String dateOfAcc;

    /**
     * 开始合作季节
     */
    @JSONField(name = "START_SEASON")
    private String startSeason;

    /**
     * 终止合作季节
     */
    @JSONField(name = "END_SEASON")
    private String endSeason;

    /**
     * 集团标识
     */
    @JSONField(name = "TLFNS")
    private String tlfns;

    /**
     * 票据类别
     */
    @JSONField(name = "STENR")
    private String stenr;

    /**
     * 实际盘点冻结标识
     */
    @JSONField(name = "SPERR")
    private String sperr;

    /**
     * 采购冻结在采购组织层
     */
    @JSONField(name = "SPERM")
    private String sperm;
}

package com.cnatii.mom.common.third.dto.sap;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description: 获取FMS客户主数据-返回参数
 * @author: zhuangwj
 * @date: 2023/10/19
 */
@Data
public class ThirdSapCustomDto {

    /**
     * 业务伙伴分组
     */
    @JSONField(name = "BU_GROUP")
    private String buGroup;

    /**
     * 编号
     */
    @JSONField(name = "PARTNER")
    private String partner;

    /**
     * 名称
     */
    @JSONField(name = "TXT40")
    private String name;

    /**
     * 客户简称
     */
    @JSONField(name = "BU_SORT1")
    private String buSort;


    /**
     * 业务伙伴税号
     */
    @JSONField(name = "BPTAXNUM")
    private String bpTaxnum;

    /**
     * 街道
     */
    @JSONField(name = "AD_STREET")
    private String adStreet;

    /**
     * 地区
     */
    @JSONField(name = "REGIO")
    private String regio;

    /**
     * 电汇帐号
     */
    @JSONField(name = "ACCOUNTS")
    private String accounts;
    /**
     * 开户银行
     */
    @JSONField(name = "BANKS")
    private String banks;

    /**
     * 第一个电话号码：区号 + 号码
     */
    @JSONField(name = "AD_TLNMBR1")
    private String adTlnbr;
}

package com.cnatii.mom.common.third.dto.sap;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @description: 获取FMS供应商主数据-请求参数
 * @author: zhuangwj
 * @date: 2023/10/19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ThirdSapGetSupplierParam {

    /**
     * 供应商代码
     */
    @JSONField(name = "LIFNR")
    private String lifnr;

    /**
     * 公司代码
     */
    @JSONField(name = "BUKRS")
    private String bukrs;

    /**
     * 供应商名称
     */
    @JSONField(name = "NAME")
    private String name;

    /**
     * 采购组织
     */
    @JSONField(name = "EKORG")
    private String ekorg;

    /**
     * 创建日期
     */
    @JSONField(name = "ERDAT")
    private String erdat;

    /**
     * 是否全量
     */
    @JSONField(name = "ISTOTAL")
    private String istotal;

    /**
     * 开始日期
     */
    @JSONField(name = "BEGDATE")
    private String begdate;

    /**
     * 结束日期
     */
    @JSONField(name = "ENDDATE")
    private String enddate;
}

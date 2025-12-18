package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ThirdEScmFobDto {
    /**
     * 品牌
     */
    @JSONField(name = "Brand")
    private String brand;
    /**
     * 季节
     */
    @JSONField(name = "Season")
    private String season;
    /**
     * 阶段
     */
    @JSONField(name = "Stage")
    private String stage;
    /**
     * 款号
     */
    @JSONField(name = "Style_no")
    private String styleNo;
    /**
     * 货号
     */
    @JSONField(name = "Style_Num")
    private String styleNum;
    /**
     * 合同成本
     */
    @JSONField(name = "FILAFOB")
    private BigDecimal filaFob;
    /**
     * 税率
     */
    @JSONField(name = "TaxRate")
    private BigDecimal taxRate;
    /**
     * 税率编码
     */
    @JSONField(name = "TaxRateCode")
    private String taxRateCode;
    /**
     * 合同币种
     */
    @JSONField(name = "FOBUnit")
    private String fobUnit;
}

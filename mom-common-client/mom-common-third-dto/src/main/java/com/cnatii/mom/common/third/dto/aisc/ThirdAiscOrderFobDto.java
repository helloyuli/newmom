package com.cnatii.mom.common.third.dto.aisc;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 获取ASIC订单的FOB
 *
 * @author zyj
 * @date 2025/08/12
 */
@Data
public class ThirdAiscOrderFobDto {
    /**
     * 款号
     */
    private String styleCode;

    /**
     * 货号
     */
    private String skc;

    /**
     * 采购单号
     */
    private String poNo;

    /**
     * 采购单行项目号
     */
    private String poRowNo;


    /**
     * 含税单价
     */
    private BigDecimal unitPrice;

}

package com.cnatii.mom.common.third.dto.aisc;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 获取AISC的FOB信息
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdAiscQueryOrderFobParam {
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
     * 采购单行项目行号
     */
    private String poRowNo;

}

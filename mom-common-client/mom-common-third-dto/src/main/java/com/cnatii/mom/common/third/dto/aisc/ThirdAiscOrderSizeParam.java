package com.cnatii.mom.common.third.dto.aisc;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 反写订单进度参数
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdAiscOrderSizeParam {
    /**
     * 表头ID
     */
    private String escmId;
    /**
     * 货号
     */
    private String styleNum;
    /**
     * 尺码号
     */
    private String sizeNo;
    /**
     * 尺码
     */
    private String sizeCaption;
    /**
     * 生产数量
     */
    private Integer prdQty;
}

package com.cnatii.mom.common.third.dto.aisc;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 获取AISC订单数据
 */

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdAiscQueryOrderParam implements Serializable {
    /**
     * 季度
     */
    private String season;
    /**
     * 阶段
     */
    private String stage;
    /**
     * 款号
     */
    private String styleNo;

    private String eTime;

    /**
     * 单据类型
     */
    private String orderCata;

    /**
     * 订单名称
     */
    private String orderName;
}

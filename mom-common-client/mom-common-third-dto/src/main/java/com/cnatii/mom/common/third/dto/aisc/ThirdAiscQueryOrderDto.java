package com.cnatii.mom.common.third.dto.aisc;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdAiscQueryOrderDto implements Serializable {
    /**
     * 品牌
     */
    private String brand;
    /**
     * 季度
     */
    private String Season;
    /**
     * 阶段
     */
    private String Stage;
    /**
     * 订单批次
     */
    private String orderBatch;
}

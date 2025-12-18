package com.cnatii.mom.common.third.dto.escm;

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
public class ThirdEScmQueryOrderDto implements Serializable {
    /**
     * 品牌
     */
    @JSONField(name = "Brand")
    private String brand;
    /**
     * 季度
     */
    @JSONField(name = "Season")
    private String Season;
    /**
     * 阶段
     */
    @JSONField(name = "Stage")
    private String Stage;
    /**
     * 订单批次
     */
    @JSONField(name = "OrderBatch")
    private String orderBatch;

    /**
     * 款号(非必填)
     */
    @JSONField(name = "StyleNo")
    private String styleNo;


    /**
     * 货号(非必填)
     * demo("StyleNum": "152440303-1,152440303-2")
     */
    @JSONField(name = "StyleNum")
    private String styleNum;
}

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
public class ThirdEScmQueryStyleDto implements Serializable {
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
     * 款号
     */
    @JSONField(name = "StyleNo")
    private String StyleNo;

    /**
     * 生产季
     */
    @JSONField(name = "ProductType")
    private String productLine;
}

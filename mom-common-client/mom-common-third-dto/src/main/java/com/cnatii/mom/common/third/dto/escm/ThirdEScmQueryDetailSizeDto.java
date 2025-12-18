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
public class ThirdEScmQueryDetailSizeDto implements Serializable {

    /**
     * 安踏
     */
    @JSONField(name = "Brand")
    private String Brand;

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
     * 款号(可为空)
     */
    @JSONField(name = "StyleNo")
    private String StyleNo;
}

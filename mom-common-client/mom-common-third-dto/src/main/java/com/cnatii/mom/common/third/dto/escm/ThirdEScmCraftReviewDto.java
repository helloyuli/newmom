package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class ThirdEScmCraftReviewDto {

    /**
     * 品牌
     */
    @JSONField(name = "Brand")
    private String brand;
    /**
     * 款号
     */
    @JSONField(name = "StyleNo")
    private String styleNo;
    /**
     * 阶段
     */
    @JSONField(name = "Stage")
    private String stage;
    /**
     * 季节
     */
    @JSONField(name = "Season")
    private String season;

    /**
     * todo 工艺审核名称状态待定
     */
    @JSONField(name = "craftReviewStatus")
    private Boolean processOrderReviewStatus;

}

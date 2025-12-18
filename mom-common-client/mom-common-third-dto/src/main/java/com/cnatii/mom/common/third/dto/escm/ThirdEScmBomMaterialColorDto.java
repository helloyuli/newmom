package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class ThirdEScmBomMaterialColorDto {
    /**
     * 颜色
     */
    @JSONField(name = "ColorNo")
    private String colorNo;
    /**
     * 颜色
     */
    @JSONField(name = "ColorName")
    private String colorName;
    /**
     * 颜色
     */
    @JSONField(name = "ColorValue")
    private String colorValue;
    /**
     * 货号面料幅宽
     */
    @JSONField(name = "Width")
    private String width;
    /**
     * 货号面料克重
     */
    @JSONField(name = "Weight")
    private String weight;
    /**
     * 货号面料成分
     */
    @JSONField(name = "Yarn_period")
    private String yarnPeriod;
}

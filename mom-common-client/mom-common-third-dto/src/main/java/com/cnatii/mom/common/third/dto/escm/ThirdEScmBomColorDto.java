package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class ThirdEScmBomColorDto {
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
}

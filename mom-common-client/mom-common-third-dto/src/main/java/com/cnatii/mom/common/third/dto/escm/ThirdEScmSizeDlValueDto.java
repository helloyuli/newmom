package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class ThirdEScmSizeDlValueDto {
    /**
     * 尺码字段对应的标题：码数
     */
    @JSONField(name = "SizeCaption")
    private String sizeCaption;
    /**
     * 尺码值
     */
    @JSONField(name = "SizeValue")
    private String sizeValue;
    /**
     * 尺码字段名
     */
    @JSONField(name = "SizeNo")
    private String sizeNo;
    /**
     * 尺码号型
     */
    @JSONField(name = "SizeHaoXing")
    private String sizeHaoXing;
}

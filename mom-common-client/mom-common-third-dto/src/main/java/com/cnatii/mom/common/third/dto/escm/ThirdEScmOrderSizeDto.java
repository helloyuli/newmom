package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class ThirdEScmOrderSizeDto {
    /**
     * 尺码编号
     */
    @JSONField(name = "SizeCode")
    private String SizeCode;
    /**
     * 尺码名称
     */
    @JSONField(name = "SizeName")
    private String SizeName;
    /**
     * 尺码数量
     */
    @JSONField(name = "SizeQuantity")
    private Integer SizeQuantity;
}

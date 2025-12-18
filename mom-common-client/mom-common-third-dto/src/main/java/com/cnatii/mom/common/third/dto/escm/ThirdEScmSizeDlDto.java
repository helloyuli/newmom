package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class ThirdEScmSizeDlDto {
    /**
     * 部位排序
     */
    @JSONField(name = "PartSort")
    private String partSort;
    /**
     * 部位度法
     */
    @JSONField(name = "PartName")
    private String partName;
    /**
     * 偏差
     */
    @JSONField(name = "Deviation")
    private String deviation;
    /**
     * PartCode
     */
    @JSONField(name = "PartCode")
    private String partCode;
    /**
     * 国家
     */
    @JSONField(name = "Country")
    private String country;
    /**
     * 备注说明
     */
    @JSONField(name = "Memo")
    private String memo;
    /**
     * 尺寸明细 数组
     */
    @JSONField(name = "SizeDlValue")
    private List<ThirdEScmSizeDlValueDto> sizeDlValue;
}

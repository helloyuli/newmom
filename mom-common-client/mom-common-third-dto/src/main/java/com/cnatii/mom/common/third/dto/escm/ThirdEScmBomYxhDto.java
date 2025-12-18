package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

@Data
public class ThirdEScmBomYxhDto {
    /**
     * 修改时间
     */
    @JSONField(name = "ETime")
    private String eTime;
    /**
     * 印花编号
     */
    @JSONField(name = "IndEmbNo")
    private String indEmbNo;
    /**
     * 印花类型
     */
    @JSONField(name = "IndEmbType")
    private String indEmbType;
    /**
     * 印花性质
     */
    @JSONField(name = "IndEmbPro")
    private String indEmbPro;
    /**
     * 工艺要求
     */
    @JSONField(name = "TecRequirement")
    private String tecRequirement;
    /**
     * 印花尺寸
     */
    @JSONField(name = "Size")
    private String size;
    /**
     * 使用部位
     */
    @JSONField(name = "AppPart")
    private String appPart;
    /**
     * 单位
     */
    @JSONField(name = "IndEmbUnit")
    private String indEmbUnit;
    /**
     * 个数
     */
    @JSONField(name = "IndEmbNum")
    private String indEmbNum;
    /**
     * 印花子表主键Key
     */
    @JSONField(name = "Guid")
    private String guid;
    /**
     * 印花供应商
     */
    @JSONField(name = "SupplierYH")
    private String supplierYH;
    /**
     * 印绣花温度
     */
    @JSONField(name = "HighestTemp")
    private String highestTemp;
    /**
     * 部位代码
     */
    @JSONField(name = "PartCode")
    private String partCode;
}

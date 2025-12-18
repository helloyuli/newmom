package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class ThirdEScmSizeDto {
    /**
     * 款号bom主表主键Key
     */
    @JSONField(name = "EscmId")
    private String escmId;
    /**
     * 款号bom主表最后编辑时间
     */
    @JSONField(name = "ETime")
    private String eTime;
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
     * 版型代号
     */
    @JSONField(name = "VersionCode")
    private String versionCode;
    /**
     * 版型类型
     */
    @JSONField(name = "VersionTypeS")
    private String versionTypeS;
    /**
     * 尺寸类型
     */
    @JSONField(name = "SizeType")
    private String sizeType;
    /**
     * 尺寸号
     */
    @JSONField(name = "SizeNum")
    private String sizeNum;
    /**
     * 基码序号
     */
    @JSONField(name = "BasicSize")
    private String basicSize;
    /**
     * 基础码
     */
    @JSONField(name = "Size_No")
    private String sizeNo;
    /**
     * 尺码单位
     */
    @JSONField(name = "SizeUnit")
    private String sizeUnit;
    /**
     * 备注说明
     */
    @JSONField(name = "Memo")
    private String memo;
    /**
     * 版型描述
     */
    @JSONField(name = "VesionMemo")
    private String vesionMemo;
    /**
     * 特殊充绒
     */
    @JSONField(name = "OtherDown")
    private String otherDown;
    /**
     * 成衣尺寸 数组
     */
    @JSONField(name = "SizeDl_StyleNo")
    private List<ThirdEScmSizeDlDto> sizeDlStyleNo;
    /**
     * 印绣花尺寸数组
     */
    @JSONField(name = "SizeDl_YXH")
    private List<ThirdEScmSizeDlDto> sizeDlYXH;
}

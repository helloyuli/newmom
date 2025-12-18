package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class ThirdEScmBomDto {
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
     * 品名
     */
    @JSONField(name = "ProductName")
    private String productName;
    /**
     * 系列
     */
    @JSONField(name = "Series")
    private String series;
    /**
     * 业务
     */
    @JSONField(name = "Business")
    private String business;
    /**
     * 针梭织类型
     */
    @JSONField(name = "Woven")
    private String woven;
    /**
     * 性别
     */
    @JSONField(name = "Sex")
    private String sex;
    /**
     * 设计师
     */
    @JSONField(name = "Designer")
    private String designer;
    /**
     * 上下装类型
     */
    @JSONField(name = "Upside_down")
    private String upsideDown;
    /**
     * 故事主题
     */
    @JSONField(name = "Story_topics")
    private String storyTopics;
    /**
     * 款式图的stringBase64字符串
     */
    @JSONField(name = "StylePicture")
    private String stylePicture;
    /**
     * 产品线
     */
    @JSONField(name = "ProductType")
    private String productType;
    /**
     * 大货成衣厂
     */
    @JSONField(name = "Lar_factory")
    private String lrFactory;
    /**
     * 开发成衣厂
     */
    @JSONField(name = "Dev_factory")
    private String devFactory;
    /**
     * 特殊工艺
     */
    @JSONField(name = "SepProName")
    private String sepProName;
    /**
     * bom备注
     */
    @JSONField(name = "Memo")
    private String memo;
    /**
     * 技转意见
     */
    @JSONField(name = "FinView")
    private String finView;
    /**
     * 主身货号色组名
     */
    @JSONField(name = "ColorArrays")
    private List<ThirdEScmBomColorDto> colorArrays;
    /**
     * bom从表物料信息
     */
    @JSONField(name = "MaterialInfo")
    private List<ThirdEScmBomMaterialDto> materialInfo;
    /**
     * 款号的印绣花信息数组
     */
    @JSONField(name = "YxhInfo")
    private List<ThirdEScmBomYxhDto> yxhInfo;
    /**
     * 包装辅料信息数组
     */
    @JSONField(name = "PackInfo")
    private List<ThirdEScmBomPackDto> packInfo;
    /**
     * 评审意见数组
     */
    @JSONField(name = "PingShenInfo")
    private List<ThirdEScmBomPingShenDto> pingShenInfo;
}

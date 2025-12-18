package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;


@Data
public class ThirdEScmModelRepeatProgressDto {
    /**
     * 复版进度主表主键Key
     */
    @JSONField(name = "EscmId")
    private String escmId;

    /**
     * 品牌
     */
    @JSONField(name = "Brand")
    private String brand;
    /**
     * 款号
     */
    @JSONField(name = "Style_No")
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

//    /**
//     * 品名
//     */
//    @JSONField(name = "ProductName")
//    private String productName;
//    /**
//     * 系列
//     */
//    @JSONField(name = "Series")
//    private String series;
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

//    /**
//     * 性别
//     */
//    @JSONField(name = "Sex")
//    private String sex;

    /**
     * 复版类型  需求待定(先这样)
     */
    @JSONField(name = "ReType")
    private String repeatTypeMemo;


}

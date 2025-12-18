package com.cnatii.mom.common.third.dto.escm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

@Data
public class ThirdEScmModelDetailSizeDto {
    /**
     * 款号bom主表主键Key
     */
    @JSONField(name = "escmId")
    private String escmId;
    /**
     * 品牌
     */
    @JSONField(name = "Brand")
    private String brand;
    /**
     * 季节
     */
    @JSONField(name = "Season")
    private String season;
    /**
     * 阶段
     */
    @JSONField(name = "Stage")
    private String stage;
    /**
     * 款号
     */
    @JSONField(name = "Style_no")
    private String Style_no;
    /**
     * 货号
     */
    @JSONField(name = "Style_Num")
    private String articleNo;
    /**
     * 颜色
     */
    @JSONField(name = "ColorName")
    private String colorName;
    /**
     * 尺码
     */
    @JSONField(name = "Size")
    private String measure;
    /**
     * 常规数量
     */
    @JSONField(name = "Stage_Qty")
    private String routine;
    /**
     * POP
     */
    @JSONField(name = "POP_Qty")
    private String pop;
    /**
     * 陈列
     */
    @JSONField(name = "Display")
    private String display;
    /**
     * 模拟店
     */
    @JSONField(name = "Analog_Shop")
    private String simulate;
    /**
     * 海外挑选
     */
    @JSONField(name = "Ove_selection")
    private String overseas;
    /**
     * 领导试穿
     */
    @JSONField(name = "Leader_Qty")
    private String leader;
    /**
     * 试穿样
     */
    @JSONField(name = "Try_Qty")
    private String fit;
    /**
     * 培训服
     */
    @JSONField(name = "Train_Qty")
    private String training;
    /**
     * 走秀
     */
    @JSONField(name = "WalkShow_Qty")
    private String catwalk;
    /**
     * 代言人
     */
    @JSONField(name = "SpokeS_Qty")
    private String spokesman;
    /**
     * 送审样
     */
    @JSONField(name = "SubmitSample")
    private String audit;
    /**
     * 科技拍摄
     */
    @JSONField(name = "TechnologyShootNum")
    private String shot;
    /**
     * 验证
     */
    @JSONField(name = "Testing_Qty")
    private String verify;
    /**
     * 尺码数量备注
     */
    @JSONField(name = "SizeNum")
    private String SizeNum;
}

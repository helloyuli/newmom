package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * poi-pdm 款式对象
 *
 * @author WangY
 * @date 2024/11/25
 */
@Data
public class EasyPoiPdmModel {
    @Excel(name = "款号")
    private String modelCode;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;
    @Excel(name = "品牌")
    private String brandName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;
    @Excel(name = "阶段")
    private String stageDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;
    @Excel(name = "季节")
    private String quarterDictionaryDetailName;

    /**
     * 基础数据业务板块-主键
     */
    private String businessPieceId;
    @Excel(name = "业务")
    private String businessPieceName;

    @Excel(name = "设计师")
    private String designer;

    /**
     * 品类主键
     */
    private String styleClassifyId;
    @Excel(name = "品名")
    private String styleClassifyName;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;
    @Excel(name = "针梭织")
    private String knitWovenDictionaryDetailName;

    /**
     * 上下装-字典表详情-code
     */
    private String udClothingDictionaryDetailCode;
    @Excel(name = "上下装")
    private String udClothingDictionaryDetailName;

    /**
     * 性别-字典表详情-code
     */
    private String sexDictionaryDetailCode;
    @Excel(name = "性别")
    private String sexDictionaryDetailName;

    /**
     * 基础数据系列-主键
     */
    private String seriesId;
    @Excel(name = "系列")
    private String seriesName;

    /**
     * 基础数据主题-主键
     */
    private String topicId;
    @Excel(name = "故事主题")
    private String topicName;

    @Excel(name = "上市日期")
    private LocalDateTime listTime;

    @Excel(name = "是否淘汰")
    private String isEliminate;

    private Boolean eliminateStatus;

    @Excel(name = "问题分类(plm)")
    private String questionClassification;

    @Excel(name = "是否预下单款")
    private String isPreOrderPayment;
    private Boolean preOrderPayment;

    @Excel(name = "光身办")
    private String isNaked;
    private Boolean naked;

    /**
     * 来源类型：ESCM、MES
     */
    private String sourceType;

    /**
     * 版师id
     */
    private String patternMaker;

    /**
     * 版师名称
     */
    private String patternMakerName;

    /**
     * 跟单员id
     */
    private String merchandiser;

    /**
     * 跟单员工名称
     */
    private String merchandiserName;
}

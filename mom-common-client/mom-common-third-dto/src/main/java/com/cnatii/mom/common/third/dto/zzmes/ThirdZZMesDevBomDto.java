package com.cnatii.mom.common.third.dto.zzmes;

import lombok.Data;

import java.util.List;

/**
 * @className: DevBomEntity
 * @description: dev_bom[赞助BOM主表]
 * @author: ZX
 * @date: 2021/10/27
 **/
@Data
public class ThirdZZMesDevBomDto {
    /**
     * 物料单ID
     */
    private Long id;

    /**
     * 系列号
     */
    private String seriesNo;

    /**
     * 系列名称
     */
    private String seriesNm;

    /**
     * 季度
     */
    private String quarter;

    /**
     * 阶段
     */
    private String stageNo;
    /**
     * 阶段
     */
    private String stageNm;

    /**
     * 款号
     */
    private String styleNo;

    /**
     * 性别（男，女，中性）
     */
    private String sexName;

    /**
     * 产品名称
     */
    private String styleNm;

    /**
     * 版师
     */
    private String publisher;

    /**
     * 审核员
     */
    private String auditor;

    /**
     * BOM同步SAP状态
     */
    private String bomSyncStatus;

    /**
     * BOM同步SAP用户
     */
    private Long bomSyncUserId;

    /**
     * BOM同步SAP用户
     */
    private String bomSyncUserName;

    /**
     * BOM同步SAP时间
     */
    private Long bomSyncDatetime;
    /**
     * 更新时间
     */
    private Long createDatetime;
    /**
     * 更新时间
     */
    private Long updateDatetime;

    /**
     * 备注
     */
    private String remark;

    /**
     * 结案状态：0：未结案1：已结案
     */
    private String caseStatus;
    /**
     * 颜色
     */
    private List<ThirdZZMesDevBomColorDto> colorList;
    /**
     * 尺码
     */
    private List<ThirdZZMesDevBomSizeDto> sizeList;

    /**
     *
     */
    private List<ThirdZZMesDevBomItemDto> itemList;
    /**
     * 样衣
     */
    private List<ThirdZZMesDevBomSampleDetailDto> sampleList;

}
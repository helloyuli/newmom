package com.cnatii.mom.common.third.dto.zzmes;

import lombok.Data;

/**
 * @className: ThirdZZPlanColorSizeDto
 * @description:
 * @author: zhuangwj
 * @date: 2021/10/09
 **/
@Data
public class ThirdZZPlanColorSizeDto {
    /**
     * 系列号
     */
    private String seriesNo;
    /**
     * 系列号
     */
    private String seriesNm;
    /**
     * 款号
     */
    private String styleNo;
    /**
     * 货号
     */
    private String articleNo;
    /**
     * 颜色
     */
    private String colorNo;
    /**
     * 颜色
     */
    private String colorNm;
    /**
     * 尺码排序
     */
    private String sizeSortNo;
    /**
     * 尺码组
     */
    private String sizeGroup;

    /**
     * 尺码组
     */
    private String sizeGroupNm;

    /**
     * 外键，尺码ID
     */
    private Long sizeId;
    /**
     * 标准码
     */
    private String size;
    /**
     * 特体
     */
    private String sizeSpec;

    /**
     * 序号
     */
    private Integer sizeSort;


}
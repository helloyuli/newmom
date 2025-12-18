package com.cnatii.mom.common.third.dto.zzmes;

import lombok.Data;

/**
 * @className: DevBomSampleDetailDto
 * @author: ZX
 * @date: 2021/10/27
 **/
@Data
public class ThirdZZMesDevBomSampleDetailDto {

    /**
     * 主键
     */
    private Long id;

    /**
     * 主表ID
     */
    private Long bomId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码组ID
     */
    private Long sizeGroupId;

    /**
     * 尺码组
     */
    private String sizeGroup;

    /**
     * 尺码
     */
    private String size;

    /**
     * 数量
     */
    private Integer quantity;


    private String sizeGroupNm;

    /**
     * 外键，尺码ID
     */
    private Long sizeId;
    /**
     * 特体
     */
    private String sizeSpec;
    /**
     * 序号
     */
    private Integer sizeSort;

}
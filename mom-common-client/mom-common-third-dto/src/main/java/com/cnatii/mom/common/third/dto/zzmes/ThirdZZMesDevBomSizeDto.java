package com.cnatii.mom.common.third.dto.zzmes;

import lombok.Data;

/**
 * @className: ThirdZZMesPlanOrderSizeDetailDto
 * @description: plan_order_size_detail[下单明细尺码明细]
 * @author: wang-msh
 * @date: 2021/10/09
 **/
@Data
public class ThirdZZMesDevBomSizeDto {
    /**
     * 尺码组
     */
    private String sizeGroup;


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
package com.cnatii.mom.data.vo.result;

import lombok.Data;

/**
 * 品牌查询结果
 *
 * @author WangY
 * @date 2023/09/16
 */
@Data
public class BrandResultDto {

    /**
     * 品牌主键
     */
    private String id;

    /**
     * 业务板块主键
     */
    private String businessPieceId;

    /**
     * 品牌代码
     */
    private String brandCode;

    /**
     * 品牌名称
     */
    private String brandName;

}

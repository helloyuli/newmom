package com.cnatii.mom.common.product.dto.add;

import lombok.Data;

/**
 * 款式部件列表
 *
 * @author WangY
 * @date 2023/10/14
 */
@Data
public class ModelComponentListDto {



    /**
     * 部件主键
     * */
    private String id;

    /**
     * 部件代码
     * */
    private String code;

    /**
     * 部件名称
     * */
    private String name;
}

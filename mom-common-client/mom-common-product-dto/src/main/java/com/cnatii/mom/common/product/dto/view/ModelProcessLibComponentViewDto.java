package com.cnatii.mom.common.product.dto.view;

import lombok.Data;

/**
 * 款式工序流部件
 *
 * @author WangY
 * @date 2023/11/20
 */
@Data
public class ModelProcessLibComponentViewDto {

    /**
     * 部件主键
     * */
    private String componentId;

    /**
     * 部件代码
     * */
    private String componentCode;

    /**
     * 部件名称
     * */
    private String componentName;

}

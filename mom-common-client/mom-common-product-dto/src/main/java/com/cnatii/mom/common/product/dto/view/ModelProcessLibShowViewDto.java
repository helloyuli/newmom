package com.cnatii.mom.common.product.dto.view;

import lombok.Data;

import java.util.List;

/**
 * 款式工序流
 *
 * @author WangY
 * @date 2023/11/20
 */
@Data
public class ModelProcessLibShowViewDto {

    /**
     * 部件主键
     * */
    private String componentId;

    /**
     * 部件名称
     * */
    private String componentName;

    /**
     * 部件代码
     * */
    private String componentCode;


    /**
     * 头部对象-部件
     */
    private ModelProcessLibComponentViewDto componentVo;


    /**
     * 工序节点列表
     */
    private List<ModelProcessLibViewDto> processLibList;
}

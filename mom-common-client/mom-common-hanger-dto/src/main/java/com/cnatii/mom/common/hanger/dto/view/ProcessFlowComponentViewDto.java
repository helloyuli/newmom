package com.cnatii.mom.common.hanger.dto.view;

import lombok.Data;

import java.util.List;

/**
 * 款式工序流部件回显对象
 *
 * @author WangY
 * @date 2023/11/24
 */
@Data
public class ProcessFlowComponentViewDto {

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

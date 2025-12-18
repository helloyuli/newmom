package com.cnatii.mom.common.hanger.dto.view;

import lombok.Data;

import java.util.List;

/**
 * 款式工序流删除连线请求对象
 *
 * @author WangY
 * @date 2023/11/24
 */
@Data
public class ModelProcessSortDeleteLineViewDto {


    /**
     * 连线关联的节点列表
     * */
    private List<ProcessFlowViewDto> lineConnectPointList;


    /**
     * 款式工序流模型
     * */
    private List<ProcessFlowShowViewDto> allLineList;
}

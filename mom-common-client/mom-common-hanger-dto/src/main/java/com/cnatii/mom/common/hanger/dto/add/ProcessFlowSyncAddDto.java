package com.cnatii.mom.common.hanger.dto.add;

import lombok.Data;

import java.util.List;

/**
 * 款式工序流同步请求对象
 *
 * @author WangY
 * @date 2023/11/26
 */
@Data
public class ProcessFlowSyncAddDto {


    /**
     * 款式主键
     * */
    private String modelId;

    /**
     * 货号  阶段同步方法可不传递
     * */
    private String articleNo;

    /**
     * 阶段名称   新增同步方法可不传递
     * */
    private String stageName;

    /**
     * 工序列表
     * */
    private List<ProcessFlowAddDto> processList;
}

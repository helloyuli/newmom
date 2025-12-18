package com.cnatii.mom.common.hanger.dto.view;

import lombok.Data;

import java.util.List;

/**
 * 款式工序流新增操作对象
 *
 * @author WangY
 * @date 2023/11/24
 */
@Data
public class ProcessFlowToAddDto {


    /**
     * 连线起点
     */
    private ProcessFlowViewDto beginPointVo;

    /**
     * 连线终点
     */
    private ProcessFlowViewDto endPointVo;


    /**
     * 修改的节点
     */
    private ProcessFlowViewDto changePointVo;

    /**
     * 款式工序流模型
     */
    private List<ProcessFlowShowViewDto> allLineList;

    /**
     * 款式工序流日志
     */
    private ProcessFlowLogViewDto flowLogGetVo;
}

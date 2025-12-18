package com.cnatii.mom.common.hanger.dto.view;

import lombok.Data;

import java.util.List;

/**
 * @author sxm
 * @describe 人机排位工序流新增操作对象
 * @date 2024/1/9 14:26
 **/
@Data
public class RankProcessFlowToAddDto {


    /**
     * @describe 人机排位主键
     * @author sxm
     * @date 2024/1/9 14:26
     **/
    private String rankId;

    /**
     * 款式工序流模型
     */
    private List<ProcessFlowShowViewDto> allLineList;

    /**
     * 款式工序流日志
     */
    private RankProcessFlowLogViewDto flowLogGetVo;
}

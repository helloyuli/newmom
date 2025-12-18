package com.cnatii.mom.common.hanger.dto.view;


import lombok.Data;

/**
 * 疵点工序维度统计试图
 *
 * @author WangY
 * @date 2024/08/13
 */
@Data
public class OverhaulFlowProcessViewDto {


    /**
     * 产线主键
     */
    private String lineId;

    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 工序主键
     */
    private String processId;

    /**
     * 工序代码
     */
    private String processCode;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 计数
     */
    private Integer count;

    /**
     * 待处理数量
     * */
    private Integer statisticsCount;

    /**
     * 状态
     */
    private String state;
}

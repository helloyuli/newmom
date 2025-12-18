package com.cnatii.mom.common.hanger.dto.view;

import lombok.Data;

/**
 * 查询当天
 *
 * @author WangY
 * @date 2024/08/13
 */
@Data
public class OverhaulFlowByDayViewDto {

    /**
     * 产线ID
     */
    private String lineId;


    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 返修数
     */
    private Integer repairNum;


    /**
     * 合格数
     */
    private Integer flawHgNum;


    /**
     * 总数
     */
    private Integer total;

    /**
     * 合格率
     */
    private Integer rate;
}

package com.cnatii.mom.common.report.dto.view;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 配套日产量报表明细视图Dto
 *
 * @author WangY
 * @date 2024/11/22
 */
@Data
public class AppDayProductionDetailViewDto {

    /**
     * 组别
     * */
    private String lineGroup;

    /**
     * 款号
     * */
    private String modelCode;

    /**
     * 目标数
     * */
    private Integer targetNum;

    /**
     * 车间产量
     * */
    private Integer yieldDayNum;

    /**
     * 对应工段的产量
     * */
    private Integer workshopOutPut;

    /**
     * 达成率
     * */
    private BigDecimal finishRate;
}

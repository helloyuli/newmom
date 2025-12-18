package com.cnatii.mom.common.report.dto.view;

import lombok.Data;

/**
 * 日产量回显对象
 *
 * @author WangY
 * @date 2024/04/25
 */
@Data
public class AppDayProductionViewDto {


    /**
     * 日期
     * */
    private String currentDate;

    /**
     * 目标数
     * */
    private Integer targetNum;

    /**
     * 配送数
     * */
    private Integer deliveryNum;

    /**
     * 总配送数
     * */
    private Integer totalDeliveryNum;

    /**
     * 车间产量
     * */
    private Integer yieldDayNum;

    /**
     * 总车间产量
     * */
    private Integer totalYieldDayNum;

    /**
     * 对应工段的产量
     * */
    private Integer workshopOutPut;

    /**
     * 当日量
     * */
    private Integer thisDayReportCount;


}

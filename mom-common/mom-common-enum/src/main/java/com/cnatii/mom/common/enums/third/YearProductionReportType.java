package com.cnatii.mom.common.enums.third;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Description: 年度生产报表类型
 * @Author: sxm
 * @Date: 2024/4/22 11:34
 */
@Getter
@AllArgsConstructor
public enum YearProductionReportType {
    /**
     * 生产效率
     */
    PRODUCTION_EFFICIENCY(1, "生产效率"),

    //    output_HOURS(2, "产出工时"),
    ATTENDANCE_TIME(3, "出勤工时"),

    /**
     * 人员保有量
     */
    NUMBER_OF_PERSONNEL(4, "人员保有量"),

    /**
     * 人均产值
     */
    PER_CAPITA_OUTPUT(5, "人均产值"),

    /**
     * 平均工资
     */
    AVERAGE_WAGE(6, "平均工资"),

    /**
     * 出勤率
     */
    ATTENDANCE_RATE(7, "出勤率"),

    /**
     * 生产产量
     */
    PRODUCTION(8, "生产产量");

    /**
     * 类型
     */
    private final Integer code;

    /**
     * 描述
     */
    private final String name;

}

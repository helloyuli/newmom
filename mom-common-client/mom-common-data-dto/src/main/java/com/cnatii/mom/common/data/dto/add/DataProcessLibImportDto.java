package com.cnatii.mom.common.data.dto.add;

import java.math.BigDecimal;

/**
 * @ClassName DataProcessLibImportDto
 * @Description
 * @Author fyname
 * @Date 2023-12-09 10:34
 * @Version 1.0
 */

public class DataProcessLibImportDto {


    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工序等级
     */
    private String processLevel;

    /**
     * 部件
     */
    private String component;

    /**
     * 部件名
     */
    private String componentName;

    /**
     * 工段
     */
    private String workshop;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 机种
     */
    private String machineType;

    /**
     * 机种名
     */
    private String machineName;

    /**
     * 针布代码
     */
    private String clothingTypeCode;

    /**
     * 针布名称
     */
    private String clothingTypeName;

    /**
     * 分析时间
     */
    private Integer analysisTime;

    /**
     * 宽放
     */
    private BigDecimal widthSite;



    /**
     * 难度系数
     */
    private BigDecimal difficultyLevel;


    /**
     * 标准时间
     */
    private Integer standTime;

    /**
     * 工价
     */
    private BigDecimal wages;
}

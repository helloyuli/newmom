package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 款式工序分析已存在工序导入实体类
 *
 * @author WangY
 * @date 2023/12/11
 */
@Data
public class EasyPoiModelAnalysisExistProcess {

    @Excel(name = "顺序号")
    private Integer sortNum;

    @Excel(name = "工序代码")
    private String processCode;

    @Excel(name = "工序名称")
    private String processName;

    private String component;

    @Excel(name = "部件")
    private String componentName;

    private String workshop;

    private String workshopNo;

    @Excel(name = "工段")
    private String workshopName;

    private String clothingTypeCode;

    @Excel(name = "针步类别")
    private String clothingTypeName;

    private String machineType;

    @Excel(name = "机种")
    private String machineTypeName;

    private String processLevel;

    @Excel(name = "工序等级")
    private String processLevelName;

    @Excel(name = "难易系数")
    private BigDecimal difficultyLevel;
    
    @Excel(name = "基准时间")
    private Integer analysisTime;

    @Excel(name = "异常时间")
    private Integer abnormalTime;

    @Excel(name = "测定时间")
    private Integer measureTime;

    @Excel(name = "测时件资")
    private BigDecimal measurePrice;

    @Excel(name = "异常单价")
    private BigDecimal abnormalPrice;

    @Excel(name = "宽放")
    private BigDecimal timeAllowance;

    @Excel(name = "订单系数")
    private BigDecimal orderCoefficient;

    @Excel(name = "秒标准工价")
    private BigDecimal secondStandPrice;

    @Excel(name = "标准时间")
    private Integer standTime;

    @Excel(name = "排单时间")
    private Integer leadTime;

    @Excel(name = "标准工价")
    private BigDecimal wages;

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "货号")
    private String articleNo;

    @Excel(name = "套装")
    private String suit;

    @Excel(name = "季度")
    private String quarter;

    @Excel(name = "阶段")
    private String stage;
}

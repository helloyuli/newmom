package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 工序分析草稿箱导入对象
 *
 * @author WangY
 * @date 2024/05/23
 */
@Data
public class EasyPoiAnalysisProcessDrafts {




    /**
     * 成本顺序号
     * */
    @Excel(name = "顺序号")
    private Integer costSortNumber;

    private Integer sortNum;

    @Excel(name = "工序代码")
    private String processCode;

    @Excel(name = "工序名称")
    private String processName;

    /**
     * 工序主键
     * */
    private String processId;

    private String component;

    private String componentCode;

    @Excel(name = "部件")
    private String componentName;

    private String workshopCode;

    private String workshopNo;

    @Excel(name = "工段")
    private String workshopName;



    /**
     * 其实存的是主键
     * */
    private String clothingTypeCode;

    /**
     * 这里存的是代码
     * */
    private String clothingTypeNo;

    @Excel(name = "针步类别")
    private String clothingTypeName;

    private String machineType;

    @Excel(name = "机种")
    private String machineTypeName;

    @Excel(name = "分析时间")
    private Integer analysisTime;

    @Excel(name = "异常时间")
    private Integer abnormalTime;

    @Excel(name = "工序等级")
    private String processLevelName;

    private String processLevel;

    @Excel(name = "难易系数")
    private BigDecimal difficultyLevel;

    @Excel(name = "标准时间")
    private Integer standTime;

    @Excel(name = "工价")
    private BigDecimal wages;

    @Excel(name = "排单时间")
    private Integer leadTime;


}

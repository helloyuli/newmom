package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 工序分析草稿箱导入对象
 *
 * @author WangY
 * @date 2024/05/23
 */
@Data
public class EasyPoiBatchAnalysisProcessDrafts {

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "阶段")
    private String stageName;

    @Excel(name = "部件")
    private String componentName;

    @Excel(name = "工段")
    private String workshopName;

    @Excel(name = "针步类别")
    private String clothingTypeName;

    @Excel(name = "机种")
    private String machineTypeName;

    @Excel(name = "工序名称")
    private String processName;

    /**
     * 顺序号
     */
    private Integer costSortNumber;

    /**
     * 部件编号
     */
    private String componentCode;

    /**
     * 工段主键
     */
    private String workshopCode;

    /**
     * 工段代码
     */
    private String workshopNo;

    /**
     * 针布代码
     */
    private String clothingTypeCode;

    /**
     * 机种
     */
    private String machineType;

    /**
     * 工序等级
     */
    private String processLevel;

    /**
     * 工序等级名称
     */
    private String processLevelName;
}

package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 款式工序库导出对象
 *
 * @author WangY
 * @date 2024/01/25
 */
@Data
@ExcelIgnoreUnannotated
public class ModelProcessLibExportVo {

    @ExcelProperty(value = "顺序号", order = 1)
    private Integer sortNumber;

    /**
     * 款号
     */
    @ExcelProperty(value = "款号", order = 1)
    private String modelCode;

    /**
     * 品类主键
     */
    @ExcelProperty(value = "品名", order = 2)
    private String styleClassifyName;

    /**
     * 季度-字典表详情-name
     */
    @ExcelProperty(value = "季度", order = 3)
    private String quarterDictionaryDetailName;

    /**
     * 颜色
     * */
    @ExcelProperty(value = "颜色", order = 4)
    private String color;

    /**
     * 阶段名称
     * */
    @ExcelProperty(value = "阶段", order = 6)
    private String stageName;

    /**
     * 阶段
     * */
    private Byte stage;

//    @ExcelProperty(value = "工序顺序号", order = 6)
//    private Integer sortNumber;

    /**
     * 工序代码
     */
    @ExcelProperty(value = "工序代码", order = 7)
    private String processCode;

    /**
     * 工序名称
     */
    @ExcelProperty(value = "工序名称", order = 8)
    private String processName;

    /**
     * 工序等级
     */
    @ExcelProperty(value = "工序等级", order = 9)
    private String processLevelName;


    /**
     * 部件名称
     * */
    @ExcelProperty(value = "部件", order = 10)
    private String componentName;

    /**
     * 工段名称
     * */
    @ExcelProperty(value = "工段", order = 11)
    private String workshopName;

    /**
     * 机种名称
     * */
    @ExcelProperty(value = "机种", order = 12)
    private String machineTypeName;

    /**
     * 针布名称
     */
    @ExcelProperty(value = "针布类别", order = 13)
    private String clothingTypeName;

    /**
     * 分析时间
     */
    @ExcelProperty(value = "分析时间", order = 14)
    private Integer analysisTime;

    /**
     * 排流水时间:分析时间*0.7
     */
    @ExcelProperty(value = "排流水时间", order = 15)
    private BigDecimal flowingWaterTime;

    /**
     * 宽放
     */
    @ExcelProperty(value = "宽放", order = 16)
    private BigDecimal widthSite;

    /**
     * 难度系数
     */
    @ExcelProperty(value = "难易系数", order = 17)
    private BigDecimal difficultyLevel;

    /**
     * 标准时间
     */
    @ExcelProperty(value = "标准时间", order = 18)
    private Integer standTime;

    /**
     * 工价
     */
    @ExcelProperty(value = "工价", order = 19)
    private BigDecimal wages;

    /**
     * 创建人
     * */
    @ExcelProperty(value = "创建人", order = 20)
    private String createName;

    /**
     * 创建时间
     * */
    @ExcelProperty(value = "创建时间", order = 21)
    private LocalDateTime createTime;
}

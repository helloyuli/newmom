package com.cnatii.mom.hanger.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.cnatii.mom.hanger.convert.LineTypeConvert;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 人机排位工序流导出类
 *
 * @author zfkkyjy
 * @date 2024/02/21
 */
@Data
@ExcelIgnoreUnannotated
public class RankProcessFlowExportVo {

    /**
     * 工序顺序号
     */
    @ExcelProperty(value = "顺序号", order = 10)
    private Integer sortNum;

    /**
     * 款号
     * */
    @ExcelProperty(value = "款号", order = 20)
    private String modelCode;

    /**
     * 品类名称
     */
    @ExcelProperty(value = "品名", order = 30)
    private String styleClassifyName;

    /**
     * 季度-字典表详情-name
     */
    @ExcelProperty(value = "季度", order = 40)
    private String quarterDictionaryDetailName;

    /**
     * 颜色
     */
    @ExcelProperty(value = "颜色", order = 50)
    private String colourDetails;

    /**
     * 工序code
     */
    @ExcelProperty(value = "工序代码", order = 60)
    private String processCode;

    /**
     * 线内线外
     * */
    @ExcelProperty(value = "线内线外", order = 61, converter = LineTypeConvert.class)
    private Integer lineType;

    /**
     * 工序名称
     */
    @ExcelProperty(value = "工序名称", order = 70)
    private String processName;

    /**
     * 工序等级
     */
    @ExcelProperty(value = "工序等级", order = 80)
    private String processLevelName;

    /**
     * 部件名称
     */
    @ExcelProperty(value = "部件", order = 90)
    private String componentName;

    /**
     * 工段
     */
    @ExcelProperty(value = "工段", order = 100)
    private String workshopName;

    /**
     * 机种名称
     */
    @ExcelProperty(value = "机种", order = 110)
    private String machineTypeName;

    /**
     * 针布名称
     */
    @ExcelProperty(value = "针布类别", order = 120)
    private String clothingTypeName;

    /**
     * 分析时间
     */
//    @ExcelProperty(value = "分析时间", order = 130)
//    private Integer analysisTime;

    /**
     * 流水时间--> 分析时间*0.7 小数点两位
     */
//    @ExcelProperty(value = "排流水时间", order = 140)
//    private BigDecimal flowingWaterTime;

    /**
     * 宽放
     */
//    @ExcelProperty(value = "宽放", order = 150)
//    private BigDecimal widthSite;

    /**
     * 难度系数
     */
//    @ExcelProperty(value = "难易系数", order = 160)
//    private BigDecimal difficultyLevel;

    /**
     * 标准时间
     */
//    @ExcelProperty(value = "标准时间", order = 170)
//    private Integer standTime;

    /**
     * 工价
     */
//    @ExcelProperty(value = "工价", order = 180)
//    private BigDecimal wages;

    /**
     * 排单时间
     * */
    @ExcelProperty(value = "排单时间", order = 180)
    private Integer leadTime;

    /**
     * 站位以及站位操作人
     * */
    @ExcelProperty(value = "站位", order = 190)
    private String stationName;

    @ExcelProperty(value = "操作人", order = 191)
    private String operator;

    /**
     * 创建人
     * */
    @ExcelProperty(value = "创建人", order = 200)
    private String createName;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间", order = 210)
    private LocalDateTime createTime;

    @ExcelProperty(value = "是否禁用", order = 220)
    private String disableFlagName;
}

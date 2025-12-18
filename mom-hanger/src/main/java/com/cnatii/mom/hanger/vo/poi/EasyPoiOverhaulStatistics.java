package com.cnatii.mom.hanger.vo.poi;


import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;


/**
 * 吊挂返修处理统计表导出
 *
 * @author WangY
 * @date 2023/09/26
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiOverhaulStatistics {

    @ExcelProperty(value = "报告日期")
    private LocalDate reportDate;

    @ExcelProperty(value = "班组")
    private String lineName;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "问题工序")
    private String processName;

    @ExcelProperty(value = "总返修次数")
    private Integer sumOverhaulNum;

    @ExcelProperty(value = "解决数量")
    private Integer handleOverhaulNum;

    @ExcelProperty(value = "异常描述")
    private String abnormalMemo;

    @ExcelProperty(value = "行动方案")
    private String actionPlan;

    @ExcelProperty(value = "解决人")
    private String createName;

    @ExcelProperty(value = "解决时间")
    private LocalDateTime createTime;

}

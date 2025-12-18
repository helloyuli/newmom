package com.cnatii.mom.pdm.vo.poi;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * 订单细码报表导出对象
 *
 * @author WangY
 * @date 2024/09/24
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiModelPunchingTaskVo {

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "打版状态")
    private String processStatusName;

    @ExcelProperty(value = "订单状态")
    private String developOrderStatusName;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "品牌")
    private String brandName;

    @ExcelProperty(value = "季度")
    private String quarterDetailName;

    @ExcelProperty(value = "阶段")
    private String stageDetailName;

    @ExcelProperty(value = "数量")
    private String totalQuantity;

    @ExcelProperty(value = "交期")
    private LocalDate deliveryTime;

    @ExcelProperty(value = "分配员工")
    private String defaultResponsibilityPersonName;

    @ExcelProperty(value = "确认人")
    private String confirmName;

    @ExcelProperty(value = "完成时间")
    private LocalDate confirmTime;

    @ExcelProperty(value = "计划开始时间")
    private String planBeginDateTime;

    @ExcelProperty(value = "计划结束时间")
    private String planFinishDateTime;

    @ExcelProperty(value = "备注")
    private String memo;
}

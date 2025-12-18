package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 货号工价统计表导入导出对象
 *
 * @author WangY
 * @date 2024/10/15
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiModelPriceStatisticsVo {

    @Excel(name = "导入月份")
    @ExcelProperty(value = "导入月份", order = 10)
    private String month;

    @Excel(name = "款号")
    @ExcelProperty(value = "款号", order = 20)
    private String modelCode;

    @Excel(name = "货号")
    @ExcelProperty(value = "货号", order = 30)
    private String articleNo;

    @Excel(name = "颜色")
    @ExcelProperty(value = "颜色", order = 40)
    private String colorDetail;

    @Excel(name = "订单数")
    @ExcelProperty(value = "订单数", order = 50)
    private Long sumOrderNum;

    @Excel(name = "入库数量")
    @ExcelProperty(value = "入库数量", order = 60)
    private Integer quantityReceived;

    @ExcelProperty(value = "裁床单价", order = 70)
    private BigDecimal cuttingBedUnitPrice;

    @ExcelProperty(value = "补片单价", order = 80)
    private BigDecimal patchworkUnitPrice;

    @ExcelProperty(value = "验片单价", order = 90)
    private BigDecimal unitPriceOfInspectedPieces;

    @ExcelProperty(value = "车缝单价", order = 100)
    private BigDecimal sewingUnitPrice;

    @ExcelProperty(value = "充绒单价", order = 110)
    private BigDecimal downFillingUnitPrice;

    @ExcelProperty(value = "模板机单价", order = 120)
    private BigDecimal templateMachineUnitPrice;

    @ExcelProperty(value = "配套线外组单价", order = 130)
    private BigDecimal accessoryLineExternalTeamUnitPrice;

    @ExcelProperty(value = "大烫单价", order = 140)
    private BigDecimal largeIroningUnitPrice;

    @ExcelProperty(value = "包装单价", order = 150)
    private BigDecimal packagingUnitPrice;

    @ExcelProperty(value = "烫画工价", order = 160)
    private BigDecimal heatTransferUnitPrice;

    @ExcelProperty(value = "贴膜/冲孔/激光切工价", order = 170)
    private BigDecimal laminationLaborPrice;

    @ExcelProperty(value = "无缝/热压", order = 180)
    private BigDecimal heatPressLaborPrice;

    @ExcelProperty(value = "车捆条", order = 190)
    private BigDecimal seamingBindingUnitPrice;

}

package com.cnatii.mom.product.vo.output;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 订单详情导出
 * </p>
 *
 * @author lfh
 * @since 2024-05-18
 */
@Data
@ExcelIgnoreUnannotated
public class PurchaseOrderDetailsExcelGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

   
    @ExcelProperty(value = "订单编号")
    private String purchaseOrderNumber;
    
    @ExcelProperty(value = "订单行号")
    private Integer rowNo;
    
    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "大货款号")
    private String modelCode;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "供应商名称")
    private String materialsFactory;

    @ExcelProperty(value = "物料类型")
    private String materialType;

    @ExcelProperty(value = "商品编号")
    private String productCode;

    @ExcelProperty(value = "下单数量")
    private BigDecimal orderConverNumber;

    @ExcelProperty(value = "发货数量")
    private BigDecimal shipmentQuantity;

    @ExcelProperty(value = "缸号")
    private Integer vatNumber;

    @ExcelProperty(value = "卷号")
    private String volumeNumber;

    @ExcelProperty(value = "物料编号")
    private String materialNo;

    @ExcelProperty(value = "物料名称")
    private String materialName;

    @ExcelProperty(value = "颜色")
    private String colorPart;

    @ExcelProperty(value = "用法部位")
    private String usePart;

    @ExcelProperty(value = "部位代号")
    private String partCode;

    @ExcelProperty(value = "对色标准")
    private String colorComparisonStandard;

    @ExcelProperty(value = "撞色信息")
    private String clashingColorInformation;

    @ExcelProperty(value = "采购单价")
    private BigDecimal price;

    @ExcelProperty(value = "计量单位")
    private String unit;

    @ExcelProperty(value = "料率OK")
    private String materialRateOk;

    @ExcelProperty(value = "备注")
    private String memo;

    @ExcelProperty(value = "成份")
    private String ingredient;

    @ExcelProperty(value = "纱支")
    private String yarnCount;

    @ExcelProperty(value = "幅宽")
    private BigDecimal fabricWidth;

    @ExcelProperty(value = "克重")
    private BigDecimal grammage;

    @ExcelProperty(value = "密度")
    private String density;

    @ExcelProperty(value = "面料功能性")
    private String fabricFunctionality;

    @ExcelProperty(value = "面料后整理")
    private String fabricFinish;

    @ExcelProperty(value = "印绣花性质")
    private String printProperties;

    @ExcelProperty(value = "印绣花温度")
    private Integer printTemperature;

    @ExcelProperty(value = "面料评审意见")
    private String fabricCheckMemo;

    @ExcelProperty(value = "面料匹配颜色")
    private String fabricColorMatch;

}

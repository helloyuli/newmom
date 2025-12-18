package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * mrp计算详情页导入料率
 *
 * @author WangY
 * @date 2024/05/17
 */
@Data
public class EasyPoiMrpDetailVo {

//    @Excel(name = "货号")
//    @NotBlank(message = "货号不能为空")
//    private String articleNo;
//
//    @Excel(name = "供应商简称")
//    @NotBlank(message = "供应商简称不能为空")
//    private String materialsFactory;
//
//    @Excel(name = "物料名称")
//    @NotBlank(message = "物料名称不能为空")
//    private String materialName;
//
//    @Excel(name = "物料编号")
//    @NotBlank(message = "物料编号不能为空")
//    private String materialNo;
//
//    @Excel(name = "用法部位")
//    @NotBlank(message = "用法部位不能为空")
//    private String usePart;
//
//    @Excel(name = "料率名称")
//    @NotBlank(message = "料率名称")
//    private String rateName;
//
//    @Excel(name = "料率值")
//    private BigDecimal rate;
//
//    @Excel(name = "日期")
//    private LocalDate importDate;

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "差异货号")
    private String articleNo;

    @Excel(name = "业务板块")
    private String businessSector;

    @Excel(name = "开发成衣厂")
    private String developingFactory;

    @Excel(name = "大货成衣厂")
    private String largeFactory;

    @Excel(name = "面料编号")
    private String materialNo;

    @Excel(name = "面料K编号")
    private String materialNoK;

    @Excel(name = "物料名称")
    private String materialName;

    @Excel(name = "部位代码")
    private String partCode;

    @Excel(name = "使用部位")
    private String usePart;

    @Excel(name = "报价门幅(英寸)")
    private String quotationRange;

    @Excel(name = "报价幅宽(米)")
    private String quotationWidth;

    @Excel(name = "报价克重")
    private String quotationWeight;

    @Excel(name = "料率")
    private BigDecimal rate;

    @Excel(name = "采购单位")
    private String unit;

    @Excel(name = "品名")
    private String styleClassifyName;

    @Excel(name = "面料类型")
    private String fabricType;

    @Excel(name = "面料成份")
    private String yarnPeriod;

    @Excel(name = "面料使用描述")
    private String fabricDescription;

    @Excel(name = "备注")
    private String remarks;

    @Excel(name = "采用状态")
    private String adoptingStatus;

    @Excel(name = "料率备注")
    private String rateRemarks;

    @Excel(name = "阶段")
    private String stageDictionaryDetailName;

    @Excel(name = "供应商")
    private String materialsFactory;

    @Excel(name = "幅宽单位")
    private String widthUnit;

    @Excel(name = "特殊工艺")
    private String specialProcess;

    @Excel(name = "针梭织")
    private String needleWeaving;

    @Excel(name = "利用率")
    private String utilizationRate;

    @Excel(name = "特殊裁法")
    private String specialCutting;

    @Excel(name = "版型类型")
    private String patternType;

    @Excel(name = "系列")
    private String series;

    @Excel(name = "料率名称")
    private String rateName;

    private String sizeRange;

    private String passRateMontage;
}

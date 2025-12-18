package com.cnatii.mom.product.vo.input.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;


/**
 * 销售订单导出
 *
 * @author WangY
 * @date 2023/09/26
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiOrderViewDto {

    @Excel(name = "审核状态")
    @ExcelProperty(value = "审核状态")
    private String auditStatusName;

    @Excel(name = "销售订单号")
    @ExcelProperty(value = "销售订单号")
    private String orderNumber;

    @Excel(name = "订单来源")
    @ExcelProperty(value = "订单来源")
    private String sourceName;

    @Excel(name = "来源单号")
    @ExcelProperty(value = "来源单号")
    private String sourceNumber;

    @Excel(name = "款号")
    @ExcelProperty(value = "款号")
    private String modelCode;

    @Excel(name = "开发款号")
    @ExcelProperty(value = "开发款号")
    private String developmentStyleNo;

    @Excel(name = "品牌")
    @ExcelProperty(value = "品牌")
    private String brandName;

    @Excel(name = "品名")
    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @Excel(name = "吊牌品名")
    @ExcelProperty(value = "吊牌品名")
    private String itemName;

    @Excel(name = "订单名称")
    @ExcelProperty(value = "订单名称")
    private String orderName;

    @Excel(name = "开发成品供应商")
    @ExcelProperty(value = "开发成品供应商")
    private String finishedProductSupplier;

    @Excel(name = "订单数量")
    @ExcelProperty(value = "订单数量")
    private Long orderQuality;

    @DateTimeFormat(value = "yyyy-MM-dd")
    @Excel(name = "合同交期")
    @ExcelProperty(value = "合同交期")
    private LocalDate deliveryTime;

    @DateTimeFormat(value = "yyyy-MM-dd")
    @Excel(name = "工厂交期")
    @ExcelProperty(value = "工厂交期")
    private LocalDate factoryDeliveryTime;

    @Excel(name = "季度")
    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @Excel(name = "阶段")
    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @Excel(name = "订单批次")
    @ExcelProperty(value = "订单批次")
    private String orderBatchName;

    @Excel(name = "快反类型")
    @ExcelProperty(value = "快反类型")
    private String quickResponseType;

    @Excel(name = "SAP业务类型")
    @ExcelProperty(value = "SAP业务类型")
    private String sapBusinessType;

    @Excel(name = "客户名称")
    @ExcelProperty(value = "客户名称")
    private String customerName;

    @DateTimeFormat(value = "yyyy-MM-dd")
    @Excel(name = "下单时间")
    @ExcelProperty(value = "下单时间")
    private LocalDate orderTime;

    @Excel(name = "针梭织")
    @ExcelProperty(value = "针梭织")
    private String knitWovenDictionaryDetailName;

    @Excel(name = "计量单位")
    @ExcelProperty(value = "计量单位")
    private String orderUnitName;

    @Excel(name = "销售类型")
    @ExcelProperty(value = "销售类型")
    private String saleTypeName;

    @Excel(name = "订单属性")
    @ExcelProperty(value = "订单属性")
    private String orderAttributeName;

    @Excel(name = "入库仓库")
    @ExcelProperty(value = "入库仓库")
    private String warehouseName;

    @Excel(name = "业务板块")
    @ExcelProperty(value = "业务板块")
    private String businessPieceName;

    @Excel(name = "计划业务分类")
    @ExcelProperty(value = "计划业务分类")
    private String planBusinessCategory;

    @Excel(name = "应季属性")
    @ExcelProperty(value = "应季属性")
    private String seasonalType;

    @Excel(name = "上市波段")
    @ExcelProperty(value = "上市波段")
    private String launchWave;

    @Excel(name = "系列")
    @ExcelProperty(value = "系列")
    private String seriesName;

    @Excel(name = "子系列")
    @ExcelProperty(value = "子系列")
    private String subSeries;

    @Excel(name = "故事包")
    @ExcelProperty(value = "故事包")
    private String storyPack;

    @Excel(name = "大货成衣厂")
    @ExcelProperty(value = "大货成衣厂")
    private String larFactory;

    @Excel(name = "销售国家")
    @ExcelProperty(value = "销售国家")
    private String countryName;

    @Excel(name = "国家代码")
    @ExcelProperty(value = "国家代码")
    private String countryCode;

    @ColumnWidth(20)
    @DateTimeFormat(value = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "开放日期")
    @ExcelProperty(value = "开放日期")
    private LocalDateTime openDate;

    @Excel(name = "创建人")
    @ExcelProperty(value = "创建人")
    private String createName;

    @ColumnWidth(20)
    @DateTimeFormat(value = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间")
    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;

    @Excel(name = "更新人")
    @ExcelProperty(value = "更新人")
    private String updateName;

    @ColumnWidth(20)
    @DateTimeFormat(value = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间")
    @ExcelProperty(value = "更新时间")
    private LocalDateTime updateTime;

    @Excel(name = "审核人")
    @ExcelProperty(value = "审核人")
    private String auditName;

    @ColumnWidth(20)
    @DateTimeFormat(value = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间")
    @ExcelProperty(value = "审核时间")
    private LocalDateTime auditTime;
}
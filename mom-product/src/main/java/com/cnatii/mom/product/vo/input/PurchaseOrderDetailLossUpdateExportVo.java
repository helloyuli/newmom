package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 材料详情导入批量更改损耗VO
 *
 * @author WangY
 * @date 2024/05/09
 */
@Data
public class PurchaseOrderDetailLossUpdateExportVo {

    @Excel(name = "序号")
    private Integer rowNo;

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "货号")
    private String articleNo;

    @Excel(name = "国家")
    private String countryName;

    @Excel(name = "季度")
    private String quarterDictionaryDetailName;

    @Excel(name = "品名")
    private String styleClassifyName;

    @Excel(name = "预下单数量")
    private Long preOrderQuantity;

    @Excel(name = "精准数量")
    private Long accurateQuantity;

    @Excel(name = "供应商简称")
    private String materialsFactory;

    @Excel(name = "商品编号")
    private String productCode;

    @Excel(name = "物料类型")
    private String materialType;

    @Excel(name = "物料编号")
    private String materialNo;

    @Excel(name = "材料名称")
    private String materialName;

    @Excel(name = "材料详情")
    private String fabricDetail;

    @Excel(name = "颜色部位")
    private String colorPart;

    @Excel(name = "料率(系统)")
    private BigDecimal systemRate;

    @Excel(name = "料率(OK)")
    private BigDecimal tureRate;

    @Excel(name = "下单料率")
    private BigDecimal orderConverRate;

    @Excel(name = "损耗")
    private BigDecimal wastage;

    @Excel(name = "成衣数")
    private Long finishQuantity;

    @Excel(name = "扣减库存数量")
    private Long deductStockQuantity;

    @Excel(name = "下单数")
    private BigDecimal orderConverNumber;

    @Excel(name = "面料功能性")
    private String fabricFunctionality;

    @Excel(name = "面料后整理")
    private String fabricFinish;

    @Excel(name = "原款号")
    private String originalModelCode;

    @Excel(name = "材料要求配套期")
    private LocalDateTime materialSyncDeadline;

    @Excel(name = "材料配套交货期")
    private LocalDateTime coordinateMaterialDeliveryDate;

    @Excel(name = "首回交期")
    private LocalDateTime firstDeliveryDate;

    @Excel(name = "跟进交期")
    private LocalDateTime deliveryScheduleTracking;

    @Excel(name = "要求最晚材料配套期")
    private LocalDateTime latestMaterialDate;

    @Excel(name = "对色标准")
    private String colorComparisonStandard;

    @Excel(name = "撞色信息")
    private String clashingColorInformation;

    @Excel(name = "用法部位")
    private String usePart;

    @Excel(name = "部位代码")
    private String partCode;

    @Excel(name = "单价")
    private BigDecimal price;

    @Excel(name = "单位")
    private String unit;

    @Excel(name = "成分")
    private String ingredient;

    @Excel(name = "纱支")
    private String yarnCount;

    @Excel(name = "幅宽")
    private BigDecimal fabricWidth;

    @Excel(name = "克重")
    private BigDecimal grammage;

    @Excel(name = "密度")
    private String density;

    @Excel(name = "印绣花性质")
    private String printProperties;

    @Excel(name = "印绣花温度")
    private Integer printTemperature;

    @Excel(name = "面料评审意见")
    private String fabricCheckMemo;

    @Excel(name = "面料匹配颜色")
    private String fabricColorMatch;

    @Excel(name = "备注")
    private String memo;

    @Excel(name = "批板信息")
    private String batchBoardInformation;

    @Excel(name = "条件")
    private String orderCondition;

}

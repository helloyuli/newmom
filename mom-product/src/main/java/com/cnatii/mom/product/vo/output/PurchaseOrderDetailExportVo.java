package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 材料详情导出VO
 *
 * @author WangY
 * @date 2024/05/09
 */
@Data
@ExcelIgnoreUnannotated
public class PurchaseOrderDetailExportVo {

    @ExcelProperty(value = "序号", order = 1)
    private Integer rowNo;

    @ExcelProperty(value = "款号", order = 2)
    private String modelCode;

    @ExcelProperty(value = "货号", order = 3)
    private String articleNo;

    @ExcelProperty(value = "国家", order = 4)
    private String countryName;

    @ExcelProperty(value = "季度", order = 5)
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "品名", order = 6)
    private String styleClassifyName;

    @ExcelProperty(value = "预下单数量", order = 7)
    private Long preOrderQuantity;

    @ExcelProperty(value = "精准数量", order = 8)
    private Long accurateQuantity;

    @ExcelProperty(value = "供应商简称", order = 9)
    private String materialsFactory;

    @ExcelProperty(value = "商品编号", order = 10)
    private String productCode;

    @ExcelProperty(value = "物料类型", order = 11)
    private String materialType;

    @ExcelProperty(value = "物料编号", order = 12)
    private String materialNo;

    @ExcelProperty(value = "材料名称", order = 13)
    private String materialName;

    @ExcelProperty(value = "材料详情", order = 14)
    private String fabricDetail;

    @ExcelProperty(value = "颜色部位", order = 15)
    private String colorPart;

    @ExcelProperty(value = "料率(系统)", order = 16)
    private BigDecimal systemRate;

    @ExcelProperty(value = "料率(OK)", order = 17)
    private BigDecimal tureRate;

    @ExcelProperty(value = "下单料率", order = 18)
    private BigDecimal orderConverRate;

    @ExcelProperty(value = "损耗", order = 19)
    private BigDecimal wastage;

    @ExcelProperty(value = "成衣数", order = 20)
    private Long finishQuantity;

    @ExcelProperty(value = "扣减库存数量", order = 21)
    private Long deductStockQuantity;

    @ExcelProperty(value = "下单数", order = 22)
    private BigDecimal orderConverNumber;

    @ExcelProperty(value = "面料功能性", order = 23)
    private String fabricFunctionality;

    @ExcelProperty(value = "面料后整理", order = 24)
    private String fabricFinish;

    @ExcelProperty(value = "原款号", order = 25)
    private String originalModelCode;

    @ExcelProperty(value = "材料要求配套期", order = 26)
    private LocalDateTime materialSyncDeadline;

    @ExcelProperty(value = "材料配套交货期", order = 27)
    private LocalDateTime coordinateMaterialDeliveryDate;

    @ExcelProperty(value = "首回交期", order = 28)
    private LocalDateTime firstDeliveryDate;

    @ExcelProperty(value = "跟进交期", order = 29)
    private LocalDateTime deliveryScheduleTracking;

    @ExcelProperty(value = "要求最晚材料配套期", order = 30)
    private LocalDateTime latestMaterialDate;

    @ExcelProperty(value = "对色标准", order = 31)
    private String colorComparisonStandard;

    @ExcelProperty(value = "撞色信息", order = 32)
    private String clashingColorInformation;

    @ExcelProperty(value = "用法部位", order = 33)
    private String usePart;

    @ExcelProperty(value = "部位代码", order = 34)
    private String partCode;

    @ExcelProperty(value = "单价", order = 35)
    private BigDecimal price;

    @ExcelProperty(value = "单位", order = 36)
    private String unit;

    @ExcelProperty(value = "成分", order = 37)
    private String ingredient;

    @ExcelProperty(value = "纱支", order = 38)
    private String yarnCount;

    @ExcelProperty(value = "幅宽", order = 39)
    private BigDecimal fabricWidth;

    @ExcelProperty(value = "克重", order = 40)
    private BigDecimal grammage;

    @ExcelProperty(value = "密度", order = 41)
    private String density;

    @ExcelProperty(value = "印绣花性质", order = 42)
    private String printProperties;

    @ExcelProperty(value = "印绣花温度", order = 43)
    private Integer printTemperature;

    @ExcelProperty(value = "面料评审意见", order = 44)
    private String fabricCheckMemo;

    @ExcelProperty(value = "面料匹配颜色", order = 45)
    private String fabricColorMatch;

    @ExcelProperty(value = "备注", order = 46)
    private String memo;

    @ExcelProperty(value = "批板信息", order = 47)
    private String batchBoardInformation;

    @ExcelProperty(value = "条件", order = 48)
    private String orderCondition;

}

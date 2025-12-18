package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 采购订单导出VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-16
 */
@Data
@ExcelIgnoreUnannotated
public class PurchaseOrderExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "大货款号")
    private String modelCode;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "大货材料厂")
    private String materialsFactory;

    @ExcelProperty(value = "材料分类")
    private String materialType;

    @ExcelProperty(value = "商品编号")
    private String productCode;

    @ExcelProperty(value = "材料编号")
    private String materialNo;

    @ExcelProperty(value = "材料名称")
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

    @ExcelProperty(value = "单价")
    private BigDecimal price;

    @ExcelProperty(value = "单位")
    private String unit;

    // 料率ok
    @ExcelProperty(value = "料率ok")
    private String orderConverRate;

    @ExcelProperty(value = "成衣数")
    private Long finishQuantity;

    // 下单数
    @ExcelProperty(value = "下单数")
    private String orderConverNumber;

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

//    @ExcelProperty(value = "采购订单编号")
//    private String purchaseOrderNumber;
//
//    @ExcelProperty(value = "采购订单行号")
//    private Integer rowNo;
//
//    @ExcelProperty(value = "关联采购申请单")
//    private String requestNumber;
//
//    @ExcelProperty(value = "订单状态")
//    private String orderStatus;
//
//    @ExcelProperty(value = "缸号")
//    private Integer vatNumber;
//
//    @ExcelProperty(value = "是否免费")
//    private String free;
//
//    @ExcelProperty(value = "采购数量")
//    private BigDecimal purchaseQuantity;
//
//    @ExcelProperty(value = "面料匹配颜色")
//    private String fabricColorMatch;
//
//    @ExcelProperty(value = "原款号")
//    private String originalModelCode;
//
//    @ExcelProperty(value = "备注")
//    private String memo;
//
//    @ExcelProperty(value = "扣减库存数量")
//    private Long deductStockQuantity;
//
//    @ExcelProperty(value = "材料要求配套期")
//    private LocalDateTime materialSyncDeadline;
//
//    @ExcelProperty(value = "材料配套交货期")
//    private LocalDateTime coordinateMaterialDeliveryDate;
//
//    @ExcelProperty(value = "成衣厂复期")
//    private String clothesFacDate;
//
//    @ExcelProperty(value = "成衣厂复材料期")
//    private String fabricFacDate;
//
//    @ExcelProperty(value = "要求最晚材料配套期")
//    private LocalDateTime latestMaterialDate;
//
//    @ExcelProperty(value = "采购人名称")
//    private String purchasePersonName;
//
//    @ExcelProperty(value = "采购时间")
//    private LocalDateTime purchaseTime;
}

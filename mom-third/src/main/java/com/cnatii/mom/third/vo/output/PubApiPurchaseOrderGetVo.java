package com.cnatii.mom.third.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 公共API，采购订单明细返回对象
 *
 * @author WangY
 * @date 2025/01/14
 */
@Data
public class PubApiPurchaseOrderGetVo {

    @Schema(description = "订单编号")
    private String purchaseOrderNumber;

    @Schema(description = "行号")
    private Integer rowNo;

    @Schema(description = "订单类型")
    private String requestType;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "供应商名称")
    private String materialsFactory;

    @Schema(description = "商品编码")
    private String productCode;

    @Schema(description = "材料名称")
    private String materialName;

    @Schema(description = "物料编码")
    private String materialNo;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "颜色")
    private String colorPart;

    @Schema(description = "用法部位")
    private String usePart;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "对色标准")
    private String colorComparisonStandard;

    @Schema(description = "撞色信息")
    private String clashingColorInformation;

    @Schema(description = "单价")
    private BigDecimal price;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "采购数量")
    private Long quantity;

    @Schema(description = "料率(OK)")
    private BigDecimal tureRate;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "成分")
    private String ingredient;

    @Schema(description = "纱支")
    private String yarnCount;

    @Schema(description = "幅宽")
    private BigDecimal fabricWidth;

    @Schema(description = "克重")
    private BigDecimal grammage;

    @Schema(description = "密度")
    private String density;

    @Schema(description = "面料功能性")
    private String fabricFunctionality;

    @Schema(description = "面料后整理")
    private String fabricFinish;

    @Schema(description = "印绣花性质")
    private String printProperties;

    @Schema(description = "印绣花温度")
    private Integer printTemperature;

    @Schema(description = "面料评审意见")
    private String fabricCheckMemo;

    @Schema(description = "面料匹配颜色")
    private String fabricColorMatch;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;
}

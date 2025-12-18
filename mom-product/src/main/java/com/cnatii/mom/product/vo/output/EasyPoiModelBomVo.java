package com.cnatii.mom.product.vo.output;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 系统清单功能导入对象
 *
 * @author WangY
 * @date 2024/12/23
 */
@Data
public class EasyPoiModelBomVo {

    @Excel(name = "商品编号")
    private String commodityCode;

    @Excel(name = "物料编号")
    private String materialCode;

    @Excel(name = "物料名称")
    private String materialName;

    @Excel(name = "部位代码")
    private String partCode;

    @Excel(name = "套装标识")
    private String suitTypeName;

    @Excel(name = "使用部位")
    private String usedPart;

    @Excel(name = "单价")
    private BigDecimal price;

    @Excel(name = "材料商")
    private String customerName;

    @Excel(name = "规格")
    private String specsType;

    @Excel(name = "颜色")
    private String itemColour;

    @Excel(name = "幅宽")
    private String width;

    @Excel(name = "松布时间")
    private Integer looseFabricTiming;

    @Excel(name = "开发采购用量")
    private BigDecimal batchAmountUsed;

    @Excel(name = "损耗%")
    private BigDecimal generalLoss;

    @Excel(name = "单件用量")
    private BigDecimal oneAmountUsed;

    @Excel(name = "用量单位")
    private String unit;

    @Excel(name = "料率")
    private BigDecimal rate;

    @Excel(name = "备注")
    private String memo;

}

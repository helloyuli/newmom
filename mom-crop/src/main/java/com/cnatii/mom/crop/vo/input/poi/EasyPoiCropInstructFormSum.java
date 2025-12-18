package com.cnatii.mom.crop.vo.input.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;


/**
 * 裁剪任务用量合计导出
 *
 * @author hcy
 */
@Data
public class EasyPoiCropInstructFormSum {

    @Excel(name = "物料编号")
    private String materialCode;

    @Excel(name = "物料名称")
    private String materialName;

    @Excel(name = "颜色")
    private String materialColor;

//    @Excel(name = "颜色")
    private String color;

    @Excel(name = "部位代码")
    private String partCode;

    /**
     * 数量
     * */
    @Excel(name = "裁剪应用码数")
    private BigDecimal quality;

    /**
     * 单位:BOM表中物料对应单位信息。
     */
    @Excel(name = "单位")
    private String unit;

    /**
     * 单件用量:裁剪应用码数/裁剪数（裁剪数=工作指令单合计数量）
     */
    @Excel(name = "单件用量")
    private BigDecimal calculateOneAmountUsed;

    /**
     * BOM单件用量:BOM表中字段单件用量数据值。
     */
    @Excel(name = "BOM单件用量")
    private BigDecimal oneAmountUsed;

    /**
     * 单件差异数=BOM表单件用量-单件用量。
     */
    @Excel(name = "单件差异数")
    private BigDecimal differenceOneAmountUsed;

    /**
     * BOM总用量=单件用量*订单数（采购用量）
     */
    @Excel(name = "BOM总用量")
    private BigDecimal amountUsedSum;

    /**
     * 总用量差异数=BOM总用量-裁剪应用码数。
     */
    @Excel(name = "总用量差异数")
    private BigDecimal differenceAmountUsedSum;


}

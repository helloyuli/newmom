package com.cnatii.mom.crop.vo.input.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;


/**
 * 裁剪任务导出
 *
 * @author WangY
 * @date 2023/09/26
 */
@Data
//@ToString
//@ExcelIgnoreUnannotated
public class EasyPoiCropInstructForm {

    private String cropPlanTimesId;
    @Excel(name = "序号")
    private Integer serialNumber;

    @Excel(name = "流水ID")
    private Integer flowingId;

    @Excel(name = "裁剪任务单号")
    private String cropTaskCode;

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "品名")
    private String styleClassifyName;

    @Excel(name = "季度")
    private String quarterDictionaryDetailName;

    @Excel(name = "阶段")
    private String stageDictionaryDetailName;

    @Excel(name = "色组")
    private String colourDetails;

    @Excel(name = "货号")
    private String articleNo;

    @Excel(name = "尺码/顺序号")
    private String sizeOrderNum;

    @Excel(name = "层数")
    private Integer currentStorey;

    @Excel(name = "应用码数")
    private BigDecimal usedNumber;
    /**
     * 布种
     * */
    private String partCode;

    @Excel(name = "布种")
    private String showPartCode;

    @Excel(name = "面料编码")
    private String materialCode;

    @Excel(name = "面料名称")
    private String materialName;

    /**
     * 唛架配比数相加
     */
    @Excel(name = "件数")
    private Integer sizeMarkerSum;

    /**
     * 损耗
     */
    @Excel(name = "码长(损耗)")
    private BigDecimal yardLength;

    @Excel(name = "计量单位")
    private String unit;

    @Excel(name = "bom颜色")
    private String itemColour;

    @Excel(name = "总件数")
    private Integer qualityTotal;

    @Excel(name = "唛架长度")
    private BigDecimal markerLength;


}

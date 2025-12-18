package com.cnatii.mom.wms.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 成品仓装箱区表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新成品仓装箱区表VO")
public class EasyPoiPackingAreaVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name = "款号")
    @ExcelProperty(value = "款号")
    private String modelCode;

    @Excel(name = "货号")
    @ExcelProperty(value = "货号")
    private String articleNo;

    @Excel(name = "箱码状态")
    @ExcelProperty(value = "箱码状态")
    private String caseCodeStatus;

    @Excel(name = "装箱类型")
    @ExcelProperty(value = "装箱类型")
    private String packingType;

    @Excel(name = "箱码")
    @ExcelProperty(value = "箱码")
    private String caseCode;

    @Excel(name = "采购订单号")
    @ExcelProperty(value = "采购订单号")
    private String poNum;

    @Excel(name = "行号")
    @ExcelProperty(value = "行号")
    private String rowNo;

    @Excel(name = "箱号")
    @ExcelProperty(value = "箱号")
    private Integer caseNo;

    /**
     * 品名主键
     */
    @ExcelIgnore
    private String styleClassifyId;

    @Excel(name = "品名")
    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    /**
     * 色域信息
     */
    @ExcelProperty(value = "颜色")
    private String colourDetails;

    @Excel(name = "尺码")
    @ExcelProperty(value = "尺码")
    private String measures;

    @Excel(name = "箱规")
    @ExcelProperty(value = "箱规")
    private String boxGauge;

    @Excel(name = "装箱量")
    @ExcelProperty(value = "装箱量")
    private Integer packingQuantity;

    @Excel(name = "总装箱量")
    @ExcelProperty(value = "总装箱量")
    private Integer totalPackingQuantity;

    @Excel(name = "衣服条形码")
    @ExcelProperty(value = "衣服条形码")
    private String clothingBarcode;

    @Excel(name = "重量")
    @ExcelProperty(value = "重量")
    private BigDecimal weight;

    @Excel(name = "装箱日期")
    @ExcelProperty(value = "装箱日期")
    private LocalDate packingDate;


    @ExcelProperty(value = "入库状态")
    private String stockStatusName;
}

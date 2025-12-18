package com.cnatii.mom.product.vo.output;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import com.cnatii.mom.common.core.validate.ExcelValid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 工艺路线信息导入
 *
 * @author csy
 * @create 2020-03-05 17:05
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
@ColumnWidth(20)
public class ProcessRouteImportVo {
    @ExcelIgnore
    private String modelId;

    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "货号")
    @ExcelValid(message = "货号不能有空数据！")
    private String articleNo;

    @Excel(name = "工厂")
    @ExcelValid(message = "工厂不能有空数据！")
    private String factoryCode;

    @Excel(name = "工序")
    @ExcelValid(message = "工序不能有空数据！")
    private String processes;

    @Excel(name = "控制码")
    @ExcelValid(message = "控制码不能有空数据！")
    private String controlCode;

    @Excel(name = "工作中心")
    private String workCenter;

    @Excel(name = "标准文本码")
    private String standardText;

    @Excel(name = "工序描述")
    private String processDes;

    @Excel(name = "外发净价")
    private BigDecimal priceOut;

    @Excel(name = "基本数量")
    private BigDecimal basicNumber;

    @Excel(name = "标准工时")
    private BigDecimal standTime;

    @Excel(name = "标准工时单位")
    private String unitMin;

    @Excel(name = "评估工时")
    private BigDecimal evaluateTime;

    @Excel(name = "评估工时单位")
    private String evaluateTimeUnit;

    @Excel(name = "计件工价")
    private BigDecimal pieceRate;

    @Excel(name = "计件工价单位")
    private String unitPiece;

    @Excel(name = "制造费用")
    private BigDecimal manufactureCost;

    @Excel(name = "制造费用单位")
    private String costUnit;

    @Excel(name = "外发物料组")
    private String materialsOut;

    @Excel(name = "外发成本要素")
    private String costElementsOut;

    @Excel(name = "外发供应商")
    private String suppliersOut;
}

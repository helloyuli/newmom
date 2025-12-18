
package com.cnatii.mom.product.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 产前计划-导出 bomVO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Data
@Builder
@ExcelIgnoreUnannotated
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
public class PrePlanBomExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "成衣色")
    private String readyToWearColor;

    @ExcelProperty(value = "类别")
    private String category;

    @ExcelProperty(value = "部位代码")
    private String partCode;

    @ExcelProperty(value = "材料名称")
    private String materialName;

    @ExcelProperty(value = "幅宽")
    private String width;

    @ExcelProperty(value = "克重")
    private String weight;

    @ExcelProperty(value = "布料颜色")
    private String colourDetails;

    @ExcelProperty(value = "规格")
    private String specs;

    @ExcelProperty(value = "使用部位")
    private String usedPart;

    @ExcelProperty(value = "单耗")
    private BigDecimal singleConsump;

    @ExcelProperty(value = "单位")
    private String unit;

    @ExcelProperty(value = "件数")
    private Integer quantity;

    @ExcelProperty(value = "实际领料")
    private BigDecimal actureMaterialConsump;

    @ExcelProperty(value = "备注")
    private String memo;
}

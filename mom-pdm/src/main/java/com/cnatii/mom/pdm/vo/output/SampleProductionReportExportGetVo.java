package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
/**
 * <p>
 * 样衣产量报表表VO
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣产量报表表导出VO")
public class SampleProductionReportExportGetVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "款号")
    @ExcelProperty(value = "款号", order = 1)
    private String modelCode;

    @Schema(description = "品名")
    @ExcelProperty(value = "品名", order = 2)
    private String styleClassifyName;

    @Schema(description = "品牌")
    @ExcelProperty(value = "品牌", order = 3)
    private String brandName;

    @Schema(description = "季度")
    @ExcelProperty(value = "季度", order = 4)
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    @ExcelProperty(value = "阶段", order = 5)
    private String stageDictionaryDetailName;

    @Schema(description = "品检报工数")
    @ExcelProperty(value = "品检报工数", order = 6)
    private Integer inspectionWorkHoursReport;

    @Schema(description = "报工月份")
    @ExcelProperty(value = "报工月份", order = 7)
    private String reportMonth;

    @Schema(description = "车缝单价")
    @ExcelProperty(value = "车缝单价", order = 8)
    private BigDecimal sewingUnitPrice;

    @Schema(description = "样品倍数")
    @ExcelProperty(value = "样品倍数", order = 9)
    private Integer sampleMultiple;

    @Schema(description = "样品单价")
    @ExcelProperty(value = "样品单价", order = 10)
    private BigDecimal sampleUnitPrice;

    @Schema(description = "总工价")
    @ExcelProperty(value = "总工价", order = 11)
    private BigDecimal totalCost;

}

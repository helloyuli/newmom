package com.cnatii.mom.pdm.vo.poi;

import com.alibaba.excel.annotation.ExcelIgnore;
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
 * 款式印绣花表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式印绣花表VO")
public class ExportModelPrintEmbroideryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelIgnore
    private String modelCode;

    @Schema(description = "印绣花编号")
    @ExcelProperty(value = "印绣花编号", order = 1)
    private String printEmbroideryNo;

    @Schema(description = "印绣花类型")
    @ExcelProperty(value = "类型", order = 2)
    private String printEmbroideryType;

    @Schema(description = "部位代码")
    @ExcelProperty(value = "部位代码", order = 3)
    private String partCode;

    @Schema(description = "使用部位")
    @ExcelProperty(value = "使用部位", order = 4)
    private String usePart;

    @Schema(description = "印绣花厂")
    @ExcelProperty(value = "印绣花厂", order = 5)
    private String customerName;

    @Schema(description = "印绣花性质")
    @ExcelProperty(value = "印绣花性质", order = 6)
    private String embroideryProperties;

    @Schema(description = "印绣花工艺要求")
    @ExcelProperty(value = "印绣花工艺要求", order = 7)
    private String printEmbroiderySpecification;

    @Schema(description = "印绣花尺寸")
    @ExcelProperty(value = "印绣花尺寸", order = 8)
    private String printEmbroiderySize;

    @Schema(description = "单位")
    @ExcelProperty(value = "单位", order = 9)
    private String unit;

    @Schema(description = "个数")
    @ExcelProperty(value = "个数", order = 10)
    private Integer number;

    @Schema(description = "印绣花跳码要求")
    @ExcelProperty(value = "印绣花跳码要求", order = 11)
    private String printEmbroideryJumpYardSpecification;

    @Schema(description = "温度")
    @ExcelProperty(value = "温度", order = 12)
    private BigDecimal temperature;
}

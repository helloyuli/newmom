package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
public class ModelPrintEmbroideryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键")
    private String key;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "印绣花类型")
    @ExcelProperty(value = "类型",order = 1)
    private String printEmbroideryType;

    @Schema(description = "印绣花编号")
    @ExcelProperty(value = "印绣花编号",order = 2)
    private String printEmbroideryNo;

    @Schema(description = "印绣花工艺要求")
    @ExcelProperty(value = "印绣花工艺要求",order = 3)
    private String printEmbroiderySpecification;

    @Schema(description = "印绣花尺寸")
    @ExcelProperty(value = "印绣花尺寸",order = 4)
    private String printEmbroiderySize;

    @Schema(description = "适用部位")
    @ExcelProperty(value = "适用部位",order = 5)
    private String usePart;

    @Schema(description = "印绣花跳码要求")
    @ExcelProperty(value = "印绣花跳码要求",order = 6)
    private String printEmbroideryJumpYardSpecification;

    @Schema(description = "所属色组")
    @ExcelProperty(value = "所属色组",order = 7)
    private String belongColorGroup;

    @Schema(description = "印绣花成本")
    private BigDecimal cost;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "印绣花性质")
    private String embroideryProperties;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "个数")
    private Integer number;

    @Schema(description = "供应商名称")
    private String customerName;

    @Schema(description = "温度")
    private BigDecimal temperature;

    @Schema(description = "部位代码")
    private String partCode;
}

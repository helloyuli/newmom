package com.cnatii.mom.pdm.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "新增款式印绣花表VO")
public class ModelPrintEmbroideryPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "类型")
    @Excel(name = "类型")
    private String printEmbroideryType;

    @Schema(description = "印绣花编号")
    @Excel(name = "印绣花编号")
    private String printEmbroideryNo;

    @Schema(description = "印绣花工艺要求")
    @Excel(name = "印绣花工艺要求")
    private String printEmbroiderySpecification;

    @Schema(description = "印绣花尺寸")
    @Excel(name = "印绣花尺寸")
    private String printEmbroiderySize;

    @Schema(description = "使用部位")
    @Excel(name = "使用部位")
    private String usePart;

    @Schema(description = "印绣花跳码要求")
    @Excel(name = "印绣花跳码要求")
    private String printEmbroideryJumpYardSpecification;

    @Schema(description = "印绣花成本")
    private BigDecimal cost;

    @Schema(description = "批量保存款式印绣花表")
    transient List<ModelPrintEmbroideryPostVo> tableData;

    @Schema(description = "部位代码")
    @Excel(name = "部位代码")
    private String partCode;

    @Schema(description = "印绣花厂")
    @Excel(name = "印绣花厂")
    private String customerName;

    @Schema(description = "印绣花性质")
    @Excel(name = "印绣花性质")
    private String embroideryProperties;

    @Schema(description = "单位")
    @Excel(name = "单位")
    private String unit;

    @Schema(description = "个数")
    @Excel(name = "个数")
    private Integer number;

    @Schema(description = "温度")
    @Excel(name = "温度")
    private BigDecimal temperature;
}

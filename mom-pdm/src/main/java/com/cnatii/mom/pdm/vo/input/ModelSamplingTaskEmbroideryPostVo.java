package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 开发订单印绣花任务表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增开发订单印绣花任务表VO")
public class ModelSamplingTaskEmbroideryPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "打样任务主键")
    @NotBlank(message = "打样任务主键不能为空")
    private String sampleingTaskId;

    @Schema(description = "款式基础信息主键")
    @NotBlank(message = "款式基础信息主键不能为空")
    private String modelId;

    @Schema(description = "款式号")
    @NotBlank(message = "款式号不能为空")
    private String modelCode;

    @Schema(description = "颜色组主键")
    @NotBlank(message = "颜色组主键不能为空")
    private String colorGroupId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色名称")
    @NotBlank(message = "颜色名称不能为空")
    private String colorName;

    @Schema(description = "基础数据物料主键")
    @NotBlank(message = "基础数据物料主键不能为空")
    private String materialId;

    @Schema(description = "材料编码(基础数据-物料code)")
    @NotBlank(message = "材料编码(基础数据-物料code)不能为空")
    private String materialCode;

    @Schema(description = "材料名称(基础数据-物料name)")
    @NotBlank(message = "材料名称(基础数据-物料name)不能为空")
    private String materialName;

    @Schema(description = "物料颜色")
    @NotBlank(message = "物料颜色不能为空")
    private String itemColor;

    @Schema(description = "大类代码")
    @NotBlank(message = "大类代码不能为空")
    private String bigCategoryCode;

    @Schema(description = "大类名称")
    @NotBlank(message = "大类名称不能为空")
    private String bigCategoryName;

    @Schema(description = "印绣花类型")
    @NotBlank(message = "印绣花类型不能为空")
    private String printEmbroideryType;

    @Schema(description = "印绣花编号")
    @NotBlank(message = "印绣花编号不能为空")
    private String printEmbroideryNo;

    @Schema(description = "印绣花工艺要求")
    @NotBlank(message = "印绣花工艺要求不能为空")
    private String printEmbroiderySpecification;

    @Schema(description = "印绣花尺寸")
    @NotBlank(message = "印绣花尺寸不能为空")
    private String printEmbroiderySize;

    @Schema(description = "适用部位")
    @NotBlank(message = "适用部位不能为空")
    private String usePart;

    @Schema(description = "部位代码")
    @NotBlank(message = "部位代码不能为空")
    private String partCode;

    @Schema(description = "单位")
    @NotBlank(message = "单位不能为空")
    private String unit;

    @Schema(description = "个数")
    @NotNull(message = "个数不能为空")
    private Integer number;

    @Schema(description = "供应商(印绣花厂)")
    @NotBlank(message = "供应商(印绣花厂)不能为空")
    private String customerName;

    @Schema(description = "温度")
    @NotNull(message = "温度不能为空")
    private BigDecimal temperature;

    @Schema(description = "送出时间")
    @NotNull(message = "送出时间不能为空")
    private LocalDate sendOutTime;

    @Schema(description = "预计回期")
    @NotNull(message = "预计回期不能为空")
    private LocalDate expectRecycleTime;

    @Schema(description = "实际回期")
    @NotNull(message = "实际回期不能为空")
    private LocalDate actualRecycleTime;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "系列主键")
    private String seriesId;

    @Schema(description = "系列名称")
    private String seriesName;

    @Schema(description = "业务板块主键")
    private String businessPieceId;

    @Schema(description = "业务板块名称")
    private String businessPieceName;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}

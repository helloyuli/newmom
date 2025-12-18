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
 * 开发订单打样物料数据VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增开发订单打样物料数据VO")
public class ModelSamplingTaskBomPostVo implements Serializable {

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

    @Schema(description = "材料商(基础数据-客商-主键)")
    @NotBlank(message = "材料商(基础数据-客商-主键)不能为空")
    private String customerId;

    @Schema(description = "材料商(基础数据-客商-name)")
    @NotBlank(message = "材料商(基础数据-客商-name)不能为空")
    private String customerName;

    @Schema(description = "部位代码(来源字典数据)")
    @NotBlank(message = "部位代码(来源字典数据)不能为空")
    private String partCode;

    @Schema(description = "大类代码")
    @NotBlank(message = "大类代码不能为空")
    private String bigCategoryCode;

    @Schema(description = "大类名称")
    @NotBlank(message = "大类名称不能为空")
    private String bigCategoryName;

    @Schema(description = "escm 布种")
    @NotBlank(message = "escm 布种不能为空")
    private String escmPartCode;

    @Schema(description = "使用部位")
    @NotBlank(message = "使用部位不能为空")
    private String usedPart;

    @Schema(description = "计量单位")
    @NotBlank(message = "计量单位不能为空")
    private String unit;

    @Schema(description = "物料颜色")
    @NotBlank(message = "物料颜色不能为空")
    private String itemColor;

    @Schema(description = "套装标识类型名称")
    @NotBlank(message = "套装标识类型名称不能为空")
    private String suitTypeName;

    @Schema(description = "面料功能性")
    @NotBlank(message = "面料功能性不能为空")
    private String fabricFunctionality;

    @Schema(description = "后整理")
    @NotBlank(message = "后整理不能为空")
    private String fabricFinish;

    @Schema(description = "材料使用说明")
    @NotBlank(message = "材料使用说明不能为空")
    private String materialsDesc;

    @Schema(description = "阶段")
    @NotBlank(message = "阶段不能为空")
    private String stageDetailCode;

    @Schema(description = "下单数量")
    @NotNull(message = "下单数量不能为空")
    private BigDecimal expectedQty;

    @Schema(description = "收货数量")
    @NotNull(message = "收货数量不能为空")
    private BigDecimal deliveryQty;

    @Schema(description = "原始复期")
    @NotNull(message = "原始复期不能为空")
    private LocalDate originalDate;

    @Schema(description = "最新复期")
    @NotNull(message = "最新复期不能为空")
    private LocalDate lastQty;

    @Schema(description = "收货日期")
    @NotNull(message = "收货日期不能为空")
    private LocalDate deliveryDate;

    @Schema(description = "物料编号,物料名称,颜色,后整理,功能性,阶段汇总")
    @NotBlank(message = "物料编号,物料名称,颜色,后整理,功能性,阶段汇总不能为空")
    private String combinationSummary;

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

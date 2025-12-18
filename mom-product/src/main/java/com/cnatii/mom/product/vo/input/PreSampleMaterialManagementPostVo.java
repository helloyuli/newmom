package com.cnatii.mom.product.vo.input;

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
 * 封样物料管理VO
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增封样物料管理VO")
public class PreSampleMaterialManagementPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "产前任务主键")
    @NotBlank(message = "产前任务主键不能为空")
    private String preJobId;

    @Schema(description = "款式bomid")
    @NotBlank(message = "款式bomid不能为空")
    private String modelBomId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "部位代码")
    @NotBlank(message = "部位代码不能为空")
    private String partCode;

    @Schema(description = "使用部位")
    @NotBlank(message = "使用部位不能为空")
    private String usedPart;

    @Schema(description = "物料类型")
    @NotBlank(message = "物料类型不能为空")
    private String materialType;

    @Schema(description = "物料编码(基础数据-物料code)")
    @NotBlank(message = "物料编码(基础数据-物料code)不能为空")
    private String materialCode;

    @Schema(description = "物料名称(基础数据-物料name)")
    @NotBlank(message = "物料名称(基础数据-物料name)不能为空")
    private String materialName;

    @Schema(description = "物料颜色")
    @NotBlank(message = "物料颜色不能为空")
    private String materialColor;

    @Schema(description = "单件用量")
    @NotBlank(message = "单件用量不能为空")
    private String oneAmountUsed;

    @Schema(description = "每色组用量")
    @NotBlank(message = "每色组用量不能为空")
    private String colorGroupUsed;

    @Schema(description = "指定缸号")
    @NotBlank(message = "指定缸号不能为空")
    private String specifyCylinderNumber;

    @Schema(description = "编辑日期(指定缸号编辑最新时间)")
    @NotNull(message = "编辑日期(指定缸号编辑最新时间)不能为空")
    private LocalDateTime specifyCylinderNumberEditTime;

    @Schema(description = "预计来料时间")
    @NotNull(message = "预计来料时间不能为空")
    private LocalDate expectedDeliveryDate;

    @Schema(description = "编辑日期(预计来料时间编辑最新时间)")
    @NotNull(message = "编辑日期(预计来料时间编辑最新时间)不能为空")
    private LocalDateTime expectedDeliveryDateEditTime;

    @Schema(description = "到料时间")
    @NotNull(message = "到料时间不能为空")
    private LocalDate deliveryDate;

    @Schema(description = "编辑日期(到料时间编辑最新时间)")
    @NotNull(message = "编辑日期(到料时间编辑最新时间)不能为空")
    private LocalDateTime deliveryDateEditTime;

}

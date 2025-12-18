package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 线用量核算VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增线用量核算VO")
public class LineUsageSummaryPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式编码")
    @NotBlank(message = "款式编码不能为空")
    private String modelCode;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    @NotBlank(message = "品类-name不能为空")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    @NotBlank(message = "基础数据品牌-主键不能为空")
    private String brandId;

    @Schema(description = "品牌-name")
    @NotBlank(message = "品牌-name不能为空")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    @NotBlank(message = "季度-字典表详情-name不能为空")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    @NotBlank(message = "季度-字典表详情-code不能为空")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    @NotBlank(message = "阶段-字典表详情-name不能为空")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    @NotBlank(message = "阶段-字典表详情-code不能为空")
    private String stageDictionaryDetailCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String colour;

    @Schema(description = "线名称")
    @NotBlank(message = "线名称不能为空")
    private String lineName;

    @Schema(description = "线颜色")
    @NotBlank(message = "线颜色不能为空")
    private String lineColour;

    @Schema(description = "线现用量")
    @NotNull(message = "线现用量不能为空")
    private BigDecimal currentDosage;

    @Schema(description = "线原用量")
    @NotNull(message = "线原用量不能为空")
    private BigDecimal originalDosage;

    @Schema(description = "减少比例（小数形式，如0.25表示25%）")
    @NotNull(message = "减少比例（小数形式，如0.25表示25%）不能为空")
    private BigDecimal reduceProportion;

    @Schema(description = "增加量")
    @NotNull(message = "增加量不能为空")
    private BigDecimal increasingAmount;

    @Schema(description = "报采购量")
    @NotNull(message = "报采购量不能为空")
    private BigDecimal purchaseQuantity;

    @Schema(description = "审核状态：1-待审核 2-审核通过 3-审核驳回")
    private Integer auditStatus;

    @Schema(description = "审核时间")
    private java.time.LocalDateTime auditTime;

}

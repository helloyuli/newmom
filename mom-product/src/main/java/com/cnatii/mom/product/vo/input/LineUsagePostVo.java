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
import java.time.LocalDateTime;

/**
 * <p>
 * 线用量VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增线用量VO")
public class LineUsagePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式编码")
    @NotBlank(message = "款式编码不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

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

    @Schema(description = "针梭织-字典表详情-name")
    @NotBlank(message = "针梭织-字典表详情-name不能为空")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "针梭织-字典表详情-code")
    @NotBlank(message = "针梭织-字典表详情-code不能为空")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "审核状态：1-待审核 2-已审核")
    @NotNull(message = "审核状态：1-待审核 2-已审核不能为空")
    private Integer auditStatus;

    @Schema(description = "审核时间")
    private LocalDateTime auditTime;

    @Schema(description = "审核人主键")
    private String auditor;

    @Schema(description = "审核人姓名")
    private String auditorName;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String colour;

}

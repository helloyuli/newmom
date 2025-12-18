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
import java.time.LocalDate;

/**
 * <p>
 * 主计划-日计划VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增主计划-日计划VO")
public class MasterPlanDailyPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "生产订单号")
    @NotBlank(message = "生产订单号不能为空")
    private String productionNumber;

    @Schema(description = "月度计划ID")
    @NotBlank(message = "月度计划ID不能为空")
    private String masterPlanMonthlyId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式code")
    @NotBlank(message = "款式code不能为空")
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

    @Schema(description = "班组主键")
    @NotBlank(message = "班组主键不能为空")
    private String teamId;

    @Schema(description = "班组名称")
    @NotBlank(message = "班组名称不能为空")
    private String teamName;

    @Schema(description = "计划日期")
    @NotNull(message = "计划日期不能为空")
    private LocalDate planDate;

    @Schema(description = "货号(款号+色组)")
    @NotBlank(message = "货号(款号+色组)不能为空")
    private String articleNo;

    @Schema(description = "国家代码")
    @NotBlank(message = "国家代码不能为空")
    private String countryCode;

    @Schema(description = "国家名称")
    @NotBlank(message = "国家名称不能为空")
    private String countryName;

    @Schema(description = "需求合同交期")
    @NotNull(message = "需求合同交期不能为空")
    private LocalDate deliveryTime;

    @Schema(description = "计划上线日期")
    @NotNull(message = "计划上线日期不能为空")
    private LocalDate planLaunchDate;

    @Schema(description = "计划日产量")
    @NotNull(message = "计划日产量不能为空")
    private Integer planDailyOutput;

    @Schema(description = "实际日产量")
    @NotNull(message = "实际日产量不能为空")
    private Integer actualDailyOutput;

    @Schema(description = "尺码明细JSON格式")
    @NotBlank(message = "尺码明细JSON格式不能为空")
    private String measuresDetail;

}

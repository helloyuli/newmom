package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "更新主计划-日计划VO")
public class MasterPlanDailyPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主计划表主键id")
    @NotBlank(message = "主计划表主键id不能为空")
    private String id;

    @Schema(description = "生产订单号")
    private String productionNumber;

    @Schema(description = "月度计划ID")
    private String masterPlanMonthlyId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "班组主键")
    private String teamId;

    @Schema(description = "班组名称")
    private String teamName;

    @Schema(description = "计划日期")
    private LocalDate planDate;

    @Schema(description = "货号(款号+色组)")
    private String articleNo;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "需求合同交期")
    private LocalDate deliveryTime;

    @Schema(description = "计划上线日期")
    private LocalDate planLaunchDate;

    @Schema(description = "计划日产量")
    private Integer planDailyOutput;

    @Schema(description = "实际日产量")
    private Integer actualDailyOutput;

    @Schema(description = "尺码明细JSON格式")
    private String measuresDetail;

}

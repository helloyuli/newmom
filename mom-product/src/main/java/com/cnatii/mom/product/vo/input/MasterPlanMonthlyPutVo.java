package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 主计划-月度计划VO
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
@Schema(description = "更新主计划-月度计划VO")
public class MasterPlanMonthlyPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主计划表主键id")
    @NotBlank(message = "主计划表主键id不能为空")
    private String id;

    @Schema(description = "生产订单号")
    private String productionNumber;

    @Schema(description = "季度计划ID")
    private String masterPlanQuarterId;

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

    @Schema(description = "计划状态(1-待排产 2-排产中 3-已排产)")
    private Integer planStatus;

    @Schema(description = "产能")
    private BigDecimal productionCapacity;

    @Schema(description = "订单总数/计划梳理/季度计划分配数量")
    private Integer totalOrderNum;

    @Schema(description = "剩余产量")
    private Integer remainingNum;

    @Schema(description = "计划日产量")
    private Integer planDailyOutput;

    @Schema(description = "计划总产量")
    private Integer planTotalOutput;

    @Schema(description = "已分配数量")
    private Integer allocationNum;

}

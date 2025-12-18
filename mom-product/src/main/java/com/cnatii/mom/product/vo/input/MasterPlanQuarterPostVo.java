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
import java.time.LocalDate;

/**
 * <p>
 * 主计划-季度计划VO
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
@Schema(description = "新增主计划-季度计划VO")
public class MasterPlanQuarterPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "生产订单号")
    @NotBlank(message = "生产订单号不能为空")
    private String productionNumber;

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

    @Schema(description = "计划状态(1-待排产 2-排产中 3-已排产)")
    @NotNull(message = "计划状态(1-待排产 2-排产中 3-已排产)不能为空")
    private Integer planStatus;

    @Schema(description = "订单总数")
    @NotNull(message = "订单总数不能为空")
    private Integer totalOrderNum;

    @Schema(description = "剩余产量")
    @NotNull(message = "剩余产量不能为空")
    private Integer remainingNum;

    @Schema(description = "需求合同交期")
    @NotNull(message = "需求合同交期不能为空")
    private LocalDate deliveryTime;

    @Schema(description = "齐套状态(0-待齐套,1-已齐套)")
    @NotNull(message = "齐套状态(0-待齐套,1-已齐套)不能为空")
    private Boolean kittingStatus;

    @Schema(description = "班组主键")
    @NotBlank(message = "班组主键不能为空")
    private String teamId;

    @Schema(description = "班组名称")
    @NotBlank(message = "班组名称不能为空")
    private String teamName;

    @Schema(description = "班组分配数量")
    @NotNull(message = "班组分配数量不能为空")
    private Integer teamAllocationNum;

    @Schema(description = "计划上线日期")
    @NotNull(message = "计划上线日期不能为空")
    private LocalDate planLaunchDate;

    @Schema(description = "实际上线日期")
    @NotNull(message = "实际上线日期不能为空")
    private LocalDate actualLaunchDate;

    @Schema(description = "产能")
    @NotNull(message = "产能不能为空")
    private BigDecimal productionCapacity;

    @Schema(description = "目标日常量")
    @NotNull(message = "目标日常量不能为空")
    private Integer dailyTargetOutput;

    @Schema(description = "生产周期/天")
    @NotNull(message = "生产周期/天不能为空")
    private Integer productionCycle;

    @Schema(description = "计划（理论）下线日期")
    @NotNull(message = "计划（理论）下线日期不能为空")
    private LocalDate planOfflineDate;

    @Schema(description = "实际下线日期")
    @NotNull(message = "实际下线日期不能为空")
    private LocalDate actualOfflineDate;

    @Schema(description = "交期浮动天数")
    @NotNull(message = "交期浮动天数不能为空")
    private Integer flexibleDays;

}

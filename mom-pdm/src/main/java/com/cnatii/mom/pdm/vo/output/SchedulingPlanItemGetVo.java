package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 排产计划明细表VO
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "排产计划明细表VO")
public class SchedulingPlanItemGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "排产计划明细主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "排产计划主键")
    private String schedulingPlanId;

    @Schema(description = "打样任务主键")
    private String samplingTaskId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "交期")
    private LocalDate deliveryDate;

    @Schema(description = "人均日产量")
    private Integer dailyProduction;

    @Schema(description = "行颜色")
    private Integer rowColorType;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "sku数")
    private Integer skuNum;

    @Schema(description = "件数")
    private Integer number;

    @Schema(description = "计划目标产量")
    private BigDecimal planTargetNum;

    @Schema(description = "计划天数")
    private Integer planDays;

    @Schema(description = "计划上线日期")
    private LocalDate planLaunchDate;

    @Schema(description = "计划下线日期")
    private LocalDate planOfflineDate;

    @Schema(description = "实际上线日期")
    private LocalDate realityLaunchDate;

    @Schema(description = "实际下线日期")
    private LocalDate realityOfflineDate;

    @Schema(description = "上线班组名称")
    private String launchWorkTeamName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;



    /**
     * 预计下线日期
     */
    @Schema(description = "预计下线日期")
    private LocalDate expectLaunchDate;
}

package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
@Schema(description = "主计划-季度计划VO")
public class MasterPlanQuarterGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主计划表主键id")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "生产订单号")
    private String productionNumber;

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

    @Schema(description = "计划状态(1-待排产 2-排产中 3-已排产)")
    private Integer planStatus;

    @Schema(description = "计划状态-name")
    private String planStatusName;

    @Schema(description = "订单总数")
    private Integer totalOrderNum;

    @Schema(description = "剩余产量")
    private Integer remainingNum;


    @Schema(description = "齐套状态(0-待齐套,1-已齐套)")
    private Boolean kittingStatus;

    @Schema(description = "班组主键")
    private String teamId;

    @Schema(description = "班组名称")
    private String teamName;

    @Schema(description = "班组分配数量")
    private Integer teamAllocationNum;

    @Schema(description = "计划上线日期")
    private LocalDate planLaunchDate;

    @Schema(description = "实际上线日期")
    private LocalDate actualLaunchDate;

    @Schema(description = "产能")
    private BigDecimal productionCapacity;

    @Schema(description = "目标日常量")
    private Integer dailyTargetOutput;

    @Schema(description = "生产周期/天")
    private Integer productionCycle;

    @Schema(description = "计划（理论）下线日期")
    private LocalDate planOfflineDate;

    @Schema(description = "交期预警")
    private String deliveryWarning;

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

    @Schema(description = "生产订单号-cell配置")
    private transient Object productionNumber_cellConfig;

    @Schema(description = "款式code-cell配置")
    private transient Object modelCode_cellConfig;

    @Schema(description = "品类-name-cell配置")
    private transient Object styleClassifyName_cellConfig;

    @Schema(description = "品牌-name-cell配置")
    private transient Object brandName_cellConfig;

    @Schema(description = "季度-字典表详情-name-cell配置")
    private transient Object quarterDictionaryDetailName_cellConfig;

    @Schema(description = "订单总数-cell配置")
    private transient Object totalOrderNum_cellConfig;

    @Schema(description = "需求合同交期-cell配置")
    private transient Object deliveryTime_cellConfig;

    @Schema(description = "齐套状态-cell配置")
    private transient Object kittingStatus_cellConfig;

    @Schema(description = "剩余产量-cell配置")
    private transient Object remainingNum_cellConfig;

    @Schema(description = "产能-cell配置")
    private transient Object productionCapacity_cellConfig;

    @Schema(description = "交期预警-cell配置")
    private transient Object deliveryWarning_cellConfig;

    @Schema(description = "状态-cell配置")
    private transient Object planStatus_cellConfig;

}

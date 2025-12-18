package com.cnatii.mom.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 主计划-季度计划DTO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MasterPlanQuarterViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主计划表主键id
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 生产订单号
     */
    private String productionNumber;
    
    /**
     * 季度计划ID
     */
    private String masterPlanQuarterId;

    /**
     * 生产订单号-cell配置
     */
    private transient Object productionNumber_cellConfig;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 款式code-cell配置
     */
    private transient Object modelCode_cellConfig;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 品类-name-cell配置
     */
    private transient Object styleClassifyName_cellConfig;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 品牌-name-cell配置
     */
    private transient Object brandName_cellConfig;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code-cell配置
     */
    private transient Object quarterDictionaryDetailName_cellConfig;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 计划状态(1-待排产 2-排产中 3-已排产)
     */
    private Integer planStatus;

    /**
     * 计划状态(1-待排产 2-排产中 3-已排产)
     */
    private String planStatusName;

    /**
     * 状态-cell配置
     */
    private transient Object planStatus_cellConfig;
    /**
     * 订单总数
     */
    private Integer totalOrderNum;

    /**
     * 订单总数-cell配置
     */
    private transient Object totalOrderNum_cellConfig;

    /**
     * 齐套状态(0-待齐套,1-已齐套)
     */
    private Boolean kittingStatus;

    /**
     * 齐套状态-cell配置
     */
    private transient Object kittingStatus_cellConfig;

    /**
     * 班组主键
     */
    private String teamId;

    /**
     * 班组名称
     */
    private String teamName;

    /**
     * 班组分配数量
     */
    private Integer teamAllocationNum;

    /**
     * 剩余产量
     */
    private Integer remainingNum;

    /**
     * 剩余产量-cell配置
     */
    private transient Object remainingNum_cellConfig;

    /**
     * 计划上线日期
     */
    private LocalDate planLaunchDate;

    /**
     * 实际上线日期
     */
    private LocalDate actualLaunchDate;

    /**
     * 产能
     */
    private BigDecimal productionCapacity;

    /**
     * 产能-cell配置
     */
    private transient Object productionCapacity_cellConfig;

    /**
     * 目标日常量
     */
    private Integer dailyTargetOutput;

    /**
     * 生产周期/天
     */
    private Integer productionCycle;

    /**
     * 计划（理论）下线日期
     */
    private LocalDate planOfflineDate;


    /**
     * 交期预警
     */
    private String deliveryWarning;

    /**
     * 交期预警-cell配置
     */
    private transient Object deliveryWarning_cellConfig;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}

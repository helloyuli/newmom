package com.cnatii.mom.common.pdm.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 排产计划明细表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SchedulingPlanItemAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 排产计划主键
     */
    private String schedulingPlanId;

    /**
     * 打样任务主键
     */
    private String samplingTaskId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 班组主键
     */
    private String workTeamId;

    /**
     * sku数
     */
    private Integer skuNum;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 计划目标产量
     */
    private BigDecimal planTargetNum;

    /**
     * 计划天数
     */
    private Integer planDays;

    /**
     * 计划上线日期
     */
    private LocalDate planLaunchDate;

    /**
     * 计划下线日期
     */
    private LocalDate planOfflineDate;

    /**
     * 实际上线日期
     */
    private LocalDate realityLaunchDate;

    /**
     * 实际下线日期
     */
    private LocalDate realityOfflineDate;

    /**
     * 上线班组名称
     */
    private String launchWorkTeamName;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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



    /**
     * 预计下线日期
     */
    private LocalDate expectLaunchDate;

}

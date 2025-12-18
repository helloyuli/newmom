package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 排产计划明细表
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SchedulingPlanItem extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 排产计划明细主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;



    /**
     * 预计下线日期
     */
    private LocalDate expectLaunchDate;
}

package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 季度数据分析中间表
 * 用途：支持"季度阶段分析"和"季度阶段进度"两个模块
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName("pdm_stat_quarter_analysis")
public class StatQuarterAnalysis extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 统计日期
     */
    private LocalDate statDate;

    /**
     * 季度编码（如：25Q4）
     */
    private String quarterCode;

    /**
     * 季度名称
     */
    private String quarterName;

    /**
     * 阶段编码（一选、二选、销样、封样）
     */
    private String stageCode;

    /**
     * 阶段名称
     */
    private String stageName;

    /**
     * 计划完成数
     */
    private Integer planCount;

    /**
     * 已完成数
     */
    private Integer completedCount;

    /**
     * 完成百分比（completed_count/plan_count*100）
     */
    private BigDecimal progressRate;

}
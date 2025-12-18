package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 研发年度统计中间表
 * 用途：支持"累计打样款式数、累计打样订单数、累计下单样衣数、累计完成样衣数"四个核心指标
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@TableName("pdm_stat_annual_statistics")
public class StatAnnualStatistics extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键（雪花算法）
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 统计日期（每日快照）
     */
    private LocalDate statDate;

    /**
     * 统计年份
     */
    private Integer statYear;

    /**
     * 累计打样款式数（件）
     * 统计创建时间为当年（例：2025.01.01-2025.12.31）的所有开发订单的款式数
     */
    private Integer samplingStyleCount;

    /**
     * 累计打样订单数（个）
     * 统计创建时间为当年（例：2025.01.01-2025.12.31）的所有开发订单的订单数
     */
    private Integer samplingOrderCount;

    /**
     * 累计下单样衣数（件）
     * 统计创建时间为当年（例：2025.01.01-2025.12.31）的所有开发订单的总数之和
     */
    private Integer orderSampleCount;

    /**
     * 累计完成样衣数（件）
     * 统计创建时间为当年（例：2025.01.01-2025.12.31）的所有开发订单的完成数之和
     */
    private Integer completedSampleCount;
}
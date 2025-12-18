package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 缝制进度中间表
 * 用途：记录每个班组车工的当日完成样衣数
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
@TableName("pdm_stat_sewing_progress")
public class StatSewingProgress extends TenantEntity implements Serializable {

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
     * 统计年份
     */
    private Integer statYear;

    /**
     * 统计月份
     */
    private Integer statMonth;

    /**
     * 统计日期
     */
    private Integer statDay;

    /**
     * 班组主键
     */
    private String workTeamId;

    /**
     * 班组名称
     */
    private String workTeamName;

    /**
     * 车工主键
     */
    private String personId;

    /**
     * 车工名称
     */
    private String personName;

    /**
     * 当日完成样衣数
     */
    private Integer dailyCompleted;

}
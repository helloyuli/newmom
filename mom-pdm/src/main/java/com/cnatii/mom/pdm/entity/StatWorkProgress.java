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
 * 工作进度统计中间表
 * 用途：统一支持裁剪班组、跟单员、版师、唛架师四种角色的工作进度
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
@TableName("pdm_stat_work_progress")
public class StatWorkProgress extends TenantEntity implements Serializable {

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
     * 角色类型：CUTTING_TEAM,MERCHANDISER,PATTERN_MASTER,MARKER_MASTER
     */
    private String roleType;

    /**
     * 人员主键
     */
    private String personId;

    /**
     * 人员名称
     */
    private String personName;

    /**
     * 班组主键（裁剪用）
     */
    private String workTeamId;

    /**
     * 班组名称（裁剪用）
     */
    private String workTeamName;

    /**
     * 待完成数量
     */
    private Integer pendingCount;

    /**
     * 临期数量（3天内到期）
     */
    private Integer urgentCount;

    /**
     * 日完成数量
     */
    private Integer dailyCompleted;

    /**
     * 月累计完成数量
     */
    private Integer monthlyCompleted;

}
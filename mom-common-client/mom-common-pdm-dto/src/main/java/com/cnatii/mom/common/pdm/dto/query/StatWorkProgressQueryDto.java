package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工作进度统计中间表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StatWorkProgressQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户编号
     */
    private String tenantId;


    /**
     * 统计日期
     */
    private LocalDate statDate;

    /**
     * 统计类型（CUTTING-裁剪,MERCHANDISER-跟单,PATTERN_MAKER-版师,MARKER_MAKER-唛架师）
     */
    private String statType;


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
     * 部门主键
     */
    private String deptId;


    /**
     * 部门名称
     */
    private String deptName;


    /**
     * 季度编码
     */
    private String quarterCode;


    /**
     * 季度名称
     */
    private String quarterName;


    /**
     * 阶段编码
     */
    private String stageCode;


    /**
     * 阶段名称
     */
    private String stageName;


    /**
     * 品牌主键
     */
    private String brandId;


    /**
     * 品牌名称
     */
    private String brandName;


    /**
     * 任务总数
     */
    private Integer totalTaskCount;

    /**
     * 待处理任务数
     */
    private Integer pendingTaskCount;

    /**
     * 进行中任务数
     */
    private Integer inProgressTaskCount;

    /**
     * 已完成任务数
     */
    private Integer completedTaskCount;

    /**
     * 今日完成数
     */
    private Integer todayCompletedCount;

    /**
     * 本周完成数
     */
    private Integer weekCompletedCount;

    /**
     * 本月完成数
     */
    private Integer monthCompletedCount;

    /**
     * 逾期任务数
     */
    private Integer overdueTaskCount;

    /**
     * 预警任务数
     */
    private Integer warningTaskCount;

    /**
     * 平均处理时长（小时）
     */
    private BigDecimal avgProcessHours;

    /**
     * 完成率（%）
     */
    private BigDecimal completionRate;

    /**
     * 按时完成率（%）
     */
    private BigDecimal onTimeRate;

    /**
     * 创建者
     */
    private String creator;


    /**
     * 创建者名称
     */
    private String createName;


    /**
     * 更新者
     */
    private String updater;


    /**
     * 更新者名称
     */
    private String updateName;


    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}

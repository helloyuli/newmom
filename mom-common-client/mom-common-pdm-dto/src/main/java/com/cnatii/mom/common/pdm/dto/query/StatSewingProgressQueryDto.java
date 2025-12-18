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
 * 缝制进度中间表DTO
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
public class StatSewingProgressQueryDto extends CommonQueryDto implements Serializable {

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
     * 班组主键
     */
    private String workTeamId;


    /**
     * 班组编号
     */
    private String workTeamCode;


    /**
     * 班组名称
     */
    private String workTeamName;


    /**
     * 班组类型
     */
    private String teamType;


    /**
     * 班组类型名称
     */
    private String teamTypeName;


    /**
     * 车工主键（明细级别）
     */
    private String personId;


    /**
     * 车工名称
     */
    private String personName;


    /**
     * 工号
     */
    private String personWorkNo;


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
     * 分配数量
     */
    private Integer allocatedCount;

    /**
     * 完成数量
     */
    private Integer completedCount;

    /**
     * 待生产数量
     */
    private Integer pendingCount;

    /**
     * 生产中数量
     */
    private Integer inProgressCount;

    /**
     * 今日报工数量
     */
    private Integer todayReportCount;

    /**
     * 本周报工数量
     */
    private Integer weekReportCount;

    /**
     * 本月报工数量
     */
    private Integer monthReportCount;

    /**
     * 审核通过数量
     */
    private Integer auditPassCount;

    /**
     * 待审核数量
     */
    private Integer auditPendingCount;

    /**
     * 审核不通过数量
     */
    private Integer auditRejectCount;

    /**
     * 人均日产量
     */
    private BigDecimal dailyProduction;

    /**
     * 完成率（%）
     */
    private BigDecimal completionRate;

    /**
     * 生产效率（%）
     */
    private BigDecimal productionEfficiency;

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

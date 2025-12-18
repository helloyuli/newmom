package com.cnatii.mom.common.pdm.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 排产计划主表DTO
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
public class SchedulingPlanViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 排产计划主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 班组主键
     */
    private String workTeamId;

    /**
     * 班组code
     */
    private String workTeamCode;

    /**
     * 班组name
     */
    private String workTeamName;

    /**
     * 计划创建(更新)时间
     */
    private LocalDate plantRefreshTime;

    /**
     * 已排计划开始日期
     */
    private LocalDate plantStartTime;

    /**
     * 已排计划截止日期
     */
    private LocalDate plantEndTime;

    /**
     * 是否最新(0-否 1-是  默认0)
     */
    private Boolean lastStatus;

    /**
     * sku总数
     */
    private Integer totalSkuNum;

    /**
     * 组长
     */
    private String leader;

    /**
     * 人数
     */
    private Integer personNum;

    /**
     * 计划总数
     */
    private Integer planTotalNum;

    /**
     * 计划款数
     */
    private Integer planModelNum;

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

    /**
     * 排产计划明细列表
     */
    private List<SchedulingPlanItemViewDto> schedulingPlanItemList;

}

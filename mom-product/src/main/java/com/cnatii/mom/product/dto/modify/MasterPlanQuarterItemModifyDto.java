package com.cnatii.mom.product.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 主计划-季度计划明细DTO
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MasterPlanQuarterItemModifyDto implements Serializable {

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
     * 计划上线日期
     */
    private LocalDate planLaunchDate;

    /**
     * 实际上线日期
     */
    private LocalDate actualLaunchDate;

    /**
     * 目标日产量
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
     * 实际下线日期
     */
    private LocalDate actualOfflineDate;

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

}

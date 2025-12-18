package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 双周计划日期关联表推送副本DTO
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BiweeklyPlanDateSnapshotViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 双周计划明细主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 双周计划主键
     */
    private String productBiweeklyPlanId;

    /**
     * 日期计划总件数
     */
    private Integer datePlantNumber;

    /**
     * 日期计划总件数
     */
    private Integer targetNumber;

    /**
     * 计划时间
     */
    private LocalDate plantTime;

    /**
     * 星期 1,2..,7
     */
    private Integer week;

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
     * 部门id
     */
    private String deptId;

}

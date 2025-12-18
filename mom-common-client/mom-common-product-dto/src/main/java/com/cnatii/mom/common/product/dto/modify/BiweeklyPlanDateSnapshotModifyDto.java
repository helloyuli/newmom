package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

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
public class BiweeklyPlanDateSnapshotModifyDto implements Serializable {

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

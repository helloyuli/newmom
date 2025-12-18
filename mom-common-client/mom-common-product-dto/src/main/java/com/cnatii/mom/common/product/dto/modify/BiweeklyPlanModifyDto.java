package com.cnatii.mom.common.product.dto.modify;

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
 * 双周计划表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BiweeklyPlanModifyDto implements Serializable {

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
     * 双周计划主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 车缝班组主键(产线主键)
     */
    private String hangerLineId;

    /**
     * 车缝班组code
     */
    private String hangerLineCode;

    /**
     * 车缝班组name
     */
    private String hangerLineName;

    /**
     * 计划总件数
     */
    private Integer plantNumber;

    /**
     * 计划创建(更新)时间
     */
    private LocalDate plantRefreshTime;

    /**
     * 已排计划截止日期
     */
    private LocalDate plantEndTime;

    /**
     * 已排计划开始日期
     */
    private LocalDate plantStartTime;


    /**
     * 计划类型  1-双周计划
     */
    private Integer plantType;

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
     * 是否最新(0-否 1-是  默认0)
     */
    private Boolean lastStatus;

    /**
     * 部门班组id
     */
    private String deptId;

    /**
     * 部门班组名称
     */
    private String deptName;
}

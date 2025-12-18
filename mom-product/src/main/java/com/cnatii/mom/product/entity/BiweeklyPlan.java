package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 双周计划表
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class BiweeklyPlan extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 双周计划主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 是否最新(0-否 1-是  默认0)
     */
    private Boolean lastStatus;

    @TableLogic
    private Boolean delFlag;

    /**
     * 部门班组id
     */
    private String deptId;

    /**
     * 部门班组名称
     */
    private String deptName;

}

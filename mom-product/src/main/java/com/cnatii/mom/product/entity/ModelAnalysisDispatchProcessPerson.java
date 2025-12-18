package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 工序派工员工表
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelAnalysisDispatchProcessPerson extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 派工主键
     */
    private String dispatchId;


    /**
     * 派工工序主键
     */
    private String dispatchProcessId;


    /**
     * 启用标识(0-关闭,1-启用)
     */
    private Boolean openFlag;


    /**
     * 部门主键
     */
    private String deptId;


    /**
     * 部门名称
     */
    private String deptName;


    /**
     * 员工主键
     */
    private String userId;


    /**
     * 员工名称
     */
    private String userName;


    /**
     * 员工工号
     */
    private String userWorkNo;


    /**
     * 分配比例
     */
    private BigDecimal allocationRatio;

    /**
     * 工序主键
     */
    private String processId;


    /**
     * 工序编码
     */
    private String processCode;


    /**
     * 工序名称
     */
    private String processName;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}

package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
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
 * 审核流程配置表
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AuditProcessConfig extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 审核流程配置表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 流程类型
     */
    private String processType;


    /**
     * 角色id
     */
    private String accountRoleId;


    /**
     * 角色name
     */
    private String accountRoleName;


    /**
     * 指定审核用户id
     */
    private String appointUserId;


    /**
     * 指定审核用户名称
     */
    private String appointUserName;


    /**
     * 审核开启(0:否|1:是)
     */
    private Boolean auditFlag;


    /**
     * 指定人员(0:否|1:是)
     */
    private Boolean appointStatus;


    /**
     * 审核类型(0:会签|1:或签)
     */
    private Boolean auditType;


    /**
     * 提醒方式 (1-站内信  2-钉钉 3-邮件)
     */
    private String reminderMethod;


    /**
     * 排序
     */
    private Integer sort;


    /**
     * 备注
     */
    private String memo;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


    /**
     * 流程编码
     */
    private Integer processCode;
    /**
     * 流程名称
     */
    private String processName;
}

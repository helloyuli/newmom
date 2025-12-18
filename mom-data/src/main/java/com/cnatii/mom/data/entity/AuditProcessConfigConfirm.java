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
 * 审核流程配置确认表
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AuditProcessConfigConfirm extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 关联审核功能主键
     */
    private String correlationId;


    /**
     * 审核流程配置表主键
     */
    private String auditProcessConfigId;


    /**
     * 流程类型
     */
    private String processType;


    /**
     * 模块
     */
    private String model;


    /**
     * 审核用户id
     */
    private String auditUserId;


    /**
     * 审核用户名称
     */
    private String auditUserName;


    /**
     * 审核状态(0:拒绝|1:通过)
     */
    private Boolean auditStatus;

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

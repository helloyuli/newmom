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
 * 审核流程配置指定表
 * </p>
 *
 * @author hcy
 * @since 2025-07-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AuditProcessAppoint extends TenantEntity implements Serializable {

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
     * 审核用户id
     */
    private String auditUserId;


    /**
     * 审核用户名称
     */
    private String auditUserName;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

}

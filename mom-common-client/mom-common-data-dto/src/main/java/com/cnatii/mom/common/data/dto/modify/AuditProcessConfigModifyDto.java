package com.cnatii.mom.common.data.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 审核流程配置表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AuditProcessConfigModifyDto implements Serializable {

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
     * 审核流程配置表主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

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
     * 流程编码
     */
    private Integer processCode;
    /**
     * 流程名称
     */
    private String processName;

}

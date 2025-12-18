package com.cnatii.mom.common.data.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 审核流程配置确认表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AuditProcessConfigConfirmViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 流程编码
     */
    private Integer processCode;
    /**
     * 流程名称
     */
    private String processName;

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
     * 提醒方式 (1-站内信  2-钉钉 3-邮件)
     */
    private String reminderMethod;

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

}

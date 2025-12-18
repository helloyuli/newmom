package com.cnatii.mom.common.data.dto.add;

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
public class AuditProcessConfigConfirmAddDto implements Serializable {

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

package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class AuditProcessConfigQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 审核流程配置表主键
     */
    private String id;

    /**
     * 审核流程配置表主键列表
     */
    private List<String> idList;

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
     * 关联审核功能主键
     */
    @QueryWrapperConfig(ignore = true)
    private String correlationId;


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
     * 创建时间(排序用)
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;



    /**
     * 流程编码
     */
    private Integer processCode;
    /**
     * 流程名称
     */
    private String processName;
}

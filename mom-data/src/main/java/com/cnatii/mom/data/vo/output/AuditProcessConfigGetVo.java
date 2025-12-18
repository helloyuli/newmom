package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 审核流程配置表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "审核流程配置表VO")
public class AuditProcessConfigGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "key")
    private String key;

    @Schema(description = "审核流程配置表主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "流程类型")
    private String processType;

    @Schema(description = "角色id")
    private String accountRoleId;

    @Schema(description = "角色name")
    private String accountRoleName;

    @Schema(description = "角色对应用户下拉")
    private transient Object appointUserIdList_cellConfig;

    @Schema(description = "指定审核用户id")
    private String appointUserId;

    @Schema(description = "指定审核用户id列表")
    private List<String> appointUserIdList;

    @Schema(description = "指定审核用户名称")
    private String appointUserName;

    @Schema(description = "审核开启(0:否|1:是)")
    private Boolean auditFlag;

    @Schema(description = "指定人员(0:否|1:是)")
    private Boolean appointStatus;
    @Schema(description = "指定人员name")
    private String appointStatusName;

    @Schema(description = "审核类型(0:会签|1:或签)")
    private Boolean auditType;
    @Schema(description = "审核类型name")
    private String auditTypeName;


    @Schema(description = "提醒方式 (1-站内信  2-钉钉 3-邮件)")
    private String reminderMethod;
    @Schema(description = "提醒方式 (1-站内信  2-钉钉 3-邮件)")
    private List<String> reminderMethodList;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "备注")
    private String memo;


    /**
     * 流程编码
     */
    @Schema(description = "流程编码")
    private Integer processCode;
    /**
     * 流程名称
     */
    @Schema(description = "流程名称")
    private String processName;


}

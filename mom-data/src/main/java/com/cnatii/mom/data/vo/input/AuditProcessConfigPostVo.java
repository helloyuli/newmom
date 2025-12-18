package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增审核流程配置表VO")
public class AuditProcessConfigPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "流程类型")
    @NotBlank(message = "流程类型不能为空")
    private String processType;

    @Schema(description = "角色id")
    @NotBlank(message = "角色id不能为空")
    private String accountRoleId;

    @Schema(description = "角色name")
    @NotBlank(message = "角色name不能为空")
    private String accountRoleName;

    @Schema(description = "指定审核用户id")
    @NotBlank(message = "指定审核用户id不能为空")
    private String appointUserId;

    @Schema(description = "指定审核用户名称")
    @NotBlank(message = "指定审核用户名称不能为空")
    private String appointUserName;

    @Schema(description = "审核开启(0:否|1:是)")
    @NotNull(message = "审核开启(0:否|1:是)不能为空")
    private Boolean auditFlag;

    @Schema(description = "指定人员(0:否|1:是)")
    @NotNull(message = "指定人员(0:否|1:是)不能为空")
    private Boolean appointStatus;

    @Schema(description = "审核类型(0:会签|1:或签)")
    @NotNull(message = "审核类型(0:会签|1:或签)不能为空")
    private Boolean auditType;

    @Schema(description = "提醒方式 (1-站内信  2-钉钉 3-邮件)")
    @NotBlank(message = "提醒方式 (1-站内信  2-钉钉 3-邮件)不能为空")
    private String reminderMethod;

    @Schema(description = "排序")
    @NotNull(message = "排序不能为空")
    private Integer sort;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String memo;

}

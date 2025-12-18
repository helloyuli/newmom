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
 * 审核流程配置确认表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增审核流程配置确认表VO")
public class AuditProcessConfigConfirmPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "关联审核功能主键")
    @NotBlank(message = "关联审核功能主键不能为空")
    private String correlationId;

    @Schema(description = "审核流程配置表主键")
    @NotBlank(message = "审核流程配置表主键不能为空")
    private String auditProcessConfigId;

    @Schema(description = "流程类型")
    @NotBlank(message = "流程类型不能为空")
    private String processType;

    @Schema(description = "模块")
    @NotBlank(message = "模块不能为空")
    private String model;

    @Schema(description = "审核用户id")
    @NotBlank(message = "审核用户id不能为空")
    private String auditUserId;

    @Schema(description = "审核用户名称")
    @NotBlank(message = "审核用户名称不能为空")
    private String auditUserName;

    @Schema(description = "审核状态(0:拒绝|1:通过)")
    @NotNull(message = "审核状态(0:拒绝|1:通过)不能为空")
    private Boolean auditStatus;

    @Schema(description = "备注")
    private String memo;

}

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
 * 审核流程配置指定表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "审核流程配置指定表VO")
public class AuditProcessAppointGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "关联审核功能主键")
    private String correlationId;

    @Schema(description = "审核流程配置表主键")
    private String auditProcessConfigId;

    @Schema(description = "角色id")
    private String accountRoleId;

    @Schema(description = "角色name")
    private String accountRoleName;

    @Schema(description = "流程类型")
    private String processType;

    @Schema(description = "审核用户id")
    private String auditUserId;

    @Schema(description = "审核用户id列表")
    private List<String> auditUserIdList;

    @Schema(description = "审核用户名称")
    private String auditUserName;



}

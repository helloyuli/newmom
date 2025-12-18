package com.cnatii.mom.data.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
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
public class AuditProcessConfigQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "审核流程配置表主键")
    private String id;

    @Schema(description = "审核流程配置表主键列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "流程类型")
    private String processType;

    @Schema(description = "角色id")
    private String accountRoleId;

    @Schema(description = "角色name")
    private String accountRoleName;

    @Schema(description = "指定审核用户id")
    private String appointUserId;

    @Schema(description = "指定审核用户名称")
    private String appointUserName;

    @Schema(description = "审核开启(0:否|1:是)")
    private Boolean auditFlag;

    @Schema(description = "指定人员(0:否|1:是)")
    private Boolean appointStatus;

    @Schema(description = "审核类型(0:会签|1:或签)")
    private Boolean auditType;

    @Schema(description = "关联业务主键(借用字段)")
    private String correlationId;

}

package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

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
@Schema(description = "更新审核流程配置指定表VO")
public class AuditProcessAppointPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "关联审核功能主键")
    private String correlationId;

    @Schema(description = "审核流程配置表主键")
    private String auditProcessConfigId;

    @Schema(description = "流程类型")
    private String processType;

    @Schema(description = "审核用户id")
    private String auditUserId;

    @Schema(description = "审核用户名称")
    private String auditUserName;

}

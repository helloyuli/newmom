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
public class AuditProcessAppointQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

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

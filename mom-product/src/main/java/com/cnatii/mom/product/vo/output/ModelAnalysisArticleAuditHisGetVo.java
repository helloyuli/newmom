package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 工价审核记录表VO
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工价审核记录表VO")
public class ModelAnalysisArticleAuditHisGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "款式工序分析主键")
    private String analysisId;

    @Schema(description = "工序分析货号状态表主键")
    private String articleStatusId;

    @Schema(description = "任务创建人工号")
    private String createJobPerson;

    @Schema(description = "任务创建人名称")
    private String createJobPersonName;

    @Schema(description = "类型(1-确认,2-审核)")
    private Integer type;

    @Schema(description = "审核人")
    private String auditPerson;

    @Schema(description = "审核人名称")
    private String auditPersonName;

    @Schema(description = "审核时间")
    private LocalDateTime auditTime;

    @Schema(description = "操作类型(1-审核通过,2-驳回)")
    private Integer actionType;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "类型名称")
    private String typeName;

    @Schema(description = "操作类型")
    private String actionTypeName;
}

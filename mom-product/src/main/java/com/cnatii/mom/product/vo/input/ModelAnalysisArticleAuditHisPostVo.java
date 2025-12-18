package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "新增工价审核记录表VO")
public class ModelAnalysisArticleAuditHisPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "款式工序分析主键")
    @NotBlank(message = "款式工序分析主键不能为空")
    private String analysisId;

    @Schema(description = "工序分析货号状态表主键")
    @NotBlank(message = "工序分析货号状态表主键不能为空")
    private String articleStatusId;

    @Schema(description = "任务创建人工号")
    @NotBlank(message = "任务创建人工号不能为空")
    private String createJobPerson;

    @Schema(description = "任务创建人名称")
    @NotBlank(message = "任务创建人名称不能为空")
    private String createJobPersonName;

    @Schema(description = "类型(1-确认,2-审核)")
    @NotNull(message = "类型(1-确认,2-审核)不能为空")
    private Integer type;

    @Schema(description = "审核人")
    @NotBlank(message = "审核人不能为空")
    private String auditPerson;

    @Schema(description = "审核人名称")
    @NotBlank(message = "审核人名称不能为空")
    private String auditPersonName;

    @Schema(description = "审核时间")
    @NotNull(message = "审核时间不能为空")
    private LocalDateTime auditTime;

    @Schema(description = "操作类型(1-审核通过,2-驳回)")
    @NotNull(message = "操作类型(1-审核通过,2-驳回)不能为空")
    private Integer actionType;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}

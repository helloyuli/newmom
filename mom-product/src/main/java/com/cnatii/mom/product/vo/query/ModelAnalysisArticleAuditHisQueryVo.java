package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工价审核记录表VO
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工价审核记录表VO")
public class ModelAnalysisArticleAuditHisQueryVo extends CommonQueryVo implements Serializable {

    @Serial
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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}

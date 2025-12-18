package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * VO
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class ModelAnalysisOperateAuditQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "主键ID列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款式工序分析主键")
    private String analysisId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "款式工序分析阶段")
    private Integer stage;

    @Schema(description = "审核状态(0-否,1-是)")
    private Integer auditStatus;

    @Schema(description = "审核时间")
    private LocalDateTime auditTime;

    @Schema(description = "审核人主键")
    private String auditPerson;

    @Schema(description = "审核人姓名")
    private String auditPersonName;

    @Schema(description = "创建人主键")
    private String creator;

    @Schema(description = "创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人主键")
    private String updater;

    @Schema(description = "修改人姓名")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}

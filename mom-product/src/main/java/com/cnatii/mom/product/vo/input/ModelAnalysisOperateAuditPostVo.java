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
@Schema(description = "新增VO")
public class ModelAnalysisOperateAuditPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "款式工序分析主键")
    @NotBlank(message = "款式工序分析主键不能为空")
    private String analysisId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "版本号")
    private Integer versionNumber;

    @Schema(description = "生产货号")
    private String produceArticleNo;

    @Schema(description = "款式工序分析阶段")
    @NotNull(message = "款式工序分析阶段不能为空")
    private Integer stage;

    @Schema(description = "审核状态(0-否,1-是)")
    @NotNull(message = "审核状态(0-否,1-是)不能为空")
    private Integer auditStatus;

    @Schema(description = "审核时间")
    @NotNull(message = "审核时间不能为空")
    private LocalDateTime auditTime;

    @Schema(description = "审核人主键")
    @NotBlank(message = "审核人主键不能为空")
    private String auditPerson;

    @Schema(description = "审核人姓名")
    @NotBlank(message = "审核人姓名不能为空")
    private String auditPersonName;

    @Schema(description = "是否为线上版本(1是|0否)")
    private Boolean isOnline;

    @Schema(description = "创建人主键")
    @NotBlank(message = "创建人主键不能为空")
    private String creator;

    @Schema(description = "创建人姓名")
    @NotBlank(message = "创建人姓名不能为空")
    private String createName;

    @Schema(description = "创建时间")
    @NotNull(message = "创建时间不能为空")
    private LocalDateTime createTime;

    @Schema(description = "修改人主键")
    @NotBlank(message = "修改人主键不能为空")
    private String updater;

    @Schema(description = "修改人姓名")
    @NotBlank(message = "修改人姓名不能为空")
    private String updateName;

}

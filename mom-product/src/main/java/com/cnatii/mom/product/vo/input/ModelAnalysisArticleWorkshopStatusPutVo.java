package com.cnatii.mom.product.vo.input;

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
 * 工价创建货号工段状态表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新工价创建货号工段状态表VO")
public class ModelAnalysisArticleWorkshopStatusPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
//    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "工序分析主键")
    private String analysisId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "套装标识单个")
    private String suit;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "工段代码")
    private String workshopNo;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "工价上传状态")
    private Integer status;

    @Schema(description = "确认人")
    private String confirmPerson;

    @Schema(description = "确认人名称")
    private String confirmPersonName;

    @Schema(description = "确认完成时间")
    private LocalDateTime confirmTime;

    @Schema(description = "确认备注")
    private String confirmMemo;

    @Schema(description = "审核提交状态(0-未提交,1-已提交)")
    private Integer auditSubmitFlag;

    @Schema(description = "同步状态(0-未同步,1-已同步)")
    private Integer syncFlag;

    @Schema(description = "审核状态(0-待审核,1-审核中,2-已审核,3-已驳回)")
    private Integer auditStatus;

    @Schema(description = "审批路径")
    private String passAuditPath;

    @Schema(description = "审批人")
    private String auditPerson;

    @Schema(description = "审批人名称")
    private String auditPersonName;

    @Schema(description = "审批完成时间")
    private LocalDateTime auditTime;

    @Schema(description = "审核备注")
    private String auditMemo;

    @Schema(description = "生产货号")
    private String produceArticleNo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "工价创建状态表主键")
    private String articleStatusId;

    @Schema(description = "翻单前缀")
    private String turnOrderPrefix;

}

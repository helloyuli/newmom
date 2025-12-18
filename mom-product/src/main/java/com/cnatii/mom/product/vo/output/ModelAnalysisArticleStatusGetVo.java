package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 工价创建货号状态表VO
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "工价创建货号状态表VO")
public class ModelAnalysisArticleStatusGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "工序分析主键")
    private String analysisId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工价上传状态")
    private Integer status;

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

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "产线id")
    private String lineId;

    @Schema(description = "生产人数")
    private Integer produceNumber;

    @Schema(description = "接单工费")
    private BigDecimal laborCosts;

    @Schema(description = "裁剪工价")
    private BigDecimal croppingWages;

    @Schema(description = "后道工价")
    private BigDecimal backEndWages;

    @Schema(description = "审核状态(0-待审核,1-审核中,2-已审核,3-已驳回)")
    private Integer auditStatus;

    @Schema(description = "审批人")
    private String auditPerson;

    @Schema(description = "审批人名称")
    private String auditPersonName;

    @Schema(description = "审批完成时间")
    private LocalDateTime auditTime;

    @Schema(description = "确认人")
    private String confirmPerson;

    @Schema(description = "确认人名称")
    private String confirmPersonName;

    @Schema(description = "确认完成时间")
    private LocalDateTime confirmTime;

    @Schema(description = "同步状态(0-未同步,1-已同步)")
    private Integer syncFlag;

    @Schema(description = "确认备注")
    private String confirmMemo;

    @Schema(description = "审核备注")
    private String auditMemo;

    @Schema(description = "审核提交状态(0-未提交,1-已提交)")
    private Integer auditSubmitFlag;

    @Schema(description = "审核流程配置表主键")
    private String auditProcessConfigId;

    @Schema(description = "版本号")
    private Integer versionNumber;

    @Schema(description = "生产货号")
    private String produceArticleNo;
}

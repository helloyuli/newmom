package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "新增工价创建货号状态表VO")
public class ModelAnalysisArticleStatusPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "工序分析主键")
    private String analysisId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工价上传状态")
    private Integer status;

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

    @Schema(description = "工价创建状态表主键")
    private List<String> articleStatusIdList;

    @Schema(description = "工价创建状态表主键")
    private String articleStatusId;

    @Schema(description = "审核结果,枚举:AuditEnum")
    private Integer auditResult;

    @Schema(description = "返回设置,枚举:BackConfEnum")
    private Integer backConf;

    @Schema(description = "审批人")
    private List<String> auditPersonIdList;

    @Schema(description = "确认人")
    private List<String> confirmPersonIdList;

    @Schema(description = "确认备注")
    private String confirmMemo;

    @Schema(description = "审核备注")
    private String auditMemo;

    @Schema(description = "审核状态")
    private Integer auditStatus;

    @Schema(description = "审核流程配置表主键")
    private String auditProcessConfigId;
}

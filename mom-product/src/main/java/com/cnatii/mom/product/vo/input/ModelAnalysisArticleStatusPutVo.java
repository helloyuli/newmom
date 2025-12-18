package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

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
@Schema(description = "更新工价创建货号状态表VO")
public class ModelAnalysisArticleStatusPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "产线id")
    private String lineId;

    @Schema(description = "生产人数")
    private Integer produceNumber;

    @Schema(description = "接单工费")
    private BigDecimal laborCosts;

    @Schema(description = "款式图片")
    private String modelImage;

    @Schema(description = "裁剪工价")
    private BigDecimal croppingWages;

    @Schema(description = "后道工价")
    private BigDecimal backEndWages;

    @Schema(description = "审核流程配置表主键")
    private String auditProcessConfigId;

}

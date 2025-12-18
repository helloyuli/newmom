package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 入库规则VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增入库规则VO")
public class WarehsRulesPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "入库规则编号")
    @NotBlank(message = "入库规则编号不能为空")
    private String rulesCode;

    @Schema(description = "入库规则名称")
    @NotBlank(message = "入库规则名称不能为空")
    private String rulesName;

    @Schema(description = "国家字段名")
    @NotBlank(message = "国家字段名不能为空")
    private String rulesCountry;

    @Schema(description = "国家字段名称")
    @NotBlank(message = "国家字段名称不能为空")
    private String rulesCountryName;

    @Schema(description = "款式字段名")
    @NotBlank(message = "款式字段名不能为空")
    private String rulesStyle;

    @Schema(description = "款式字段名称")
    @NotBlank(message = "款式字段名称不能为空")
    private String rulesStyleName;

    @Schema(description = "货号字段名")
    @NotBlank(message = "货号字段名不能为空")
    private String rulesArticle;

    @Schema(description = "货号字段名称")
    @NotBlank(message = "货号字段名称不能为空")
    private String rulesArticleName;

    @Schema(description = "尺码字段名")
    @NotBlank(message = "尺码字段名不能为空")
    private String singleFlowMeasures;

    @Schema(description = "尺码字段名称")
    @NotBlank(message = "尺码字段名称不能为空")
    private String singleFlowMeasuresName;

    @Schema(description = "产线字段名")
    @NotBlank(message = "产线字段名不能为空")
    private String rulesLineField;

    @Schema(description = "产线字段名称")
    @NotBlank(message = "产线字段名称不能为空")
    private String rulesLineName;

    @Schema(description = "组合字段编号")
    @NotBlank(message = "组合字段编号不能为空")
    private String rulesGroup;

    @Schema(description = "组合字段名称")
    @NotBlank(message = "组合字段名称不能为空")
    private String rulesGroupName;

    @Schema(description = "规则状态(0:未启用|默认1:已启用)")
    @NotNull(message = "规则状态(0:未启用|默认1:已启用)不能为空")
    private Boolean rulesStatus;

    @Schema(description = "规则描述")
    @NotBlank(message = "规则描述不能为空")
    private String rulesRemark;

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

package com.cnatii.mom.report.vo.input;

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
 * 品牌完成情况总览VO
 * </p>
 *
 * @author hcy
 * @since 2024-09-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增品牌完成情况总览VO")
public class RuleBrandCompleteMonitorPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "工厂数据看板规则id")
    @NotBlank(message = "工厂数据看板规则id不能为空")
    private String ruleFactoryDataKanbanId;

    @Schema(description = "品牌id")
    @NotBlank(message = "品牌id不能为空")
    private String brandId;

    @Schema(description = "品牌name")
    @NotBlank(message = "品牌name不能为空")
    private String brandName;

    @Schema(description = "汇总类型(0-材料配套  1-裁剪完成  2-车缝完成)")
    private Integer summaryCompleteType;

    @Schema(description = "汇总时间类型 1-季度 2-年度")
    @NotNull(message = "汇总时间类型 1-季度 2-年度不能为空")
    private Integer summaryDateType;

    @Schema(description = "工厂类型 1-老厂 2-新厂")
    @NotNull(message = "工厂类型 1-老厂 2-新厂不能为空")
    private Integer factoryType;

    @Schema(description = "展示类型 0-真实数据  1-添加前置数量  2-固定数量")
    @NotNull(message = "展示类型 0-真实数据  1-添加前置数量  2-固定数量不能为空")
    private Integer type;

    @Schema(description = "自定义数量")
    @NotNull(message = "自定义数量不能为空")
    private Integer customNumber;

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

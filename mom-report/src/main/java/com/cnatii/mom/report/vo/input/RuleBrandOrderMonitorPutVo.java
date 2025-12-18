package com.cnatii.mom.report.vo.input;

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
 * 品牌在线监控VO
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
@Schema(description = "更新品牌在线监控VO")
public class RuleBrandOrderMonitorPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工厂数据看板规则id")
    private String ruleFactoryDataKanbanId;

    @Schema(description = "品牌id")
    private String brandId;

    @Schema(description = "品牌name")
    private String brandName;

    @Schema(description = "汇总类型 1-季度 2-年度")
    private Integer summaryType;

    @Schema(description = "工厂类型 1-老厂 2-新厂")
    private Integer factoryType;

    @Schema(description = "接单数量")
    private Integer continueNumber;

    @Schema(description = "投入数量")
    private Integer inputNumber;

    @Schema(description = "产出数量")
    private Integer outputNumber;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}

package com.cnatii.mom.pdm.vo.input;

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
 * 样衣核算-生产成本VO
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增样衣核算-生产成本VO")
public class SampleClothingProduceCostPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    /**
     * 样衣核算成本主表id
     */
    private String sampleClothingCostId;

    /**
     * 款式主键
     */
    private String modelId;


    @Schema(description = "工序代码")
    @NotBlank(message = "工序代码不能为空")
    private String processCode;

    @Schema(description = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    private String processName;

    @Schema(description = "工价")
    @NotNull(message = "工价不能为空")
    private BigDecimal wages;

    @Schema(description = "机种")
    @NotBlank(message = "机种不能为空")
    private String machineType;

    @Schema(description = "标准时间")
    @NotNull(message = "标准时间不能为空")
    private BigDecimal standTime;

    @Schema(description = "难度系数")
    @NotNull(message = "难度系数不能为空")
    private BigDecimal difficultyLevel;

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

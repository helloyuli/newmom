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
 * 任务质检款式尺寸详情表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增任务质检款式尺寸详情表VO")
public class ModelSamplingTaskQualityMeasureDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式代码")
    @NotBlank(message = "款式代码不能为空")
    private String modelCode;

    @Schema(description = "打样任务id")
    @NotBlank(message = "打样任务id不能为空")
    private String sampleingTaskId;

    @Schema(description = "打样任务id")
    @NotBlank(message = "打样任务id不能为空")
    private String qualityMeasureId;

    @Schema(description = "款式尺寸主键")
    @NotBlank(message = "款式尺寸主键不能为空")
    private String modelSizeGroupId;

    @Schema(description = "部位代码")
    @NotBlank(message = "部位代码不能为空")
    private String partCode;

    @Schema(description = "部位名称")
    @NotBlank(message = "部位名称不能为空")
    private String partName;

    @Schema(description = "标准要求尺寸")
    @NotBlank(message = "标准要求尺寸不能为空")
    private String standardSizeData;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measure;

    @Schema(description = "实际测量尺码数据")
    @NotBlank(message = "实际测量尺码数据不能为空")
    private String actualSizeData;

    /**
     * 差值状态(0:减|1:加)
     */
    private Boolean diffStatus;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String memo;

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

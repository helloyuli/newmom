package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 跳码配置主表VO
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增跳码配置主表VO")
public class ModelJumpYardPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式代码")
    @NotBlank(message = "款式代码不能为空")
    private String modelCode;

    @Schema(description = "基础尺码类型字典ID")
    @NotBlank(message = "基础尺码类型字典ID不能为空")
    private String baseSizeTypeDictionaryCode;

    @Schema(description = "基础尺码类型字典名称")
    @NotBlank(message = "基础尺码类型字典名称不能为空")
    private String baseSizeTypeDictionaryName;

    @Schema(description = "基础尺码ID")
    @NotBlank(message = "基础尺码ID不能为空")
    private String baseSizeId;

    @Schema(description = "基础尺码值")
    @NotBlank(message = "基础尺码值不能为空")
    private String baseSizeLabel;

    @Schema(description = "部位数量")
    @NotNull(message = "部位数量不能为空")
    private Integer partCount;

    @Schema(description = "排序号")
    @NotNull(message = "排序号不能为空")
    private Integer sortNum;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String memo;

}

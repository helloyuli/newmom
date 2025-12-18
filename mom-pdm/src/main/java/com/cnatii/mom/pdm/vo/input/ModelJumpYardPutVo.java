package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "更新跳码配置主表VO")
public class ModelJumpYardPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "基础尺码类型字典ID")
    private String baseSizeTypeDictionaryCode;

    @Schema(description = "基础尺码类型字典名称")
    private String baseSizeTypeDictionaryName;

    @Schema(description = "基础尺码ID")
    private String baseSizeId;

    @Schema(description = "基础尺码值")
    private String baseSizeLabel;

    @Schema(description = "部位数量")
    private Integer partCount;

    @Schema(description = "排序号")
    private Integer sortNum;

    @Schema(description = "备注")
    private String memo;

}

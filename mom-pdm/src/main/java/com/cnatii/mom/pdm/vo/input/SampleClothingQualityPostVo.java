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
 * 样衣品质分析VO
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增样衣品质分析VO")
public class SampleClothingQualityPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;


    @Schema(description = "开发数")
    @NotNull(message = "开发数不能为空")
    private Integer developQuantity;

    @Schema(description = "合格数")
    @NotNull(message = "合格数不能为空")
    private Integer qualifiedQuantity;

    @Schema(description = "品质反馈")
    private String qualityFeedback;

    @Schema(description = "品质原因代码")
    private String qualityReasonCode;

}

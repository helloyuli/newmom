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
@Schema(description = "更新样衣品质分析VO")
public class SampleClothingQualityPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "开发数")
    private Integer developQuantity;

    @Schema(description = "合格数")
    private Integer qualifiedQuantity;

    @Schema(description = "品质反馈")
    private String qualityFeedback;

    @Schema(description = "品质原因代码")
    private String qualityReasonCode;

}

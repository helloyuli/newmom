package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 款式尺寸组国家VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-01-XX
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式尺寸组国家VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelSizeGroupCountryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式ID")
    private String modelId;

    @Schema(description = "国家")
    private String country;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "阶段代码")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段名称")
    private String stageDictionaryDetailName;

    /**
     * 品类主键
     */
    private String styleClassifyId;
    private String styleClassifyName;
}

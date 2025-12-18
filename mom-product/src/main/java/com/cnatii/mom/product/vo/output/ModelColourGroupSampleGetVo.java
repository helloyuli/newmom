package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式基础信息-BOM表VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式基础信息-BOM表VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelColourGroupSampleGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式bom记录ID")
    private String id;

    @Schema(description = "款式ID")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "货号")
    private String colourArticleNo;

    @Schema(description = "颜色信息(bom手动填写)")
    private String itemColour;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度名称")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段名称")
    private String stageDictionaryDetailName;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}

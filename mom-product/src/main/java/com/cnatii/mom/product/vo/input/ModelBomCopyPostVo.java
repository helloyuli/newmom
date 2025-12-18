package com.cnatii.mom.product.vo.input;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表复制VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "复制款式基础信息-BOM表VO")
public class ModelBomCopyPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 前端列表传递的实际是 modelColourGroup表id，而不是modelBom表id
     */
    @Schema(description = "选中modelColourGroup表id")
    private List<String> modelBomIds;

    @Schema(description = "目标款式id")
    private String modelId;

    @Schema(description = "目标色域货号")
    private String colourArticleNo;


}

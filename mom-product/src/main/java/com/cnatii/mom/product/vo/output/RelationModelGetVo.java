package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "外单大货关联VO")
public class RelationModelGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    private String id;

    @Schema(description = "外单款号")
    private String modelCode;

    @Schema(description = "外单阶段")
    private String modelStage;

    @Schema(description = "外单季度")
    private String modelQuarter;

    @Schema(description = "大货款式主键")
    private String relationModelId;

    @Schema(description = "大货款号")
    private String bulkModelCode;

    @Schema(description = "大货阶段")
    private String bulkModelStage;

    @Schema(description = "大货季度")
    private String bulkModelQuarter;

}

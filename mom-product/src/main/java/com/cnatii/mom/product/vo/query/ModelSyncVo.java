package com.cnatii.mom.product.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 款式基础信息VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式同步信息VO")
public class ModelSyncVo implements Serializable {
    @Schema(description = "季度")
    private String quarterDictionaryDetailCode;

    @Schema(description = "品牌")
    private String brandId;

    @Schema(description = "阶段")
    private String stageDictionaryDetailCode;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款号-模糊查询")
    private String likeModelCode;

    @Schema(description = "针梭织")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "业务板块主键")
    private String businessPieceId;

    @Schema(description = "产品线")
    private String productLine;
}

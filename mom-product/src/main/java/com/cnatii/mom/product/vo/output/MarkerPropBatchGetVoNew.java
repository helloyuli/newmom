package com.cnatii.mom.product.vo.output;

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
 * 唛架配比批次表VO
 * </p>
 *
 * @author Coke
 * @since 2023-11-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "唛架配比批次表VO")
public class MarkerPropBatchGetVoNew implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "品牌国家关联合并ID")
    private String id;

    @Schema(description = "合并规则品牌表id")
    private String mergingRuleBrandId;

    @Schema(description = "合并的国家name]")
    private String mergingRuleBrandName;

    @Schema(description = "批次相关信息")
    private List<MarkerPropBatchGetVo> markerPropBatchList;


}

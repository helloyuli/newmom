package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 系列业务板块关联表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "系列业务板块关联表VO")
@AllArgsConstructor
@NoArgsConstructor
public class SeriesBusinessPieceGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "系列业务板块关联表主键")
    private String id;

    @Schema(description = "业务版块主键")
    private String businessPieceId;

    @Schema(description = "系列主键")
    private String seriesId;


}

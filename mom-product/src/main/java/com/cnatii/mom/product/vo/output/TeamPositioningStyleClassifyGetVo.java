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
 * 班组定位VO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "班组定位VO")
public class TeamPositioningStyleClassifyGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "key")
    private String key;

    @Schema(description = "teamPositioningId")
    private String teamPositioningId;

    @Schema(description = "款式品类主键集合")
    private List<String> styleClassifyIdList;


    @Schema(description = "季度代码")
    private String quarterDictionaryDetailCode;

    @Schema(description = "顺序")
    private Integer sort;

}

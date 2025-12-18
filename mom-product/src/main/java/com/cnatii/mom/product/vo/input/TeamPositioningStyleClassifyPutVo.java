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
@Schema(description = "新增班组定位VO")
public class TeamPositioningStyleClassifyPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 款式品类主键
     */
    @Schema(description = "主键")
    private String id;

    /**
     * 款式品类主键
     */
    @Schema(description = "款式品类主键集合")
    private List<String> styleClassifyIdList;


    /**
     * 季度代码
     */
    @Schema(description = "季度代码集合")
    private String quarterDictionaryDetailCode;

    /**
     * 顺序
     */
    @Schema(description = "顺序")
    private Integer sort;

}

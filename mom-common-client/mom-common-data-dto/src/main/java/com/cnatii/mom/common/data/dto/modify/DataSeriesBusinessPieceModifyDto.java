package com.cnatii.mom.common.data.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 系列业务板块关联表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataSeriesBusinessPieceModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 系列业务板块关联表主键
     */
    private String id;

    /**
     * 业务版块主键
     */
    private String businessPieceId;

    /**
     * 系列主键
     */
    private String seriesId;

}

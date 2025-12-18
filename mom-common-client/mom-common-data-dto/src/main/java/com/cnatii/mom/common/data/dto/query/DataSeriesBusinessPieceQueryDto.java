package com.cnatii.mom.common.data.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class DataSeriesBusinessPieceQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 系列业务板块关联表主键
     */
    private String id;

    /**
     * 系列业务板块关联表主键列表
     */
    private List<String> idList;

    /**
     * 业务版块主键
     */
    private String businessPieceId;
    /**
     * 精准匹配
     */
    private String eqBusinessPieceId;

    /**
     * 系列主键
     */
    private String seriesId;
    /**
     * 精准匹配
     */
    private String eqSeriesId;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}

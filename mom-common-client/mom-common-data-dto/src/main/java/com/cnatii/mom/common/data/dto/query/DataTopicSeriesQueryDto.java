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
 * 主题系列关联表DTO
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
public class DataTopicSeriesQueryDto implements Serializable {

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
     * 主题系列关联表主键
     */
    private String id;

    /**
     * 主题系列关联表主键列表
     */
    private List<String> idList;

    /**
     * 系列表主键
     */
    private String seriesId;
    /**
     * 精准匹配
     */
    private String eqSeriesId;

    /**
     * 主题表主键
     */
    private String topicId;
    /**
     * 精准匹配
     */
    private String eqTopicId;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}

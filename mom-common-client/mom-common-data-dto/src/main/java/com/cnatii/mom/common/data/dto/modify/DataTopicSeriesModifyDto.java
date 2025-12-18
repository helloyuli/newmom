package com.cnatii.mom.common.data.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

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
public class DataTopicSeriesModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主题系列关联表主键
     */
    private String id;

    /**
     * 系列表主键
     */
    private String seriesId;

    /**
     * 主题表主键
     */
    private String topicId;

}

package com.cnatii.mom.common.data.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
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
public class DataTopicSeriesAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 租户ID
     * */
    private String tenantId;

    /**
     * 系列表主键
     */
    private String seriesId;

    /**
     * 主题表主键
     */
    private String topicId;

}

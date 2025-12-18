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
 * 主题系列关联表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "主题系列关联表VO")
@AllArgsConstructor
@NoArgsConstructor
public class TopicSeriesGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主题系列关联表主键")
    private String id;

    @Schema(description = "系列表主键")
    private String seriesId;

    @Schema(description = "主题表主键")
    private String topicId;


}

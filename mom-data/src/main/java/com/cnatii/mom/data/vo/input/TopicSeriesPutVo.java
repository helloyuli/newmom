package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新主题系列关联表VO")
public class TopicSeriesPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主题系列关联表主键")
    @NotBlank(message = "主题系列关联表主键不能为空")
    private String id;

    @Schema(description = "系列表主键")
    private String seriesId;

    @Schema(description = "主题表主键")
    private String topicId;

}

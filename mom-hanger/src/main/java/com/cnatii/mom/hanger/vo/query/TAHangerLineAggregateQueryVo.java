package com.cnatii.mom.hanger.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 同安吊挂产量线别聚合查询VO
 * </p>
 *
 * @author system
 * @since 2025-12-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "同安吊挂产量线别聚合查询VO")
public class TAHangerLineAggregateQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 开始时间（必填）
     */
    @Schema(description = "开始时间（必填）", example = "2025-01-01T00:00:00")
    private String startTime;

    /**
     * 结束时间（必填）
     */
    @Schema(description = "结束时间（必填）", example = "2025-01-31T23:59:59")
    private String endTime;
}



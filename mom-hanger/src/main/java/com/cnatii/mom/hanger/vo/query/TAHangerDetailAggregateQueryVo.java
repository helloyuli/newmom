package com.cnatii.mom.hanger.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 同安吊挂产量明细聚合查询VO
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
@Schema(description = "同安吊挂产量明细聚合查询VO")
public class TAHangerDetailAggregateQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 开始时间（必填）
     */
    @Schema(description = "开始时间（必填）", example = "2025-01-01 00:00:00")
    private LocalDateTime startTime;

    /**
     * 结束时间（必填）
     */
    @Schema(description = "结束时间（必填）", example = "2025-01-31 23:59:59")
    private LocalDateTime endTime;

    /**
     * 组别（可选）
     */
    @Schema(description = "组别（可选）", example = "A01")
    private String workLine;

    /**
     * 制单号（可选）
     */
    @Schema(description = "制单号（可选）", example = "MO20250101001")
    private String moNo;
}



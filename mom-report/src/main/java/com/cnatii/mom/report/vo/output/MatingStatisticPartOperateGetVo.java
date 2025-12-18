package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 报工记录配套裁片参与表VO
 * </p>
 *
 * @author hcy
 * @since 2024-03-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "报工记录配套裁片参与表VO")
public class MatingStatisticPartOperateGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;


    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式裁片ID")
    private String modelPartId;

    @Schema(description = "款式裁片名称")
    private String modelPartName;

    @Schema(description = "使用状态 1-是 0-否")
    private Integer useStatus;

}

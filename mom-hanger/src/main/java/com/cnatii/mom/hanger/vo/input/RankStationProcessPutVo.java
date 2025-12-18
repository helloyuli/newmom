package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 人机排位站位工序表VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新人机排位站位工序表VO")
public class RankStationProcessPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "人机排位站位表")
    @NotBlank(message = "人机排位站位表不能为空")
    private String id;

    @Schema(description = "人机排位主表主键")
    private String rankId;

    @Schema(description = "人机排位站位表主键")
    private String rankStationId;

    @Schema(description = "状态(0-启用,1-禁用)")
    private Integer status;

}

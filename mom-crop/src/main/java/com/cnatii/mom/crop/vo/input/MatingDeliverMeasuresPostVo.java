package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 配套交接尺码配套数表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增配套交接尺码配套数表VO")
public class MatingDeliverMeasuresPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "交接表主键")
    @NotBlank(message = "交接表主键不能为空")
    private String matingDeliverId;

    @Schema(description = "交接单号")
    @NotBlank(message = "交接单号不能为空")
    private String matingDeliverCode;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "尺码配套数")
    @NotNull(message = "尺码配套数不能为空")
    private Integer matingNum;

}

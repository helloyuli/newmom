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
 * 配套交接尺码配套明细VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增配套交接尺码配套明细VO")
public class MatingDeliverMeasuresDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "交接表主键")
    @NotBlank(message = "交接表主键不能为空")
    private String matingDeliverId;

    @Schema(description = "交接单号")
    @NotBlank(message = "交接单号不能为空")
    private String matingDeliverCode;

    @Schema(description = "交接尺码主键")
    @NotBlank(message = "交接尺码主键不能为空")
    private String matingDeliverMeasuresId;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer nextId;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "尺码排序")
    @NotBlank(message = "尺码排序不能为空")
    private String measuresSort;

    @Schema(description = "款式裁片主键")
    @NotBlank(message = "款式裁片主键不能为空")
    private String modelPartId;

    @Schema(description = "裁片布种")
    @NotBlank(message = "裁片布种不能为空")
    private String modelPartCode;

    @Schema(description = "裁片名称")
    @NotBlank(message = "裁片名称不能为空")
    private String modelPartName;

    @Schema(description = "裁片车id")
    @NotBlank(message = "裁片车id不能为空")
    private String carId;

    @Schema(description = "裁片车")
    @NotBlank(message = "裁片车不能为空")
    private String carCode;

}

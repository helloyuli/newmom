package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪指令单VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪指令单拉布机VO")
public class CropInstructFormPostSpreaderVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能空")
    private String partCode;

    @Schema(description = "拉布机编码")
    @NotBlank(message = "布种不能空")
    private String spreaderId;

}

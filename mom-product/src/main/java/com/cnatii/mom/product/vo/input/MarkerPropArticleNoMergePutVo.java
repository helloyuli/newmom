package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 唛架配比货号合并裁剪主表VO
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新唛架配比货号合并裁剪主表VO")
public class MarkerPropArticleNoMergePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "唛架配比主表主键")
    @NotBlank(message = "唛架配比主表主键不能为空")
    private String id;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "裁剪指令单主表id")
    private String productInstructCropId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "颜色组主键")
    private String colorGroupId;

    @Schema(description = " 车间类型(1-户外车间  2-大货车间)")
    private Integer workshopType;

}

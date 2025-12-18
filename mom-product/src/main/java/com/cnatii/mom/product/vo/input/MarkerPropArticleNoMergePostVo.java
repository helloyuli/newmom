package com.cnatii.mom.product.vo.input;

import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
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
import java.util.List;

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
@Schema(description = "新增唛架配比货号合并裁剪主表VO")
public class MarkerPropArticleNoMergePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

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

    @Schema(description = "合裁保存的货号")
    List<CommonSelectDto> articleNoList;

}

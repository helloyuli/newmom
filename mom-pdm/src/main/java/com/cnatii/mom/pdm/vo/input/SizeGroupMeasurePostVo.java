package com.cnatii.mom.pdm.vo.input;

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
 * 款式尺寸库-关联尺码VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式尺寸库-关联尺码VO")
public class SizeGroupMeasurePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "基础数据-尺码id")
    @NotBlank(message = "基础数据-尺码id不能为空")
    private String dataSizeId;

}

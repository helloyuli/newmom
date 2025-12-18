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
 * 裁片验片退供应商VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁片验片退供应商VO")
public class DispatchReturnSupplierPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "菲票包码ID")
    @NotBlank(message = "菲票包码ID不能为空")
    private String instructFormPrintId;

    @Schema(description = "供应商ID")
    @NotBlank(message = "供应商ID不能为空")
    private String customerId;

}

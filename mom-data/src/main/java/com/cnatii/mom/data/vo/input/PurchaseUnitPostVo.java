package com.cnatii.mom.data.vo.input;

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
 * 计量单位采购单位关联表VO
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增计量单位采购单位关联表VO")
public class PurchaseUnitPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "计量单位主键")
    @NotBlank(message = "计量单位主键不能为空")
    private String unitId;

    @Schema(description = "计量单位code")
    @NotBlank(message = "计量单位code不能为空")
    private String unitCode;

    @Schema(description = "计量单位name")
    @NotBlank(message = "计量单位name不能为空")
    private String unitName;

    @Schema(description = "采购单位")
    @NotBlank(message = "采购单位不能为空")
    private String purchaseUnit;

    @Schema(description = "是否禁用(0-否,1-是)")
    private Boolean disableStatus;

}

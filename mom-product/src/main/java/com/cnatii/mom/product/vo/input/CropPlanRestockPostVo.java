package com.cnatii.mom.product.vo.input;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 裁剪计划主表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪计划主表VO")
public class CropPlanRestockPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划主键")
    @NotBlank(message = "裁剪计划主键不能为空")
    private String id;

    @Schema(description = "补裁状态(0部分补裁|1全部补裁)")
    @NotNull(message = "补裁状态不能为空")
    private Boolean restockStatus;


    @Schema(description = "补裁明细列表")
    @NotEmpty(message = "补裁明细列表不能为空")
    private List<CropPlanRestockDetailsPostVo> restockDetailsPostVoList;
}

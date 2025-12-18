package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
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
@Schema(description = "更新裁剪计划主表VO")
public class CropPlanPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划主表")
    @NotBlank(message = "裁剪计划主表不能为空")
    private String id;

    @Schema(description = "通用损耗")
    private BigDecimal generalLoss;

    @Schema(description = "裁次详情列表")
    private List<CropPlanTimesDetailPutVo> detailList;

    @Schema(description = "款式编码列表")
    private List<String> modelCodeList;

}

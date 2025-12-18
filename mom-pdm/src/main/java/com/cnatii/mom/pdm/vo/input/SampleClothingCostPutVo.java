package com.cnatii.mom.pdm.vo.input;

import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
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
import java.util.List;

/**
 * <p>
 * 样衣核算成本VO
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新样衣核算成本VO")
public class SampleClothingCostPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;


    @Schema(description = "款式主键")
    private String modelId;


    @Schema(description = "面辅料成本")
    private List<ModelBomModifyDto> bomList;

    @Schema(description = "印绣花成本")
    private List<ModelPrintEmbroideryPutVo> modelPrintEmbroideryList;

    @Schema(description = "样衣核算-生产成本")
    private List<SampleClothingProduceCostPostVo> sampleClothingProduceCostList;


    @Schema(description = "样衣核算-其他成本")
    private List<SampleClothingOtherCostPostVo> sampleClothingOtherCostList;
}

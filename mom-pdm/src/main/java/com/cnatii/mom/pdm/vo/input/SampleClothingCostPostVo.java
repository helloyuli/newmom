package com.cnatii.mom.pdm.vo.input;

import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.pdm.entity.SampleClothingProduceCost;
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
@Schema(description = "新增样衣核算成本VO")
public class SampleClothingCostPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;


    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
//    @NotBlank(message = "颜色不能为空")
    private String colourDetails;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measure;

    @Schema(description = "面辅料成本")
    private BigDecimal materialCost;

    @Schema(description = "印绣花")
    private BigDecimal printEmbroideryCost;

    @Schema(description = "生产成本")
    private BigDecimal produceCost;

    @Schema(description = "其他成本")
    private BigDecimal otherCost;

    @Schema(description = "总成本")
    private BigDecimal totalCost;

    @Schema(description = "面辅料成本")
    private List<ModelBomModifyDto> bomList;

    @Schema(description = "印绣花成本")
    private List<ModelPrintEmbroideryPutVo> modelPrintEmbroideryList;

    @Schema(description = "样衣核算-生产成本")
    private List<SampleClothingProduceCostPostVo> sampleClothingProduceCostList;


    @Schema(description = "样衣核算-其他成本")
    private List<SampleClothingOtherCostPostVo> sampleClothingOtherCostList;

}

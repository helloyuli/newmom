package com.cnatii.mom.pdm.vo.output;

import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.pdm.vo.input.ModelPrintEmbroideryPutVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingOtherCostPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingProduceCostPostVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "样衣核算成本VO")
public class SampleClothingCostGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "品牌id")
    private String brandId;

    @Schema(description = "品牌name")
    private String brandName;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "季度-name")
    private String quarterName;

    @Schema(description = "季度-code")
    private String quarterCode;

    @Schema(description = "阶段-name")
    private String stageName;

    @Schema(description = "阶段-code")
    private String stageCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colourDetails;

    @Schema(description = "尺码")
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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


    @Schema(description = "面辅料列表")
    transient List<ModelBomViewDto> bomList;

    @Schema(description = "印绣花列表")
    transient List<ModelPrintEmbroideryGetVo> modelPrintEmbroideryList;

    @Schema(description = "生产成本列表")
    transient List<SampleClothingProduceCostGetVo> sampleClothingProduceCostList;

    @Schema(description = "其他成本")
    transient List<SampleClothingOtherCostGetVo> sampleClothingOtherCostList;

}

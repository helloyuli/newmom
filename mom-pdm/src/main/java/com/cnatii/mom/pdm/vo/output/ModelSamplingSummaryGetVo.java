package com.cnatii.mom.pdm.vo.output;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "样衣汇总表VO")
public class ModelSamplingSummaryGetVo {

    private static final long serialVersionUID = 1L;

    @Schema(description = "季度")
    private String quarter;
    private String quarterDictionaryDetailCode;
    private List<String> quarterDictionaryDetailCodeList;
    private transient Object quarter_cellConfig;

    @Schema(description = "阶段")
    private String stage;
    private String stageDictionaryDetailCode;
    private List<String> stageDictionaryDetailCodeList;
    private transient Object stage_cellConfig;
    private Boolean stage_danger;

    private transient Object rowSelection_cellConfig;

    @Schema(description = "品牌")
    private String brandName;
    private String brandId;
    private Boolean brandName_danger;
    private List<String> brandIdList;
    private transient Object brandName_cellConfig;

    @Schema(description = "状态")
    private String status;

    @Schema(description = "生产数量-款数")
    private Integer scModelQuantity;
    private Boolean scModelQuantity_danger;

    @Schema(description = "生产数量-SKU数")
    private Integer scSkuQuantity;

    @Schema(description = "生产数量-件数")
    private Integer scQuantity;

    @Schema(description = "材料配套-款数")
    private Integer clptModelQuantity;

    @Schema(description = "材料配套-SKU数")
    private Integer clptSkuQuantity;

    @Schema(description = "材料配套-件数")
    private Integer clptQuantity;

    @Schema(description = "版师")
    private String patternMakerName;
    private String likePatternMakerName;
}

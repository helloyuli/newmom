package com.cnatii.mom.crop.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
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
 * 款式基础信息-BOM表VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式基础信息VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelBomErGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "材料编码(基础数据-物料code)")
    private String materialCode;

    @Schema(description = "材料名称(基础数据-物料name)")
    private String materialName;

    @Schema(description = "物料门幅")
    private String width;

    @Schema(description = "克重")
    private String weight;

    @Schema(description = "总码量")
    private BigDecimal userMarkerSum;

    @Schema(description = "物料颜色")
    private String color;

    @Schema(description = "款式颜色")
    private String colourDetails;

    @Schema(description = "克重")
    private BigDecimal gramWeight;

    @Schema(description = "割纸信息")
    private String separationPaper;

    /**
     * 布种规格
     * */
    @Schema(description = "布种规格")
   private String fabricSpecs;

    @Schema(description = "计量单位")
    private String unit;
}

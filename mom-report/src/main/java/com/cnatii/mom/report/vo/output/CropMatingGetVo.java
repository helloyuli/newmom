package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @Description: 裁剪配套主报表VO
 * @Author: sxm
 * @Date: 2024/4/10 14:43
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁剪配套主报表VO")
@NoArgsConstructor
@AllArgsConstructor
public class CropMatingGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "应用码数合计")
    private BigDecimal usedMarkerSum;

    @Schema(description = "实际码数合计")
    private BigDecimal realityUsedMarkerSum;

    @Schema(description = "损耗合计")
    private BigDecimal wastageSum;

    @Schema(description = "拉布层数合计")
    private Integer spreaderStoreySum;

    @Schema(description = "布头数量合计")
    private BigDecimal clothHeadSum;
    @Schema(description = "领料码数")
    private BigDecimal pickingMarker;

    @Schema(description = "欠布数量合计")
    private BigDecimal clothUnderdistributionSum;

    @Schema(description = "裁剪任务数据集合")
    private List<CropMatingInfoGetVo> list;

    @Schema(description = "拉布任务明细数据集合")
    private List<SpreaderClothInfoGetVo> clothList;
}

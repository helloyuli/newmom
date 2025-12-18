package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * @Description: 款式报表VO
 * @Author: sxm
 * @Date: 2024/4/26 10:03
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "款式报表VO")
@AllArgsConstructor
@NoArgsConstructor
public class ModelReportGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    @Schema(description = "款式主键id")
    private String modelId;
    @Schema(description = "款号")
    private String modelCode;
    @Schema(description = "品类-name")
    private String styleClassifyName;
    @Schema(description = "基础数据品牌-name")
    private String brandName;
    @Schema(description = "季度-name")
    private String quarterDictionaryDetailName;
    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;
    @Schema(description = "颜色")
    private String colourDetails;
    @Schema(description = "订单数量")
    private Long orderNum;
    @Schema(description = "生产数量")
    private Integer yieldNum;
    @Schema(description = "差异")
    private Long yieldDifference;
    @Schema(description = "生产组别")
    private String productionLines;
}

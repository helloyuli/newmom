package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @Description: 在产款式信息
 * @Author: sxm
 * @Date: 2024/8/7 11:40
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "在产款式信息VO")
@AllArgsConstructor
@NoArgsConstructor
public class ProductionModelGetVo implements Serializable {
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
    @Schema(description = "批次")
    private String orderBatchName;
    @Schema(description = "款式图片集合")
    private List<String> imgUrlList;
    @Schema(description = "订单数量")
    private Long orderNum;
    @Schema(description = "产量")
    private Integer yieldQuantity;
    @Schema(description = "产线")
    private String lineName;
}

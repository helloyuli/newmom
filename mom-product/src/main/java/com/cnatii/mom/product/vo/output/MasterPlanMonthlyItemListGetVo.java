package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 主计划-月度计划明细VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "主计划-月度计划明细VO")
public class MasterPlanMonthlyItemListGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键id")
    private String id;

    @Schema(description = "月度计划ID")
    private String masterPlanMonthlyId;

    @Schema(description = "班组名称")
    private String teamName;

    @Schema(description = "班组名称-cell配置")
    private transient Object teamName_cellConfig;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "款式code-cell配置")
    private transient Object modelCode_cellConfig;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "品类-name-cell配置")
    private transient Object styleClassifyName_cellConfig;

    /**
     * 计划数量 来自于 主计划-月度计划
     */
    @Schema(description = "计划数量")
    private Integer planTotalOutput;

    @Schema(description = "计划数量-cell配置")
    private transient Object planTotalOutput_cellConfig;

    @Schema(description = "货号(款号+色组)")
    private String articleNo;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "需求合同交期")
    private LocalDate deliveryTime;

    @Schema(description = "尺码明细")
    private String measuresDetail;

    @Schema(description = "数量（尺码）")
    private Integer measuresQuantity;

    @Schema(description = "合计数量")
    private Integer totalQuantity;

    @Schema(description = "计划数量-cell配置")
    private transient Object totalQuantity_cellConfig;

    @Schema(description = "计划上线日期")
    private LocalDate planLaunchDate;

    @Schema(description = "计划（理论）下线日期")
    private LocalDate planOfflineDate;
}

package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 产前计划-bomVO
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产前计划-bomVO")
public class PrePlanBomGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产前计划主键")
    private String planId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "bom主键")
    private String bomId;

    @Schema(description = "使用部位")
    private String usedPart;

    @Schema(description = "材料名称(基础数据-物料name)")
    private String materialName;

    @Schema(description = "单耗")
    private BigDecimal singleConsump;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "数量")
    private Integer quantity;

    @Schema(description = "实际领料")
    private BigDecimal actureMaterialConsump;

    @Schema(description = "备注")
    private String memo;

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

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "布料颜色")
    private String colourDetails;

    @Schema(description = "克重")
    private String weight;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "成衣色")
    private String readyToWearColor;

    @Schema(description = "类别")
    private String category;

    @Schema(description = "规格")
    private String specs;



}

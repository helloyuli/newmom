package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
public class PrePlanBomQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "成衣色")
    private String readyToWearColor;

    @Schema(description = "类别")
    private String category;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "幅宽")
    private String width;

    @Schema(description = "克重")
    private String weight;

    @Schema(description = "布料颜色")
    private String colourDetails;

    @Schema(description = "规格")
    private String specs;

}

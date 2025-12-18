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
 * 巡检管理明细表VO
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "巡检管理明细表VO")
public class InspectionDetailsQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "巡检管理明细表主键")
    private String id;

    @Schema(description = "巡检管理明细表主键列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "巡检管理主表id")
    private String productInspectionId;

    @Schema(description = "部位名称")
    private String partName;

    @Schema(description = "客供尺寸")
    private String customerSuppliedSize;

    @Schema(description = "首件尺寸")
    private String firstPieceSize;

    @Schema(description = "首件公差")
    private String firstPieceTolerance;

    @Schema(description = "品质描述")
    private String qualityDescription;

    @Schema(description = "备注")
    private String remark;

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

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "尺码")
    private String sizeName;

}

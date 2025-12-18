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
public class InspectionDetailsGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "巡检管理明细表主键")
    private String id;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}

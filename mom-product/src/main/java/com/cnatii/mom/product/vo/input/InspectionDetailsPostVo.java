package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增巡检管理明细表VO")
public class InspectionDetailsPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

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

}

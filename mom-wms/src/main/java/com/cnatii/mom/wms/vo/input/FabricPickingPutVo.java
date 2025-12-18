package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 面料领料单VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新面料领料单VO")
public class FabricPickingPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "面料领料单主键")
    @NotBlank(message = "面料领料单主键不能为空")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    private String instructFormId;

    @Schema(description = "领料单号")
    private String pickingNumber;

    @Schema(description = "出库类型: 1面料领料单")
    private Integer outType;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "1 自动，0 手动")
    private Integer orderFrom;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "裁剪流水id")
    private Integer flowingId;

    @Schema(description = "状态 1正在发货，0未发货，2已发货")
    private Integer status;

    @Schema(description = "应用码")
    private BigDecimal appNumber;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "领料单汇总主表主键")
    private String fabricPickingHeaderId;

}

package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * WMS出库单VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增WMS出库单VO")
public class OutReceiptPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "出库单编号")
    @NotBlank(message = "出库单编号不能为空")
    private String outReceiptCode;

    @Schema(description = "出库类型")
    @NotBlank(message = "出库类型不能为空")
    private String outReceiptType;

    @Schema(description = "仓库主键")
    @NotBlank(message = "仓库主键不能为空")
    private String warehouseId;

    @Schema(description = "库区主键")
    @NotBlank(message = "库区主键不能为空")
    private String areaId;

    @Schema(description = "库位主键")
    @NotBlank(message = "库位主键不能为空")
    private String locationId;

    @Schema(description = "松布状态(0:未松布 1:已松布 2:未完成)")
    private Integer relaxClothResultStatus;

    @Schema(description = "出库状态")
    @NotNull(message = "出库状态不能为空")
    private Boolean outStatus;

    @Schema(description = "库存数量")
    @NotNull(message = "库存数量不能为空")
    private BigDecimal stockQuantity;

    @Schema(description = "剩余数量")
    @NotNull(message = "剩余数量不能为空")
    private BigDecimal spareQuantity;

    @Schema(description = "出库数量")
    @NotNull(message = "出库数量不能为空")
    private BigDecimal outQuantity;

    @Schema(description = "物料名称")
    @NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "物料编号")
    @NotBlank(message = "物料编号不能为空")
    private String materialCode;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "出库人")
    @NotBlank(message = "出库人不能为空")
    private String outUser;

    @Schema(description = "出库时间")
    @NotNull(message = "出库时间不能为空")
    private LocalDateTime outTime;

    @Schema(description = "出库人id")
    @NotBlank(message = "出库人id不能为空")
    private String outUserId;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remarks;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "面料领料单id")
    private String fabricPickingId;

    @Schema(description = "裁剪指令单id")
    private String instructFormId;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "领料日期")
    private LocalDate pickingTime;

    @Schema(description = "领料单汇总主表主键")
    private String fabricPickingHeaderId;



}

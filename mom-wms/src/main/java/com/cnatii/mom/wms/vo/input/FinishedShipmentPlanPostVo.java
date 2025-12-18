package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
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
 * 成品仓出货计划表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增成品仓出货计划表VO")
public class FinishedShipmentPlanPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "色域信息")
    @NotBlank(message = "色域信息不能为空")
    private String colourDetails;

    @Schema(description = "品牌主键")
    @NotBlank(message = "品牌主键不能为空")
    private String brandId;

    @Schema(description = "季度-字典表详情-code")
    @NotBlank(message = "季度-字典表详情-code不能为空")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-code")
    @NotBlank(message = "阶段-字典表详情-code不能为空")
    private String stageDictionaryDetailCode;

    @Schema(description = "采购订单号")
    @NotBlank(message = "采购订单号不能为空")
    private String poNum;

    @Schema(description = "行号")
    @NotBlank(message = "行号不能为空")
    private String rowNo;

    @Schema(description = "仓库主键")
    @NotBlank(message = "仓库主键不能为空")
    private String warehouseId;

    @Schema(description = "仓库名称")
    @NotBlank(message = "仓库名称不能为空")
    private String warehouseName;

    @Schema(description = "应季属性")
    @NotBlank(message = "应季属性不能为空")
    private String quarterlyAttribute;

    @Schema(description = "订单数量")
    @NotNull(message = "订单数量不能为空")
    private Integer orderQuantity;

    @Schema(description = "计划入库日期")
    @NotNull(message = "计划入库日期不能为空")
    private LocalDate plannedReceiptDate;

    @Schema(description = "计划入库量")
    @NotNull(message = "计划入库量不能为空")
    private Integer plannedReceiptQuantity;

    @Schema(description = "计划出库日期")
    @NotNull(message = "计划出库日期不能为空")
    private LocalDate plannedDeliveryDate;

    @Schema(description = "物料确认状态(1入库|0不入库)")
    @NotNull(message = "物料确认状态(1入库|0不入库)不能为空")
    private Boolean materialPersonStatus;

    @Schema(description = "出库数量")
    @NotNull(message = "出库数量不能为空")
    private Integer deliveryQuantity;

    @Schema(description = "escm主键")
    private String escmId;

    @Schema(description = "完成状态(0未完成|1已完成)")
    private Boolean finishStatus;

    @Schema(description = "出库状态(0未完成|1已完成)")
    private Boolean deliveryStatus;

    @Schema(description = "出库箱数")
    private Integer deliveryCaseNumber;

    @Schema(description = "生产备注")
    private String productionRemark;

}

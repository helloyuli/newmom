package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
@Schema(description = "成品仓出货计划表VO")
public class FinishedShipmentPlanGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度-字典表详情-名称")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-名称")
    private String stageDictionaryDetailName;

    @Schema(description = "采购订单号")
    private String poNum;

    @Schema(description = "行号")
    private String rowNo;

    @Schema(description = "仓库主键")
    private String warehouseId;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "应季属性")
    private String quarterlyAttribute;

    @Schema(description = "订单数量")
    private Integer orderQuantity;

    @Schema(description = "计划入库日期")
    private LocalDate plannedReceiptDate;

    @Schema(description = "计划入库量")
    private Integer plannedReceiptQuantity;

    @Schema(description = "计划出库日期")
    private LocalDate plannedDeliveryDate;

    @Schema(description = "物料确认状态(1入库|0不入库)")
    private Boolean materialPersonStatus;

    @Schema(description = "物料确认状态")
    private String materialPersonStatusName;

    @Schema(description = "出库数量")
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

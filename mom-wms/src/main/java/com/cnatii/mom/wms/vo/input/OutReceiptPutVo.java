package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "更新WMS出库单VO")
public class OutReceiptPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "出库单id")
    @NotBlank(message = "出库单id不能为空")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "出库单编号")
    private String outReceiptCode;

    @Schema(description = "出库类型")
    private String outReceiptType;

    @Schema(description = "仓库主键")
    private String warehouseId;

    @Schema(description = "库区主键")
    private String areaId;

    @Schema(description = "库位主键")
    private String locationId;

    @Schema(description = "松布状态(0:未松布 1:已松布 2:未完成)")
    private Integer relaxClothResultStatus;

    @Schema(description = "出库状态")
    private Boolean outStatus;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "剩余数量")
    private BigDecimal spareQuantity;

    @Schema(description = "出库数量")
    private BigDecimal outQuantity;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "出库人")
    private String outUser;

    @Schema(description = "出库时间")
    private LocalDateTime outTime;

    @Schema(description = "出库人id")
    private String outUserId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

//    @Schema(description = "库存信息列表")
//    private List<StockReceiptPutVo> stockReceiptPutVoList;

    @Schema(description = "库存信息明细列表")
    private List<StockDetailsReceiptPutVo> stockDetailsReceiptPutVos;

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

package com.cnatii.mom.wms.vo.output;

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
 * 出库单明细VO
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "出库单明细VO")
public class OutReceiptDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "出库单明细id")
    private String id;

    @Schema(description = "出库单id")
    private String outReceiptId;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "剩余数量")
    private BigDecimal spareQuantity;

    @Schema(description = "出库数量")
    private BigDecimal outQuantity;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "包装信息")
    private String packaging;

    @Schema(description = "等级(ABCD)")
    private String grade;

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

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "行号")
    private String rowNo;


}

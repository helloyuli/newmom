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
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * WMS入库单主表VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新WMS入库单主表VO")
public class InReceiptPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "入库单id")
    private String id;

    @Schema(description = "入库单id集合")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "收货单主键")
    private String deliveryId;

    @Schema(description = "入库单编号")
    private String inReceiptCode;

    @Schema(description = "入库类型")
    private String inReceiptType;

    @Schema(description = "入库数量")
    private BigDecimal inQuantity;

    @Schema(description = "免费入库数量")
    private BigDecimal freeInQuantity;

    @Schema(description = "仓库主键")
    private String warehouseId;

    @Schema(description = "库区主键")
    private String areaId;

    @Schema(description = "库位主键")
    private String locationId;

    @Schema(description = "入库状态")
    private Integer inStatus;

    @Schema(description = "入库时间")
    private LocalDateTime inTime;

    @Schema(description = "入库人")
    private String inUserName;

    @Schema(description = "入库人id")
    private String inUserId;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "检验按钮状态(1:可用 0:不可用)")
    private Integer btnsStatus;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "发货单id")
    private String shippingOrderId;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

}

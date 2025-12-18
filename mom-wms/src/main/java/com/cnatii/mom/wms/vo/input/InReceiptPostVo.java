package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.models.security.SecurityScheme;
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
@Schema(description = "新增WMS入库单主表VO")
public class InReceiptPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "收货单主键")
    @NotBlank(message = "收货单主键不能为空")
    private String deliveryId;

    @Schema(description = "入库单编号")
    @NotBlank(message = "入库单编号不能为空")
    private String inReceiptCode;

    @Schema(description = "入库类型")
    @NotBlank(message = "入库类型不能为空")
    private String inReceiptType;

    @Schema(description = "入库数量")
    @NotNull(message = "入库数量不能为空")
    private BigDecimal inQuantity;

    @Schema(description = "免费入库数量")
    @NotNull(message = "免费入库数量不能为空")
    private BigDecimal freeInQuantity;

    @Schema(description = "仓库主键")
    @NotBlank(message = "仓库主键不能为空")
    private String warehouseId;

    @Schema(description = "库区主键")
    @NotBlank(message = "库区主键不能为空")
    private String areaId;

    @Schema(description = "库位主键")
    @NotBlank(message = "库位主键不能为空")
    private String locationId;

    @Schema(description = "入库状态")
    @NotBlank(message = "入库状态不能为空")
    private Integer inStatus;

    @Schema(description = "入库时间")
    @NotNull(message = "入库时间不能为空")
    private LocalDateTime inTime;

    @Schema(description = "入库人")
    @NotBlank(message = "入库人不能为空")
    private String inUserName;

    @Schema(description = "入库人id")
    @NotBlank(message = "入库人id不能为空")
    private String inUserId;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remarks;

    @Schema(description = "检验按钮状态(1:可用 0:不可用)")
    @NotBlank(message = "检验按钮状态(1:可用 0:不可用)不能为空")
    private Integer btnsStatus;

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

    @Schema(description = "发货单id")
    private String shippingOrderId;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

}

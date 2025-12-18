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
 * 退货任务明细(退货单)VO
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新退货任务明细(退货单)VO")
public class ReturnTaskDetailsReceiptPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "退货任务明细id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "退货明细单号")
    private String returnDetailNumber;

    @Schema(description = "退货数量")
    private BigDecimal returnQuantity;

    @Schema(description = "退货是否完成(0:未完成,1:已完成)")
    private Integer returnDetailStatus;

    @Schema(description = "库存明细主键")
    private String stockDetailsReceiptId;

    @Schema(description = "发货明细id(物料二维码)")
    private String shippingOrderDetailsId;

    @Schema(description = "发货明细id(物料二维码)集合")
    private List<String> shippingOrderDetailsIdList;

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

    @Schema(description = "退货任务id")
    private String returnTaskReceiptId;
}

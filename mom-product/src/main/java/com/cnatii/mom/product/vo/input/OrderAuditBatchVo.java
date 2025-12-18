package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 订单批量审核VO
 * </p>
 *
 * @author csy
 * @since 2025-06-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "订单批量审核VO")
public class OrderAuditBatchVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "订单id列表")
    @NotEmpty(message = "请选择需要审核的销售订单")
    private List<String> idList;

    @Schema(description = "审核标识(true:审核|false:反审)")
    private Boolean auditFlag;


    @Schema(description = "合同交期")
    private LocalDate deliveryTime;
}

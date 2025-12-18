package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单详情表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "销售订单详情表VO")
@AllArgsConstructor
@NoArgsConstructor
public class OrderAuditHisGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "销售订单审核记录主键")
    private String id;

    @Schema(description = "销售订单主键")
    private String orderId;

    @Schema(description = "审核类型：1-审核 2-反审核")
    private Integer auditType;

    @Schema(description = "审核类型：1-审核 2-反审核")
    private String auditTypeName;

    @Schema(description = "审核时间")
    private LocalDateTime auditDate;

    @Schema(description = "审核人")
    private String createName;
}

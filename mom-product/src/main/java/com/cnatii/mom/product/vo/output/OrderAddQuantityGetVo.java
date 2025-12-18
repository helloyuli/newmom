package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 销售订单加数表VO
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "销售订单加数表VO")
public class OrderAddQuantityGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "销售订单加数表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "生产订单主键")
    private String productionOrderId;

    @Schema(description = "生产订单号")
    private String productionOrderNumber;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "开发款号")
    private String developmentStyleNo;

    @Schema(description = "货号(款号+色组)")
    private String articleNo;

    @Schema(description = "套装货号拼接(T1-1,T2-1)")
    private String articleNoSuitJoint;

    @Schema(description = "颜色")
    private String colour;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "数量")
    private Long number;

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

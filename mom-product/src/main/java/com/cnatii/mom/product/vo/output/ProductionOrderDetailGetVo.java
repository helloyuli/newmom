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
 * 生产订单详情表VO
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "生产订单详情表VO")
public class ProductionOrderDetailGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "生产订单号")
    private String productionNumber;

    @Schema(description = "生产订单主键")
    private String productionOrderId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "货号(款号+色组)")
    private String articleNo;

    @Schema(description = "预订单数量")
    private Integer preOrderQuantity;

    @Schema(description = "初订单数量")
    private Integer firstOrderQuantity;

    @Schema(description = "最终订单数量")
    private Integer finalOrderQuantity;

    @Schema(description = "正式订单数量")
    private Integer confirmOrderQuantity;

    @Schema(description = "创建人主键")
    private String creator;

    @Schema(description = "创建人姓名")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人主键")
    private String updater;

    @Schema(description = "修改人姓名")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "可生产数量")
    private Integer allowProductionQuantity;

    @Schema(description = "已生产数量")
    private Integer alreadyProductionQuantity;

    @Schema(description = "加数")
    private Integer addQuantity;

    @Schema(description = "备料数")
    private Integer prepareMaterialCount;
}

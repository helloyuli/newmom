package com.cnatii.mom.product.vo.output;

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
 * 销售订单变更记录VO
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "销售订单变更记录VO")
public class SalesOrderHisGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "销售订单主键")
    private String salesOrderId;

    @Schema(description = "变更类型")
    private Integer changeType;

    @Schema(description = "变更时间")
    private String changeDate;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "货号(款号+色组)")
    private String articeleNo;

    @Schema(description = "国家名称")
    private String countryName;

    @Schema(description = "交货日期")
    private String deliveryDate;

    @Schema(description = "单价")
    private BigDecimal price;

    @Schema(description = "尺码明细")
    private String sizeDetail;

    @Schema(description = "总数量")
    private Integer sumQuantity;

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

    @Schema(description = "更改类型名称")
    private String changeTypeName;
}

package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 生产订单变更记录VO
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
@Schema(description = "新增生产订单变更记录VO")
public class ProductionOrderHisPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "生产订单主键")
    @NotBlank(message = "生产订单主键不能为空")
    private String productionOrdderId;

    @Schema(description = "变更类型")
    @NotNull(message = "变更类型不能为空")
    private Integer changeType;

    @Schema(description = "变更时间")
    @NotBlank(message = "变更时间不能为空")
    private String changeDate;

    @Schema(description = "最后订单批次")
    @NotBlank(message = "最后订单批次不能为空")
    private String lastOrderBatch;

    @Schema(description = "最后订单批次名称")
    @NotBlank(message = "最后订单批次名称不能为空")
    private String lastOrderBatchName;

    @Schema(description = "款式编码")
    @NotBlank(message = "款式编码不能为空")
    private String modelCode;

    @Schema(description = "货号(款号+色组)")
    @NotBlank(message = "货号(款号+色组)不能为空")
    private String articleNo;

    @Schema(description = "国家名称")
    @NotBlank(message = "国家名称不能为空")
    private String countryName;

    @Schema(description = "交货日期")
    @NotBlank(message = "交货日期不能为空")
    private String deliveryDate;

    @Schema(description = "尺码明细")
    @NotBlank(message = "尺码明细不能为空")
    private String sizeDetail;

    @Schema(description = "总数量")
    @NotNull(message = "总数量不能为空")
    private Integer sumQuantity;

}

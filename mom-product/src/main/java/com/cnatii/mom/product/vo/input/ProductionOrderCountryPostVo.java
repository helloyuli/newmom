package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 生产订单关联国家VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增生产订单关联国家VO")
public class ProductionOrderCountryPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "生产订单主键")
    private String productionOrderId;

    @Schema(description = "生产订单号")
    @NotBlank(message = "生产订单号不能为空")
    private String productionNumber;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式编码")
    @NotBlank(message = "款式编码不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "套装标识")
    @NotBlank(message = "套装标识不能为空")
    private String suit;

    @Schema(description = "国家代码")
    @NotBlank(message = "国家代码不能为空")
    private String countryCode;

    @Schema(description = "国家名称")
    @NotBlank(message = "国家名称不能为空")
    private String countryName;

    @Schema(description = "需求合同交期")
    @NotNull(message = "需求合同交期不能为空")
    private LocalDate deliveryTime;

    @Schema(description = "订单唯一性标识(production_number,model_code,article_no,suit,delivery_time,country_code)")
    private String orderUnique;

    @Schema(description = "sap订单号")
    @NotBlank(message = "sap订单号不能为空")
    private String sapNo;

    @Schema(description = "同步状态(0未同步|1已同步)")
    @NotNull(message = "同步状态(0未同步|1已同步)不能为空")
    private Boolean syncStatus;

}

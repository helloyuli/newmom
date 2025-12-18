package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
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
 * 生产制单详情表VO
 * </p>
 *
 * @author zyj
 * @since 2025-12-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增生产制单详情表VO")
public class MakingOrderDetailsPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "生产订单主键")
    @NotBlank(message = "生产订单主键不能为空")
    private String productionOrderId;

    @Schema(description = "生产制单主键")
    @NotBlank(message = "生产制单主键不能为空")
    private String makingOrderId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String colour;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "数量")
    @NotNull(message = "数量不能为空")
    private Long number;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;

}

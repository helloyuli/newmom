package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 同安-品牌订单标准比例表VO
 * </p>
 *
 * @author csy
 * @since 2025-04-03
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "同安-更新品牌订单标准比例表VO")
public class TaBrandStandardRatioPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "订单系数表主键")
    @NotBlank(message = "订单系数主键不能为空")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "品牌id")
    @NotNull(message = "品牌不能为空")
    private String brandId;

    @Schema(description = "工段id")
    @NotNull(message = "工段不能为空")
    private String workshopId;

    @Schema(description = "数量起(>=)")
    @NotNull(message = "数量起不能为空")
    private BigDecimal minOrderNum;

    @Schema(description = "数量止(<)")
    @NotNull(message = "数量止不能为空")
    private BigDecimal maxOrderNum;

    @Schema(description = "订单系数")
    @NotNull(message = "订单系数不能为空")
    private BigDecimal standardRatio;

    @Schema(description = "品牌大类")
    private String brandCategories;

    @Schema(description = "订单类别")
    private String orderCategory;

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
}

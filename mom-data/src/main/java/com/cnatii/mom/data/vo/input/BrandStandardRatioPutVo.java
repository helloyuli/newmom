package com.cnatii.mom.data.vo.input;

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

/**
 * <p>
 * 品牌订单标准比例表VO
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新品牌订单标准比例表VO")
public class BrandStandardRatioPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "标准比例表主键")
    @NotBlank(message = "标准比例表主键不能为空")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "品牌id")
    private String brandId;

    @Schema(description = "品牌大类")
    private String brandCategories;

    @Schema(description = "订单数大于等于")
    private BigDecimal minOrderNum;

    @Schema(description = "订单数小于")
    private BigDecimal maxOrderNum;

    @Schema(description = "标准比例值")
    private BigDecimal standardRatio;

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

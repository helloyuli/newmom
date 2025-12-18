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
 * 待排产订单池订单明细表VO
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增待排产订单池订单明细表VO")
public class WaitOrderPoolItemPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式code")
    @NotBlank(message = "款式code不能为空")
    private String modelCode;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    @NotBlank(message = "品类-name不能为空")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    @NotBlank(message = "基础数据品牌-主键不能为空")
    private String brandId;

    @Schema(description = "品牌-name")
    @NotBlank(message = "品牌-name不能为空")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    @NotBlank(message = "季度-字典表详情-name不能为空")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    @NotBlank(message = "季度-字典表详情-code不能为空")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    @NotBlank(message = "阶段-字典表详情-name不能为空")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    @NotBlank(message = "阶段-字典表详情-code不能为空")
    private String stageDictionaryDetailCode;

    @Schema(description = "SAH")
    @NotNull(message = "SAH不能为空")
    private BigDecimal sah;

    @Schema(description = "订单总数")
    @NotNull(message = "订单总数不能为空")
    private Integer totalOrderNum;

    @Schema(description = "销售订单id")
    @NotBlank(message = "销售订单id不能为空")
    private String orderId;

    @Schema(description = "待排产订单池主表合并id")
    @NotBlank(message = "待排产订单池主表合并id不能为空")
    private String waitOrderPoolId;

    /**
     * 待排产订单池主表合并id
     */
    private String waitOrderPoolMergeId;

    @Schema(description = "合同交期")
    @NotNull(message = "合同交期不能为空")
    private LocalDate contractDeliveryTime;

    @Schema(description = "订单交期")
    @NotNull(message = "订单交期不能为空")
    private LocalDate orderDeliveryTime;

    @Schema(description = "面料交期")
    @NotNull(message = "面料交期不能为空")
    private LocalDate fabricDeliveryTime;

    @Schema(description = "辅料交期")
    @NotNull(message = "辅料交期不能为空")
    private LocalDate materialDeliveryTime;

    @Schema(description = "订单数量")
    @NotNull(message = "订单数量不能为空")
    private Integer orderNum;

    @Schema(description = "预下单已排(开始)数量")
    @NotNull(message = "预下单已排(开始)数量不能为空")
    private Integer startOrderNum;

    @Schema(description = "预排产数量")
    @NotNull(message = "预排产数量不能为空")
    private Integer budgetOrderNum;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}

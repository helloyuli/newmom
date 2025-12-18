package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
@Schema(description = "更新待排产订单池订单明细表VO")
public class WaitOrderPoolItemPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "待排产订单池主表id")
//    @NotBlank(message = "待排产订单池主表id不能为空")
    private String id;



    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "SAH")
    private BigDecimal sah;

    @Schema(description = "订单总数")
    private Integer totalOrderNum;

    @Schema(description = "销售订单id")
    private String orderId;

    @Schema(description = "待排产订单池主表合并id")
    private String waitOrderPoolId;

    /**
     * 待排产订单池主表合并id
     */
    private String waitOrderPoolMergeId;

    @Schema(description = "合同交期")
    private LocalDate contractDeliveryTime;

    @Schema(description = "订单交期")
    private LocalDate orderDeliveryTime;

    @Schema(description = "面料交期")
    private LocalDate fabricDeliveryTime;

    @Schema(description = "辅料交期")
    private LocalDate materialDeliveryTime;

    @Schema(description = "订单数量")
    private Integer orderNum;

    @Schema(description = "预下单已排(开始)数量")
    private Integer startOrderNum;

    @Schema(description = "预排产数量")
    private Integer budgetOrderNum;

    /**
     * 勾选状态 0-否  1-是
     */
    @Schema(description = "勾选状态")
    private Boolean selectStatus;


    /**
     * 隐藏使用 0-否  1-是
     */
    @Schema(description = "隐藏使用")
    private Boolean hideUsedStatus;
}

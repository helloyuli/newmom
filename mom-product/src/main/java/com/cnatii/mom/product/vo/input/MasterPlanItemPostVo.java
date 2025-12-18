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
 * 主计划表订单明细表VO
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增主计划表订单明细表VO")
public class MasterPlanItemPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "车缝班组主键(产线主键)")
    @NotBlank(message = "车缝班组主键(产线主键)不能为空")
    private String hangerLineId;

    @Schema(description = "车缝班组code")
    @NotBlank(message = "车缝班组code不能为空")
    private String hangerLineCode;

    @Schema(description = "车缝班组name")
    @NotBlank(message = "车缝班组name不能为空")
    private String hangerLineName;

    @Schema(description = "待排产订单池主表合并id")
    @NotBlank(message = "待排产订单池主表合并id不能为空")
    private String waitOrderPoolId;

    @Schema(description = "主计划id")
    private String masterPlanId;

    @Schema(description = "主计划明细id")
    private String masterPlanItemId;

    @Schema(description = "销售订单id")
    private String orderId;


    @Schema(description = "计划状态(1-计划中 2-执行中  4-完成)")
    private Integer planStatus;

    @Schema(description = "分配数量")
    @NotBlank(message = "分配数量不能为空")
    private Integer allocationNum;

    @Schema(description = "预留产量比例")
    @NotNull(message = "预留产量比例不能为空")
    private BigDecimal reserveRatio;

    @Schema(description = "调整后计划目标产量")
    @NotNull(message = "调整后计划目标产量不能为空")
    private Integer afterPlanTargetNum;

    @Schema(description = "十小时计划效率")
    @NotNull(message = "十小时计划效率不能为空")
    private BigDecimal efficiency;

    @Schema(description = "计划上线日期")
//    @NotNull(message = "计划上线日期日期不能为空")
    private LocalDate planLaunchDate;


    @Schema(description = "SAH")
    private BigDecimal sah;

    @Schema(description = "产线班组人数")
    private Integer peopleNumber;
}

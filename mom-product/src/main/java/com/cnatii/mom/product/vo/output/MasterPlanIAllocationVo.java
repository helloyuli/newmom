package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 主计划表订单明细返回展示Vo
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MasterPlanIAllocationVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主计划表订单明细主键id
     */
    @Schema(description = "主计划表订单明细主键id")
    private String MasterPlanItemId;


    //前端唯一映射关系字段
    private String key;


    /**
     * 车缝班组主键(产线主键)
     */
    @Schema(description = "车缝班组主键(产线主键)")
    private String hangerLineId;


    /**
     * 车缝班组code
     */
    @Schema(description = "车缝班组code")
    private String hangerLineCode;

    /**
     * 车缝班组name
     */
    @Schema(description = "车缝班组name")
    private String hangerLineName;


    /**
     * 待排产订单池主表合并id
     */
    @Schema(description = "待排产订单池主表合并id")
    private String waitOrderPoolId;
    /**
     * 待排产订单池主表明细id
     */
    @Schema(description = "待排产订单池主表明细id")
    private String waitOrderPoolItemId;

    /**
     * 主计划id
     */
    @Schema(description = "主计划id")
    private String masterPlanId;

    /**
     * 销售订单id
     */
    @Schema(description = "销售订单id")
    private String orderId;



    /**
     * 完成订单数量
     */
    @Schema(description = "完成订单数量")
    private Integer completeOrderNum;



    /**
     * 预下单已排(开始)数量
     */
    @Schema(description = "预下单已排(开始)数量")
    private Integer startOrderNum;

    /**
     * 预排产总数量
     */
    @Schema(description = "预排产总数量")
    private Integer budgetOrderNum;
    /**
     * 订单交期
     */
    @Schema(description = "订单交期")
    private LocalDate orderDeliveryTime;

    /**
     * 订单数量
     */
    @Schema(description = "订单数量")
    private Integer orderNum;


    /**
     * 订单总数
     */
    @Schema(description = "订单总数")
    private Integer totalOrderNum;


    /**
     * SAH
     */
    @Schema(description = "SAH")
    private BigDecimal sah;



    /**
     * 分配数量
     */
    @Schema(description = "分配数量")
    private Integer allocationNum;

    /**
     * 预留产量比例
     */
    @Schema(description = "预留产量比例")
    private BigDecimal reserveRatio;

    /**
     * 原计划目标产量
     */
    @Schema(description = "原计划目标产量")
    private Integer beforePlanTargetNum;

    /**
     * 调整后计划目标产量
     */
    @Schema(description = "调整后计划目标产量")
    private Integer afterPlanTargetNum;

    /**
     * 十小时计划效率
     */
    @Schema(description = "十小时计划效率")
    private BigDecimal efficiency;

    /**
     * 计划生产天数
     */
    @Schema(description = "计划生产天数")
    private BigDecimal productDay;

    /**
     * 计划上线日期
     */
    @Schema(description = "计划上线日期")
    private LocalDate planLaunchDate;

    /**
     * 计划下线日期
     */
    @Schema(description = "计划下线日期")
    private LocalDate planOfflineDate;


    /**
     * 产线班组人数
     */
    @Schema(description = "产线班组人数")
    private Integer peopleNumber;

    private transient Object hangerLineName_cellConfig;
    private transient Object sah_cellConfig;
    private transient Object totalOrderNum_cellConfig;
    private transient Object allocationNum_cellConfig;
    private transient Object reserveRatio_cellConfig;
    private transient Object beforePlanTargetNum_cellConfig;
    private transient Object afterPlanTargetNum_cellConfig;
    private transient Object efficiency_cellConfig;
    private transient Object productDay_cellConfig;
    private transient Object planLaunchDate_cellConfig;
    private transient Object planOfflineDate_cellConfig;

    /**
     * 按钮合并
     */
    private transient Object btn_cellConfig;

    private transient Object peopleNumber_cellConfig;


}

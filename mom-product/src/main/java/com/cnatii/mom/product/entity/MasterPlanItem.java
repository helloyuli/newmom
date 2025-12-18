package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 主计划表订单明细表
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MasterPlanItem extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主计划表订单明细主键id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 车缝班组主键(产线主键)
     */
    private String hangerLineId;

    /**
     * 车缝班组code
     */
    private String hangerLineCode;

    /**
     * 车缝班组name
     */
    private String hangerLineName;



    /**
     * 待排产订单池主表合并id
     */
    private String waitOrderPoolId;
    /**
     * 待排产订单池主表明细id
     */
    private String waitOrderPoolItemId;

    /**
     * 主计划id
     */
    private String masterPlanId;

    /**
     * 销售订单id
     */
    private String orderId;



    /**
     * 计划状态(1-计划中 2-执行中  4-完成)
     */
    private Integer planStatus;

    /**
     * 订单总数
     */
    private Integer totalOrderNum;
    /**
     * 完成订单数量
     */
    private Integer completeOrderNum;

    /**
     * 订单数量
     */
    private Integer orderNum;

    /**
     * 预下单已排(开始)数量
     */
    private Integer startOrderNum;

    /**
     * 预排产总数量
     */
    private Integer budgetOrderNum;
    /**
     * 订单交期
     */
    private LocalDate orderDeliveryTime;



    /**
     * 使用状态 0-使用中  1-停用
     */
    private Integer useState;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


}

package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 主计划表订单明细表DTO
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
public class MasterPlanItemViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主计划表订单明细主键id
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 完成订单数量
     */
    private Integer completeOrderNum;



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
     * 订单数量
     */
    private Integer orderNum;

    /**
     * 使用状态 0-使用中  1-停用
     */
    private Integer useState;


    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}

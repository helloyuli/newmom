package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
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
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 产前会议记录-生产信息
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PreMeetingProductionData extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 产前会议主键
     */
    private String prePlanMeetingId;


    /**
     * 订单数量
     */
    private Integer orderQuantity;


    /**
     * 计划生产组别
     */
    private String plannedProductionDept;


    /**
     * 计划生产周期
     */
    private String plannedProductionCycle;


    /**
     * 计划外发工序
     */
    private String plannedOutsourcingProcess;


    /**
     * 计划外发工厂
     */
    private String plannedOutsourcingFactory;


    /**
     * 合同交期
     */
    private LocalDate contractDeliveryDate;


    /**
     * 计划开裁日期
     */
    private LocalDate plannedCuttingDate;


    /**
     * 大货头批/TOP版
     */
    private String bulkFirstBatchTopVersion;


}

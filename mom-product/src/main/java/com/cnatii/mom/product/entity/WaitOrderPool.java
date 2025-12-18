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
 * 待排产订单池主表
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class WaitOrderPool extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 待排产订单池主表id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 上下装-字典表详情-code
     */
    private String udClothingDictionaryDetailCode;

    /**
     * 上下装-字典表详情-name
     */
    private String udClothingDictionaryDetailName;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;

    /**
     * 针梭织-字典表详情-name
     */
    private String knitWovenDictionaryDetailName;

    /**
     * SAH
     */
    private BigDecimal sah;

    /**
     * 订单总数
     */
    private Integer totalOrderNum;

    /**
     * 生产排产状态
     */
    private Integer produceStatus;

    /**
     * 绑定状态 1-未绑定  2-已绑定  3-绑定其他
     */
    private Integer bindStatus;

    /**
     * 合并其他待排订单主id(1,2,3)
     */
    private String waitOrderPoolIdJoint;

    /**
     * 绑定的订单
     */
    private String bindWaitOrderPoolId;

    /**
     * 阶段汇总(大货/预下单/补单)
     */
    private String stageDictionaryDetailNameJoint;

    /**
     * 特殊工艺
     */
    private String specialCraftsmanship;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 最晚订单交期
     */
    private LocalDate lastOrderDeliveryTime;


    /**
     * 最早订单交期
     */
    private LocalDate firstOrderDeliveryTime;
}

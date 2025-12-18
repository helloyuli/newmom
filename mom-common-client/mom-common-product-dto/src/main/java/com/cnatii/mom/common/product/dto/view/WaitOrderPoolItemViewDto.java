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
 * 待排产订单池订单明细表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class WaitOrderPoolItemViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 待排产订单池主表id
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * SAH
     */
    private BigDecimal sah;

    /**
     * 订单总数
     */
    private Integer totalOrderNum;

    /**
     * 销售订单id
     */
    private String orderId;

    /**
     * 待排产订单池主表合并id
     */
    private String waitOrderPoolId;

    /**
     * 待排产订单池主表合并id
     */
    private String waitOrderPoolMergeId;

    /**
     * 合同交期
     */
    private LocalDate contractDeliveryTime;

    /**
     * 订单交期
     */
    private LocalDate orderDeliveryTime;

    /**
     * 面料交期
     */
    private LocalDate fabricDeliveryTime;

    /**
     * 辅料交期
     */
    private LocalDate materialDeliveryTime;

    /**
     * 订单数量
     */
    private Integer orderNum;

    /**
     * 预下单已排(开始)数量
     */
    private Integer startOrderNum;

    /**
     * 预排产数量
     */
    private Integer budgetOrderNum;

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

    /**
     * 生产排查状态
     */
    private Integer produceStatus;


    /**
     * 勾选状态 0-否  1-是
     */
    private Boolean selectStatus;
    /**
     * 拆合交期禁用
     */
    private transient Object selectStatus_cellConfig;


    /**
     * 隐藏使用 0-否  1-是
     */
    private Boolean hideUsedStatus;
}

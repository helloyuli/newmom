package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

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
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 转款计划表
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
public class TransferPlan extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 待排产订单池主表id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 主计划id
     */
    private String masterPlanId;

    /**
     * 待排产订单池主表合并id
     */
    private String waitOrderPoolId;

    /**
     * 班组产线主键
     */
    private String lineId;

    /**
     * 班组产线code
     */
    private String lineCode;

    /**
     * 班组产线name
     */
    private String lineName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code(新款)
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
     * 下线旧款主键
     */
    private String oldModelId;

    /**
     * 下线旧款code
     */
    private String oldModelCode;

    /**
     * 订单总数
     */
    private Integer orderNum;

    /**
     * 分配数量
     */
    private Integer allocationNum;

    /**
     * 新款上线/老款下线(时间节点)
     */
    private LocalDate handoverTime;

    /**
     * 培训时间
     */
    private LocalDate trainTime;

    /**
     * 销售订单id
     */
    private String orderId;

    /**
     * 待排产订单池主表绑定id
     */
    private String waitOrderPoolBindId;

    /**
     * 合同交期
     */
    private LocalDate contractDeliveryTime;

    /**
     * 面料交期
     */
    private LocalDate fabricProcureDeliveryTime;

    /**
     * 辅料交期
     */
    private LocalDate materialProcureDeliveryTime;

    /**
     * 裁片配套日期
     */
    private LocalDate cropMatingTime;

    /**
     * 裁剪配齐日期
     */
    private LocalDate cropCompleteTime;

    /**
     * 产前样/报补裁日期
     */
    private LocalDate produceBeforeSupplementTime;

    /**
     * 上线状态 0-待上线 1-已上线
     */
    private Boolean startLineStatus;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


}

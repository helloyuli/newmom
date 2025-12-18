package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 主计划表
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MasterPlan extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主计划表主键id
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
     * 计划状态(1-计划中 2-执行中  4-完成)
     */
    private Integer planStatus;

    /**
     * 订单总数
     */
    private Integer totalOrderNum;

    /**
     * 总完成订单数量
     */
    private Integer totalCompleteOrderNum;

    /**
     * 预下单已排(开始)数量
     */
    private Integer totalStartOrderNum;

    /**
     * 预排产总数量
     */
    private Integer totalBudgetOrderNum;

    /**
     * 分配数量
     */
    private Integer allocationNum;


    /**
     * 预留产量比例
     */
    private BigDecimal reserveRatio;

    /**
     * 原计划目标产量
     */
    private Integer beforePlanTargetNum;

    /**
     * 调整后计划目标产量
     */
    private Integer afterPlanTargetNum;

    /**
     * 十小时计划效率
     */
    private BigDecimal efficiency;

    /**
     * 计划生产天数
     */
    private BigDecimal productDay;

    /**
     * 计划上线日期
     */
    private LocalDate planLaunchDate;

    /**
     * 计划下线日期
     */
    private LocalDate planOfflineDate;

    /**
     * 使用状态 0-使用中  1-停用 (预下单 生产计划需要停用)
     */
    private Integer useState;

    /**
     * 锁定状态 0-未锁定  1-锁定中
     */
    private Integer lockState;

    /**
     * 最晚订单交期
     */
    private LocalDate lastOrderDeliveryTime;

    /**
     * 产线班组人数
     */
    private Integer peopleNumber;

    /**
     * 组合查询数据
     */
    private String selectParam;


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
     * 排序编号
     */
    private Integer sortNum;



    /**
     * 实际产量(上一天)
     */
    private Integer actualTargetNum;

    /**
     * 剩余产量
     */
    private Integer remainingNum;


    /**
     * 剩余天数
     */
    private Integer remainingDays ;



    /**
     * 实际生产天数(实际台产)
     */
    private BigDecimal actualDay;

    /**
     * 计划效率
     */
    private BigDecimal planeEfficiency;

    /**
     * 调整后效率
     */
    private BigDecimal adjustEfficiency;


    /**
     * 完成订单数量
     */
    private Integer completeOrderNum;
}

package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 主计划表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MasterPlanQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主计划表主键id
     */
    private String id;
    private String neId;

    /**
     * 主计划表主键id列表
     */
    private List<String> idList;


    /**
     * 车缝班组主键(产线主键)
     */
    private String hangerLineId;
    /**
     * 产线主键列表
     */
    private List<String> hangerLineIdList;

    /**
     * 车缝班组code
     */
    private String hangerLineCode;
    /**
     * 精准匹配
     */
    private String eqHangerLineCode;

    /**
     * 车缝班组name
     */
    private String hangerLineName;

    /**
     * 待排产订单池主表合并id
     */
    private String waitOrderPoolId;
    /**
     * 精准匹配
     */
    private String eqWaitOrderPoolId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键集合
     */
    private List<String> modelIdList;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式code
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;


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
     * 计划状态(1-计划中 2-执行中  4-完成)
     */
    private Integer planStatus;
    private Integer nePlanStatus;

    /**
     * 订单总数
     */
    private Integer totalOrderNum;

    /**
     * 完成订单数量
     */
    private Integer completeOrderNum;

    /**
     * 预下单已排(开始)数量
     */
    @QueryWrapperConfig(ignore = true)
    private Integer startOrderNum;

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
     * 组合查询数据
     */
    private String selectParam;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 计划进行状态 1-进行中  2-已完成
     */
    @QueryWrapperConfig(ignore = true)
    private Integer planHaveStatus;

    /**
     * 使用状态 0-使用中  1-停用
     */
    private Integer useState;

    /**
     * 锁定状态 0-未锁定  1-锁定中
     */
    private Integer lockState;
    @QueryWrapperConfig(field = "last_order_delivery_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDate leLastOrderDeliveryTime;
    @QueryWrapperConfig(ignore = true)
    private LocalDate lastOrderDeliveryTime;

}

package com.cnatii.mom.common.product.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
public class MasterPlanAddDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 完成订单数量
     */
    private Integer totalCompleteOrderNum;

    /**
     * 预下单已排(开始)数量
     */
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
     * 计划生产天数(计划台产)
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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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
     * 产线班组人数
     */
    private Integer peopleNumber;

    /**
     * 特殊工艺
     */
    private String specialCraftsmanship;


    /**
     * 排序编号
     */
    private Integer sortNum;

    /**
     * 主键列表
     * */
    private List<String> idList;

    /**
     * 使用状态 0-使用中  1-停用 (预下单 生产计划需要停用)
     */
    private Integer useState;

    /**
     * 锁定状态 0-未锁定  1-锁定中
     */
    private Integer lockState;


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

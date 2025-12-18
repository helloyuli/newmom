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
import java.util.HashMap;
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
public class MasterPlanViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主计划表主键id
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
    private transient Object hangerLineName_cellConfig;
    private transient Object rowSelection_cellConfig;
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
    private String planStatusName;

    /**
     * 订单总数
     */
    private Integer totalOrderNum;

    /**
     * 完成订单数量
     */
    private Integer completeOrderNum;

    /**
     * 昨日完成情况
     * */
    private Integer yesterdayOrderNum;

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
     * 剩余数量
     * */
    private Integer remainingOrderNum;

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
     * 使用状态 0-使用中  1-停用
     */
    private Integer useState;

    /**
     * 锁定状态 0-未锁定  1-锁定中
     */
    private Integer lockState;

    /**
     * 特殊工艺
     */
    private String specialCraftsmanship;


    /**
     * 最晚订单交期
     */
    private LocalDate lastOrderDeliveryTime;

    /**
     * 订单交期列表
     */
    private List<LocalDate> orderDeliveryTimeList;
    private transient Object lastOrderDeliveryTime_toolTipList;


    /**
     * 按钮合并
     */
    private transient Object btn_cellConfig;

    /**
     * 前端按钮显示状态
     */
    private Integer btnsStatus;

    /**
     * 产线班组人数
     */
    private Integer peopleNumber;
    private transient Object peopleNumber_cellConfig;


    /**
     * 排序编号
     */
    private Integer sortNum;

    /**
     * 行级颜色
     * */
    private Integer rowColorType;



    /**
     * 计划提醒状态
     */
    private Object itemRemindMap ;

    /**
     * 计划提醒设置字段
     */
    private String itemRemindName;
    private Boolean itemRemindName_btn;
    private String itemRemindName_color;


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
     * 实际天数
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
     * 总完成订单数量
     */
    private Integer totalCompleteOrderNum;
}

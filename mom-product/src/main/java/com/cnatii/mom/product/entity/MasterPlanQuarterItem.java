package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 主计划-季度计划明细
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MasterPlanQuarterItem extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主计划表主键id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 生产订单号
     */
    private String productionNumber;


    /**
     * 季度计划ID
     */
    private String masterPlanQuarterId;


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
     * 班组主键
     */
    private String teamId;


    /**
     * 班组名称
     */
    private String teamName;
    
    /**
     * 班组人数
     */
    private Integer teamPeopleNum;

    /**
     * 班组分配数量
     */
    private Integer teamAllocationNum;


    /**
     * 计划上线日期
     */
    private LocalDate planLaunchDate;


    /**
     * 实际上线日期
     */
    private LocalDate actualLaunchDate;


    /**
     * 目标日产量
     */
    private Integer dailyTargetOutput;


    /**
     * 生产周期/天
     */
    private Integer productionCycle;


    /**
     * 计划（理论）下线日期
     */
    private LocalDate planOfflineDate;


}

package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 主计划-日计划
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MasterPlanDaily extends TenantEntity implements Serializable {

    @Serial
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
     * 月度计划ID
     */
    private String masterPlanMonthlyId;


    /**
     * 月度计划项ID
     */
    private String masterPlanMonthlyItemId;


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
     * 计划日期
     */
    private LocalDate planDate;


    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String colour;


    /**
     * 国家代码
     */
    private String countryCode;


    /**
     * 国家名称
     */
    private String countryName;


    /**
     * 需求合同交期
     */
    private LocalDate deliveryTime;


    /**
     * 计划上线日期
     */
    private LocalDate planLaunchDate;

    /**
     * 计划下线日期
     */
    private LocalDate planOfflineDate;


    /**
     * 计划日产量
     */
    private Integer planDailyOutput;


    /**
     * 实际日产量
     */
    private Integer actualDailyOutput;


    /**
     * 尺码明细JSON格式
     */
    private String measuresDetail;


}

package com.cnatii.mom.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 主计划-日计划DTO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MasterPlanDailyQueryDto extends CommonQueryDto implements Serializable {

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

    /**
     * 主计划表主键id列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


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
     * 月度计划项ID列表
     */
    private List<String> masterPlanMonthlyItemIdList;

    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 款式code模糊匹配
     */
    private String likeModelCode;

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
     * 计划日期
     */
    private LocalDate startPlanDate;

    /**
     * 计划日期
     */
    private LocalDate endPlanDate;

    /**
     * 计划日期
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate startPlanLaunchDate;

    /**
     * 计划日期
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDate endPlanLaunchDate;
    
    /**
     * 计划状态(1-待排产 2-排产中 3-已排产)
     */
    private Integer planStatus;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;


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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}

package com.cnatii.mom.common.pdm.dto.query;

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
 * 排产计划明细表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SchedulingPlanItemQueryDto extends CommonQueryDto implements Serializable {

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
     * 排产计划明细主键
     */
    private String id;

    /**
     * 排产计划明细主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 排产计划主键
     */
    private String schedulingPlanId;

    /**
     * 排产计划主键列表
     */
    private List<String> schedulingPlanIdList;


    /**
     * 打样任务主键
     */
    private String samplingTaskId;

    /**
     * 打样任务主键列表
     */
    private List<String> samplingTaskIdList;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式主键集合
     */
    private List<String> modelIdList;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 基础数据品牌-主键列表
     */
    private List<String> brandIdList;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code列表
     */
    private List<String> quarterDictionaryDetailCodeList;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code列表
     */
    private List<String> stageDictionaryDetailCodeList;


    /**
     * 班组主键
     */
    private String workTeamId;


    /**
     * sku数
     */
    private Integer skuNum;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 计划目标产量
     */
    private BigDecimal planTargetNum;

    /**
     * 计划天数
     */
    private Integer planDays;

    /**
     * 计划上线日期
     */
    private LocalDate planLaunchDate;

    /**
     * 计划下线日期
     */
    private LocalDate planOfflineDate;

    /**
     * 实际上线日期
     */
    private LocalDate realityLaunchDate;

    /**
     * 实际下线日期
     */
    private LocalDate realityOfflineDate;

    /**
     * 上线班组名称
     */
    private String launchWorkTeamName;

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
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 计划上线时间起
     */
    private LocalDate startPlanLaunchDate;

    /**
     * 计划上线时间止
     */
    private LocalDate endPlanLaunchDate;

}

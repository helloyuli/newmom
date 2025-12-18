package com.cnatii.mom.common.pdm.dto.view;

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
 * 款式打样任务缝制分配DTO
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskAllocationViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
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
     * 款式编号
     */
    private String modelCode;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 班组主键
     */
    private String workTeamId;

    /**
     * 班组名称
     */
    private String workTeamName;

    /**
     * 人均日产量
     */
    private BigDecimal dailyProduction;

    /**
     * 分配数量
     */
    private Integer allocationQuantity;

    /**
     * 计划日产量
     */
    private BigDecimal planDailyProduction;

    /**
     * 计划天数
     */
    private Integer planDays;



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
     * 人员主键
     */
    private String personId;
    /**
     * 人员名称
     */
    private String personName;

    /**
     * 流程编码
     */
    private String processCode;
    /**
     * 流程名称
     */
    private String processName;

    /**
     * 缝制阶段标识(0-待排产，1-待生产，2-生产中，3-已完成)
     */
    private String sewingStageFlag;


    /**
     * 复版次数
     */
    private Integer reprintTimes;

    /**
     *  打样任务状态
     */
    private Byte samplingStatus;

    /**
     * 品牌主键
     */
    private String brandId;

    /**
     * 季度
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段
     */
    private String stageDictionaryDetailCode;

    /**
     * 样衣数量
     */
    private Integer sampleQuantity;


    /**
     * 颜色组主键
     */
    private String colorGroupId;

    /**
     * 色组颜色
     */
    private String colorName;

    /**
     * 报工完成日期
     */
    private LocalDate reportCompleteDate;

    /**
     * 货号
     */
    private String articleNo;
}

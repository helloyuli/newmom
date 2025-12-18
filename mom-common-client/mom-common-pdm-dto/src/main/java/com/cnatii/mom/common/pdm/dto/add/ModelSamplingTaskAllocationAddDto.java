package com.cnatii.mom.common.pdm.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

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
public class ModelSamplingTaskAllocationAddDto implements Serializable {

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
     * 班组主键
     */
    private List<String> workTeamIdList;

    /**
     * 人员主键
     */
    private String personId;
    /**
     * 人员名称
     */
    private String personName;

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


}

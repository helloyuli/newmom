package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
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
public class ModelSamplingTaskAllocationQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式主键列表
     */
    private List<String> modelIdList;


    /**
     * 款式编号
     */
    private String modelCode;


    /**
     * 打样任务id
     */
    private String sampleingTaskId;
    /**
     * 打样任务id列表
     */
    private List<String> sampleingTaskIdList;


    /**
     * 班组主键
     */
    private String workTeamId;
    /**
     * 班组主键列表
     */
    private List<String> workTeamIdList;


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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 人员主键
     */
    private String personId;

    /**
     * 缝制班组设置
     */
    private List<String> personIdList;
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
     * 季度
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * 季度列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> quarterDictionaryDetailCodeList;

    /**
     * 阶段
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;

    /**
     * 阶段列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> stageDictionaryDetailCodeList;

    /**
     * 品牌主键
     */
    @QueryWrapperConfig(ignore = true)
    private String brandId;

    /**
     * 品牌主键列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> brandIdList;

    /**
     * 日期查询列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<LocalDateTime> dateList;

    /**
     * 生产状态
     */
    @QueryWrapperConfig(ignore = true)
    private String samplingStatus;

    /**
     * 品名列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> styleClassifyNameList;

    /**
     * 色组
     */
    @QueryWrapperConfig(ignore = true)
    private String colorName;
}

package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 排产计划主表DTO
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
public class SchedulingPlanQueryDto extends CommonQueryDto implements Serializable {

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
     * 排产计划主键
     */
    private String id;

    /**
     * 排产计划主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 班组主键
     */
    private String workTeamId;


    /**
     * 班组code
     */
    private String workTeamCode;

    /**
     * 班组主键列表
     */
    private List<String> workTeamIdList;

    /**
     * 班组name
     */
    private String workTeamName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 打样任务主键
     */
    private String samplingTaskId;

    /**
     * 计划创建(更新)时间
     */
    private LocalDate plantRefreshTime;

    /**
     * 已排计划开始日期
     */
    private LocalDate plantStartTime;

    /**
     * 已排计划截止日期
     */
    private LocalDate plantEndTime;

    /**
     * 是否最新(0-否 1-是  默认0)
     */
    private Boolean lastStatus;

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
     * 计划上线日期查询范围
     */
    private List<LocalDate> planLaunchDateList;

    /**
     * 季度
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段
     */
    private String stageDictionaryDetailCode;

    /**
     * 品牌
     */
    private String brandId;

    /**
     * 品牌主键列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> brandIdList;

    /**
     * 季度列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> quarterDictionaryDetailCodeList;

    /**
     * 阶段列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> stageDictionaryDetailCodeList;

    /**
     * 样衣交期
     */
    private List<LocalDate> deliveryDateList;


}

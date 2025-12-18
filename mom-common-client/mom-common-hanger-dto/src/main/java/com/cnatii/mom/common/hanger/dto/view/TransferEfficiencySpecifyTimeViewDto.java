package com.cnatii.mom.common.hanger.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 转款效率指定时间表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class TransferEfficiencySpecifyTimeViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 转款效率指定时间主表id
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 时间类型(0:选择时间范围 1:单选天)
     */
    private Integer timeType;

    /**
     * 单选天集合(例：1,2,3,4,5)
     */
    private String recordDays;

    /**
     * 时间范围天开始
     */
    private Integer startDay;

    /**
     * 时间范围天结束
     */
    private Integer endDay;

    /**
     * 上班工时(0:不展示 1:展示)
     */
    private Boolean workingHoursShow;

    /**
     * 产出工时(0:不展示 1:展示)
     */
    private Boolean outputHoursShow;

    /**
     * 效率(0:不展示 1:展示)
     */
    private Boolean efficiencyShow;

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
     * 头部title
     */
    private String title;

    /**
     * 是否展示配置列表
     */
    private List<String> displayedList;

}

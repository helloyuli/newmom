package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 转款效率指定时间表
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class TransferEfficiencySpecifyTime extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 转款效率指定时间主表id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
}

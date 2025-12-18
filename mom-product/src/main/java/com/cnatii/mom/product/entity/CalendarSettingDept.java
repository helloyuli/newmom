package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * <p>
 * 班组部门-日历设置表
 * </p>
 *
 * @author hcy
 * @since 2024-01-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class CalendarSettingDept extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 日历设置主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 日历设置主键
     */
    private String dataCalendarSettingId;

    /**
     * 班组部门主键
     */
    private String accountDeptId;

    /**
     * 阳历日期
     */
    private LocalDate solarCalendarTime;

    /**
     * 工作上班状态(0-上班 1-假期  默认0)
     */
    private Boolean workStatus;
    /**
     * 上班开始时间
     */
    private LocalTime workStartTime;
    /**
     * 上班结束时间
     */
    private LocalTime workEndTime;
    /**
     * 工作时长
     */
    private Integer workTime;
}

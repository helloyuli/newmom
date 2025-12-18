package com.cnatii.mom.common.product.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * <p>
 * 班组部门-日历设置表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-01-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CalendarSettingDeptModifyDto implements Serializable {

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
     * 日历设置主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 上班开始时间
     */
    private LocalTime workStartTime;
    /**
     * 上班结束时间
     */
    private LocalTime workEndTime;
    /**
     * @Description: 工作时长
     * @Author: sxm
     * @Date: 2024/8/6 15:08
     */
    private Integer workTime;
}

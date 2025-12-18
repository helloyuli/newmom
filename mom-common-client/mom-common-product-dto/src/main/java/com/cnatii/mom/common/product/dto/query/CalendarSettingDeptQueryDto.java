package com.cnatii.mom.common.product.dto.query;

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
public class CalendarSettingDeptQueryDto extends CommonQueryDto implements Serializable {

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
     * 日历设置主键
     */
    private String id;

    /**
     * 日历设置主键列表
     */
    private List<String> idList;

    /**
     * 日历设置主键
     */
    private String dataCalendarSettingId;
    /**
     * 日历设置id列表
     */
    private List<String> dataCalendarSettingIdList;
    /**
     * 精准匹配
     */
    private String eqDataCalendarSettingId;

    /**
     * 班组部门主键
     */
    private String accountDeptId;
    /**
     * 班组部门主键列表
     */
    private List<String> accountDeptIdList;
    /**
     * 精准匹配
     */
    private String eqAccountDeptId;

    /**
     * 阳历日期
     */
    private LocalDate solarCalendarTime;

    /**
     * 开始查询 - 截止查询时间
     */
    private LocalDate startSolarCalendarTime;
    private LocalDate endSolarCalendarTime;


    /**
     * 工作上班状态(0-上班 1-假期  默认0)
     */
    private Boolean workStatus;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 阳历年份 数字 如 2024
     */
    @QueryWrapperConfig(ignore = true)
    private Integer yearNum;

    /**
     * 阳历月份 数字 如 1
     */
    @QueryWrapperConfig(ignore = true)
    private Integer monthNum;


    /**
     * 部门上班时间区间
     */
    @QueryWrapperConfig(ignore = true)
    private List<LocalDate> deptWorkDateInterval;
}

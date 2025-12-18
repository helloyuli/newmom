package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 开发日历
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class DevelopCalendar extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 开发日历主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 日历设置主键
     */
    private String dataCalendarSettingId;


    /**
     * 阳历日期
     */
    private LocalDate solarCalendarTime;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式code
     */
    private String modelCode;


}

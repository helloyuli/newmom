package com.cnatii.mom.common.report.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author sxm
 * @since 2024-04-19
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YearProductionModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 报表类型，详见reportType枚举
     */
    private Integer reportType;

    /**
     * 年份
     */
    private Integer year;

    /**
     * 月份
     */
    private Integer month;

    /**
     * 课室，详见classRoom枚举
     */
    private Integer classRoom;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

}

package com.cnatii.mom.common.report.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据DTO
 * </p>
 *
 * @author sxm
 * @since 2024-04-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class YearProductionDetailViewDto implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 主表id
     */
    private String reportYearProductionId;

    /**
     * 数据
     */
    private BigDecimal data;

    /**
     * 日期
     */
    private LocalDate day;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}

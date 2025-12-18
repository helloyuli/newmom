package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
public class YearProductionQueryDto extends CommonQueryDto implements Serializable {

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


    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}

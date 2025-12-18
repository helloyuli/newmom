package com.cnatii.mom.common.hanger.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂产线月计划产值表DTO
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class LineMonthlyProductionViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 产线id
     */
    private String lineId;


    /**
     * 产线名称
     */
    private String lineName;

    /**
     * 月产值(万元)
     */
    private BigDecimal monthlyProduction;

    /**
     * 年份
     */
    private Integer yearName;

    /**
     * 月份
     */
    private Integer monthName;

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
     * 部门班组id
     */
    private String deptId;


    /**
     * 部门班组名称
     */
    private String deptName;

    /**
     * 计划产量
     */
    private BigDecimal plannedProduction;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

}

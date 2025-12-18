package com.cnatii.mom.common.pdm.dto.view;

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
 * 开发订单货号表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelDevelopOrderGroupViewDto implements Serializable {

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
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 颜色组主键
     */
    private String colorGroupId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色名称
     */
    private String colorName;

    /**
     * 确认状态(0-待确定   1-已确定)
     */
    private Boolean confirmStatus;

    /**
     * 齐套状态(0-待齐套,1-已齐套)
     */
    private Boolean kittingStatus;

    /**
     * 备注
     */
    private String  memo;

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
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 系列名称
     */
    private String seriesName;

    /**
     * 产品线
     */
    private String productLine;

}

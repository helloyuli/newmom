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
 * 开发季度产能表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-10-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class QuarterlyCapacityViewDto implements Serializable {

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
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 款式大类-字典表详情-code
     */
    private String styleCategoryCode;

    /**
     * 款式大类-字典表详情-name
     */
    private String styleCategoryName;

    /**
     * 人均预估产能
     */
    private BigDecimal estimatedCapacity;

    /**
     * 备注
     */
    private String memo;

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

}

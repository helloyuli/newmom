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
 * 款式尺寸库-关联尺码DTO
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SizeGroupMeasureViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式尺码Id
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式尺寸库主键
     */
    private String sizeGroupId;

    /**
     * 尺码类型-字典表详情-name
     */
    private String sizeDetailName;

    /**
     * 尺码类型-字典表详情-code
     */
    private String sizeDetailCode;

    /**
     * 基础数据-尺码id
     */
    private String dataSizeId;

    /**
     * 基础数据-尺码name
     */
    private String dataSizeName;

    /**
     * 排序
     */
    private Integer sort;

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

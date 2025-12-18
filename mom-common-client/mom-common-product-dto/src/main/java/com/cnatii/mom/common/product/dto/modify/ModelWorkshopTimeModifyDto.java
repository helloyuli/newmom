package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 款式-加工方案-工段时间DTO
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelWorkshopTimeModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式加工方案关联时间主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式加工方案主键
     */
    private String workSchemeId;

    /**
     * 选择时间
     */
    private LocalDate selectTime;

    /**
     * 基础数据工段主键
     */
    private String dataWorkshopId;

    /**
     * 基础数据工段code
     */
    private String dataWorkshopCode;


    /**
     * 基础数据工段名称
     */
    private String dataWorkshopName;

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

}

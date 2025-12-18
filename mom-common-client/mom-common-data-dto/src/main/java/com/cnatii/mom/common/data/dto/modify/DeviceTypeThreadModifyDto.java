package com.cnatii.mom.common.data.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 设备类型线材配置表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-11-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DeviceTypeThreadModifyDto implements Serializable {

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
     * 主键ID
     */
    private String id;

    /**
     * 租户主键
     */
    private String tenantId;

    /**
     * 设备类型ID，关联data_device_type.id
     */
    private String deviceTypeId;

    /**
     * 线材类型（face:面线, bottom:底线, other:其他）
     */
    private String threadType;

    /**
     * 现有
     */
    private BigDecimal currentUsage;

    /**
     * 原有
     */
    private BigDecimal originalUsage;

    /**
     * 排序字段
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

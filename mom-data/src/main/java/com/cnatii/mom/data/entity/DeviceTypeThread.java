package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 设备类型线材配置表
 * </p>
 *
 * @author hucj
 * @since 2025-11-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class DeviceTypeThread extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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


}

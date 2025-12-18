package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 设备位置表
 * </p>
 *
 * @author csy
 * @since 2023-10-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class DevicePosition extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 设备位置主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 位置编号
     */
    private String posCode;

    /**
     * 位置名称
     */
    private String posName;

    /**
     * 所属区域code
     */
    private String posRegionCode;

    /**
     * 所属区域name
     */
    private String posRegion;

    /**
     * 位置负责人
     */
    private String posCurator;

    /**
     * 负责人电话
     */
    private String curatorPhone;

    /**
     * 启用状态(0:禁用|1:启用)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean posStatus;

    /**
     * 位置备注
     */
    private String remarks;
}

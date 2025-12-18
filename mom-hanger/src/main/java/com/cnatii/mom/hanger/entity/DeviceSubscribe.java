package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 设备订阅表
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class DeviceSubscribe extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 设备订阅表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 设备mac
     */
    private String deviceMac;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 订阅状态(0:否|1:是)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean subStatus;

    /**
     * 对应产线ID
     */
    private String lineId;

    /**
     * 对应站位ID
     */
    private String stationId;

    /**
     * 菜单目录ID
     */
    private String menuId;

    /**
     * 备注
     */
    private String remark;

}

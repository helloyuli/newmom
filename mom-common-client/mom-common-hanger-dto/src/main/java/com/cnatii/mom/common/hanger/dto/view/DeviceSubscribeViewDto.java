package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 设备订阅表DTO
 * </p>
 *
 * @author csy
 * @since 2023-12-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DeviceSubscribeViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 设备订阅表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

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

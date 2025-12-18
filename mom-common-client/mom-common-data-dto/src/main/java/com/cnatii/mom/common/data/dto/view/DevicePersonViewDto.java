package com.cnatii.mom.common.data.dto.view;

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
 * 设备操作员表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-05-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DevicePersonViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 设备操作员主键
     */
    private String id;

    /**
     * 租户主键
     */
    private String tenantId;

    /**
     * 设备id
     */
    private String deviceId;

    /**
     * 人员类型
     */
    private String personType;

    /**
     * 操作人id
     */
    private String userId;

    /**
     * 操作人name
     */
    private String userName;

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

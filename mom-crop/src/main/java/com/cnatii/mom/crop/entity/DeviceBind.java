package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 设备绑定明细表
 * </p>
 *
 * @author sxm
 * @since 2023-12-01
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class DeviceBind extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 设备绑定明细表
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 绑定类型1裁剪报；2平板拉布
     */
    private Integer bindType;

    /**
     * 用户主键
     */
    private String userId;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 设备主键
     */
    private String deviceId;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备编号
     */
    private String deviceCode;

    /**
     * 设备类型ID
     */
    private String deviceTypeId;

    /**
     * 设备类型ID
     */
    private String deviceTypeCode;

    /**
     * 完成状态
     */
    private Boolean state;

}

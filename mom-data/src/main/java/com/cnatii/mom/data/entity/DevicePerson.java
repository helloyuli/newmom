package com.cnatii.mom.data.entity;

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
 * 设备操作员表
 * </p>
 *
 * @author hcy
 * @since 2025-05-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class DevicePerson extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 设备操作员主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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


}

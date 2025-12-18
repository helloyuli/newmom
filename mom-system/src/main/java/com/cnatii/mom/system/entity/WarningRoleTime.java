package com.cnatii.mom.system.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * 消息预警规则时间表
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class WarningRoleTime extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 规则id
     */
    private String warningRoleId;


    /**
     * 规则代码
     */
    private String warningRoleCode;


    /**
     * 开始时间
     */
    private LocalTime startTime;


    /**
     * 结束时间
     */
    private LocalTime endTime;

    /**
     * 逻辑删除字段
     */
    @TableLogic
    private Boolean delFlag;
}

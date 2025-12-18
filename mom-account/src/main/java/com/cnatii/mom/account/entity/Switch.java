package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;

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
 * 功能开关表
 * </p>
 *
 * @author WangY
 * @since 2024-03-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Switch extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 开关表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 开关代码
     */
    private String switchCode;

    /**
     * 开关名称
     */
    private String switchName;

    /**
     * 开关状态
     */
    private Integer switchFlag;

}

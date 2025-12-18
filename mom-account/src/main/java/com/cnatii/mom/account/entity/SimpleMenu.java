package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;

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
 * 快捷菜单表
 * </p>
 *
 * @author WangY
 * @since 2024-09-09
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SimpleMenu extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 用户主键
     */
    private String userId;


    /**
     * 菜单主键
     */
    private String menuId;


    /**
     * 前端使用的菜单主键
     */
    private String targetId;


    /**
     * 菜单名称
     */
    private String title;

    @TableLogic
    private Boolean delFlag;

}

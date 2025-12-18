package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * 角色权限明细表
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class RoleDetail extends TenantEntity {

    /**
     * 角色权限明细序号
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 角色权限主键
     */
    private String roleId;

    /**
     * 菜单主键
     */
    private String menuId;

    /**
     * 动作主键
     */
    private String actionId;

    /**
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;

    /**
     * 客户端ID
     * */
    private String clientId;
}

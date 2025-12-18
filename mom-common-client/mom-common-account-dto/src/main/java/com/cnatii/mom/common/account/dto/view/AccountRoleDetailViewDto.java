package com.cnatii.mom.common.account.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 角色权限明细表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountRoleDetailViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 角色权限明细序号
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 创建人
     */
    private String creator;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;
    /**
     * 菜单层级结构
     */
    private String wholeCode;

    /**
     * 客户端ID
     * */
    private String clientId;
}

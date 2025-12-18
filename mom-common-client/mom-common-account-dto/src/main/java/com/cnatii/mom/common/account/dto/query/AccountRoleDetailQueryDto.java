package com.cnatii.mom.common.account.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class AccountRoleDetailQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 角色权限明细序号
     */
    private String id;

    /**
     * 角色权限明细序号列表
     */
    private List<String> idList;

    /**
     * 角色权限主键
     */
    private String roleId;
    /**
     * 精准匹配
     */
    private String eqRoleId;

    /**
     * 角色权限主键
     * */
    private List<String> roleIdList;

    /**
     * 菜单主键
     */
    private String menuId;
    /**
     * 精准匹配
     */
    private String eqMenuId;

    /**
     * 菜单主键列表
     * */
    private List<String> menuIdList;

    /**
     * 动作主键
     */
    private String actionId;
    /**
     * 精准匹配
     */
    private String eqActionId;


    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 客户端ID
     * */
    private String clientId;
}

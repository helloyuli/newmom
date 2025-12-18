package com.cnatii.mom.common.account.dto.view;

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
 * 角色权限表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountRoleViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 角色权限序号
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 角色权限名称
     */
    private String name;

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
     * 菜单主键列表
     * */
    private List<String> menuIdList;

    /**
     * 按钮主键列表
     * */
    private List<String> buttonIdList;

    /**
     * 显示列主键列表
     * */
    private List<String> columnIdList;

    /**
     * 权限失效时间
     * */
    private LocalDateTime roleExpireTime;

    /**
     * 权限下得用户列表
     * */
    private List<AccountUserViewDto> userList;
}

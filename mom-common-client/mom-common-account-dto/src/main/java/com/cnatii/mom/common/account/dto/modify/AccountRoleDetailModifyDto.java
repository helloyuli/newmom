package com.cnatii.mom.common.account.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * <p>
 * <p>
 * 角色权限明细表DTO
 *
 *
 * </p>
 *
 * @author liyang
 * @date 2024/07/03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountRoleDetailModifyDto implements Serializable {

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
     * 修改人
     */
    private String updater;
    private LocalDateTime createTime;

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
     * 菜单按钮列表
     * */
    private List<String> menuButtonList;

    /**
     * 菜单显示列列表
     * */
    private List<String> menuColumnList;


    /**
     * 客户端ID
     * */
    private String clientId;
}

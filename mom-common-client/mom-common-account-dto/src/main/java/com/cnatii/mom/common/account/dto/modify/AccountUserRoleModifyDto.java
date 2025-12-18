package com.cnatii.mom.common.account.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * <p>
 * <p>
 * 用户角色权限表DTO
 *
 *
 * </p>
 *
 * @author liyang
 * @date 2024/09/10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountUserRoleModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户角色权限表
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 用户主键
     */
    private String userId;

    /**
     * 权限主键
     */
    private String roleId;

    /**
     * 权限失效时间
     * */
    private LocalDateTime roleExpireTime;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}

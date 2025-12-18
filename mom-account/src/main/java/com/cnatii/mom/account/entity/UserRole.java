package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * <p>
 * 用户角色权限表
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class UserRole extends TenantEntity {

    /**
     * 用户角色权限表
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 删除标识
     */
    private Boolean delFlag;

}

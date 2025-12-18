package com.cnatii.mom.common.account.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 用户角色权限表DTO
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
public class AccountUserRoleQueryDto implements Serializable {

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
     * 用户角色权限表
     */
    private String id;

    /**
     * 用户角色权限表列表
     */
    private List<String> idList;

    /**
     * 用户主键
     */
    private String userId;
    /**
     * 精准匹配
     */
    private String eqUserId;

    /**
     * 用户主键列表
     */
    private List<String> userIdList;

    /**
     * 权限主键
     */
    private String roleId;
    /**
     * 权限主键列表
     */
    private List<String> roleIdList;


    /**
     * 校验权限失效时间
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDateTime checkRoleExpireTime;

    /**
     * 权限到期类型,(1-一个月,2-三个月,3-六个月,4-一年)
     */
    @QueryWrapperConfig(ignore = true)
    private Integer roleExpireType;

    /**
     * 权限到期固定区间查询
     */
    @QueryWrapperConfig(ignore = true)
    private LocalDateTime roleExpireTimeTo;

    /**
     * 权限名称列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> roleNameList;

}

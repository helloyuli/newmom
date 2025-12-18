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
public class AccountRoleQueryDto implements Serializable {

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
     * 角色权限序号
     */
    private String id;

    /**
     * 不等于的角色权限主键
     */
    private List<String> neIdList;

    /**
     * 角色权限序号列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 角色权限名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;
    /**
     * 名称列表
     */
    private List<String> nameList;

    /**
     * 菜单主键
     */
    @QueryWrapperConfig(ignore = true)
    private String menuId;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 修改时间起
     */
    private LocalDateTime startUpdateTime;

    /**
     * 修改时间止
     */
    private LocalDateTime endUpdateTime;

}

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
 * 菜单表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountMenuQueryDto implements Serializable {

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
     * 菜单主键
     */
    private String id;

    /**
     * 不等于的菜单主键
     * */
    private String neId;

    /**
     * 菜单主键列表
     */
    private List<String> idList;

    /**
     * 不等于的菜单主键
     */
    private List<String> neIdList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 上级菜单主键
     */
    private String parentId;
    /**
     * 精准匹配
     */
    private String eqParentId;

    /**
     * 上级菜单主键列表
     */
    private List<String> parentIdList;
    /**
     * 菜单类型
     */
    private Integer menuType;
    /**
     * 菜单类型
     */
    private List<Integer> menuTypeList;

    /**
     * 菜单名称
     */
    private String title;
    /**
     * 精准匹配
     */
    private String eqTitle;

    /**
     * 菜单层级代码
     */
    private String wholeCode;
    /**
     * 精准匹配
     */
    private String eqWholeCode;

    /**
     * 右模糊匹配层级代码
     * */
    @QueryWrapperConfig(ignore = true)
    private String rightLikeWholeCode;

    /**
     * 是否为隐藏菜单
     */
    private Boolean hidden;

    /**
     * 页面主键
     */
    private String pageId;
    /**
     * 精准匹配
     */
    private String eqPageId;

    /**
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 创建时间起
     */
    private LocalDateTime startUpdateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endUpdateTime;

    /**
     * 客户端ID
     */
    private String clientId;

    /**
     * 菜单使用的组件
     */
    private String component;

    /**
     * 前端使用的菜单主键
     */
    private String targetId;

    /**
     * 是否为子菜单
     */
    private Boolean sonPageFlag;

    /**
     * 用户主键
     */
    @QueryWrapperConfig(ignore = true)
    private String accountId;

    /**
     * 最小权限功能上线状态(0-未上线,1-已上线)
     */
    private Integer minRoleUploadFlag;}

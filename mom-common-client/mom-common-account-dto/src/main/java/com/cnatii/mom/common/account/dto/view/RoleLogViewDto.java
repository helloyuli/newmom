package com.cnatii.mom.common.account.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 角色调整记录表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-03-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RoleLogViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 权限详情显示列主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 权限主键
     */
    private String roleId;

    /**
     * 操作类型
     */
    private Integer operatorType;

    /**
     * 操作类型名称
     * */
    private String operatorTypeName;

    /**
     * 变更内容
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}

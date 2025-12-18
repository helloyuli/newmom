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
 * 菜单显示列表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MenuColumnViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 菜单显示列表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 菜单表主键
     */
    private String menuId;

    /**
     * 显示列名称
     */
    private String columnName;

    /**
     * 显示列代码
     */
    private String columnCode;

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

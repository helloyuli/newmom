package com.cnatii.mom.common.system.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 用户使用汇总
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class UserUsedMenuViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;
    /**
     * 菜单主键
     */
    private String menuCode;
    /**
     * 菜单主键
     */
    private String menuName;
    /**
     * 菜单主键
     */
    private Integer menuType;
    /**
     * 功能路径
     */
    private String functionPath;
    /**
     * 功能名称
     */
    private String functionName;
    /**
     * 数量
     */
    private int quantity;
}

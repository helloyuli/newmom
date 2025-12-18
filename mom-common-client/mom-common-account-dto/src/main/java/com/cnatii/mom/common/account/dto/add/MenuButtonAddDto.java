package com.cnatii.mom.common.account.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 菜单按钮表DTO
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
public class MenuButtonAddDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 菜单表主键
     */
    private String menuId;

    /**
     * 前端使用的菜单主键（用于跨租户关联Menu表）
     */
    private String targetId;

    /**
     * 客户端ID（用于跨租户关联Menu表）
     */
    private String clientId;

    /**
     * 公共按钮代码
     */
    private String buttonCode;

    /**
     * 公共按钮名称
     */
    private String buttonName;

    /**
     * 公共按钮类型(1-页面按钮,2-行内按钮)
     */
    private Integer buttonType;
    /**
     * 备注
     */
    private String remark;

}

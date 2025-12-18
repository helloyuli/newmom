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
 *
 *
 * <p>
 *
 *
 * <p>
 * <p>
 * <p>
 * 菜单按钮表DTO
 *
 *
 *
 *
 * </p>
 *
 * @author WangY
 * @date 2024/07/03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MenuButtonViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 菜单按钮表主键
     */
    private String id;

    /**
     * 前端使用的菜单主键（用于跨租户关联Menu表）
     */
    private String targetId;

    /**
     * 客户端ID（用于跨租户关联Menu表）
     */
    private String clientId;

    /**
     * 公共按钮主键
     */
    private String commonButtonId;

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
     * 公共按钮类型中文
     * */
    private String buttonTypeName;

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

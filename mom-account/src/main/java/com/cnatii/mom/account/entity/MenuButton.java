package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 菜单按钮表（已去除租户隔离，跨租户共享配置）
 * </p>
 * <p>
 * 注意：此表已去除租户隔离，所有租户共享菜单按钮配置
 * 关联Menu表：通过 targetId + clientId 组合关联（Menu表的跨租户唯一标识）
 * 唯一性约束：targetId + clientId + buttonCode 组合唯一
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MenuButton extends BaseEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜单按钮表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 前端使用的菜单主键（用于跨租户关联Menu表）
     */
    private String targetId;

    /**
     * 客户端ID（用于跨租户关联Menu表）
     */
    private String clientId;

//    /**
//     * 公共按钮主键(弃用)
//     */
//    private String commonButtonId;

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
     * 删除标识(1-已删除,0-未删除)
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;


    /**
     * 备注
     */
    private String remark;
}

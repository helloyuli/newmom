package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 菜单按钮接口表（已去除租户隔离，跨租户共享配置）
 * </p>
 * <p>
 * 注意：此表已去除租户隔离，所有租户共享菜单按钮接口配置
 * 关联Menu表：通过 targetId + clientId 组合关联（Menu表的跨租户唯一标识）
 * 唯一性约束：menuButtonId + interfacePath 组合唯一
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
public class MenuButtonInterface extends BaseEntity implements Serializable {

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

    /**
     * 菜单按钮表主键
     */
    private String menuButtonId;

    /**
     * 接口名称
     */
    private String interfaceName;

    /**
     * 接口地址
     */
    private String interfacePath;

}

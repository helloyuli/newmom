package com.cnatii.mom.system.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.core.domain.BaseEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 功能菜单映射
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName("system_function_menu_map")
public class SystemFunctionMenuMap extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 功能ID
     */
    private String functionId;


    /**
     * 功能代码
     */
    private String functionPath;


    /**
     * 菜单主键
     */
    private String menuCode;


    /**
     * 菜单名称
     */
    private String menuName;

    /**
     * 是否统计次数
     */
    private Boolean statisticsEnabled;
}

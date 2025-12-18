package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * 菜单表
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Menu extends TenantEntity {

    /**
     * 菜单主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 上级菜单主键
     */
    private String parentId;

    /**
     * 菜单名称
     */
    private String title;

    /**
     * 菜单层级代码
     */
    private String wholeCode;

    /**
     * 菜单图标路径
     */
    private String icon;

    /**
     * 是否为隐藏菜单
     */
    private Boolean hidden;

    /**
     * 页面主键
     */
    private String pageId;

    /**
     * 排序
     */
    private Integer sort;


    @TableLogic
    @TableField(value = "del_flag")
    private Boolean delFlag;


    /**
     * 客户端ID
     * */
    private String clientId;

    /**
     * 菜单使用的组件
     * */
    private String component;

    /**
     * 前端使用的菜单主键
     * */
    private String targetId;

    /**
     * 是否为子菜单
     * */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean sonPageFlag;

    /**
     * 功能是否上线
     * */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean openFlag;

    /**
     * 移动端跳转外链
     * */
    private String configUrl;

    /**
     * 最小权限功能上线状态(0-未上线,1-已上线)
     * */
    private Integer minRoleUploadFlag;
    /**
     * 菜单类型(10-功能,11-报表，20-配置)
     * */
    private Integer menuType;

    /**
     * 编码规则(0：仅手动生成编码 1:单据自动编号)
     */
    private Integer codingRule;

    /**
     * 备注
     */
    private String remark;
}

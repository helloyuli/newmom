package com.cnatii.mom.account.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 菜单按钮导入实体对象
 *
 * @author WangY
 * @date 2024/05/07
 */
@Data
public class EasyPoiMenuButtonVo {

    /**
     * 前端使用的菜单主键（用于跨租户关联Menu表）
     */
    @Excel(name = "菜单主键")
    private String targetId;

    /**
     * 客户端ID（用于跨租户关联Menu表）
     */
    @Excel(name = "客户端ID")
    private String clientId;

    /**
     * 按钮代码
     */
    @Excel(name = "按钮代码")
    private String buttonCode;

    /**
     * 公共按钮名称
     */

    @Excel(name = "按钮名称")
    @NotBlank(message = "菜单按钮名称不能为空")
    private String buttonName;

    /**
     * 公共按钮类型(1-页面按钮,2-行内按钮)
     */
    @Excel(name = "按钮类型")
    private Integer buttonType;
    /**
     * 备注
     */
    @Excel(name = "备注")
    private String remark;
    /**
     * 初始化角色按钮权限
     */
    @Excel(name = "初始化角色按钮权限")
    private Boolean initRoleButten;
}

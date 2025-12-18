package com.cnatii.mom.account.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 用户导出的对象
 *
 * @author WangY
 * @date 2024/03/28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "导入菜单接口按钮")
public class ImportMEnuAndButtonVo {
    @Excel(name = "客户端ID")
    private String clientId;

    @Excel(name = "客户端名称")
    private String clientName;

    @Excel(name = "菜单名称")
    private String title;

    @Excel(name = "上级菜单名称")
    private String parentTitle;

    @Excel(name = "上级前端使用的菜单主键")
    private String parentTargetId;

    @Excel(name = "前端使用的菜单主键")
    private String targetId;

    /**
     * 菜单主键id
     */
    private String menuId;

    @Excel(name = "是否为子菜单")
    private Boolean sonPageFlag;

    @Excel(name = "公共按钮代码")
    private String buttonCode;

    @Excel(name = "公共按钮名称")
    private String buttonName;
    /**
     * 公共按钮类型(1-页面按钮,2-行内按钮)
     */
    @Excel(name = "公共按钮类型")
    private Integer buttonType;

    @Excel(name = "关联接口")
    private String interfacePath;

    @Excel(name = "接口名称")
    private String interfaceName;
}

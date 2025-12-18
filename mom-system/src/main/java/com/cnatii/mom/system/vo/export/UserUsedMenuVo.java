package com.cnatii.mom.system.vo.export;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 用户菜单使用
 *
 * @author WangY
 * @date 2024/11/07
 */
@ExcelIgnoreUnannotated
@Data
public class UserUsedMenuVo {

    /**
     * 菜单主键
     */
    @ExcelProperty(value = "菜单主键")
    @Excel(name = "菜单主键")
    private String menuCode;
    /**
     * 菜单名称
     */
    @ExcelProperty(value = "菜单名称")
    @Excel(name = "菜单名称")
    private String menuName;
    /**
     * 菜单类型
     */
    @ExcelProperty(value = "菜单类型")
    @Excel(name = "菜单类型")
    private String menuTypeName;
    /**
     * 使用次数
     */
    @ExcelProperty(value = "使用次数")
    @Excel(name = "使用次数")
    private int quantity;
    /**
     * 关联功能数量
     */
    @ExcelProperty(value = "关联功能数量")
    @Excel(name = "关联功能数量")
    private long functionQuantity;
}

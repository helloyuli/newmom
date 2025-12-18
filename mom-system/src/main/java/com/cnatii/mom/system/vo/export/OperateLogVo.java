package com.cnatii.mom.system.vo.export;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户操作日志
 *
 * @author zhuangwj
 * @date 2025/04/08
 */
@ExcelIgnoreUnannotated
@Data
@Builder
public class OperateLogVo {

    /**
     * 用户工号
     */
    @ExcelProperty(value = "用户工号")
    @Excel(name = "用户工号")
    private String workNo;
    /**
     * 用户姓名
     */
    @ExcelProperty(value = "用户姓名")
    @Excel(name = "用户姓名")
    private String userName;
    /**
     * 菜单名称
     */
    @ExcelProperty(value = "菜单名称")
    @Excel(name = "菜单名称")
    private String menuName;
    /**
     * 功能名称
     */
    @ExcelProperty(value = "功能名称")
    @Excel(name = "功能名称")
    private String functionName;
    /**
     * 功能路径
     */
    @ExcelProperty(value = "功能路径")
    @Excel(name = "功能路径")
    private String functionPath;
    /**
     * 操作时间
     */
    @ExcelProperty(value = "操作时间")
    @Excel(name = "操作时间")
    private LocalDateTime operTime;
}

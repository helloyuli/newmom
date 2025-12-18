package com.cnatii.mom.system.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

/**
 * 系统清单功能导入对象
 *
 * @author WangY
 * @date 2024/12/23
 */
@Data
public class EasyPoiSystemFunctionVo {


    /**
     * 功能代码
     */
    @Excel(name = "功能代码")
    private String functionPath;


    /**
     * 功能名称
     */
    @Excel(name = "功能名称")
    private String functionName;

    /**
     * 菜单主键
     */
    @Excel(name = "菜单主键")
    private String menuCode;
    /**
     * 是否统计次数
     */
    @Excel(name = "是否统计次数")
    private Boolean statisticsEnabled;

}

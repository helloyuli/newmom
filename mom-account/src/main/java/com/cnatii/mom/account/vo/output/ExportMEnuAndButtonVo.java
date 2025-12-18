package com.cnatii.mom.account.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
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
@Schema(description = "导出菜单按钮")
public class ExportMEnuAndButtonVo {
    @ExcelProperty(value = "客户端ID", order = 1)
    private String clientId;

    @ExcelProperty(value = "客户端名称", order = 1)
    private String clientName;

    @ExcelProperty(value = "菜单名称", order = 2)
    private String title;

    @ExcelProperty(value = "上级菜单名称", order = 3)
    private String parentTitle;

    @ExcelProperty(value = "上级前端使用的菜单主键", order = 4)
    private String parentTargetId;

    @ExcelProperty(value = "前端使用的菜单主键", order = 4)
    private String targetId;

//    @ExcelProperty(value = "是否为子菜单", order = 5)
//    private Boolean sonPageFlag;

    @ExcelProperty(value = "公共按钮代码", order = 6)
    private String buttonCode;

    @ExcelProperty(value = "公共按钮名称", order = 7)
    private String buttonName;

    @ExcelProperty(value = "关联接口", order = 8)
    private String interfacePath;

    @ExcelProperty(value = "接口名称", order = 9)
    private String interfaceName;
}

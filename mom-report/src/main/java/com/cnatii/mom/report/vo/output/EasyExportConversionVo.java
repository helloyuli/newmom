package com.cnatii.mom.report.vo.output;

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
@Schema(description = "导入菜单接口按钮")
public class EasyExportConversionVo {
    @ExcelProperty(value = "查询接口", order = 1)
    private String queryInterface;

    @ExcelProperty(value = "注解接口", order = 2)
    private String interfaceRole;

    @ExcelProperty(value = "原数据", order = 3)
    private String functionPath;

    @ExcelProperty(value = "function_name", order = 4)
    private String function_name;

    @ExcelProperty(value = "菜单编码", order = 4)
    private String menu_code;

    @ExcelProperty(value = "菜单名称", order = 4)
    private String menu_name;

    @ExcelProperty(value = "module_type", order = 5)
    private String module_type;
}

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
public class EasyImportConversionVo {
    @Excel(name = "查询接口")
    private String queryInterface;

    @Excel(name = "注解接口")
    private String interfaceRole;

    @Excel(name = "原数据")
    private String functionPath;

    @Excel(name = "function_name")
    private String function_name;

    @Excel(name = "module_type")
    private String module_type;
}

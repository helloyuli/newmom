package com.cnatii.mom.account.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户导出的对象
 *
 * @author WangY
 * @date 2024/03/28
 */
@Data
@ExcelIgnoreUnannotated
@NoArgsConstructor
@AllArgsConstructor
public class ExportUserVo {

    @ExcelProperty(value = "姓名", order = 1)
    private String name;

    @ExcelProperty(value = "工号", order = 2)
    private String workNo;

    @ExcelProperty(value = "部门名称", order = 3)
    private String departmentName;

    @ExcelProperty(value = "角色明细", order = 4)
    private String roleStr;
}

package com.cnatii.mom.account.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 公共按钮导入实体类
 *
 * @author WangY
 * @date 2024/05/07
 */
@Data
public class EasyPoiCommonButtonVo {

    /**
     * 公共按钮代码
     */
    @Excel(name = "公共按钮代码")
    @NotBlank(message = "公共按钮代码不能为空")
    private String commonButtonCode;

    /**
     * 公共按钮名称
     */
    @Excel(name = "公共按钮名称")
    @NotBlank(message = "公共按钮名称不能为空")
    private String commonButtonName;

    /**
     * 公共按钮类型(1-页面按钮,2-行内按钮)
     */
    @Excel(name = "公共按钮类型(行内按钮,页面按钮)", replace = {"页面按钮_1","行内按钮_2"})
    @NotNull(message = "公共按钮类型不能为空")
    private Integer commonButtonType;

}

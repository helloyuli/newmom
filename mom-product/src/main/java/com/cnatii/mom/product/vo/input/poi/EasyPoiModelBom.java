package com.cnatii.mom.product.vo.input.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


/**
 * 款式BOM批量导入对象
 *
 * @author hcy
 * @date 2023/09/20
 */
@Data
public class EasyPoiModelBom {

    @Excel(name = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;


}

package com.cnatii.mom.product.vo.input.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


/**
 * 款式部位批量导入对象
 *
 * @author leon
 * @date 2023/09/20
 */
@Data
public class EasyPoiModelPart {

    @Excel(name = "\"描述\"")
    private String describe;

    @Excel(name = "\"类别\"")
    private String category;


    @Excel(name = "\"套装标识\"")
    private String suit;
}

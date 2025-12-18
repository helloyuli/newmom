package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

/**
 * 款式部位批量导入对象
 *
 * @author WangY
 * @date 2023/11/09
 */
@Data
public class EasyPoiModelPartConver {


    @Excel(name = "描述")
    private String describe;

    @Excel(name = "类别")
    private String category;

    @Excel(name = "套装标识")
    private String suit;
}

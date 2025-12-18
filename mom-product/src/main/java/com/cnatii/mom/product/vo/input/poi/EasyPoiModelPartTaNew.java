package com.cnatii.mom.product.vo.input.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;


/**
 * 款式部位批量导入对象
 *
 * @author leon
 * @date 2023/09/20
 */
@Data
public class EasyPoiModelPartTaNew {

    @Excel(name = "布种名称")
    private String partCode;

    @Excel(name = "套装标识")
    private String suit;

    @Excel(name = "货号")
    private String articleNo;

    @Excel(name = "裁片名称")
    private String partName;

    @Excel(name = "裁片数量")
    private Integer splitQuantity;


    @Excel(name = "加工工艺")
    private String dictionaryDetailName;

    @Excel(name = "工艺供应商")
    private String customerName;
}

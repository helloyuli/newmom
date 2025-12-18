package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 裁片明细导入
 */
@Data
public class EasyPoiPartItemExportVo {



    @Excel(name = "片名")
    private String partName;



    @Excel(name = "布料")
    private String partCode;


    @Excel(name = "片数")
    private String number;

}

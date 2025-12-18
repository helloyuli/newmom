package com.cnatii.mom.product.vo.input.poi;


import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;


/**
 * 款式批量导入对象
 *
 * @author leon
 * @date 2023/09/20
 */
@Data
public class EasyPoiRelationModelVo {

    @Excel(name = "外单款号")
    private String modelCode;

    @Excel(name = "大货款号")
    private String bulkModelCode;
}

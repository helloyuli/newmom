package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 主计划导入修改SAH
 */
@Data
public class EasyPoiMasterPlanExportVo {


    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "品名")
    private String styleClassifyName;


    @Excel(name = "车缝SAH")
    private String sah;


}

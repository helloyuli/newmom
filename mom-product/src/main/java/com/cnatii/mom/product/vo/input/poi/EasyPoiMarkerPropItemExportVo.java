package com.cnatii.mom.product.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 唛架导入
 */
@Data
public class EasyPoiMarkerPropItemExportVo {

    /**
     * 床次
     */
    @Excel(name = "床ID")
    private Integer bedCode;

//    @Excel(name = "序号")
//    private Integer sortNum;

    /**
     * 尺码
     */
    @Excel(name = "号型名")
    private String measures;

    /**
     * 马克配比
     */
    @Excel(name = "倍数")
    private String sizeMaker;

    /**
     * 马克配比解析
     */
    private Integer markerPropNum;
}

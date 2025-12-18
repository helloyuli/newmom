package com.cnatii.mom.pdm.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 样衣库位表导出对象
 *
 * @author WangY
 * @date 2024/11/18
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiSampleClothingLocalVo {

    @ExcelProperty(value = "仓库名称")
    private String warehouseName;

    @ExcelProperty(value = "库区名称")
    private String areaName;

    @ExcelProperty(value = "库位名称")
    private String localName;

    @ExcelProperty(value = "样衣编号")
    private String sampleNo;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "品牌")
    private String brandName;

    @ExcelProperty(value = "季度")
    private String quarterDictionaryDetailName;

    @ExcelProperty(value = "阶段")
    private String stageDictionaryDetailName;

    @ExcelProperty(value = "样衣状态")
    private String statusName;

    @ExcelProperty(value = "颜色")
    private String colorName;

    @ExcelProperty(value = "尺寸")
    private String measure;
}

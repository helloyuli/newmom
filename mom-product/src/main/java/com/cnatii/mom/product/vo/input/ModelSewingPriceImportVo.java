package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
@Data
@ExcelIgnoreUnannotated
@Schema(description = "导入车缝单价VO")
public class ModelSewingPriceImportVo {
    @Excel(name = "款号")
    private String modelCode;

    @Excel(name = "品牌")
    private String brandName;

    @Excel(name = "季度")
    private String quarterDictionaryDetailName;

    @Excel(name = "阶段")
    private String stageDictionaryDetailName;

    @Excel(name = "车缝单价")
    private BigDecimal sewingUnitPrice;
}

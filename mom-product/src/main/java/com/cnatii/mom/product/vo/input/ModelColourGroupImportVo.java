package com.cnatii.mom.product.vo.input;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式基础信息-关联色域VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
public class ModelColourGroupImportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name =  "款号")
    private String modelCode;

    @Excel(name =  "货号")
    private String colourArticleNo;

    @Excel(name =  "季度")
    private String quarterDictionaryDetailName;

    @Excel(name =  "品牌")
    private String brandName;

    @Excel(name =  "阶段")
    private String stageDictionaryDetailName;

    @Excel(name =  "fob价格")
    private BigDecimal fobPrice;
}

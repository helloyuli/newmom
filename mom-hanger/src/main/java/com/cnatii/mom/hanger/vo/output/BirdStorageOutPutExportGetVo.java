package com.cnatii.mom.hanger.vo.output;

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
import java.time.LocalDateTime;

/**
 * <p>
 * 出入库统计导出VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "出入库统计导出VO")
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
@ColumnWidth(20)
public class BirdStorageOutPutExportGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "款号")
    private String style;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "颜色")
    private String color;

    @ExcelProperty(value = "尺码")
    private String measures;

    @ExcelProperty(value = "库存数量")
    private Integer inventory;

    @ExcelProperty(value = "入库数量")
    private Integer putInventory;

    @ExcelProperty(value = "出库数量")
    private Integer outInventory;


}

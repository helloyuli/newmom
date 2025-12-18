package com.cnatii.mom.product.vo.output;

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
 *  配送表 导出 VO
 * </p>
 *
 * @author lfh
 * @since 2025/6/20
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
public class InstructFormCropSortGetExportVo implements Serializable {

    @ExcelProperty(value = "计划配送时间")
    private String plantTime;

    @ExcelProperty(value = "科室")
    private String department;

    @ExcelProperty(value = "组别")
    private String hangerLineName;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "套装标识")
    private String suit;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "顺序号")
    private String serialNumber;

    @ExcelProperty(value = "尺码")
    private String measures;

    @ExcelProperty(value = "裁剪主身数")
    private String cropMainNumber;

    @ExcelProperty(value = "裁剪配套数")
    private String cropNumber;

    @ExcelProperty(value = "印绣花")
    private String yxhNumber;

    @ExcelProperty(value = "编号报工数")
    private String bhReport;

    @ExcelProperty(value = "裁剪车间验片")
    private String ypReport;

    @ExcelProperty(value = "烫画")
    private String thNumber;

    @ExcelProperty(value = "模板")
    private String mbNumber;

    @ExcelProperty(value = "充绒")
    private String crNumber;

    @ExcelProperty(value = "入库数")
    private String storedCutPieces;

    @ExcelProperty(value = "车间数")
    private String dispatchedVehicles;

    @ExcelProperty(value = "模板配送时间")
    private String templateDeliveryTime;

    @ExcelProperty(value = "车间配送时间")
    private String receiveDate;

    @ExcelProperty(value = "印绣花回复")
    private String yxhReply;

    @ExcelProperty(value = "未配送原因")
    private String memo;

    @ExcelProperty(value = "线外工序")
    private String outProcess;
}

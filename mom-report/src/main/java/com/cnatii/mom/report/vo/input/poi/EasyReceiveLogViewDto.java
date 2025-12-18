package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.cnatii.mom.common.core.validate.ExcelValid;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 领裁日志
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@ExcelIgnoreUnannotated
@ColumnWidth(200)
public class EasyReceiveLogViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 货号
     */
    @Excel(name = "货号")
    @ExcelProperty(value = "货号", order = 1)
    @ExcelValid(message = "货号不能有空数据！")
    private String articleNo;
    /**
     * 日期
     */
    @Excel(name = "日期")
    @ExcelProperty(value = "日期", order = 2)
    @ExcelValid(message = "日期不能有空数据！")
    private LocalDate receiveDate;

    /**
     * 产线ID
     */
    private String lineId;

    /**
     * 产线编号
     */
    private String lineCode;

    /**
     * 产线名称
     */
    @ExcelProperty(value = "调整后组别", order = 3)
    @Excel(name = "调整后组别")
    @ExcelValid(message = "调整后组别不能有空数据！")
    private String lineName;

    /**
     * 颜色
     */
    @Excel(name = "颜色")
    @ExcelProperty(value = "颜色", order = 4)
    private String color;
    /**
     * 尺码
     */
    @Excel(name = "尺码")
    @ExcelProperty(value = "尺码", order = 5)
    private String size;
    /**
     * 顺序号
     */
    @Excel(name = "顺序")
    @ExcelValid(message = "顺序不能有空数据！")
    @ExcelProperty(value = "顺序", order = 6)
    private String serialNumber;

    /**
     * 实际配套数
     */
    @Excel(name = "实际配套数")
    @ExcelValid(message = "实际配套数不能有空数据！")
    @ExcelProperty(value = "实际配套数", order = 7)
    private Integer num;
}

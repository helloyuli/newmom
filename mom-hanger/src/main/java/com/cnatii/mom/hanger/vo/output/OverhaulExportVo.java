package com.cnatii.mom.hanger.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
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
 * 吊挂检修表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Data
@ExcelIgnoreUnannotated
@Builder
public class OverhaulExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "衣架编号")
    private String carrierCode;

    @ExcelProperty(value = "检修类型")
    private String overhaulTypeName;

    @Schema(description = "检修完成状态")
    private String finishStatusName;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "尺码")
    private String measures;

    @ExcelProperty(value = "颜色")
    private String color;

    @Schema(description = "产线名称")
    private String lineName;

    @ExcelProperty(value = "产线类型")
    private String lineTypeName;

    @Schema(description = "检修站位名称")
    private String stationName;

    @ExcelProperty(value = "创建人名称")
    private String createName;

    @ExcelProperty(value = "创建时间")
    private LocalDateTime createTime;




}

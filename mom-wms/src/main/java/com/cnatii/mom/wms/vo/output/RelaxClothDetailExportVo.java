package com.cnatii.mom.wms.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * WMS松布管理 导出
 * </p>
 *
 * @author lfh
 * @since 2024-06-19
 */
@Data
@Builder
@ExcelIgnoreUnannotated
public class RelaxClothDetailExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "松布编号")
    private String relaxClothCode;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "品名")
    private String styleClassifyName;

    @ExcelProperty(value = "颜色")
    private String color;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "缸号")
    private String deliveryDyelot;

    @ExcelProperty(value = "码长")
    private BigDecimal codeLength;

    @ExcelProperty(value = "松布开始时间")
    private LocalDateTime relaxClothStartTime;

    @ExcelProperty(value = "松布结束时间")
    private LocalDateTime relaxClothEndTime;

    @ExcelProperty(value = "松布结果")
    private String relaxClothResult;

//    @ExcelProperty(value = "物料编号")
//    private String materialCode;
//
//    @ExcelProperty(value = "物料名称")
//    private String materialName;
//
//    @ExcelProperty(value = "备注")
//    private String remarks;

    @ExcelProperty(value = "员工名称")
    private String updateName;

    @ExcelProperty(value = "松布日期")
    private LocalDateTime createTime;



}

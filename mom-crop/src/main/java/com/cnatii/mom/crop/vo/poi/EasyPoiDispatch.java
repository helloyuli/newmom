package com.cnatii.mom.crop.vo.poi;


import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;


/**
 * 裁片收发导出
 *
 * @author hcy
 */
@Data
@ExcelIgnoreUnannotated
public class EasyPoiDispatch {

    @ExcelProperty(value = "序号")
    private Integer serialNumber;

    /**
     * 工艺名称
     */
    @ExcelProperty(value = "工段")
    private String craftDictionaryDetailName;

    /**
     * 供应商名称
     */
    @ExcelProperty(value = "加工单位")
    private String customerName;

    @ExcelProperty(value = "款号")
    private String modelCode;

    @ExcelProperty(value = "货号")
    private String articleNo;

    @ExcelProperty(value = "颜色")
    private String color;

    @ExcelProperty(value = "尺码")
    private String measures;

    @ExcelProperty(value = "顺序号")
    private Integer nextId;

    @ExcelProperty(value = "床次")
    private Integer bedNumber;

    @ExcelProperty(value = "件数")
    private Integer number;

    @ExcelProperty(value = "布种")
    private String partCode;

    @ExcelProperty(value = "面料名称")
    private String materialName;

    /**
     * 款式部位名称
     */
    @ExcelProperty(value = "裁片名称")
    private String modelPartName;


    @ExcelProperty(value = "外发数量")
    private Integer deliveryNumber;

    /**
     * 外发操作人
     */
    @ExcelProperty(value = "发出人")
    private String deliveryer;

    /**
     * 外发时间
     */
    private LocalDateTime deliveryTime;
    @ExcelProperty(value = "发出时间")
    private String deliveryTimeStr;


    @ExcelProperty(value = "回收数量")
    private Integer receiveNumber;

    /**
     * 回收操作人
     */
    @ExcelProperty(value = "收回人")
    private String receiver;


    /**
     * 收回时间
     */
    private LocalDateTime receiveTime;
    @ExcelProperty(value = "收回时间")
    private String receiveTimeStr;

}

package com.cnatii.mom.report.vo.output;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 配送表导出
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-25
 */
@Data
@ToString
@ExcelIgnoreUnannotated
public class DeliveryStatisticExportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    @ExcelProperty(value = "款号", order = 1)
    private String modelCode;

    @Schema(description = "件数")
    @ExcelProperty(value = "件数", order = 5)
    private Integer quality;

    @Schema(description = "工作指令ID")
    private String instructFormId;

    @Schema(description = "工作指令单号")
    private String instructFormCode;

    @Schema(description = "顺序号")
    @ExcelProperty(value = "顺序号", order = 1)
    private Integer serialNumber;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 2)
    private String articleNo;

    @Schema(description = "颜色")
    @ExcelProperty(value = "颜色", order = 3)
    private String colour;

    @Schema(description = "尺码")
    @ExcelProperty(value = "尺码", order = 4)
    private String measures;

    @Schema(description = "状态")
    private Integer status;
    @Schema(description = "状态")
    private String statusName;
    /**
     *
     */
    private String CJWorkshopId;
    /**
     *
     */
    @ExcelProperty(value = "裁剪", order = 6)
    private String CJStatus;
    /**
     *
     */
    private String CJYPWorkshopId;
    /**
     *
     */
    @ExcelProperty(value = "裁片验片", order = 7)
    private String CJYPStatus;
    /**
     *
     */
    private String WFYXHWorkshopId;
    /**
     *
     */
    @ExcelProperty(value = "印绣花", order = 8)
    private String WFYXHStatus;
    /**
     *
     */
    private String PTXWZWorkshopId;
    /**
     *
     */
    @ExcelProperty(value = "线外工序", order = 9)
    private String PTXWZStatus;
    /**
     *
     */
    private String MBWorkshopId;
    /**
     *
     */
    @ExcelProperty(value = "模板", order = 10)
    private String MBStatus;
    /**
     *
     */
    private String THWorkshopId;
    /**
     *
     */
    @ExcelProperty(value = "烫画", order = 11)
    private String THStatus;
    /**
     *
     */
    private String CRWorkshopId;
    /**
     *
     */
    @ExcelProperty(value = "充绒", order = 12)
    private String CRStatus;
    /**
     *
     */
    private String CPCSWorkshopId;
    /**
     *
     */
    @ExcelProperty(value = "裁片超市", order = 13)
    private String CPCSStatus;

    /**
     * 完成时间
     */
    @ExcelProperty(value = "实际配送时间", order = 14)
    private LocalDateTime completeTime;


}

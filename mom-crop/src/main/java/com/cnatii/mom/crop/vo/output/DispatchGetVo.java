package com.cnatii.mom.crop.vo.output;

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
 * 裁片收发VO
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁片收发VO")
@ExcelIgnoreUnannotated
@AllArgsConstructor
@NoArgsConstructor
public class DispatchGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "是否回收(0:未回收|1:已回收)")
    private Boolean receiveStatus;

    @Schema(description = "回收数量")
    @ExcelProperty(value = "回收数量", order = 16)
    private Integer receiveNumber;

    @Schema(description = "回收时间")
    @ExcelProperty(value = "回收时间", order = 18)
    private LocalDateTime receiveTime;

    @Schema(description = "回收操作人")
    @ExcelProperty(value = "回收操作人", order = 17)
    private String receiver;

    @Schema(description = "是否外发(0:未外发|1:已外发)")
    private Boolean deliveryStatus;

    @Schema(description = "外发数量")
    @ExcelProperty(value = "外发数量", order = 13)
    private Integer deliveryNumber;

    @Schema(description = "外发时间")
    @ExcelProperty(value = "外发时间", order = 15)
    private LocalDateTime deliveryTime;

    @Schema(description = "外发操作人")
    @ExcelProperty(value = "外发操作人", order = 14)
    private String deliveryer;

    @Schema(description = "工艺CODE")
    private String craftDictionaryDetailCode;

    @Schema(description = "工艺名称")
    @ExcelProperty(value = "工段", order = 1)
    private String craftDictionaryDetailName;

    @Schema(description = "供应商ID")
    private String customerId;

    @Schema(description = "供应商名称")
    @ExcelProperty(value = "加工单位", order = 2)
    private String customerName;

    @Schema(description = "裁片")
    private String modelPartId;

    @Schema(description = "裁片")
    private String modelPartCode;

    @Schema(description = "裁片名称")
    @ExcelProperty(value = "裁片名称", order = 12)
    private String modelPartName;

    @Schema(description = "小包码")
    private String instructFormPrintId;

//    @Schema(description = "大包码")
//    private String instructFormPrintMaxId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    @ExcelProperty(value = "款号", order = 3)
    private String modelCode;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 4)
    private String articleNo;

    @Schema(description = "尺码")
    @ExcelProperty(value = "尺码", order = 6)
    private String measures;

    @Schema(description = "颜色")
    @ExcelProperty(value = "颜色", order = 5)
    private String color;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "布种")
    @ExcelProperty(value = "布种", order = 10)
    private String partCode;

    @Schema(description = "面料code")
    private String materialCode;

    @Schema(description = "面料名称")
    @ExcelProperty(value = "布种", order = 11)
    private String materialName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "床次")
    @ExcelProperty(value = "床次", order = 8)
    private Integer bedNumber;

    @Schema(description = "件数")
    @ExcelProperty(value = "件数", order = 9)
    private Integer number;

    @Schema(description = "顺序号")
    @ExcelProperty(value = "顺序号", order = 7)
    private Integer nextId;

    @Schema(description = "包次")
    private String packageNumber;

    @Schema(description = "件/份")
    private String piecesCopy;

    @Schema(description = "包每次")
    private String pgNumber;

    @Schema(description = "床次顺序号")
    private Integer sort;

    @Schema(description = "编码")
    private String code;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    /**
     * 任务id
     */
    @Schema(description = "任务id")
    private Integer flowingId;
    /**
     * 物料bom颜色
     */
    @Schema(description = "物料bom颜色")
    private String itemColour;

    @Schema(description = "主键别称")
    private String dispatchId;


    @Schema(description = "裁剪指令单主键")
    private String productInstructCropId;

    @Schema(description = "裁剪任务单id")
    private String instructFormMarkerPropId;
}

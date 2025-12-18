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
 * 裁剪检验VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁剪检验VO")
@ExcelIgnoreUnannotated
public class InspectReportVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "检验类型:1裁片检验,2印绣花检验")
    private Byte type;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    @ExcelProperty(value = "款号", order = 2)
    private String modelCode;

    @Schema(description = "款式基础信息颜色主键")
    private String modelColourGroupId;

    @Schema(description = "色域信息")
    @ExcelProperty(value = "颜色", order = 4)
    private String colourDetails;

    @Schema(description = "货号")
    @ExcelProperty(value = "货号", order = 3)
    private String articleNo;

    @Schema(description = "裁片包id")
    private String packageCuttingId;

    @Schema(description = "裁片名称")
    @ExcelProperty(value = "裁片名称", order = 9)
    private String modelPartName;
    @Schema(description = "布种")
    @ExcelProperty(value = "布种", order = 7)
    private String partCode;
    @Schema(description = "面料名称")
    @ExcelProperty(value = "面料名称", order = 8)
    private String materialName;

    @Schema(description = "包次id")
    private String instructFormPrintId;

    @Schema(description = "换片编号")
    private String inspectSn;

    @Schema(description = "工段主键")
    private String workshopId;
    @Schema(description = "工段主键")
    @ExcelProperty(value = "工段", order = 1)
    private String workshopName;
    /**
     * 工段code
     */
    private String workshopCode;
    @Schema(description = "状态:0未换片,1已换片")
    private Byte status;

    @Schema(description = "验片人")
    private String creator;

    @Schema(description = "验片人名称")
    @ExcelProperty(value = "验片人", order = 11)
    private String createName;

    @Schema(description = "验片时间")
    @ExcelProperty(value = "验片时间", order = 12)
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "件/份")
    private String piecesCopy;
    @Schema(description = "验片数量")
    @ExcelProperty(value = "验片数量", order = 10)
    private Integer number;

    @Schema(description = "顺序号")
    @ExcelProperty(value = "顺序号", order = 6)
    private Integer nextId;

    @Schema(description = "尺码")
    @ExcelProperty(value = "尺码", order = 5)
    private String measures;
    /**
     * 床次
     */
    @ExcelProperty(value = "床次", order = 7)
    private Integer bedNumber;

    @Schema(description = "包次")
    private String packageNumber;

    @Schema(description = "编码")
    private String code;

    @Schema(description = "换片数量")
    @ExcelProperty(value = "换片数量", order = 13)
    private int changeNum;
    @Schema(description = "换片时间")
    @ExcelProperty(value = "换片时间", order = 14)
    private String changeTime;
    @Schema(description = "不良问题")
    @ExcelProperty(value = "不良问题", order = 15)
    private String question;


}

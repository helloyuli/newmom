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
public class InspectGetVo implements Serializable {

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
    @ExcelProperty(value = "款号")
    private String modelCode;

    @Schema(description = "款式基础信息颜色主键")
    private String modelColourGroupId;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "裁片包id")
    private String packageCuttingId;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "包次id")
    private String instructFormPrintId;

    @Schema(description = "换片编号")
    private String inspectSn;

    @Schema(description = "工段主键")
    private String workshopId;
    @Schema(description = "状态:0未换片,1已换片")
    private Byte status;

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

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "件/份")
    private String piecesCopy;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "包次")
    private String packageNumber;

    @Schema(description = "件数")
    private Integer number;

    @Schema(description = "编码")
    private String code;

    @Schema(description = "裁剪指令单主键")
    private String productInstructCropId;

    @Schema(description = "裁剪任务单id")
    private String instructFormMarkerPropId;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "国家")
    private String countryName;

    @Schema(description = "流转方向")
    private String flowDirection;

    @Schema(description = "外发厂(供应商)名称")
    private String customerName;

    @Schema(description = "瑕疵数量")
    private Integer inspectRelationNum;

    @Schema(description = "裁片验片提交类型:0-正常提交,1-完工提交")
    private Boolean submitCompleteType;
    @Schema(description = "裁片验片提交类型:0-正常提交,1-完工提交")
    private String submitCompleteTypeName;

}

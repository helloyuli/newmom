package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁片收发VO")
public class DispatchPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "是否回收(0:未回收|1:已回收)")
    private Boolean receiveStatus;

    @Schema(description = "回收数量")
    private Integer receiveNumber;

    @Schema(description = "回收时间")
    private LocalDateTime receiveTime;

    @Schema(description = "回收操作人")
    private String receiver;

    @Schema(description = "是否外发(0:未外发|1:已外发)")
    private Boolean deliveryStatus;

    @Schema(description = "外发数量")
    private Integer deliveryNumber;

    @Schema(description = "外发时间")
    private LocalDateTime deliveryTime;

    @Schema(description = "外发操作人")
    private String deliveryer;

    @Schema(description = "工艺CODE")
    @NotBlank(message = "工艺不能为空")
    private String craftDictionaryDetailCode;

    @Schema(description = "工艺名称")
    @NotBlank(message = "工艺不能为空")
    private String craftDictionaryDetailName;

    @Schema(description = "供应商ID")
    @NotBlank(message = "供应商不能为空")
    private String customerId;

    @Schema(description = "供应商名称")
    @NotBlank(message = "供应商不能为空")
    private String customerName;

    @Schema(description = "款式部位主键")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "小包码")
    @NotBlank(message = "小包码ID不能为空")
    private String instructFormPrintId;

//    @Schema(description = "大包码")
////    @NotBlank(message = "大包码ID不能为空")
//    private String instructFormPrintMaxId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "面料code")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "件数")
    @NotNull(message = "件数不能为空")
    private Integer number;

    @Schema(description = "顺序号")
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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;


    @Schema(description = "裁剪指令单主键")
    private String productInstructCropId;

    @Schema(description = "裁剪任务单id")
    private String instructFormMarkerPropId;
}

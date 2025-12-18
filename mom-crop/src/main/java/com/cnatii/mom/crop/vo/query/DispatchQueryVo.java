package com.cnatii.mom.crop.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
@Schema(description = "裁片收发VO")
public class DispatchQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "是否回收(0:未回收|1:已回收)")
    private Boolean receiveStatus;

    @Schema(description = "回收数量")
    private Integer receiveNumber;

    @Schema(description = "回收时间起")
    private LocalDate startReceiveTime;

    @Schema(description = "回收时间止")
    private LocalDate endReceiveTime;

    @Schema(description = "回收时间区间")
    private List<String> receiveTimeList;

    @Schema(description = "回收操作人")
    private String receiver;

    @Schema(description = "是否外发(0:未外发|1:已外发)")
    private Boolean deliveryStatus;

    @Schema(description = "外发数量")
    private Integer deliveryNumber;

    @Schema(description = "外发时间起")
    private LocalDate startDeliveryTime;

    @Schema(description = "外发时间止")
    private LocalDate endDeliveryTime;

    @Schema(description = "外发时间区间")
    private List<String> deliveryTimeList;

    @Schema(description = "外发操作人")
    private String deliveryer;

    @Schema(description = "工艺CODE")
    private String craftDictionaryDetailCode;
    private List<String> craftDictionaryDetailCodeList;

    @Schema(description = "工艺名称")
    private String craftDictionaryDetailName;

    @Schema(description = "供应商ID")
    private String customerId;

    @Schema(description = "供应商名称")
    private String customerName;

    @Schema(description = "款式部位主键")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "小包码")
    private String instructFormPrintId;

//    @Schema(description = "大包码")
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
    private Integer number;

    @Schema(description = "顺序号")
    private Integer nextId;
    private List<Integer> nextIdList;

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

    @Schema(description = "工作指令单国家")
    private String  country;


    @Schema(description = "是否外发(0:未外发|1:已外发)")
    private Integer deliveryStatusInt;

    @Schema(description = "是否回收(0:未回收|1:已回收)")
    private Integer receiveStatusInt;

}

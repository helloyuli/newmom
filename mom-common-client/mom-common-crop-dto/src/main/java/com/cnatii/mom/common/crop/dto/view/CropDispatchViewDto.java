package com.cnatii.mom.common.crop.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁片收发DTO
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class CropDispatchViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 是否回收(0:未回收|1:已回收)
     */
    private Boolean receiveStatus;

    /**
     * 回收数量
     */
    private Integer receiveNumber;

    /**
     * 回收时间
     */
    private LocalDateTime receiveTime;

    /**
     * 回收操作人
     */
    private String receiver;

    /**
     * 是否外发(0:未外发|1:已外发)
     */
    private Boolean deliveryStatus;

    /**
     * 外发数量
     */
    private Integer deliveryNumber;

    /**
     * 外发时间
     */
    private LocalDateTime deliveryTime;

    /**
     * 外发操作人
     */
    private String deliveryer;

    /**
     * 工艺CODE
     */
    private String craftDictionaryDetailCode;

    /**
     * 工艺名称
     */
    private String craftDictionaryDetailName;

    /**
     * 供应商ID
     */
    private String customerId;

    /**
     * 供应商名称
     */
    private String customerName;

    /**
     * 款式部位主键
     */
    private String modelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;

    /**
     * 小包码
     */
    private String instructFormPrintId;

//    /**
//     * 大包码ID
//     */
//    private String instructFormPrintMaxId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 颜色
     */
    private String color;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 面料code
     */
    private String materialCode;

    /**
     * 面料名称
     */
    private String materialName;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 包次
     */
    private String packageNumber;

    /**
     * 件/份
     */
    private String piecesCopy;

    /**
     * 包每次
     */
    private String pgNumber;

    /**
     * 床次顺序号
     */
    private Integer sort;

    /**
     * 编码
     */
    private String code;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 任务id
     */
    private Integer flowingId;
    /**
     * 物料bom颜色
     */
    private String itemColour;

    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;


    /**
     * 裁剪任务单id
     */
    private String instructFormMarkerPropId;

}

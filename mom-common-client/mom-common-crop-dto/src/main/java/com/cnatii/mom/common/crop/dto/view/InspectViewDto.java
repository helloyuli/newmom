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
 * 裁剪检验DTO
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InspectViewDto implements Serializable {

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
     * 检验类型:1裁片检验,2印绣花检验
     */
    private Byte type;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款式基础信息颜色主键
     */
    private String modelColourGroupId;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 工段主键
     */
    private String workshopId;
    /**
     * 工段code
     */
    private String workshopCode;
    /**
     * 工段名称
     */
    private String workshopName;
    /**
     * 货号
     */
    private String articleNo;

    /**
     * 款式部位名称
     */
    private String modelPartName;

    /**
     * 包次id
     */
    private String instructFormPrintId;

    /**
     * 换片编号
     */
    private String inspectSn;

    /**
     * 状态:0未换片,1已换片
     */
    private Byte status;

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
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 件/份
     */
    private String piecesCopy;

    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 包次
     */
    private String packageNumber;

    /**
     * 件数
     */
    private Integer number;

    /**
     * 编码
     */
    private String code;

    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;


    /**
     * 裁剪任务单id
     */
    private String instructFormMarkerPropId;

    /**
     * 款式部位主键
     */
    private String modelPartId;

    /**
     * 裁片编码
     */
    private String modelPartCode;

    /**
     * 床次
     */
    private Integer bedNumber;
    /**
     * 布种
     */
    private String partCode;
    /**
     * 国家
     */
    private String countryName;

    /**
     * 流转方向
     */
    private String flowDirection;

    /**
     * 外发厂(供应商)名称
     */
    private String customerName;

    /**
     * 瑕疵数量
     */
    private Integer inspectRelationNum;

    /**
     * 裁片验片提交类型:0-正常提交,1-完工提交
     */
    private Boolean submitCompleteType;

    /**
     * 裁片验片提交类型:0-正常提交,1-完工提交
     */
    private String submitCompleteTypeName;
}

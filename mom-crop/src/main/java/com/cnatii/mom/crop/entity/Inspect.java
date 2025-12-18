package com.cnatii.mom.crop.entity;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * 裁剪检验
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Inspect extends TenantEntity {


    /**
     * 主键
     */
    private String id;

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
     * 货号
     */
    private String articleNo;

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
     * 删除标识
     */
    private Boolean delFlag;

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
     * 尺码
     */
    private String measures;
    /**
     * 顺序号
     */
    private Integer nextId;

    /**
     * 床次
     */
    private Integer bedNumber;
    /**
     * 件数
     */
    private Integer number;
    /**
     * 布种
     */
    private String partCode;
    /**
     * 裁片名称
     */
    private String modelPartName;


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
     * 裁片验片提交类型:0-正常提交,1-完工提交
     */
    private Boolean submitCompleteType;

}

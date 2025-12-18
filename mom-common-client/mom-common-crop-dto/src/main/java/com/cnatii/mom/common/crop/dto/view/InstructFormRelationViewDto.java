package com.cnatii.mom.common.crop.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪床次报工记录表DTO
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormRelationViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 裁剪指令单主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;
    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 床次
     */
    private Integer bedNum;

    /**
     * 款式号
     */
    private String modelCode;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 货号
     */
    private String articleNo;

    private String color;
    /**
     * 物料颜色
     */
    private String itemColour;




    /**
     * 布种
     */
    private String partCode;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 割纸信息
     */
    private String separationPaper;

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
     * 总件数
     */
    private Integer totalNumber;


    private String allMeasures;

    private String allNextId;

    /**
     * 拉布机
     */
    private String spreaderName;

    /**
     * 拉布机Code
     */
    private String spreaderCode;

    /**
     * 单层用码量
     */
    private BigDecimal storeyUserMarker;

    /**
     * 流水id ---> 按照款式递增
     */
    private Integer flowingId;


    /**
     * 尺码以及尺码配比
     * */
    private String sizeMarker;

    /**
     * 实际拉布层数
     */
    private Integer spreaderStorey;

}

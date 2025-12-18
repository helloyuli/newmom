package com.cnatii.mom.common.crop.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 拉布记录卷包明细表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructSpreaderDetailClothViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * key
     */
    private String key;
    /**
     * 拉布记录卷包明细主键
     */
    private String id;
    private String tenantId;

    /**
     * 关联拉布详情主键
     */
    private String instructSpreaderDetailId;

    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 裁剪任务单主键
     */
    private String instructFormId;

    /**
     * 裁剪计划裁次主键
     */
    private String cropPlanTimesId;

    /**
     * 卷号 (每个详情自动递增)
     */
    private Integer rollsNumber;

    /**
     * 缸号
     */
    private String cylinderNumber;

    /**
     * 唛架长  以换算成Y（码）进行计算 ，需要/0.9144
     */
    private BigDecimal yardLength;

    /**
     * 卷布实际用码量
     */
    private BigDecimal clothUsedMarker;

    /**
     * 卷包领料码数
     */
    private BigDecimal clothPickingMarker;

    /**
     * 卷布实际拉布层数
     */
    private Integer clothSpreaderStorey;

    /**
     * 布头数量
     */
    private BigDecimal clothHeadNum;

    /**
     * 欠布数量
     */
    private BigDecimal clothUnderdistributionNum;

    /**
     * 备注
     */
    private String remarks;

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
     * 床次
     */
    private Integer bedNum;

    /**
     * 流水id ---> 按照款式递增
     */
    private Integer flowingId;

    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;


    /**
     * 裁剪任务单床次主表id
     */
    private String cropInstructFormBedId;

    /**
     * 卷包编号
     */
    private String clothCode;



    /**
     *  实际长度
     */
    private BigDecimal actualYardLength;


    /**
     *  实际长度
     */
    private BigDecimal actualYardLengthMarker;

    /**
     * 实际幅宽
     */
    private BigDecimal actualWidth;

    /**
     * 具体货号
     */
    private String articleNoItem;

    /**
     * 具体颜色
     */
    private String colourItem;

}

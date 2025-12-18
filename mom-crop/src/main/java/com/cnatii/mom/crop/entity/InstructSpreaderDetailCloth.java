package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 拉布记录卷包明细表
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructSpreaderDetailCloth extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 拉布记录卷包明细主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 关联拉布详情主键
     */
    private String instructSpreaderDetailId;

    /**
     * 拉布关联详情父级id
     */
    private String instructSpreaderDetailParentId;

    /**
     * 裁剪任务单主键
     */
    private String instructFormId;

    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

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
     * 唛架长 以换算成Y（码）进行计算 ，需要/0.9144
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
     * 卷包编号
     */
    private String clothCode;

    /**
     * 备注
     */
    private String remarks;


    /**
     * 床次
     */
    private Integer bedNum;

    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;


    /**
     * 裁剪任务单床次主表id
     */
    private String cropInstructFormBedId;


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


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;
}

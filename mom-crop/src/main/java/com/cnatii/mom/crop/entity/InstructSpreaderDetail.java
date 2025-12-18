package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

/**
 * <p>
 * 拉布记录详情
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructSpreaderDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 包次部位主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 裁剪指令单主键
     */
    private String instructFormId;

    /**
     * 裁剪任务单分配id
     */
    private String cropInstructFormAllocationId;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 指令单号(床次)
     */
    private Integer instructFormBedNum;

    /**
     * 裁剪单号
     */
    private String cropCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 裁次
     */
    private Integer cropTimes;

    /**
     * 面料编码
     */
    private String materialCode;

    /**
     * 面料名称
     */
    private String materialName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 马克配比
     */
    private Integer markerProp;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 计划件数
     */
    private Integer plannedQuantity;

    /**
     * 接图张数
     */
    private Integer imageNum;

    /**
     * 马克长(损耗)
     */
    private BigDecimal markerPropLength;

    /**
     * 计划层数
     */
    private Integer plannedStorey;

    /**
     * 计划用码量
     */
    private BigDecimal plannedUsedMarker;


    /**
     * 分配层数
     */
    private Integer allocationStorey;

    /**
     * 分配件数
     */
    private Integer allocationQuantity;

    /**
     * 分配用码量
     */
    private BigDecimal allocationUsedMarker;

    /**
     * 实际用码量
     */
    private BigDecimal usedMarker;

    /**
     * 卷包领料码数
     */
    private BigDecimal pickingMarker;

    /**
     * 实际拉布层数
     */
    private Integer spreaderStorey;

    /**
     * 布头数量
     */
    private BigDecimal clothHeadNum;

    /**
     * 欠布数量
     */
    private BigDecimal underdistributionNum;


    /**
     * 床次
     */
    private Integer bedNum;

    /**
     * 裁剪状态(0-否,1-是)
     * */
    private Boolean cropFlag;

    /**
     * 任务流水id
     */
    private Integer flowingId;

    /**
     * 缸号拼接  / 拼接
     */
    private String cylinderNumberJoint;

    /**
     * 卷号统计
     */
    private Integer rollsNumberSize;


    /**
     * 割纸信息
     */
    private String separationPaper;



    /**
     * 仓库备注
     */
    private String warehouseMemo;

    /**
     * 菲票备注
     */
    private String printMemo;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 分包裁剪报工状态 0-未报工 1-已报工
     */
    private Boolean reportStatus;


    /**
     * 操作员工
     */
    private String operatePersonIdJoin;


    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;


    /**
     * 裁剪任务单床次主表id
     */
    private String cropInstructFormBedId;

    /**
     * 款id
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;


    /**
     * 拉布关联详情父级id
     */
    private String instructSpreaderDetailParentId;
}

package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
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
 * 裁剪任务床次唛架
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructFormBed extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式code
     */
    private String modelCode;


    /**
     * 裁剪指令单id
     */
    private String productInstructCropId;


    /**
     * 裁剪指令单号
     */
    private String productInstructCropCode;


    /**
     * 唛架主表id
     */
    private String productMarkerPropId;


    /**
     * 唛架床次表id
     */
    private String productMarkerPropBedId;


    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 部件代码备注
     */
    private String partCodeMemo;

    /**
     * 拉布状态 1 待拉布, 2 已拉布  3-部分拉布
     */
    private Byte spreaderStatus;


    /**
     * 裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪
     */
    private Byte cropStatus;


    /**
     * 菲票打印状态(1-未打印 2-部分打印 3-全部打印)
     */
    private Integer ticketPrintStatus;


    /**
     * 唛架床次
     */
    private Integer markerBedNum;


    /**
     * 实际层数
     */
    private Integer spreaderTorey;


    /**
     * 计划层数
     */
    private Integer plannedStorey;


    /**
     * 顺序号启用状态(0:否|1:是)
     */
    private Boolean nextIdStartStatus;


    /**
     * 尺码合并状态(0:否|1:是)
     */
    private Boolean measuresMergeStatus;


    /**
     * 手工维护,最大顺序号
     */
    private Integer maxNextId;


    /**
     * 床次拉布实际开始时间
     */
    private LocalDateTime detailSpreaderRealityStartTime;


    /**
     * 床次拉布实际结束时间
     */
    private LocalDateTime detailSpreaderRealityEndTime;


    /**
     * 床次裁剪实际开始时间
     */
    private LocalDateTime detailCropRealityStartTime;


    /**
     * 床次明细裁剪实际结束时间
     */
    private LocalDateTime detailCropRealityEndTime;


    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 尺码合并最大层数
     */
    private Integer mergeMaxStorey;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


    /**
     * 包数
     */
    @TableField(exist = false)
    private Integer packageNumber;

    /**
     * 尺码合并拆分设置层数
     */
    @TableField(exist = false)
    private Integer setClothSpreaderStorey;

    /**
     * 尺码编号已拆分多少件数
     */
    @TableField(exist = false)
    private Integer maxClothSpreaderStoreySum;

    /**
     * 尺码合并拆分件份
     */
    @TableField(exist = false)
    private Integer splitMarker;

    /**
     * 布种查询字段
     */
    private String selectPartCode;


    /**
     * 编号连续(0:否|1:是)
     */
    private Boolean bianhaoContinuous;
}

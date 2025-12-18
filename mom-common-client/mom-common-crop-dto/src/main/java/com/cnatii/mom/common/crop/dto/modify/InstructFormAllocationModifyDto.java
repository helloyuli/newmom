package com.cnatii.mom.common.crop.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 裁剪任务单分配表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-07-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormAllocationModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 裁剪任务单分配表主键
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 裁剪指令单主键
     */
    private String cropInstructFormAllId;

    /**
     * 裁剪任务单主键
     */
    private String instructFormId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式号
     */
    private String modelCode;

    /**
     * 裁剪计划主键
     */
    private String productCropPlanId;

    /**
     * 流水id
     */
    private Integer flowingId;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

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
     * 部门编码
     */
    private String workshopId;

    /**
     * 部门名称
     */
    private String workshopName;

    /**
     * 拉布机编码
     */
    private String spreaderId;

    /**
     * 拉布机名称
     */
    private String spreaderName;

    /**
     * 分配层数
     */
    private Integer allocatedStorey;

    /**
     * 计划层数
     */
    private Integer plannedStorey;

    /**
     * 拉布计划开始时间
     */
    private LocalDateTime spreaderStartTime;

    /**
     * 拉布计划结束时间
     */
    private LocalDateTime spreaderEndTime;

    /**
     * 裁剪计划开始时间
     */
    private LocalDateTime cropStartTime;

    /**
     * 裁剪计划结束时间
     */
    private LocalDateTime cropEndTime;

    /**
     * 拉布实际开始时间
     */
    private LocalDateTime spreaderRealityStartTime;

    /**
     * 拉布实际结束时间
     */
    private LocalDateTime spreaderRealityEndTime;

    /**
     * 裁剪实际开始时间
     */
    private LocalDateTime cropRealityStartTime;

    /**
     * 裁剪实际结束时间
     */
    private LocalDateTime cropRealityEndTime;

    /**
     * 是否分包: 0 未分包, 1已分包
     */
    private Boolean subpackage;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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
     * 隔纸数据
     */
    private String separationPaper;


    /**
     * 合并主分配id
     * 裁剪任务分配如果是T1/T2 合裁，改字段为主要任务的分配id
     */
    private String mergeHostAllocationId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 裁剪类型(0常规裁|1补裁)
     */
    private Boolean cropType;
}

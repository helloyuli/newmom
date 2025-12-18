package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class InstructFormAllocationQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 裁剪任务单分配表主键
     */
    private String id;

    /**
     * 裁剪任务单分配表主键列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;


    /**
     * 裁剪指令单主键
     */
    private String cropInstructFormAllId;

    /**
     * 裁剪指令单主键
     */
    private List<String> cropInstructFormAllIdList;


    /**
     * 裁剪任务单主键
     */
    private String instructFormId;


    /**
     * 裁剪任务单主键
     */
    private List<String> instructFormIdList;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 款式号列表
     */
    private List<String> modelIdList;


    /**
     * 款式号
     */
    private String modelCode;


    /**
     * 裁剪计划主键
     */
    private String productCropPlanId;

    /**
     * 裁剪计划主键列表
     */
    private List<String> productCropPlanIdList;


    /**
     * 流水id
     */
    private Integer flowingId;

    /**
     * 裁剪计划裁次表主键
     */
    private String cropPlanTimesId;

    /**
     * 裁剪计划裁次表主键列表
     */
    private List<String> cropPlanTimesIdList;


    /**
     * 拉布状态 1 待拉布, 2 已拉布  3-部分拉布
     */
    private Byte spreaderStatus;

    /**
     * 拉布状态(不等于) 1 待拉布, 2 已拉布  3-部分拉布
     */
    private Byte neSpreaderStatus;

    /**
     * 拉布状态 1 待拉布, 2 已拉布  3-部分拉布
     */
    private List<Byte> spreaderStatusList;

    /**
     * 裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪
     */
    private Byte cropStatus;
    /**
     * 裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪
     */
    private List<Byte> cropStatusList;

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
     * 拉布机编码列表
     */
    private List<String> spreaderIdList;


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

    @QueryWrapperConfig(ignore = true)
    private Boolean spreaderRealityStartTimeNullStatus;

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
     * 创建时间(排序用)
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 合并主分配id
     * 裁剪任务分配如果是T1/T2 合裁，改字段为主要任务的分配id
     */
    private String mergeHostAllocationId;


    /**
     * 合并主分配id
     * 裁剪任务分配如果是T1/T2 合裁，改字段为主要任务的分配id
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean mergeHostAllocationIdNotEmpty;

    /**
     * 货号
     */
    @QueryWrapperConfig(ignore = true)
    private String articleNo;

    /**
     * 货号
     */
    private String eqArticleNo;

    /**
     * 布种
     */
    @QueryWrapperConfig(ignore = true)
    private String partCode;

    /**
     * 查询数量
     */
    @QueryWrapperConfig(ignore = true)
    private Integer limitNum;

    /**
     * 裁剪类型(0常规裁|1补裁)
     */
    private Boolean cropType;
}

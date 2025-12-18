package com.cnatii.mom.common.crop.dto.modify;

import com.cnatii.mom.common.crop.dto.add.InstructFormBedAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFormBedNumAddDto;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁剪任务床次唛架DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormBedModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;


    /**
     * 租户号
     */
    private String tenantId;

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
     * 编号连续(0:否|1:是)
     */
    private Boolean bianhaoContinuous;


    /**
     * 新增拉布床次
     */
    private List<InstructFormBedAddDto> addFormBedList;
    /**
     * 更新拉布床次
     */
    private List<InstructFormBedModifyDto> updateFormBedList;
    /**
     * 删除拉布床次
     */
    private List<String> deleteFormBedIdList;
    /**
     * 新增拉布床次明细
     */
    private  List<InstructFormBedNumAddDto> addFormBedNumList;
    /**
     * 删除拉布床次明细
     */
    private   List<String> deleteFormBedNumIdList;

}

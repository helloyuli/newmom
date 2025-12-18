package com.cnatii.mom.common.crop.dto.query;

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
public class InstructFormBedQueryDto extends CommonQueryDto implements Serializable {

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
     * 唛架主表id
     */
    private List<String> productMarkerPropIdList;


    /**
     * 唛架床次表id
     */
    private String productMarkerPropBedId;
    /**
     * 唛架床次表id
     */
    private List<String> productMarkerPropBedIdList;


    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;


    /**
     * 裁剪任务单主表id
     */
    private List<String> cropInstructFormMarkerPropIdList;


    /**
     * 货号
     */
    private String articleNo;



    /**
     * 货号(模糊查询)
     */
    private String likeArticleNo;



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
     * 不等于  拉布状态 1 待拉布, 2 已拉布  3-部分拉布
     */
    private Byte neSpreaderStatus;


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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 布种查询字段
     */
    private String selectPartCode;

    /**
     * 编号连续(0:否|1:是)
     */
    private Boolean bianhaoContinuous;

}

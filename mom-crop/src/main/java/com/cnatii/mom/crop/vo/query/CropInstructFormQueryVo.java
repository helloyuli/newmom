package com.cnatii.mom.crop.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 裁剪任务单 VO (0.3优化 裁剪指令单功能改成裁剪任务单)
 *
 ********废弃: 裁剪指令单VO ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "裁剪任务单VO")
public class CropInstructFormQueryVo extends CommonQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "裁剪任务单主键")
    private String id;

    @Schema(description = "裁剪任务单主键列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "是否展示未分配车间的裁剪任务")
    private Boolean isShowUnDistributedWorkshop;

    @Schema(description = "裁剪任务单号")
    private String cropTaskCode;

    @Schema(description = "尺码/顺序号(5xl:1-50)")
    private String sizeOrderNum;

    @Schema(description = "色组")
    private String colourDetails;

    @Schema(description = "季度")
    private String quarterDictionaryDetailCode;

//    @Schema(description = "阶段")
//    private String stageDictionaryDetailCode;

    @Schema(description = "品名")
    private String styleClassifyId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    /**
     * 裁次 平板裁剪拉布-需要
     *
     */
    @Schema(description = "裁次")
    private Integer cropTimes;

//    @Schema(description = "任务编码")
//    private String taskNum;

    @Schema(description = "裁剪状态 0 待裁剪，1 已裁剪 2-部分裁剪")
    private Integer cropStatus;

    @Schema(description = "领料状态 0 待领料，1 已领料")
    private Integer pickingStatus;

    @Schema(description = "拉布状态 0 待分配， 1-待拉布, 2-已拉布 3-部分拉布")
    private Integer spreaderStatus;
    private List<Integer> spreaderStatusList;

    @Schema(description = "菲票打印状态(1-未打印 2-部分打印 3-全部打印)")
    private Integer ticketPrintStatus;

    @Schema(description = "拉布机编码--> 历史问题，理解id为code")
    private String spreaderId;

    @Schema(description = "拉布机编码列表 --> 历史问题，理解id为code")
    private List<String> spreaderIdList;

    /**
     * 裁剪指令单主键
     */
    @Schema(description = "裁剪指令单主键")
    private String cropInstructFormAllId;

    @Schema(description = "裁剪指令单主键列表")
    private List<String> cropInstructFormAllIdList;

    /**
     * 分配类型  1-已分配  0-未分配
     */
    @Schema(description = "分配类型  1-已分配  0-未分配")
    private Integer allocationType;

    @Schema(description = "流水id ---> 按照款式递增")
    private Integer flowingId;

    @Schema(description = "是否分配班组(1是0否)")
    private Boolean isClassMete;

    @Schema(description = "车间编码")
    private String workshopId;

    @Schema(description = "车间")
    private String workshopName;

    @Schema(description = "拉布机名称")
    private String spreaderName;

    @Schema(description = "拉布计划开始时间")
    private LocalDateTime spreaderStartTime;

    @Schema(description = "拉布计划结束时间")
    private LocalDateTime spreaderEndTime;

    @Schema(description = "裁剪计划开始时间")
    private LocalDateTime cropStartTime;

    @Schema(description = "裁剪计划结束时间")
    private LocalDateTime cropEndTime;

    @Schema(description = "拉布实际开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime spreaderRealityStartTime;
    @Schema(description = "拉布实际开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate spreaderRealityStartDate;

    @Schema(description = "拉布实际结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime spreaderRealityEndTime;
    @Schema(description = "拉布实际结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate spreaderRealityEndDate;

    @Schema(description = "裁剪实际开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime cropRealityStartTime;
    @Schema(description = "裁剪实际开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate cropRealityStartDate;

    @Schema(description = "裁剪实际结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime cropRealityEndTime;
    @Schema(description = "裁剪实际结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate cropRealityEndDate;


    /**
     * 0 未分包， 1分包
     */
    @Schema(description = "0 未分包， 1分包")
    private Integer subpackage;

    @Schema(description = "分包时间")
    private LocalDateTime subpackageTime;

    @Schema(description = "总件数")
    private Integer sumQuality;

    @Schema(description = "工作指令单国家")
    private String  country;

    @Schema(description = "顺序号")
    private Integer nextId;

    /**
     * 工作指令单id(拉布裁剪报表使用)
     */
    @Schema(description = "工作指令单id(拉布裁剪报表使用)")
    private String productInstructFormId;

    private List<Integer> nextIdList;

    @Schema(description = "部门主键")
    private String deptId;

    @Schema(description = "批次编码")
    private String batchNo;

    @Schema(description = "开单日期")
    private LocalDate plantTime;

    @Schema(description = "状态(0:未完成 1:已完成 2:主A完成)")
    private String status;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "裁剪类型(0常规裁|1补裁)")
    private Boolean cropType;

    @Schema(description = "套装标识")
    private String suit;
}

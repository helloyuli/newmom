package com.cnatii.mom.hanger.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 派工主表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "派工主表VO")
public class DispatchGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "部门主键")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "款式分类主键")
    private String styleClassifyId;

    @Schema(description = "款式分类名称")
    private String styleClassifyName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "状态(0-未派工,1-已派工,2-已完成)")
    private Integer status;

    @Schema(description = "状态名称")
    private String statusName;

    @Schema(description = "开始生产日期")
    private LocalDateTime productStartDate;

    @Schema(description = "结束生产日期")
    private LocalDateTime productEndDate;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度编码")
    private String quarterCode;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "查询参数(款号，品名，货号)")
    private String selectParam;

    @Schema(description = "工序列表")
    private List<RankProcessFlowGetVo> processList;

    @Schema(description = "今日累计报工数量")
    private Integer todayReportNum;

    @Schema(description = "当前款累计报工数量")
    private Integer modelReportNum;

    @Schema(description = "最后一次报工时间")
    private LocalDateTime lastReportTime;

    @Schema(description = "关键报工工序")
    private RankProcessFlowGetVo reportProcess;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "阶段")
    private String stageName;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "菲票数量")
    private Integer printNum;

    @Schema(description = "已报数量")
    private Integer alreadyReportNum;

    @Schema(description = "菲票主键")
    private String instructFormPrintId;

    @Schema(description = "质检今日报工数")
    private Integer checkTodayReportNum;

    @Schema(description = "质检返工数")
    private Integer reworkNum;

    @Schema(description = "btns状态")
    private Integer btnsStatus;

    @Schema(description = "报工人主键")
    private String dispatchUserId;

    @Schema(description = "报工人名称")
    private String dispatchUserName;
}

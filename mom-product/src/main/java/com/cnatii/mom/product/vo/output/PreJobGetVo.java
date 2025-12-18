package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 产前任务VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产前任务VO")
public class PreJobGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产前计划主键")
    private String planId;

    @Schema(description = "任务单号")
    private String jobNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "流程编码")
    private String processCode;

    @Schema(description = "流程名称")
    private String processName;

    @Schema(description = "计划完成时间")
    private LocalDate planFinishDate;

    @Schema(description = "状态(0-待开始,1-进行中,2-已完成)")
    private Integer status;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "需求日期")
    private LocalDate requiredDate;

    @Schema(description = "任务类型(0:封样|1:产前样)")
    private Integer taskType;

    @Schema(description = "急单状态(0:正常|1:急单)")
    private Boolean urgentOrderStatus;

    @Schema(description = "确认状态(0:未确认|1:已确认)")
    private Boolean confirmStatus;

    @Schema(description = "确认状态(0:未确认|1:已确认)")
    private String confirmStatusName;

    @Schema(description = "流水号")
    private Integer serialNumber;

    @Schema(description = "任务类型(0:封样|1:产前样)")
    private String taskTypeName;

    @Schema(description = "急单状态(0:正常|1:急单)")
    private String urgentOrderStatusName;

    @Schema(description = "任务数量")
    private String taskSizeNumbers;

    @Schema(description = "质检结果")
    private String inspectionResult;

    @Schema(description = "状态名称")
    private String statusName;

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

    @Schema(description = "任务数量")
    private Integer sumJobCount;

    @Schema(description = "完成任务数")
    private Integer sumFinishJobCount;

    @Schema(description = "完成占比")
    private BigDecimal finishRate;

    @Schema(description = "菲票列表")
    private List<PrePlanConfPrintGetVo> printList;

    @Schema(description = "按钮状态 (0:确认,删除,取消急单 1:确认,删除,急单 2:删除,取消急单 3：删除,急单,4:不显示按钮)")
    private Integer btnsStatus;

    @Schema(description = "尺码列表")
    private List<Map<String, Object>> taskSizeNumberMapList;
}

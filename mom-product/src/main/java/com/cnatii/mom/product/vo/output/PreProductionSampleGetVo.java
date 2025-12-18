package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 产前样技术VO
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产前样技术VO")
public class PreProductionSampleGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产前任务主键")
    private String preJobId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "任务状态(0:待分配|1:已分配|2:已完成)")
    private Integer taskStatus;

    @Schema(description = "任务状态(0:待分配|1:已分配|2:已完成)")
    private String taskStatusName;

    @Schema(description = "节点(0:制版|1:唛架)")
    private Integer tsakNode;

    @Schema(description = "节点(0:制版|1:唛架)")
    private String tsakNodeName;

    @Schema(description = "分配人(员工id,员工id)")
    private String assigneePeoples;

    @Schema(description = "分配人(员工名称,员工名称)")
    private String assigneePeoplesName;

    @Schema(description = "完成人")
    private String completePeople;

    @Schema(description = "完成人")
    private String completePeopleName;

    @Schema(description = "完成时间")
    private LocalDateTime completeTime;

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

    @Schema(description = "任务单号")
    private String jobNo;

    @Schema(description = "任务类型(0:封样|1:产前样)")
    private String taskTypeName;

    @Schema(description = "急单状态(0:正常|1:急单)")
    private String urgentOrderStatusName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "需求日期")
    private LocalDate requiredDate;

    @Schema(description = "任务数量")
    private String taskSizeNumbers;

    @Schema(description = "按钮状态 (0:分配员工 1:编辑员工,完成任务 2:不显示)")
    private Integer btnsStatus;

    @Schema(description = "尺码列表")
    private List<Map<String, Object>> taskSizeNumberMapList;
}

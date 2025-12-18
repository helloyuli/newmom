package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 产前任务DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PreJobViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 产前计划主键
     */
    private String planId;

    /**
     * 任务单号
     */
    private String jobNo;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 流程编码
     */
    private String processCode;

    /**
     * 流程名称
     */
    private String processName;

    /**
     * 计划完成时间
     */
    private LocalDate planFinishDate;

    /**
     * 状态(0-待开始,1-进行中,2-已完成)
     */
    private Integer status;

    /**
     * 状态名称
     * */
    private String statusName;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 需求日期
     */
    private LocalDate requiredDate;

    /**
     * 任务类型(0:封样|1:产前样)
     */
    private Integer taskType;

    /**
     * 任务类型(0:封样|1:产前样)
     */
    private String taskTypeName;

    /**
     * 急单状态(0:正常|1:急单)
     */
    private Boolean urgentOrderStatus;

    /**
     * 确认状态(0:未确认|1:已确认)
     */
    private Boolean confirmStatus;

    /**
     * 确认状态(0:未确认|1:已确认)
     */
    private String confirmStatusName;

    /**
     * 急单状态(0:正常|1:急单)
     */
    private String urgentOrderStatusName;

    /**
     * 流水号
     */
    private Integer serialNumber;

    /**
     * 任务数量
     */
    private String taskSizeNumbers;

    /**
     * 质检结果
     */
    private String inspectionResult;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 任务数量
     * */
    private Integer sumJobCount;

    /**
     * 完成任务数
     * */
    private Integer sumFinishJobCount;

    /**
     * 完成占比
     * */
    private BigDecimal finishRate;

    /**
     * 菲票列表
     * */
    private List<PrePlanConfPrintViewDto> printList;

    /**
     * 按钮状态 (0:确认,删除,取消急单 1:确认,删除,急单 2:删除,取消急单 3：删除,急单,4:不显示按钮)
     */
    private Integer btnsStatus;

    /**
     * 尺码列表
     */
    private List<Map<String, Object>> taskSizeNumberMapList;
}

package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式打样任务流程配置表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式打样任务流程配置表VO")
public class ModelSamplingTaskProocessQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    /**
     * 基础数据流程配置表Id
     */
    @Schema(description = "基础数据流程配置表Id")
    private String dataProcessConfigId;

    @Schema(description = "打样任务主键")
    private String sampleingTaskId;

    @Schema(description = "流程名称")
    private String processName;

    @Schema(description = "是否启用(0-否,1-是)")
    private Boolean openFlag;

    @Schema(description = "排序号")
    private Integer sortNum;

    @Schema(description = "默认责任人主键")
    private String defaultResponsibilityPersonId;

    @Schema(description = "默认责任人名称")
    private String defaultResponsibilityPersonName;


    @Schema(description = "计划开始提醒(0-关,1-开)")
    private Boolean planBeginReminderTimeFlag;

    @Schema(description = "提前预警天数")
    private Integer advanceWarningDays;

    @Schema(description = "实际开始时间")
    private LocalDateTime actualStartTime;

    @Schema(description = "实际结束时间")
    private LocalDateTime actualFinishTime;

    @Schema(description = "流程配置任务(0-待开始,1-进行中,2-完成)")
    private Byte modelTaskFlag;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "附件")
    private String uploadFile;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;


}

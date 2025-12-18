package com.cnatii.mom.pdm.vo.input;

import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
@Schema(description = "更新款式打样任务流程配置表VO")
public class ModelSamplingTaskProocessPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "基础数据流程配置表Id")
    private String dataProcessConfigId;

    @Schema(description = "打样任务主键")
    private String sampleingTaskId;

    @Schema(description = "开发订单主键")
    private String developOrderGroupId;

    @Schema(description = "开发订单主键列表")
    private List<String> developOrderGroupIdList;

    @Schema(description = "流程名称")
    private String processName;

    @Schema(description = "是否启用(0-否,1-是)")
    private Boolean openFlag;

    @Schema(description = "排序号")
    private Integer sortNum;

    @Schema(description = "默认责任人主键")
    private List<String> responsibilityPersonIdList;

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

    @Schema(description = "问题描述")
    private String problemDescribe;

    @Schema(description = "问题分类代码")
    private String problemReasonCode;

    @Schema(description = "问题分类名称")
    private String problemReasonName;

    @Schema(description = "附件")
    private String uploadFile;

    @Schema(description = "pc附件")
    private List<String> uploadFileList;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "计划开始时间")
    private LocalDate planBeginDateTime;

    @Schema(description = "计划结束时间")
    private LocalDate planFinishDateTime;

    @Schema(description = "当前流程节点")
    private String currentProcessNode;

    transient List<ModelSamplingTaskProocessPutVo> tableData;

    @Schema(description = "款式打样任务表主键集合")
    private List<String> modelSamplingTaskIdList;

    @Schema(description = "版师id")
    private String patternMaker;

    @Schema(description = "印绣花启动状态")
    private Boolean yxhOpenFlag;

    @Schema(description = "烫/膜/激光启动状态")
    private Boolean tmqOpenFlag;

    @Schema(description = "色组数据")
    private List<ObjectNode> colorList;

    @Schema(description = "完成班组")
    private List<String> completeTeamList;

    @Schema(description = "辅助班组")
    private List<String> assistantTeamList;

    @Schema(description = "完成数量")
    private Integer completeQuantity;

    @Schema(description = "物料类型")
    private String materialType;

    /**
     * 前置流程id
     */
    private String frontProcessId;

    /**
     * 前置流程id
     */
    private List<String> frontProcessIdList;

    /**
     * 前置流程name
     */
    private String frontProcessName;

    @Schema(description = "缝制阶段标识(0-待排产，1-待生产，2-生产中，3-已完成)")
    private String sewingStageFlag;

    @Schema(description = "色组主键列表")
    private List<String> colorGroupIdList;
}

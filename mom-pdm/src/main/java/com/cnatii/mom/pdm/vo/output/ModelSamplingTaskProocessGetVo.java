package com.cnatii.mom.pdm.vo.output;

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
import java.time.LocalTime;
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
public class ModelSamplingTaskProocessGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键")
    private String key;


    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    /**
     * 基础数据流程配置表Id
     */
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

    @Schema(description = "默认责任人主键")
    private List<String> responsibilityPersonIdList;
    @Schema(description = "默认责任人名称")
    private List<String> responsibilityPersonNameList;

    @Schema(description = "计划开始时间")
    private LocalDate planBeginDateTime;

    @Schema(description = "计划结束时间")
    private LocalDate planFinishDateTime;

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
    @Schema(description = "流程配置任务name")
    private String modelTaskFlagName;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "附件")
    private String uploadFile;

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

    @Schema(description = "按钮控制")
    private Integer btnsStatus;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "是否急单")
    private String urgentFlag;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "性别")
    private String sexDictionaryDetailName;

    @Schema(description = "上下装")
    private String udClothingDictionaryDetailName;

    @Schema(description = "针梭织")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "业务板块")
    private String businessPieceName;

    @Schema(description = "系列")
    private String seriesName;

    @Schema(description = "主题")
    private String topicName;

    @Schema(description = "上市时间")
    private String listDate;

    @Schema(description = "客户")
    private String customer;

    @Schema(description = "客户款号")
    private String customerModelCode;

    @Schema(description = "设计师")
    private String designer;

    @Schema(description = "跟单人")
    private String merchandiserName;

    @Schema(description = "交期")
    private LocalDate deliveryDate;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "责任人岗位(字典数据编码)")
    private String agencyCode;

    @Schema(description = "责任人岗位(字典数据编码)")
    private String agencyCodeName;

    @Schema(description = "前置流程name")
    private String frontProcessIdName;

    @Schema(description = "前置流程id")
    private String frontProcessId;

    @Schema(description = "前置流程id")
    private List<String> frontProcessIdList;

    @Schema(description = "是否不支持选中")
    private Boolean isRowUnSelected;

}

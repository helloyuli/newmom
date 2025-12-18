package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 款式打样任务缝制分配VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式打样任务缝制分配VO")
public class ModelSamplingTaskAllocationNewVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "班组名称")
    private String workTeamName;


    @Schema(description = "人均日产量")
    private BigDecimal dailyProduction;

    @Schema(description = "分配数量")
    private Integer allocationQuantity;

    @Schema(description = "计划日产量")
    private BigDecimal planDailyProduction;

    @Schema(description = "计划天数")
    private Integer planDays;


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

    @Schema(description = "人数")
    private Integer personNum;


    @Schema(description = "组长")
    private String leaderName;


    /**
     * 待上线：手动分配，但班组成员移动端未领料；
     * 缝制中：班组成员移动端领导，任务未全部报工；
     * 已完成：任务数已被所有相关班组完成
     */
    @Schema(description = "待上线、缝制中、已完成")
    private String  teamSeamingStatusName;

//    @Schema(description = "打样任务状态")
//    private String samplingStatusName;


    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "sku数")
    private Integer skuNum;

    @Schema(description = "总数")
    private Integer totalNum;

    @Schema(description = "已领任务数")
    private Integer receiveTaskNum;

    @Schema(description = "配套完成时间")
    private LocalDate supportingCompleteTime;

    @Schema(description = "实际日产量")
    private BigDecimal realityDailyProduction;

    @Schema(description = "上线日期")
    private LocalDate launchDate;

    @Schema(description = "预计下线日期")
    private LocalDate expectOfflineDate;

    @Schema(description = "实际下线日期")
    private LocalDate realityOfflineDate;

//    @Schema(description = "计划开始时间")
//    private LocalDateTime planBeginTime;
//
//    @Schema(description = "计划结束时间")
//    private LocalDateTime planFinishTime;

//    @Schema(description = "实际开始时间")
//    private LocalDateTime actualStartTime;
//
//    @Schema(description = "实际结束时间")
//    private LocalDateTime actualFinishTime;

    @Schema(description = "订单交期")
    private LocalDate deliveryDate;

    @Schema(description = "完成情况")
    private String completeComparison;

    @Schema(description = "完成比率(达成率)")
    private String completionRate;

    @Schema(description = "缝制阶段标识(0-待排产，1-待生产，2-生产中，3-已完成)")
    private String sewingStageFlag;
}

package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
 * 订单阶段进度中间表VO
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新订单阶段进度中间表VO")
public class StatOrderStageProgressPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "统计日期")
    private LocalDate statDate;

    @Schema(description = "打样任务主键")
    private String samplingTaskId;

    @Schema(description = "打样任务单号")
    private String samplingTaskNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度编码")
    private String quarterCode;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "阶段编码")
    private String stageCode;

    @Schema(description = "阶段名称")
    private String stageName;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "系列名称")
    private String seriesName;

    @Schema(description = "产品线")
    private String productLine;

    @Schema(description = "打样状态（0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣）")
    private Byte samplingStatus;

    @Schema(description = "打样状态名称")
    private String samplingStatusName;

    @Schema(description = "当前流程节点")
    private String currentProcessNode;

    @Schema(description = "当前流程名称")
    private String currentProcessName;

    @Schema(description = "齐套状态（0-待齐套,1-已齐套）")
    private Byte kittingStatus;

    @Schema(description = "面料状态（0-待齐套,1-已齐套）")
    private Byte fabricStatus;

    @Schema(description = "辅料状态（0-待齐套,1-已齐套）")
    private Byte accessoriesStatus;

    @Schema(description = "排产状态（0-未排产,1-已排产）")
    private Byte schedulingStatus;

    @Schema(description = "是否急单（0-否,1-是）")
    private Byte urgentSign;

    @Schema(description = "是否追单（0-否,1-是）")
    private Byte chaseOrder;

    @Schema(description = "是否复版（0-否,1-是）")
    private Byte repeatType;

    @Schema(description = "订单交期")
    private LocalDate deliveryTime;

    @Schema(description = "订单确认日期")
    private LocalDateTime confirmContractDate;

    @Schema(description = "打版确认日期")
    private LocalDateTime patternConfirmDate;

    @Schema(description = "唛架确认日期")
    private LocalDateTime markerMakerConfirmDate;

    @Schema(description = "裁剪完成日期")
    private LocalDateTime cropCompleteDate;

    @Schema(description = "车缝开始日期")
    private LocalDateTime sewingStartDate;

    @Schema(description = "车缝完成日期")
    private LocalDateTime sewingEndDate;

    @Schema(description = "出货日期")
    private LocalDateTime shipmentDate;

    @Schema(description = "距交期天数（负数为逾期）")
    private Integer daysToDelivery;

    @Schema(description = "是否逾期（0-否,1-是）")
    private Byte isOverdue;

    @Schema(description = "逾期天数")
    private Integer overdueDays;

    @Schema(description = "流程总数")
    private Integer totalProcessCount;

    @Schema(description = "完成流程数")
    private Integer completedProcessCount;

    @Schema(description = "整体进度率（%）")
    private BigDecimal overallProgressRate;

    @Schema(description = "跟单员ID")
    private String merchandiserId;

    @Schema(description = "跟单员名称")
    private String merchandiserName;

    @Schema(description = "版师ID")
    private String patternMakerId;

    @Schema(description = "版师名称")
    private String patternMakerName;

    @Schema(description = "唛架师ID")
    private String markerMakerId;

    @Schema(description = "唛架师名称")
    private String markerMakerName;

}

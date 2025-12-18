package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "新增订单阶段进度中间表VO")
public class StatOrderStageProgressPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "统计日期")
    @NotNull(message = "统计日期不能为空")
    private LocalDate statDate;

    @Schema(description = "打样任务主键")
    @NotBlank(message = "打样任务主键不能为空")
    private String samplingTaskId;

    @Schema(description = "打样任务单号")
    @NotBlank(message = "打样任务单号不能为空")
    private String samplingTaskNo;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式编号")
    @NotBlank(message = "款式编号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "品牌主键")
    @NotBlank(message = "品牌主键不能为空")
    private String brandId;

    @Schema(description = "品牌名称")
    @NotBlank(message = "品牌名称不能为空")
    private String brandName;

    @Schema(description = "季度编码")
    @NotBlank(message = "季度编码不能为空")
    private String quarterCode;

    @Schema(description = "季度名称")
    @NotBlank(message = "季度名称不能为空")
    private String quarterName;

    @Schema(description = "阶段编码")
    @NotBlank(message = "阶段编码不能为空")
    private String stageCode;

    @Schema(description = "阶段名称")
    @NotBlank(message = "阶段名称不能为空")
    private String stageName;

    @Schema(description = "品类名称")
    @NotBlank(message = "品类名称不能为空")
    private String styleClassifyName;

    @Schema(description = "系列名称")
    @NotBlank(message = "系列名称不能为空")
    private String seriesName;

    @Schema(description = "产品线")
    @NotBlank(message = "产品线不能为空")
    private String productLine;

    @Schema(description = "打样状态（0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣）")
    @NotNull(message = "打样状态（0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣）不能为空")
    private Byte samplingStatus;

    @Schema(description = "打样状态名称")
    @NotBlank(message = "打样状态名称不能为空")
    private String samplingStatusName;

    @Schema(description = "当前流程节点")
    @NotBlank(message = "当前流程节点不能为空")
    private String currentProcessNode;

    @Schema(description = "当前流程名称")
    @NotBlank(message = "当前流程名称不能为空")
    private String currentProcessName;

    @Schema(description = "齐套状态（0-待齐套,1-已齐套）")
    @NotNull(message = "齐套状态（0-待齐套,1-已齐套）不能为空")
    private Byte kittingStatus;

    @Schema(description = "面料状态（0-待齐套,1-已齐套）")
    @NotNull(message = "面料状态（0-待齐套,1-已齐套）不能为空")
    private Byte fabricStatus;

    @Schema(description = "辅料状态（0-待齐套,1-已齐套）")
    @NotNull(message = "辅料状态（0-待齐套,1-已齐套）不能为空")
    private Byte accessoriesStatus;

    @Schema(description = "排产状态（0-未排产,1-已排产）")
    @NotNull(message = "排产状态（0-未排产,1-已排产）不能为空")
    private Byte schedulingStatus;

    @Schema(description = "是否急单（0-否,1-是）")
    @NotNull(message = "是否急单（0-否,1-是）不能为空")
    private Byte urgentSign;

    @Schema(description = "是否追单（0-否,1-是）")
    @NotNull(message = "是否追单（0-否,1-是）不能为空")
    private Byte chaseOrder;

    @Schema(description = "是否复版（0-否,1-是）")
    @NotNull(message = "是否复版（0-否,1-是）不能为空")
    private Byte repeatType;

    @Schema(description = "订单交期")
    @NotNull(message = "订单交期不能为空")
    private LocalDate deliveryTime;

    @Schema(description = "订单确认日期")
    @NotNull(message = "订单确认日期不能为空")
    private LocalDateTime confirmContractDate;

    @Schema(description = "打版确认日期")
    @NotNull(message = "打版确认日期不能为空")
    private LocalDateTime patternConfirmDate;

    @Schema(description = "唛架确认日期")
    @NotNull(message = "唛架确认日期不能为空")
    private LocalDateTime markerMakerConfirmDate;

    @Schema(description = "裁剪完成日期")
    @NotNull(message = "裁剪完成日期不能为空")
    private LocalDateTime cropCompleteDate;

    @Schema(description = "车缝开始日期")
    @NotNull(message = "车缝开始日期不能为空")
    private LocalDateTime sewingStartDate;

    @Schema(description = "车缝完成日期")
    @NotNull(message = "车缝完成日期不能为空")
    private LocalDateTime sewingEndDate;

    @Schema(description = "出货日期")
    @NotNull(message = "出货日期不能为空")
    private LocalDateTime shipmentDate;

    @Schema(description = "距交期天数（负数为逾期）")
    @NotNull(message = "距交期天数（负数为逾期）不能为空")
    private Integer daysToDelivery;

    @Schema(description = "是否逾期（0-否,1-是）")
    @NotNull(message = "是否逾期（0-否,1-是）不能为空")
    private Byte isOverdue;

    @Schema(description = "逾期天数")
    @NotNull(message = "逾期天数不能为空")
    private Integer overdueDays;

    @Schema(description = "流程总数")
    @NotNull(message = "流程总数不能为空")
    private Integer totalProcessCount;

    @Schema(description = "完成流程数")
    @NotNull(message = "完成流程数不能为空")
    private Integer completedProcessCount;

    @Schema(description = "整体进度率（%）")
    @NotNull(message = "整体进度率（%）不能为空")
    private BigDecimal overallProgressRate;

    @Schema(description = "跟单员ID")
    @NotBlank(message = "跟单员ID不能为空")
    private String merchandiserId;

    @Schema(description = "跟单员名称")
    @NotBlank(message = "跟单员名称不能为空")
    private String merchandiserName;

    @Schema(description = "版师ID")
    @NotBlank(message = "版师ID不能为空")
    private String patternMakerId;

    @Schema(description = "版师名称")
    @NotBlank(message = "版师名称不能为空")
    private String patternMakerName;

    @Schema(description = "唛架师ID")
    @NotBlank(message = "唛架师ID不能为空")
    private String markerMakerId;

    @Schema(description = "唛架师名称")
    @NotBlank(message = "唛架师名称不能为空")
    private String markerMakerName;

}

package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "更新款式打样任务缝制分配VO")
public class ModelSamplingTaskAllocationPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
//    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "打样任务id")
    private List<String> sampleingTaskIdList;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "班组主键")
    private List<String> workTeamIdList;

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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "人员id")
    private List<String> personIdList;

    @Schema(description = "缝制阶段标识(0-待排产，1-待生产，2-生产中，3-已完成)")
    private String sewingStageFlag;

}

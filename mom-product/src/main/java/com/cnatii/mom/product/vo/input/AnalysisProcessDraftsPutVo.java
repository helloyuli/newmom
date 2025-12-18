package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 工序分析草稿箱表VO
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新工序分析草稿箱表VO")
public class AnalysisProcessDraftsPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "工序分析草稿箱主键")
    @NotBlank(message = "工序分析草稿箱主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工序分析主键")
    private String analysisId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "顺序号")
    private Integer sortNum;

    @Schema(description = "成本顺序号")
    private Integer costSortNumber;

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "组件代码")
    private String componentCode;

    @Schema(description = "组件名称")
    private String componentName;

    @Schema(description = "工段代码")
    private String workshopCode;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "针布代码")
    private String clothingTypeCode;

    @Schema(description = "针布名称")
    private String clothingTypeName;

    @Schema(description = "机种")
    private String machineType;

    @Schema(description = "机种名称")
    private String machineTypeName;

    @Schema(description = "分析时间")
    private Integer analysisTime;

    @Schema(description = "异常时间(秒)")
    private Integer abnormalTime;

    @Schema(description = "工序等级")
    private String processLevel;

    @Schema(description = "工序等级名称")
    private String processLevelName;

    @Schema(description = "难度系数")
    private BigDecimal difficultyLevel;

    @Schema(description = "标准时间")
    private Integer standTime;

    @Schema(description = "工价")
    private BigDecimal wages;

    @Schema(description = "排单时间")
    private Integer leadTime;

    @Schema(description = "错误类型(0-无错误,1-草稿箱内名称重复,2-临时工序库名称重复，3-工序禁用)")
    private Integer errorFlag;


}

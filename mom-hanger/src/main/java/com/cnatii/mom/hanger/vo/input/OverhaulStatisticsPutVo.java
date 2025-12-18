package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 吊挂返修处理统计表VO
 * </p>
 *
 * @author WangY
 * @since 2024-08-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新吊挂返修处理统计表VO")
public class OverhaulStatisticsPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "报告日期")
    private LocalDate reportDate;

    @Schema(description = "产线id")
    private String lineId;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "产线编码")
    private String lineCode;

    @Schema(description = "工序id")
    private String processId;

    @Schema(description = "工序编码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "总返修次数")
    private Integer sumOverhaulNum;

    @Schema(description = "处理返修数")
    private Integer handleOverhaulNum;

    @Schema(description = "异常描述")
    private String abnormalMemo;

    @Schema(description = "行动方案")
    private String actionPlan;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}

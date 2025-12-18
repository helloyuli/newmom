package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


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
@Schema(description = "新增吊挂返修处理统计表VO")
public class OverhaulStatisticsPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "报告日期")
    private LocalDate day;

    @Schema(description = "产线id")
    private String lineId;

    @Schema(description = "工序id")
    private String processId;

    @Schema(description = "工序代码")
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


}

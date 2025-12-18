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
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 人机排位站位工序表-历史表VO
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新人机排位站位工序表-历史表VO")
public class RankStationProcessHisPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "人机排位主表主键")
    private String rankId;

    @Schema(description = "人机排位站位表主键")
    private String rankStationId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "产线类型")
    private Byte lineType;

    @Schema(description = "工序顺序号")
    private Integer sortNum;

    @Schema(description = "标准工时")
    private Integer standTime;

    @Schema(description = "上一道工序主键")
    private String beforeProcessId;

    @Schema(description = "下一道工序主键")
    private String nextProcessId;

    @Schema(description = "状态")
    private Byte status;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;


    @Schema(description = "日志序号")
    private String logNo;
}

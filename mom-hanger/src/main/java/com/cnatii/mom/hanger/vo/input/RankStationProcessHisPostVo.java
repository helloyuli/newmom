package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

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
@Schema(description = "新增人机排位站位工序表-历史表VO")
public class RankStationProcessHisPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "人机排位主表主键")
    @NotBlank(message = "人机排位主表主键不能为空")
    private String rankId;

    @Schema(description = "人机排位站位表主键")
    @NotBlank(message = "人机排位站位表主键不能为空")
    private String rankStationId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式代码")
    @NotBlank(message = "款式代码不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "工序主键")
    @NotBlank(message = "工序主键不能为空")
    private String processId;

    @Schema(description = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    private String processName;

    @Schema(description = "产线类型")
    @NotNull(message = "产线类型不能为空")
    private Byte lineType;

    @Schema(description = "工序顺序号")
    @NotNull(message = "工序顺序号不能为空")
    private Integer sortNum;

    @Schema(description = "标准工时")
    @NotNull(message = "标准工时不能为空")
    private Integer standTime;

    @Schema(description = "上一道工序主键")
    @NotBlank(message = "上一道工序主键不能为空")
    private String beforeProcessId;

    @Schema(description = "下一道工序主键")
    @NotBlank(message = "下一道工序主键不能为空")
    private String nextProcessId;

    @Schema(description = "状态")
    @NotNull(message = "状态不能为空")
    private Byte status;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "日志序号")
    private String logNo;
}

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
 * 款式工序流-历史表VO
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
@Schema(description = "新增款式工序流-历史表VO")
public class ProcessFlowHisPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式工序流主键")
    @NotBlank(message = "款式工序流主键不能为空")
    private String processFlowId;

    @Schema(description = "版本")
    @NotNull(message = "版本不能为空")
    private Integer version;

    @Schema(description = "日志序号")
    @NotBlank(message = "日志序号不能为空")
    private String logNo;

    @Schema(description = "款式基础信息主键")
    @NotBlank(message = "款式基础信息主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "部件主键")
    @NotBlank(message = "部件主键不能为空")
    private String componentId;

    @Schema(description = "部件代码")
    @NotBlank(message = "部件代码不能为空")
    private String componentCode;

    @Schema(description = "部件名称")
    @NotBlank(message = "部件名称不能为空")
    private String componentName;

    @Schema(description = "工序主键")
    @NotBlank(message = "工序主键不能为空")
    private String processId;

    @Schema(description = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    private String processName;

    @Schema(description = "标准工时")
    @NotNull(message = "标准工时不能为空")
    private Integer standTime;

    @Schema(description = "设备主键")
    @NotBlank(message = "设备主键不能为空")
    private String workshopId;

    @Schema(description = "设备名称")
    @NotBlank(message = "设备名称不能为空")
    private String workshopName;

    @Schema(description = "工序顺序号")
    @NotNull(message = "工序顺序号不能为空")
    private Integer sortNum;

    @Schema(description = "产线类型")
    @NotNull(message = "产线类型不能为空")
    private Byte lineType;

    @Schema(description = "下道工序所属部件")
    @NotBlank(message = "下道工序所属部件不能为空")
    private String nextComponentProcessId;

    @Schema(description = "下道工序主键")
    @NotBlank(message = "下道工序主键不能为空")
    private String nextProcessId;

    @Schema(description = "上道工序所属部件主键以及工序主键(部件主键-工序主键,部件主键-工序主键)")
    @NotBlank(message = "上道工序所属部件主键以及工序主键(部件主键-工序主键,部件主键-工序主键)不能为空")
    private String beforeProcessIdStr;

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

}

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
 * 款式信息-款式工序流VO
 * </p>
 *
 * @author WangY
 * @since 2023-11-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式信息-款式工序流VO")
public class ProcessFlowPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "部件主键")
    private String componentId;

    @Schema(description = "部件代码")
    @NotBlank(message = "部件代码不能为空")
    private String componentCode;

    @Schema(description = "部件名称")
    private String componentName;

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序编码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "标准工时")
    private Integer standTime;

    @Schema(description = "设备主键")
    private String workshopId;

    @Schema(description = "设备名称")
    private String workshopName;

    @Schema(description = "工序顺序号")
    private Integer sortNum;

    @Schema(description = "产线类型")
    private Integer lineType;

    @Schema(description = "下道工序所属部件")
    private String nextComponentProcessId;

    @Schema(description = "下道工序主键")
    private String nextProcessId;

    @Schema(description = "上道工序所属部件主键以及工序主键(部件主键-工序主键,部件主键-工序主键)")
    private String beforeProcessIdStr;

    @Schema(description = "货号")
    private String articleNo;
}

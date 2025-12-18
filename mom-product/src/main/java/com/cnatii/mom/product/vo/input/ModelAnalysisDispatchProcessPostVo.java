package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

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
 * 工序派工工序表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工序派工工序表VO")
public class ModelAnalysisDispatchProcessPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "派工主键")
    @NotBlank(message = "派工主键不能为空")
    private String dispatchId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "工段id")
    private String workshopId;

    @Schema(description = "工段编码")
    @NotBlank(message = "工段编码不能为空")
    private String workshopCode;

    @Schema(description = "工段名称")
    @NotBlank(message = "工段名称不能为空")
    private String workshopName;

    @Schema(description = "工序主键")
    @NotBlank(message = "工序主键不能为空")
    private String processId;

    @Schema(description = "工序编码")
    @NotBlank(message = "工序编码不能为空")
    private String processCode;

    @Schema(description = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    private String processName;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer sortNum;

    @Schema(description = "产线类型(1-线内,2-线外)")
    @NotNull(message = "产线类型(1-线内,2-线外)不能为空")
    private Byte lineType;

}

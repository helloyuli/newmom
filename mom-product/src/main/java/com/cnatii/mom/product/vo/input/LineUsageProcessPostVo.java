package com.cnatii.mom.product.vo.input;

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

/**
 * <p>
 * 线用量工序表VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增线用量工序表VO")
public class LineUsageProcessPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "线用量主表ID")
    @NotBlank(message = "线用量主表ID不能为空")
    private String lineUsageId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式编码")
    @NotBlank(message = "款式编码不能为空")
    private String modelCode;

    @Schema(description = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    private String processName;

    @Schema(description = "车种ID")
    private String deviceTypeId;

    @Schema(description = "车种名称")
    private String deviceTypeName;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "部件编码")
    private String component;

    @Schema(description = "部件名称")
    private String componentName;

    @Schema(description = "线迹代码")
    private String stitchType;

    @Schema(description = "车缝长度")
    private BigDecimal stitchLength;

    @Schema(description = "总长")
    private BigDecimal totalLength;

    @Schema(description = "原总长")
    private BigDecimal originalLength;

}

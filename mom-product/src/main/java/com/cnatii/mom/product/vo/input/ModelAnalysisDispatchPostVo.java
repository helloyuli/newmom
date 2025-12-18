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
import java.util.List;

/**
 * <p>
 * 工序派工货号表VO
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
@Schema(description = "新增工序派工货号表VO")
public class ModelAnalysisDispatchPostVo implements Serializable {

    private static final long serialVersionUID = 1L;



    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

//    @Schema(description = "货号")
////    @NotBlank(message = "货号不能为空")
//    private String articleNo;

//    @NotBlank(message = "版本号")
    @Schema(description = "版本号")
    private Integer versionNumber;

    @Schema(description = "工序编排主键")
    @NotBlank(message = "工序编排主键不能为空")
    private String analysisId;

    @Schema(description = "派工类型(0:配套|1:车缝)")
    @NotNull(message = "派工类型(0:配套|1:车缝)不能为空")
    private Boolean dispatchType;

    @Schema(description = "工段名称集合")
    private List<String> workshopNameList;
}

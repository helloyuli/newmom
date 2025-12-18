package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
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
 * 款式分析版本表VO
 * </p>
 *
 * @author zyj
 * @since 2025-08-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式分析版本表VO")
public class ModelAnalysisVersionPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析主键")
    @NotBlank(message = "款式工序分析主键不能为空")
    private String analysisId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "版本号")
    private Integer versionNumber;

    @Schema(description = "生产货号")
    @NotBlank(message = "版本名称不能为空")
    private String produceArticleNo;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "货号列表")
    @NotEmpty(message = "货号列表不能为空")
    private List<String> articleNoList;

}

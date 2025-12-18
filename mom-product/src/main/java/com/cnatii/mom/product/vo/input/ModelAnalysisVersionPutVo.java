package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "更新款式分析版本表VO")
public class ModelAnalysisVersionPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式分析版本主键")
    private String id;

    @Schema(description = "款式工序分析主键")
    private String analysisId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "版本号")
    private Integer versionNumber;

    @Schema(description = "生产货号")
    private String produceArticleNo;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "色域信息")
    private String colourDetails;

    @Schema(description = "货号列表")
    private List<String> articleNoList;

    @Schema(description = "款式工序分析审核记录主键")
    private String operateAuditId;

}

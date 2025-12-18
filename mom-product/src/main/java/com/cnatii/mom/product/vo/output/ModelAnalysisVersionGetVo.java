package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "款式分析版本表VO")
public class ModelAnalysisVersionGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式分析版本主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}

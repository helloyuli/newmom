package com.cnatii.mom.product.vo.input;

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
 * 款式工序法分析部件表VO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新款式工序法分析部件表VO")
public class ModelAnalysisComponentPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析部件表主键")
    @NotBlank(message = "款式工序分析部件表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;

    @Schema(description = "款式工序分析表主键")
    private String analysisId;

    @Schema(description = "部件主键")
    private String componentId;

    @Schema(description = "部件代码")
    private String componentCode;

    @Schema(description = "部件名称")
    private String componentName;


    @Schema(description = "部件做工说明")
    private String componentExplain;

    @Schema(description = "部件类型")
    private String componentType;

    /**
     * 排序序号
     */
    @Schema(description = "排序序号")
    private Integer sortNumber;
}

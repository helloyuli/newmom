package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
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
import java.util.List;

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
@Schema(description = "新增款式工序法分析部件表VO")
public class ModelAnalysisComponentPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析表主键")
    @NotBlank(message = "款式工序分析主键不能为空")
    private String analysisId;

    @Schema(description = "部件主键列表")
    @NotEmpty(message = "部件主键列表不能为空")
    private List<String> componentIdList;
}

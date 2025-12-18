package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 报工记录表VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增报工记录表VO")
public class PrePlanReportRecordPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "计划菲票表主键")
    @NotBlank(message = "计划菲票表主键不能为空")
    private String planConfPrintId;

    @Schema(description = "报工数量")
    @NotNull(message = "报工数量不能为空")
    private Integer reorptCount;

    @Schema(description = "备注")
    private String memo;

}

package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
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
 * 主计划-预排设置VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增主计划-预排设置VO")
public class MasterPlanSettingPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "浮动类型：1-超出 2-提前")
    @NotNull(message = "浮动类型不能为空")
    private Integer flexibleType;

    @Schema(description = "交期浮动天数")
    @NotNull(message = "交期浮动天数不能为空")
    private Integer flexibleDays;

}

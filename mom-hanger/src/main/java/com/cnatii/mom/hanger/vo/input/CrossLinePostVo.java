package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂跨线配置VO
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增吊挂跨线配置VO")
public class CrossLinePostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "前置产线ID")
    @NotBlank(message = "前置产线ID不能为空")
    private String preLineId;

    @Schema(description = "后置产线ID")
    @NotBlank(message = "后置产线ID不能为空")
    private String backLineId;

    @Schema(description = "启用状态(0:停用|1:启用)")
    @NotNull(message = "启用状态(0:停用|1:启用)不能为空")
    private Boolean crossStatus;

    @Schema(description = "备注")
    private String remarks;

}

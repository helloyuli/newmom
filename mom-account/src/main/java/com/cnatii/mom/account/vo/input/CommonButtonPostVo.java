package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


/**
 * <p>
 * 公共按钮表VO
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增公共按钮表VO")
public class CommonButtonPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "公共按钮代码")
    @NotBlank(message = "公共按钮代码不能为空")
    private String commonButtonCode;

    @Schema(description = "公共按钮名称")
    @NotBlank(message = "公共按钮名称不能为空")
    private String commonButtonName;

    @Schema(description = "公共按钮类型(1-页面按钮,2-行内按钮)")
    @NotNull(message = "公共按钮类型(1-页面按钮,2-行内按钮)不能为空")
    private Integer commonButtonType;


}

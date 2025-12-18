package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增VO")
public class SystemFunctionPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "功能代码")
    @NotBlank(message = "功能代码不能为空")
    private String functionPath;

    @Schema(description = "功能名称")
    @NotBlank(message = "功能名称不能为空")
    private String functionName;

    @Schema(description = "模块类型")
    @NotBlank(message = "模块类型不能为空")
    private String moduleType;

}

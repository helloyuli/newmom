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
 * 功能开关表VO
 * </p>
 *
 * @author WangY
 * @since 2024-03-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增功能开关表VO")
public class SwitchPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "开关代码")
    @NotBlank(message = "开关代码不能为空")
    private String switchCode;

    @Schema(description = "开关名称")
    @NotBlank(message = "开关名称不能为空")
    private String switchName;

    @Schema(description = "开关状态")
    @NotNull(message = "开关状态不能为空")
    private Integer switchFlag;


}

package com.cnatii.mom.account.vo.input;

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
 * 系统授权表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增系统授权表VO")
public class SysClientPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "客户端id",  required = true)
    @NotBlank(message = "客户端id不能为空")
    private String clientId;

    @Schema(description = "客户端key", required = true)
    @NotBlank(message = "客户端key不能为空")
    private String clientKey;

    @Schema(description = "客户端秘钥", required = true)
    @NotBlank(message = "客户端秘钥不能为空")
    private String clientSecret;

    @Schema(description = "授权类型", required = true)
    @NotBlank(message = "授权类型不能为空")
    private String grantType;

    @Schema(description = "设备类型",  required = true)
    @NotBlank(message = "设备类型不能为空")
    private String deviceType;

    @Schema(description = "token活跃超时时间", required = true)
    @NotNull(message = "token活跃超时时间不能为空")
    private Integer activeTimeout;

    @Schema(description = "token固定超时", required = true)
    @NotNull(message = "token固定超时不能为空")
    private Integer timeout;

    @Schema(description = "状态（0正常 1停用）",required = true)
    @NotBlank(message = "状态（0正常 1停用）不能为空")
    private String status;

    @Schema(description = "创建人", required = true)
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "修改人", required = true)
    @NotBlank(message = "修改人不能为空")
    private String updater;

}

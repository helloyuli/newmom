package com.cnatii.mom.auth.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginSwitchTenantParam {
    @Schema(description = "租户")
    @NotBlank(message = "租户不能为空")
    private String tenantId;
}

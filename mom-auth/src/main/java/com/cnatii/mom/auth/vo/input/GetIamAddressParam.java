package com.cnatii.mom.auth.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GetIamAddressParam {
    @Schema(description = "租户")
    private String tenantId;
    @Schema(description = "客户端类型，10-内网Web，11-PAD，20外网WEB，21-APP")
    private int clientType;
}

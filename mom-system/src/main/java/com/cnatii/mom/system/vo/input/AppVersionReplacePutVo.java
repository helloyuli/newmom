package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 应用版本更新表VO
 * </p>
 *
 * @author hcy
 * @since 2023-10-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新应用版本更新表VO")
public class AppVersionReplacePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用授主键")
    @NotBlank(message = "应用授主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "客户端")
    private String client;

    @Schema(description = "客户端Id")
    private String clientId;

    @Schema(description = "版本")
    private String version;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "下载地址")
    private String downloadUrl;

    @Schema(description = "是否强制更新  1-是  0-否")
    private Boolean updateSwitch;

}

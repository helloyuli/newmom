package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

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
@Schema(description = "新增应用版本更新表VO")
public class AppVersionReplacePostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "客户端类型")
    @NotBlank(message = "客户端类型不能为空")
    private String client;

    @Schema(description = "客户端Id")
    @NotBlank(message = "客户端不能为空")
    private String clientId;
    @Schema(description = "客户端名称")
    @NotBlank(message = "客户端名称不能为空")
    private String clientName;

    @Schema(description = "版本")
    @NotBlank(message = "版本不能为空")
    private String version;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "下载地址")
    @NotBlank(message = "下载地址不能为空")
    private String downloadUrl;

    @Schema(description = "是否强制更新  1-是  0-否")
    private Boolean updateSwitch;


}

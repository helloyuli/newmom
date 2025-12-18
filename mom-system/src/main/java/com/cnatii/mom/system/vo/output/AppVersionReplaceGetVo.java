package com.cnatii.mom.system.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;


import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "应用版本更新表VO")
@AllArgsConstructor
@NoArgsConstructor
public class AppVersionReplaceGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "客户端类型")
    private String client;

    @Schema(description = "客户端Id")
    private String clientId;
    @Schema(description = "客户端名称")
    private String clientName;

    @Schema(description = "版本")
    private String version;
    @Schema(description = "版本号")
    private Integer versionNum;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "下载地址")
    private String downloadUrl;

    @Schema(description = "是否强制更新  1-是  0-否")
    private Boolean updateSwitch;



}

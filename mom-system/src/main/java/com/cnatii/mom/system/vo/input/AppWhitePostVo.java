package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 应用接口白名单VO
 * </p>
 *
 * @author csy
 * @since 2023-09-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增应用接口白名单VO")
public class AppWhitePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 白名单ID
     */
    @Schema(description = "应用授权ID")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "应用授权ID")
    private String authorizeId;

    @Schema(description = "接口名称")
    @NotBlank(message = "接口名称不能为空")
    private String interName;

    @Schema(description = "接口URL")
    @NotBlank(message = "接口URL不能为空")
    private String interUrl;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}

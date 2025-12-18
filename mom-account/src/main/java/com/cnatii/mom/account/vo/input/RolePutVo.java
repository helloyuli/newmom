package com.cnatii.mom.account.vo.input;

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
 * 角色权限表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新角色权限表VO")
public final class RolePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "角色权限序号", required = true)
    @NotBlank(message = "角色权限序号不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "角色权限名称")
    private String name;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

}

package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 角色权限明细表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增角色权限明细表VO")
public class RoleDetailPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "角色权限主键")
    @NotBlank(message = "角色权限主键不能为空")
    private String roleId;

    @Schema(description = "菜单主键")
    @NotBlank(message = "菜单主键不能为空")
    private String menuId;

}

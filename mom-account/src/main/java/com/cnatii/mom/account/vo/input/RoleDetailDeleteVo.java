package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 删除角色详情对象
 *
 * @author WangY
 * @date 2024/03/07
 */
@Data
public class RoleDetailDeleteVo {


    private static final long serialVersionUID = 1L;

    @Schema(description = "角色权限主键")
    @NotBlank(message = "角色权限主键不能为空")
    private String roleId;

    @Schema(description = "菜单主键")
    @NotBlank(message = "菜单主键不能为空")
    private String menuId;


}

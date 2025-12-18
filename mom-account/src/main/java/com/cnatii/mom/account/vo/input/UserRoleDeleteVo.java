package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户角色删除对象
 *
 * @author WangY
 * @date 2024/03/26
 */
@Data
public class UserRoleDeleteVo {


    private static final long serialVersionUID = 1L;

    @Schema(description = "用户主键")
    @NotBlank(message = "用户主键不能为空")
    private String userId;


    @Schema(description = "权限主键")
    @NotBlank(message = "权限主键不能为空")
    private String roleId;

}

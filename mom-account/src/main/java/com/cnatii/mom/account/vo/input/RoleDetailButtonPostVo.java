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
 * 权限详情按钮表VO
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增权限详情按钮表VO")
public class RoleDetailButtonPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "权限主键")
    @NotBlank(message = "权限主键不能为空")
    private String roleId;

    @Schema(description = "菜单按钮主键")
    @NotBlank(message = "菜单按钮主键不能为空")
    private String menuButtonId;

}

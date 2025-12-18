package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;

/**
 * <p>
 * 菜单按钮接口表VO
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增菜单按钮接口表VO")
public class MenuButtonInterfacePostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "菜单表主键")
    @NotBlank(message = "菜单表主键不能为空")
    private String menuId;

    @Schema(description = "菜单按钮表主键")
    @NotBlank(message = "菜单按钮表主键不能为空")
    private String menuButtonId;

    @Schema(description = "接口名称")
    @NotBlank(message = "接口名称不能为空")
    private String interfaceName;

    @Schema(description = "接口地址")
    @NotBlank(message = "接口地址不能为空")
    private String interfacePath;


}

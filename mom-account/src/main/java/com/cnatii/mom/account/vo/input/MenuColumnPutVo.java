package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 菜单显示列表VO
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
@Schema(description = "更新菜单显示列表VO")
public class MenuColumnPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "菜单显示列表主键")
    @NotBlank(message = "菜单显示列表主键不能为空")
    private String id;

    @Schema(description = "菜单表主键")
    private String menuId;

    @Schema(description = "显示列名称")
    private String columnName;

    @Schema(description = "显示列代码")
    private String columnCode;

}

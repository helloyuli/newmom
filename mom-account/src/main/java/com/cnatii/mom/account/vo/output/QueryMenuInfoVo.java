package com.cnatii.mom.account.vo.output;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 菜单表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Accessors(chain = true)
@Schema(description = "菜单表VO")
public class QueryMenuInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    @Schema(description = "用户")
    private UserSimpleVO user;
    @Schema(description = "用户菜单")
    private List<MenuVo> userMenus;
    @Schema(description = "菜单按钮列表")
    private List<MenuButtonGetVo> userMenuButton;
}

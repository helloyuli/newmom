package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

/**
 * 菜单批处理后vo
 *
 * @author WangY
 * @date 2023/11/03
 */
@Data
public class MenuBatchPostVo {

    @Schema(description = "父Id")
    @NotBlank(message = "父ID不能为空")
    private String parentId;

    @Schema(description = "菜单列表")
    private List<MenuPostVo> menuList;
}

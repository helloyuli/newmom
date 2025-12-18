package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 菜单修改楼层立柱vo
 *
 * @author WangY
 * @date 2023/11/03
 */
@Data
public class MenuModifyStoreyPostVo {

    @Schema(description = "主键")
    private String id;

    @Schema(description = "之前的父节点")
    private String beforeParentId;

    @Schema(description = "修改后的父节点")
    private String afterParentId;

}

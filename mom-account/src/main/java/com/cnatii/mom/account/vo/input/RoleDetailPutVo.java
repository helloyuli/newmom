package com.cnatii.mom.account.vo.input;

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
@Schema(description = "更新角色权限明细表VO")
public class RoleDetailPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "角色权限明细序号")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "角色权限主键")
    private String roleId;

    @Schema(description = "菜单主键")
    private String menuId;

    @Schema(description = "动作主键")
    private String actionId;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "菜单主键列表")
    private List<String> menuIdList;

    @Schema(description = "菜单按钮列表")
    private List<String> menuButtonList;

    @Schema(description = "菜单显示列列表")
    private List<String> menuColumnList;

    @Schema(description = "客户端ID")
    private String clientId;

}

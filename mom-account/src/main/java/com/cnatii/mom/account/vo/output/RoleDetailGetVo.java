package com.cnatii.mom.account.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 角色权限明细表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "角色权限明细表VO")
public class RoleDetailGetVo implements Serializable {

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "客户端ID")
    private String clientId;
}

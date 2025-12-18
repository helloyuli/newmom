package com.cnatii.mom.account.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 角色权限表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "角色权限表VO")
public class RoleGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "角色权限序号")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "角色权限名称")
    private String name;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "菜单主键列表")
    private List<String> menuIdList;

    @Schema(description = "按钮主键列表")
    private List<String> buttonIdList;

    @Schema(description = "显示列主键列表")
    private List<String> columnIdList;

    @Schema(description = "权限失效时间")
    private LocalDateTime roleExpireTime;
}

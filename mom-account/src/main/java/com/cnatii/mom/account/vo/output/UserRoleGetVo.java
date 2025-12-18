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

/**
 * <p>
 * 用户角色权限表VO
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
@Schema(description = "用户角色权限表VO")
public class UserRoleGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户角色权限表")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "权限主键")
    private String roleId;

    @Schema(description = "权限失效时间")
    private LocalDateTime roleExpireTime;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "工号")
    private String workNo;

    @Schema(description = "用户名称")
    private String userName;

    @Schema(description = "权限名称")
    private String roleName;
}

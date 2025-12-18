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
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 用户角色权限表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新用户角色权限表VO")
public class UserRolePutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户角色权限表")
    @NotBlank(message = "用户角色权限表主键不能为空")
    private String id;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "权限主键")
    private String roleId;

    @Schema(description = "权限失效时间")
    private LocalDateTime roleExpireTime;

    private List<String> userIdList;

}

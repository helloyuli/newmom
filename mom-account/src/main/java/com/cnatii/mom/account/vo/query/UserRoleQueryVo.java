package com.cnatii.mom.account.vo.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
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
@Schema(description = "用户角色权限表VO")
public class UserRoleQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)", example = "1")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)", example = "20")
    private Integer size;

    @Schema(description = "用户角色权限表")
    private String id;

    @Schema(description = "用户角色权限表列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "用户主键")
    private String userId;

    @Schema(description = "权限主键")
    private String roleId;

    @Schema(description = "权限到期类型,(1-一个月,2-三个月,3-六个月,4-一年)")
    private Integer roleExpireType;

    @Schema(description = "权限名称列表")
    private List<String> roleNameList;
}

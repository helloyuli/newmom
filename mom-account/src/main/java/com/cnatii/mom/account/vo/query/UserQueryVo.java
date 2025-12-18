package com.cnatii.mom.account.vo.query;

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
 * 用户表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "用户表VO")
@NoArgsConstructor
@AllArgsConstructor
public class UserQueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)", example = "1")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)", example = "20")
    private Integer size;

    @Schema(description = "用户序号")
    private String id;

    @Schema(description = "用户序号列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工号")
    private String workNo;

    @Schema(description = "姓名")
    private String name;
    @Schema(description = "用户类型")
    private Integer userType;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "考勤号")
    private String presentNum;

    @Schema(description = "部门序号")
    private String deptId;

    @Schema(description = "岗位序号")
    private String postId;

    @Schema(description = "部门负责人标志(0-否,1-是)")
    private Byte leaderFlag;

    @Schema(description = "账号状态(0-正常,1-禁用)")
    private Integer status;

    @Schema(description = "账号状态(0-正常,1-禁用)")
    private List<Integer> statusList;

    @Schema(description = "排除的角色id")
    private String neRoleId;

    @Schema(description = "角色id")
    private String roleId;

    @Schema(description = "菜单id")
    private String menuId;

    @Schema(description = "部门代码")
    private String deptCode;

    @Schema(description = "部门代码列表")
    private List<String> deptCodeList;

    @Schema(description = "岗位名称")
    private String postName;

    @Schema(description = "用户和姓名组合查询")
    private String combinedQuery;

    @Schema(description = "邮件备注")
    private String emailRemark;

}

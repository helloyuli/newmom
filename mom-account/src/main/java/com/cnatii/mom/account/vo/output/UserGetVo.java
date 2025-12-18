package com.cnatii.mom.account.vo.output;


import com.cnatii.mom.common.entity.vo.BasicVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 用户表VO
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "用户表VO")
public class UserGetVo extends BasicVO {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户序号")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工号")
    private String workNo;
    @Schema(description = "用户类型")
    private Integer userType;
    @Schema(description = "用户类型名称")
    private String userTypeName;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "姓名工号")
    private String nameWorkNo;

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

    /**
     * 离职日期
     */
    private LocalDate leavingDate;
    /**
     * 最后登录时间
     */
    private LocalDateTime lastLoginTime;

    @Schema(description = "管理员账号标志(0-否,1-是)")
    private Byte adminFlag;

    /**
     * 账号状态名称
     */
    private String statusName;

    /**
     * 部门名称
     */
    private String departmentName;

    /**
     * 岗位名称
     */
    private String postName;

    /**
     * 角色信息
     */
    private List<String> roleList;

    @Schema(description = "已有权限")
    private List<RoleGetVo> existsRoleList;

    @Schema(description = "可添加权限")
    private List<RoleGetVo> othersRoleList;

    @Schema(description = "权限失效时间")
    private LocalDateTime roleExpireTime;

    @Schema(description = "邮件备注")
    private String emailRemark;

    /**
     * 用户id
     */
    private String accountUserId;

    @Schema(description = "角色明细")
    private String roleStr;

    @Schema(description = "动态按钮类型")
    private Integer btnsStatus;

    /**
     * 给前端展示对应字段的，其他用处没有  (加工方案更改责任人)
     * @return
     */
    public String getAccountUserId() {
        accountUserId = id;
        return accountUserId;
    }
}

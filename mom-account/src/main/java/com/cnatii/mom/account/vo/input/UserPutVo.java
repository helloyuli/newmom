package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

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
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新用户表VO")
public class UserPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "用户序号", required = true)
    @NotBlank(message = "用户序号不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工号")
    private String workNo;
    @Schema(description = "用户类型")
    private Integer userType;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "考勤号")
    private String presentNum;

    @Schema(description = "密码")
    private String password;

    @Schema(description = "部门序号")
    private String deptId;

    @Schema(description = "岗位序号")
    private String postId;

    @Schema(description = "部门负责人标志 (0-否,1-是)")
    private Byte leaderFlag;

    @Schema(description = "账号状态(0-正常,1-禁用)")
    private Integer status;

    @Schema(description = "管理员账号标志(0-否,1-是)")
    private Byte adminFlag;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;
    /**
     * 角色主键列表
     */
    private List<String> roleList;

    @Schema(description = "邮件备注")
    private String emailRemark;

}

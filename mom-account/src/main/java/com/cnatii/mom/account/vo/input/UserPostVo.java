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
import java.time.LocalDate;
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
@Schema(description = "新增用户表VO")
public class UserPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    @Schema(description = "工号", required = true)
    @NotBlank(message = "工号不能为空")
    private String workNo;
    @Schema(description = "用户类型", required = true)
    private Integer userType;

    @Schema(description = "姓名", required = true)
    @NotBlank(message = "姓名不能为空")
    private String name;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "考勤号", required = true)
    private String presentNum;

    @Schema(description = "密码", required = true)
    private String password;

    /**
     * 邮箱
     */
    @Schema(description = "邮箱", required = true)
    private String email;

    @Schema(description = "部门序号", required = true)
    @NotBlank(message = "部门序号不能为空")
    private String deptId;

    @Schema(description = "岗位序号")
    private String postId;

    @Schema(description = "部门负责人标志")
    private Byte leaderFlag;

    @Schema(description = "账号状态(0-正常,1-禁用)", required = true)
    private Integer status;

    /**
     * 离职日期
     */
    private LocalDate leavingDate;

    @Schema(description = "管理员账号标志(0-否,1-是)", required = true)
    private Byte adminFlag;

    @Schema(description = "权限主键列表")
    private List<String> roleList;

    @Schema(description = "邮件备注")
    private String emailRemark;

}

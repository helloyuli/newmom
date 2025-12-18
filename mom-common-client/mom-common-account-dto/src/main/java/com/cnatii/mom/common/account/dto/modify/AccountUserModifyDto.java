package com.cnatii.mom.common.account.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 用户表DTO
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
public class AccountUserModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户序号
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 用户类型
     */
    private Integer userType;
    /**
     * 工号
     */
    private String workNo;

    /**
     * 姓名
     */
    private String name;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 考勤号
     */
    private String presentNum;

    /**
     * 密码
     */
    private String password;

    /**
     * 部门序号
     */
    private String deptId;

    /**
     * 岗位序号
     */
    private String postId;

    /**
     * 部门负责人标志
     */
    private Byte leaderFlag;

    /**
     * 账号状态(0-正常,1-禁用)
     */
    private Integer status;

    /**
     * 离职日期
     */
    private LocalDate leavingDate;

    /**
     * 管理员账号标志(0-否,1-是)
     */
    private Byte adminFlag;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 权限主键列表
     */
    private List<String> roleList;

    /**
     * 邮件备注
     */
    private String emailRemark;

}

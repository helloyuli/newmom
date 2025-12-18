package com.cnatii.mom.common.account.dto.view;

import com.cnatii.mom.common.entity.vo.BasicVO;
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
public class AccountUserViewDto extends BasicVO {

    @Serial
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
     * 工号
     */
    private String workNo;

    /**
     * 用户类型(0-域账号,1-普通账号，2-外部用户)
     * UserTypeEnum
     */
    private Integer userType;

    /**
     * 用户类型名称
     */
    private String userTypeName;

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
     * 最后登录时间
     */
    private LocalDateTime lastLoginTime;

    /**
     * 账号状态(0-正常,1-禁用) UserStatusEnum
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
     * 删除标识
     */
    private Boolean delFlag;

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


    private transient Object buttonConfig;

    /**
     * 角色信息
     */
    private List<String> roleList;


    /**
     * 已有权限
     * */
    private List<AccountRoleViewDto> existsRoleList;

    /**
     * 可添加权限
     * */
    private List<AccountRoleViewDto> othersRoleList;

    /**
     * 权限失效时间
     * */
    private LocalDateTime roleExpireTime;

    /**
     * 角色明细
     * */
    private String roleStr;


    /**
     * 用户id
     */
    private String accountUserId;

    /**
     * 姓名工号
     * */
    private String nameWorkNo;

    /**
     * 工号和姓名的组合查询
     */
    private String combinedQuery;

    /**
     * 邮件备注
     */
    private String emailRemark;

    /**
     * 动态按钮类型
     * */
    private Integer btnsStatus;
}

package com.cnatii.mom.account.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 用户表
 * </p>
 *
 * @author liyang
 * @since 2023-09-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class User extends TenantEntity {

    /**
     * 用户序号
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 用户类型(0-域账号,1-普通账号，2-外部用户)
     * UserTypeEnum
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

//    /**
//     * 手机号
//     */
//    private String phone;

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
     * 账号状态(0-正常,1-禁用,2-冻结)
     */
    private Integer status;
    /**
     * 离职日期
     */
    private LocalDate leavingDate;
    /**
     * 最后登录时间
     */
    private LocalDateTime lastLoginTime;

    /**
     * 管理员账号标志(0-否,1-是)
     */
    private Byte adminFlag;

    /**
     * 登录信息聚合
     */
    private String infoGather;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

    /**
     * 邮件备注
     */
    private String emailRemark;

}

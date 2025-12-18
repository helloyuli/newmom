package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.mybatis.typeHandler.BooleanToTinyintHandler;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂工位管理
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName(autoResultMap = true)
public class Worktion extends TenantEntity {

    /**
     * 吊挂工位表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 工位编号
     */
    private String worktionCode;

    /**
     * 工位名称
     */
    private String worktionName;

    /**
     * 工位状态(默认0:停用|1:启用)
     */
    @TableField(typeHandler = BooleanToTinyintHandler.class)
    private Boolean worktionStatus;

    /**
     * 部门ID
     */
    private String deptId;

    /**
     * 部门名称
     */
    private String deptName;

    /**
     * 部门编码
     */
    private String deptCode;

    /**
     * 登录员工ID
     */
    private String loginUserId;

    /**
     * 登录员工名称
     */
    private String loginUserName;

    /**
     * 登录员工工号
     */
    private String loginUserNo;

    /**
     * 设备类型ID
     */
    private String deviceTypeId;

    /**
     * 设备类型编号
     */
    private String deviceTypeCode;

    /**
     * 设备类型名称
     */
    private String deviceTypeName;
}

package com.cnatii.mom.common.hanger.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 吊挂工位管理DTO
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class HangerWorktionViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 吊挂工位表主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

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

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}

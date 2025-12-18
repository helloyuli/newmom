package com.cnatii.mom.common.hanger.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class HangerWorktionQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 吊挂工位表主键
     */
    private String id;

    /**
     * 吊挂工位表主键列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 工位编号
     */
    private String worktionCode;
    /**
     * 精准匹配
     */
    private String eqWorktionCode;

    /**
     * 工位名称
     */
    private String worktionName;
    /**
     * 精准匹配
     */
    private String eqWorktionName;

    /**
     * 工位状态(默认0:停用|1:启用)
     */
    private Boolean worktionStatus;

    /**
     * 部门ID
     */
    private String deptId;
    /**
     * 精准匹配
     */
    private String eqDeptId;

    /**
     * 部门名称
     */
    private String deptName;
    /**
     * 精准匹配
     */
    private String eqDeptName;

    /**
     * 部门编码
     */
    private String deptCode;
    /**
     * 精准匹配
     */
    private String eqDeptCode;

    /**
     * 登录员工ID
     */
    private String loginUserId;
    /**
     * 精准匹配
     */
    private String eqLoginUserId;

    /**
     * 登录员工名称
     */
    private String loginUserName;
    /**
     * 精准匹配
     */
    private String eqLoginUserName;

    /**
     * 登录员工工号
     */
    private String loginUserNo;
    /**
     * 精准匹配
     */
    private String eqLoginUserNo;

    /**
     * 设备类型ID
     */
    private String deviceTypeId;
    /**
     * 精准匹配
     */
    private String eqDeviceTypeId;

    /**
     * 设备类型编号
     */
    private String deviceTypeCode;
    /**
     * 精准匹配
     */
    private String eqDeviceTypeCode;

    /**
     * 设备类型名称
     */
    private String deviceTypeName;
    /**
     * 精准匹配
     */
    private String eqDeviceTypeName;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}

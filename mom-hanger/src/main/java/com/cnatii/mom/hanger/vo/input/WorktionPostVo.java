package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 吊挂工位管理VO
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增吊挂工位管理VO")
public class WorktionPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "工位编号")
    @NotBlank(message = "工位编号不能为空")
    private String worktionCode;

    @Schema(description = "工位名称")
    @NotBlank(message = "工位名称不能为空")
    private String worktionName;

    @Schema(description = "工位状态(默认0:停用|1:启用)")
    @NotNull(message = "工位状态不能为空")
    private Boolean worktionStatus;

    @Schema(description = "部门ID")
    @NotBlank(message = "部门ID不能为空")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "部门编码")
    private String deptCode;

    @Schema(description = "登录员工ID")
    private String loginUserId;

    @Schema(description = "登录员工名称")
    private String loginUserName;

    @Schema(description = "登录员工工号")
    private String loginUserNo;

    @Schema(description = "设备类型ID")
    private String deviceTypeId;

    @Schema(description = "设备类型编号")
    private String deviceTypeCode;

    @Schema(description = "设备类型名称")
    private String deviceTypeName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}

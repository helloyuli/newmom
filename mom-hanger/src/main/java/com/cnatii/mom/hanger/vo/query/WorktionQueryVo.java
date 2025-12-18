package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "吊挂工位管理VO")
public class WorktionQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "吊挂工位表主键")
    private String id;

    @Schema(description = "吊挂工位表主键列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "工位编号")
    private String worktionCode;

    @Schema(description = "工位名称")
    private String worktionName;

    @Schema(description = "工位状态(默认0:停用|1:启用)")
    private Boolean worktionStatus;

    @Schema(description = "部门ID")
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

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}

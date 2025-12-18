package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 班组人员表VO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "班组人员表VO")
public class WorkTeamPersonGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "前端需要的唯一值")
    private Integer key;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "code")
    private String code;

    @Schema(description = "name")
    private String name;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "班组管理表主键")
    private String workTeamId;
    @Schema(description = "班组管理")
    private String workTeamName;

    @Schema(description = "人员主键")
    private String personId;

    @Schema(description = "人员名称")
    private String personName;

    @Schema(description = "部门主键")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "组长标识(0-否 1-是)")
    private Boolean leaderFlag;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "组长名称")
    private String leaderPersonName;

}

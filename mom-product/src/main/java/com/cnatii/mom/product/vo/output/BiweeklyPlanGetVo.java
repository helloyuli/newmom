package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 双周计划表VO
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "双周计划表VO")
public class BiweeklyPlanGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "双周计划主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "车缝班组主键(产线主键)")
    private String hangerLineId;

    @Schema(description = "车缝班组code")
    private String hangerLineCode;

    @Schema(description = "车缝班组name")
    private String hangerLineName;

    @Schema(description = "计划总件数")
    private Integer plantNumber;

    @Schema(description = "计划创建(更新)时间")
    private LocalDate plantRefreshTime;

    @Schema(description = "已排计划截止日期")
    private LocalDate plantEndTime;

    @Schema(description = "计划类型  1-双周计划")
    private Integer plantType;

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

    @Schema(description = "部门班组id")
    private String deptId;

    @Schema(description = "部门班组名称")
    private String deptName;


}

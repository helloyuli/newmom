package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增班组人员表VO")
public class WorkTeamPersonPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "人员主键")
    @NotBlank(message = "人员主键不能为空")
    private String personId;

    @Schema(description = "人员名称")
//    @NotBlank(message = "人员名称不能为空")
    private String personName;

    @Schema(description = "部门主键")
    @NotBlank(message = "部门主键不能为空")
    private String deptId;

    @Schema(description = "部门名称")
//    @NotBlank(message = "部门名称不能为空")
    private String deptName;

    @Schema(description = "组长标识(0-否 1-是)")
//    @NotNull(message = "组长标识不能为空(0-否 1-是)")
    private Boolean leaderFlag;

}

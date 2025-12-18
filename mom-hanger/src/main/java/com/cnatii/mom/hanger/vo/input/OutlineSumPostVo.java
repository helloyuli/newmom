package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 线外报工统计表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-19
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增线外报工统计表VO")
public class OutlineSumPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "报工类型(1-单件流,2-包流)")
    @NotNull(message = "报工类型(1-单件流,2-包流)不能为空")
    private Integer reportType;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer printNextId;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "工段主键")
    @NotBlank(message = "工段主键不能为空")
    private String workshopId;

    @Schema(description = "工段编码")
    @NotBlank(message = "工段编码不能为空")
    private String workshopCode;

    @Schema(description = "工段名称")
    @NotBlank(message = "工段名称不能为空")
    private String workshopName;

    @Schema(description = "工序主键")
    @NotBlank(message = "工序主键不能为空")
    private String processId;

    @Schema(description = "工序编码")
    @NotBlank(message = "工序编码不能为空")
    private String processCode;

    @Schema(description = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    private String processName;

    @Schema(description = "报工部门主键")
    @NotBlank(message = "报工部门主键不能为空")
    private String reportDeptId;

    @Schema(description = "报工部门名称")
    @NotBlank(message = "报工部门名称不能为空")
    private String reportDeptName;

    @Schema(description = "报工人主键")
    @NotBlank(message = "报工人主键不能为空")
    private String reportPersonId;

    @Schema(description = "报工人工号")
    @NotBlank(message = "报工人工号不能为空")
    private String reportPersonWorkNo;

    @Schema(description = "报工人名称")
    @NotBlank(message = "报工人名称不能为空")
    private String reportPersonName;

    @Schema(description = "报工数量")
    @NotNull(message = "报工数量不能为空")
    private Integer reportNum;

    @Schema(description = "报工日期")
    @NotNull(message = "报工日期不能为空")
    private LocalDate reportDate;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}

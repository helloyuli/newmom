package com.cnatii.mom.report.vo.input;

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
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * <p>
 * 日件资产量报表VO
 * </p>
 *
 * @author WangY
 * @since 2024-09-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增日件资产量报表VO")
public class DailyAssetVolumePostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "产线ID")
    @NotBlank(message = "产线ID不能为空")
    private String lineId;

    @Schema(description = "产线编号")
    @NotBlank(message = "产线编号不能为空")
    private String lineCode;

    @Schema(description = "产线名称")
    @NotBlank(message = "产线名称不能为空")
    private String lineName;

    @Schema(description = "员工ID")
    @NotBlank(message = "员工ID不能为空")
    private String userId;

    @Schema(description = "员工考勤号")
    @NotBlank(message = "员工考勤号不能为空")
    private String userPresentNum;

    @Schema(description = "员工工号")
    @NotBlank(message = "员工工号不能为空")
    private String workNo;

    @Schema(description = "员工姓名")
    @NotBlank(message = "员工姓名不能为空")
    private String userName;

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

    @Schema(description = "工序库主键")
    @NotBlank(message = "工序库主键不能为空")
    private String processLibId;

    @Schema(description = "工序编码")
    @NotBlank(message = "工序编码不能为空")
    private String processLibCode;

    @Schema(description = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    private String processLibName;

    @Schema(description = "当日产量")
    @NotNull(message = "当日产量不能为空")
    private Integer dayNum;

    @Schema(description = "当日统计日期(年月日)")
    @NotNull(message = "当日统计日期(年月日)不能为空")
    private LocalDate dayDate;

    @Schema(description = "单价")
    @NotNull(message = "单价不能为空")
    private BigDecimal price;

    @Schema(description = "金额")
    @NotNull(message = "金额不能为空")
    private BigDecimal amount;

    @Schema(description = "考勤状态(0缺勤|1出勤)")
    private Boolean attendStatus;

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

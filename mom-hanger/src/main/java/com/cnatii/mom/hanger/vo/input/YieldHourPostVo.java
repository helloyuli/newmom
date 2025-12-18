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
 * 时段产量汇总表VO
 * </p>
 *
 * @author WangY
 * @since 2024-11-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增时段产量汇总表VO")
public class YieldHourPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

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

    @Schema(description = "产线ID")
    @NotBlank(message = "产线ID不能为空")
    private String lineId;

    @Schema(description = "产线编号")
    @NotBlank(message = "产线编号不能为空")
    private String lineCode;

    @Schema(description = "产线名称")
    @NotBlank(message = "产线名称不能为空")
    private String lineName;

    @Schema(description = "站位ID")
    @NotBlank(message = "站位ID不能为空")
    private String stationId;

    @Schema(description = "站位编号")
    @NotBlank(message = "站位编号不能为空")
    private String stationCode;

    @Schema(description = "站位名称")
    @NotBlank(message = "站位名称不能为空")
    private String stationName;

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

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "款式部位主键")
    @NotBlank(message = "款式部位主键不能为空")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    @NotBlank(message = "款式部位编码不能为空")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    @NotBlank(message = "款式部位名称不能为空")
    private String modelPartName;

    @Schema(description = "工序库主键")
    @NotBlank(message = "工序库主键不能为空")
    private String processLibId;

    @Schema(description = "工序编码")
    @NotBlank(message = "工序编码不能为空")
    private String processLibCode;

    @Schema(description = "工序名")
    @NotBlank(message = "工序名不能为空")
    private String processLibName;

    @Schema(description = "当前时段产量")
    @NotNull(message = "当前时段产量不能为空")
    private Integer hourNum;

    @Schema(description = "当日统计日期(年月日)")
    @NotNull(message = "当日统计日期(年月日)不能为空")
    private LocalDate dayDate;

    @Schema(description = "当日统计时间(仅到小时)")
    @NotNull(message = "当日统计时间(仅到小时)不能为空")
    private Integer dayTime;

    @Schema(description = "人机排位ID")
    @NotBlank(message = "人机排位ID不能为空")
    private String rankId;

    @Schema(description = "人机对应产线ID")
    @NotBlank(message = "人机对应产线ID不能为空")
    private String rankLineId;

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

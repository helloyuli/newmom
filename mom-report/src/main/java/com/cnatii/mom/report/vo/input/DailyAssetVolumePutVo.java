package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "更新日件资产量报表VO")
public class DailyAssetVolumePutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "员工ID")
    private String userId;

    @Schema(description = "员工考勤号")
    private String userPresentNum;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "员工姓名")
    private String userName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "工序库主键")
    private String processLibId;

    @Schema(description = "工序编码")
    private String processLibCode;

    @Schema(description = "工序名称")
    private String processLibName;

    @Schema(description = "当日产量")
    private Integer dayNum;

    @Schema(description = "当日统计日期(年月日)")
    private LocalDate dayDate;

    @Schema(description = "单价")
    private BigDecimal price;

    @Schema(description = "金额")
    private BigDecimal amount;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}

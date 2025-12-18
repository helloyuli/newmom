package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalTime;

/**
 * <p>
 * 看板数据维护VO
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增看板数据维护VO")
public class KanbanMaintainPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "产线主键")
    @NotBlank(message = "产线主键不能为空")
    private String lineId;

    @Schema(description = "产线名称")
    @NotBlank(message = "产线名称不能为空")
    private String lineName;

    @Schema(description = "状态(0未维护；1已维护)")
    @NotNull(message = "状态(0未维护；1已维护)不能为空")
    private Boolean status;

    @Schema(description = "出勤人数")
    @NotNull(message = "出勤人数不能为空")
    private Integer attendance;

    @Schema(description = "生成的维护日期")
    private LocalDate maintainDate;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "上班开始时间")
    private LocalTime workStartTime;

    @Schema(description = "上班结束时间")
    private LocalTime workEndTime;

    @Schema(description = "计算效率人员")
    private Integer efficiencyPersonnel;

    @Schema(description = "应到人数")
    private Integer arrivePersonnel;

    @Schema(description = "实到人数")
    private Integer actualArrivalsPersonnel;

}

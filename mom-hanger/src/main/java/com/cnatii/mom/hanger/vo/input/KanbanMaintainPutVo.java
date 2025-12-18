package com.cnatii.mom.hanger.vo.input;

import com.cnatii.mom.hanger.vo.output.KanbanMaintainDetailGetVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;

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
@Schema(description = "更新看板数据维护VO")
public class KanbanMaintainPutVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "产线主键")
    private String lineId;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "状态(0未维护；1已维护)")
    private Boolean status;

    @Schema(description = "出勤人数")
    private Integer attendance;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "生成的维护日期")
    private LocalDate maintainDate;

    @Schema(description = "明细")
    private List<KanbanMaintainDetailPutVo> detailList;

    @Schema(description = "上班时间code")
    private Integer timeCode;

    @Schema(description = "上班工时")
    private Integer workTime;

    @Schema(description = "部门id")
    private String deptId;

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

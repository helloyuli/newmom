package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;

/**
 * <p>
 * 看板数据维护明细VO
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
@Schema(description = "新增看板数据维护明细VO")
public class KanbanMaintainDetailPostVo implements Serializable {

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

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式代码")
    @NotBlank(message = "款式代码不能为空")
    private String modelCode;

    @Schema(description = "品类ID")
    private String styleClassifyId;

    @Schema(description = "品类名称")
    private String styleClassifyName;

    @Schema(description = "分配数")
    @NotNull(message = "分配数不能为空")
    private Integer allotmentQuantity;

    @Schema(description = "计划数")
    @NotNull(message = "计划数不能为空")
    private Integer plannedQuantity;

    @Schema(description = "日目标数")
    @NotNull(message = "日目标数不能为空")
    private Integer dailyTargetQuantity;

    @Schema(description = "后道入库数")
    @NotNull(message = "后道入库数不能为空")
    private Integer afterStorageQuantity;

    @Schema(description = "包装完成数")
    @NotNull(message = "包装完成数不能为空")
    private Integer packingQuantity;

    @Schema(description = "返修次数")
    private Integer repairQuantity;

    @Schema(description = "返修率小于")
    private Integer repairRateQuantity;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "单件用时分钟 SAH")
    @NotBlank(message = "单件用时分钟 SAH不能为空")
    private BigDecimal pieceMinute;

    @Schema(description = "上班开始时间")
    private LocalTime workStartTime;

    @Schema(description = "上班结束时间")
    private LocalTime workEndTime;

    @Schema(description = "出勤人数")
    private Integer attendance;

    @Schema(description = "部门id")
    private String deptId;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "计算效率人员")
    private Integer efficiencyPersonnel;

    @Schema(description = "应到人数")
    private Integer arrivePersonnel;

    @Schema(description = "实到人数")
    private Integer actualArrivalsPersonnel;
}

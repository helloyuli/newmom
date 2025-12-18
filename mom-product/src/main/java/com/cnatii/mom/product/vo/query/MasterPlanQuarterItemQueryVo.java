package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 主计划-季度计划明细VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "主计划-季度计划明细VO")
public class MasterPlanQuarterItemQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主计划表主键id")
    private String id;

    @Schema(description = "主计划表主键id列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "生产订单号")
    private String productionNumber;

    @Schema(description = "季度计划ID")
    private String masterPlanQuarterId;

    @Schema(description = "班组主键")
    private String teamId;

    @Schema(description = "班组名称")
    private String teamName;

    @Schema(description = "班组分配数量")
    private Integer teamAllocationNum;

    @Schema(description = "计划上线日期")
    private LocalDate planLaunchDate;

    @Schema(description = "实际上线日期")
    private LocalDate actualLaunchDate;

    @Schema(description = "目标日产量")
    private Integer dailyTargetOutput;

    @Schema(description = "生产周期/天")
    private Integer productionCycle;

    @Schema(description = "计划（理论）下线日期")
    private LocalDate planOfflineDate;

    @Schema(description = "实际下线日期")
    private LocalDate actualOfflineDate;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}

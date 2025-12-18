package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 配套日产量报表VO
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "配套日产量报表VO")
public class MatchingDaySummaryQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "配套日产量报表主键")
    private String id;

    @Schema(description = "配套日产量报表主键列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "部门名称")
    private String deptName;

    @Schema(description = "部门id")
    private String deptId;

    @Schema(description = "日期")
    private LocalDate dayDate;

    @Schema(description = "车缝WIP")
    private Integer sewingWip;

    @Schema(description = "配套WIP")
    private Integer supportingWip;

    @Schema(description = "裁剪WIP")
    private Integer cuttingWip;

    @Schema(description = "车缝WIP天数")
    private BigDecimal sewingWipDays;

    @Schema(description = "配送数")
    private Integer deliveryQuantity;

    @Schema(description = "总配套数")
    private Integer totalDeliveryQuantity;

    @Schema(description = "车缝完成数")
    private Integer sewingCompleted;

    @Schema(description = "总车缝完成数")
    private Integer totalSewingCompleted;

    @Schema(description = "裁剪完成数")
    private Integer cropCompleted;

    @Schema(description = "日目标量")
    private Integer solarScalar;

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

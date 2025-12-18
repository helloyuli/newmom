package com.cnatii.mom.pdm.vo.query;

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
 * 排产计划主表VO
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "排产计划主表VO")
public class SchedulingPlanQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "排产计划主键")
    private String id;

    @Schema(description = "排产计划主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "班组主键列表")
    private List<String> workTeamIdList;

    @Schema(description = "班组code")
    private String workTeamCode;

    @Schema(description = "班组name")
    private String workTeamName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "打样任务主键")
    private String samplingTaskId;

    @Schema(description = "计划创建(更新)时间")
    private LocalDate plantRefreshTime;

    @Schema(description = "已排计划开始日期")
    private LocalDate plantStartTime;

    @Schema(description = "已排计划截止日期")
    private LocalDate plantEndTime;

    @Schema(description = "是否最新(0-否 1-是  默认0)")
    private Boolean lastStatus;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "计划上线日期查询范围")
    private List<LocalDate> planLaunchDateList;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "季度")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段")
    private String stageDictionaryDetailCode;

    @Schema(description = "品牌")
    private String brandId;

    @Schema(description = "品牌列表")
    private List<String> brandIdList;

    @Schema(description = "季度列表")
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "阶段列表")
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "样衣交期")
    private List<LocalDate> deliveryDateList;

}

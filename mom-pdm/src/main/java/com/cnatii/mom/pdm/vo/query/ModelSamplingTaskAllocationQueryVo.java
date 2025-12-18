package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式打样任务缝制分配VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式打样任务缝制分配VO")
public class ModelSamplingTaskAllocationQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式主键列表")
    private List<String> modelIdList;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "品类主键名称")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "打样任务id集合")
    private List<String> sampleingTaskIdList;

    @Schema(description = "班组主键")
    private String workTeamId;

    @Schema(description = "班组名称")
    private String workTeamName;

    @Schema(description = "人员主键")
    private String personId;

    @Schema(description = "缝制班组设置")
    private List<String> personIdList;

    @Schema(description = "人均日产量")
    private BigDecimal dailyProduction;

    @Schema(description = "分配数量")
    private Integer allocationQuantity;

    @Schema(description = "计划日产量")
    private BigDecimal planDailyProduction;

    @Schema(description = "计划天数")
    private Integer planDays;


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

    @Schema(description = "缝制阶段标识(0-待排产，1-待生产，2-生产中，3-已完成)")
    private String sewingStageFlag;

}

package com.cnatii.mom.product.vo.query;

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
 * 主计划表订单明细表VO
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "主计划表订单明细表VO")
public class MasterPlanItemQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主计划表订单明细主键id")
    private String id;

    @Schema(description = "主计划表订单明细主键id列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "车缝班组主键(产线主键)")
    private String hangerLineId;

    @Schema(description = "车缝班组code")
    private String hangerLineCode;

    @Schema(description = "车缝班组name")
    private String hangerLineName;

    @Schema(description = "待排产订单池主表合并id")
    private String waitOrderPoolId;

    @Schema(description = "主计划id")
    private String masterPlanId;

    @Schema(description = "销售订单id")
    private String orderId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "SAH")
    private BigDecimal sah;

    @Schema(description = "计划状态(1-计划中 2-执行中  4-完成)")
    private Integer planStatus;

    @Schema(description = "订单总数")
    private Integer totalOrderNum;

    @Schema(description = "完成订单数量")
    private Integer completeOrderNum;

    @Schema(description = "预下单已排(开始)数量")
    private Integer startOrderNum;

    @Schema(description = "预排产总数量")
    private Integer totalBudgetOrderNum;

    @Schema(description = "分配数量")
    private Integer allocationNum;

    @Schema(description = "预留产量比例")
    private BigDecimal reserveRatio;

    @Schema(description = "原计划目标产量")
    private Integer beforePlanTargetNum;

    @Schema(description = "调整后计划目标产量")
    private Integer afterPlanTargetNum;

    @Schema(description = "十小时计划效率")
    private BigDecimal efficiency;

    @Schema(description = "计划生产天数")
    private BigDecimal productDay;

    @Schema(description = "计划上线日期")
    private Integer planLaunchDate;

    @Schema(description = "计划下线日期")
    private Integer planOfflineDate;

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

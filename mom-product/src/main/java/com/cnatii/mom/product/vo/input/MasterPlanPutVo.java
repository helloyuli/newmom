package com.cnatii.mom.product.vo.input;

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
import java.util.List;

/**
 * <p>
 * 主计划表VO
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新主计划表VO")
public class MasterPlanPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主计划表主键id")
//    @NotBlank(message = "主计划表主键id不能为空")
    private String id;

    @Schema(description = "主计划表主键id")
//    @NotBlank(message = "主计划表主键id不能为空")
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
    private LocalDate planLaunchDate;

    @Schema(description = "计划下线日期")
    private LocalDate planOfflineDate;

    @Schema(description = "组合查询数据")
    private String selectParam;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    /**
     * 产线班组人数
     */
    @Schema(description = "产线班组人数")
    private Integer peopleNumber;

    @Schema(description = "锁定状态 0-未锁定  1-锁定中")
    private Integer lockState;

    @Schema(description = "排序序号")
    private Integer sortNum;



    @Schema(description = "实际产量(上一天)")
    private Integer actualTargetNum;


    @Schema(description = "剩余产量")
    private Integer remainingNum;


    @Schema(description = "剩余天数")
    private Integer remainingDays ;


    @Schema(description = "实际天数")
    private BigDecimal actualDay;

    @Schema(description = "计划效率")
    private BigDecimal planeEfficiency;

    @Schema(description = "调整后效率")
    private BigDecimal adjustEfficiency;

    @Schema(description = "总完成订单数量")
    private Integer totalCompleteOrderNum;
}

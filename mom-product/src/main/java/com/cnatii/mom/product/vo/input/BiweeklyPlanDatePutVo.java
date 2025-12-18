package com.cnatii.mom.product.vo.input;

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
import java.util.List;

/**
 * <p>
 * 双周计划日期关联表VO
 * </p>
 *
 * @author hcy
 * @since 2024-01-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新双周计划日期关联表VO")
public class BiweeklyPlanDatePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "双周计划明细主键")
//    @NotBlank(message = "双周计划明细主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "双周计划主键")
    private String productBiweeklyPlanId;

    @Schema(description = "日期计划总件数")
    private Integer datePlantNumber;

    @Schema(description = "计划时间")
    private LocalDate plantTime;

    @Schema(description = "星期 1,2..,7")
    private Integer week;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    /**
     * 目标产量
     */
    @Schema(description = "目标产量")
    private Integer targetNumber;


    @Schema(description = "排产日期列表")
    private List<LocalDate> plantTimeList;

    @Schema(description = "产线id--->新增处理需要")
    private String hangerLineId;

    @Schema(description = "部门id")
    private String deptId;

    @Schema(description = "款式id")
    private String styleId;

    @Schema(description = "裁剪单主键")
    private String instructFormId;

    @Schema(description = "预排产明细id")
    private String productBiweeklyPlanItemId;
}

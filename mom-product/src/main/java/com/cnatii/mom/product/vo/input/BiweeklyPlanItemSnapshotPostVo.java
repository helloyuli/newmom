package com.cnatii.mom.product.vo.input;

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

/**
 * <p>
 * 双周计划明细表推送副本VO
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增双周计划明细表推送副本VO")
public class BiweeklyPlanItemSnapshotPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "双周计划主键")
    @NotBlank(message = "双周计划主键不能为空")
    private String productBiweeklyPlanId;

    @Schema(description = "双周计划日期关联主键")
    @NotBlank(message = "双周计划日期关联主键不能为空")
    private String productBiweeklyPlanDateId;

    @Schema(description = "关联的顺序号主键")
    @NotBlank(message = "关联的顺序号主键不能为空")
    private String instructFormCropSortId;

    @Schema(description = "工作指令单主键id")
    @NotBlank(message = "工作指令单主键id不能为空")
    private String productInstructFormId;

    @Schema(description = "车缝班组主键(产线主键)")
    @NotBlank(message = "车缝班组主键(产线主键)不能为空")
    private String hangerLineId;

    @Schema(description = "车缝班组code")
    @NotBlank(message = "车缝班组code不能为空")
    private String hangerLineCode;

    @Schema(description = "车缝班组name")
    @NotBlank(message = "车缝班组name不能为空")
    private String hangerLineName;

    @Schema(description = "部门班组ID")
    @NotBlank(message = "部门班组ID不能为空")
    private String deptId;

    @Schema(description = "部门班组Name")
    @NotBlank(message = "部门班组Name不能为空")
    private String deptName;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式code")
    @NotBlank(message = "款式code不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色(货号颜色)")
    @NotBlank(message = "颜色(货号颜色)不能为空")
    private String colour;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer serialNumber;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "计划总件数")
    @NotNull(message = "计划总件数不能为空")
    private Integer number;

    @Schema(description = "计划时间")
    @NotNull(message = "计划时间不能为空")
    private LocalDate plantTime;

    @Schema(description = "实际配送时间(车间配送时间)")
    @NotNull(message = "实际配送时间(车间配送时间)不能为空")
    private LocalDate realityDeliveryTime;

    @Schema(description = "模板配送时间(同模板配送状态)")
    @NotNull(message = "模板配送时间(同模板配送状态)不能为空")
    private LocalDate templateDeliveryTime;

    @Schema(description = "星期 1,2..,7")
    @NotNull(message = "星期 1,2..,7不能为空")
    private Integer week;

    @Schema(description = "已做状态(0-否  1-是) -- > 裁片配送至挂片站即为已做状态")
    @NotNull(message = "已做状态(0-否  1-是) -- > 裁片配送至挂片站即为已做状态不能为空")
    private Integer completeStatus;

    @Schema(description = "配送状态(0-待模板配送,1-待车间配送,2-已配送)")
    @NotNull(message = "配送状态(0-待模板配送,1-待车间配送,2-已配送)不能为空")
    private Boolean deliveryStatus;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String memo;

    @Schema(description = "备注选择")
    @NotBlank(message = "备注选择不能为空")
    private String memoSelect;

    @Schema(description = "印绣花回复")
    @NotBlank(message = "印绣花回复不能为空")
    private String yxhReply;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}

package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 核算明细表VO
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增核算明细表VO")
public class AccountingDetailPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "月份")
    @NotBlank(message = "月份不能为空")
    private String month;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "业务分类")
    @NotBlank(message = "业务分类不能为空")
    private String brandName;

    @Schema(description = "款式")
    @NotBlank(message = "款式不能为空")
    private String styleClassifyName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "单件加工费")
    private BigDecimal singleFee;

    @Schema(description = "订单总数量")
    @NotNull(message = "订单总数量不能为空")
    private Long orderNum;

    @Schema(description = "系统订单总数量")
    @NotNull(message = "系统订单总数量不能为空")
    private Long systemOrderNum;

    @Schema(description = "差异")
    @NotNull(message = "差异不能为空")
    private Long difference;

    @Schema(description = "裁剪平均工价")
    @NotNull(message = "裁剪平均工价不能为空")
    private BigDecimal averageCuttingLaborPrice;

    @Schema(description = "包装平均工价")
    @NotNull(message = "包装平均工价不能为空")
    private BigDecimal averagePackagingLaborPrice;

    @Schema(description = "车缝平均工价")
    @NotNull(message = "车缝平均工价不能为空")
    private BigDecimal averageSewingLaborPrice;

    @Schema(description = "充绒平均工价")
    @NotNull(message = "充绒平均工价不能为空")
    private BigDecimal averageDownFillingLaborPrice;

    @Schema(description = "大烫平均工价")
    @NotNull(message = "大烫平均工价不能为空")
    private BigDecimal averageLargeIroningLaborPrice;

    @Schema(description = "模板机平均工价")
    @NotNull(message = "模板机平均工价不能为空")
    private BigDecimal averageTemplateMachineLaborPrice;

    @Schema(description = "线外平均工价")
    @NotNull(message = "线外平均工价不能为空")
    private BigDecimal averageOffLineLaborPrice;

    @Schema(description = "车捆条平均工价")
    @NotNull(message = "车捆条平均工价不能为空")
    private BigDecimal averageSeamingBindingLaborPrice;

    @Schema(description = "验片平均工价")
    @NotNull(message = "验片平均工价不能为空")
    private BigDecimal averageInspectionLaborPrice;

    @Schema(description = "补片平均工价")
    @NotNull(message = "补片平均工价不能为空")
    private BigDecimal averagePatchworkLaborPrice;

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

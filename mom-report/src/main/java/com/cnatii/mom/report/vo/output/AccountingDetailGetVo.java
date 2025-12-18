package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "核算明细表VO")
public class AccountingDetailGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "月份")
    private String month;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "业务分类")
    private String brandName;

    @Schema(description = "款式")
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
    private Long orderNum;

    @Schema(description = "系统订单总数量")
    private Long systemOrderNum;

    @Schema(description = "差异")
    private Long difference;

    @Schema(description = "裁剪平均工价")
    private BigDecimal averageCuttingLaborPrice;

    @Schema(description = "包装平均工价")
    private BigDecimal averagePackagingLaborPrice;

    @Schema(description = "车缝平均工价")
    private BigDecimal averageSewingLaborPrice;

    @Schema(description = "充绒平均工价")
    private BigDecimal averageDownFillingLaborPrice;

    @Schema(description = "大烫平均工价")
    private BigDecimal averageLargeIroningLaborPrice;

    @Schema(description = "模板机平均工价")
    private BigDecimal averageTemplateMachineLaborPrice;

    @Schema(description = "线外平均工价")
    private BigDecimal averageOffLineLaborPrice;

    @Schema(description = "车捆条平均工价")
    private BigDecimal averageSeamingBindingLaborPrice;

    @Schema(description = "验片平均工价")
    private BigDecimal averageInspectionLaborPrice;

    @Schema(description = "补片平均工价")
    private BigDecimal averagePatchworkLaborPrice;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "品牌大类")
    private String brandCategories;

    @Schema(description = "订单类别")
    private String orderCategory;

    @Schema(description = "工价内汇总")
    private BigDecimal wagesInSummary;

    @Schema(description = "工价外汇总")
    private BigDecimal wagesOutSummary;

    @Schema(description = "计件合计")
    private BigDecimal totalPieceRate;

    @Schema(description = "加工费总额")
    private BigDecimal totalProcessingFee;

    @Schema(description = "标准比例")
    private String standardRatio;

    @Schema(description = "标准工资")
    private BigDecimal standardWage;

    @Schema(description = "差异工资")
    private BigDecimal differentialSalary;

    @Schema(description = "单件差异")
    private BigDecimal singleDifferential;

}

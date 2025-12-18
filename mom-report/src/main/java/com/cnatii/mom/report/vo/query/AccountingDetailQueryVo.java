package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 核算明细表VO
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "核算明细表VO")
public class AccountingDetailQueryVo extends CommonQueryVo implements Serializable {

    @Serial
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

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}

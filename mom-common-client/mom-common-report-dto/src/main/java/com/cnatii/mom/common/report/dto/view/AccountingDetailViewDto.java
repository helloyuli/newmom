package com.cnatii.mom.common.report.dto.view;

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
 * 核算明细表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AccountingDetailViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 月份
     */
    private String month;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 业务分类
     */
    private String brandName;

    /**
     * 款式
     */
    private String styleClassifyName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;
    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;
    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;
    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;
    /**
     * 单件加工费
     */
    private BigDecimal singleFee;

    /**
     * 订单总数量
     */
    private Long orderNum;

    /**
     * 系统订单总数量
     */
    private Long systemOrderNum;

    /**
     * 差异
     */
    private Long difference;

    /**
     * 裁剪平均工价
     */
    private BigDecimal averageCuttingLaborPrice;

    /**
     * 包装平均工价
     */
    private BigDecimal averagePackagingLaborPrice;

    /**
     * 车缝平均工价
     */
    private BigDecimal averageSewingLaborPrice;

    /**
     * 充绒平均工价
     */
    private BigDecimal averageDownFillingLaborPrice;

    /**
     * 大烫平均工价
     */
    private BigDecimal averageLargeIroningLaborPrice;

    /**
     * 模板机平均工价
     */
    private BigDecimal averageTemplateMachineLaborPrice;

    /**
     * 线外平均工价
     */
    private BigDecimal averageOffLineLaborPrice;

    /**
     * 车捆条平均工价
     */
    private BigDecimal averageSeamingBindingLaborPrice;

    /**
     * 验片平均工价
     */
    private BigDecimal averageInspectionLaborPrice;

    /**
     * 补片平均工价
     */
    private BigDecimal averagePatchworkLaborPrice;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 品牌大类
     */
    private String brandCategories;


    /**
     * 订单类别
     */
    private String orderCategory;

    /**
     * 工价内汇总
     */
    private BigDecimal wagesInSummary;

    /**
     * 工价外汇总
     */
    private BigDecimal wagesOutSummary;

    /**
     * 计件合计
     */
    private BigDecimal totalPieceRate;

    /**
     * 加工费总额
     */
    private BigDecimal totalProcessingFee;

    /**
     * 标准比例
     */
    private BigDecimal standardRatio;

    /**
     * 标准工资
     */
    private BigDecimal standardWage;

    /**
     * 差异工资
     */
    private BigDecimal differentialSalary;

    /**
     * 单件差异
     */
    private BigDecimal singleDifferential;

}

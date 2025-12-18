package com.cnatii.mom.report.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 核算明细表
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AccountingDetail extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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


}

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
 * 个税附加专项扣除表
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class IndividualTaxDeductions extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 排序号
     */
    private Integer sortNumber;


    /**
     * 工号
     */
    private String workNo;


    /**
     * 姓名
     */
    private String name;

    /**
     * 工号，姓名组合字段
     */
    private String workNoName;

    /**
     * 子女教育
     */
    private BigDecimal childrenEducation;


    /**
     * 继续教育
     */
    private BigDecimal continuingEducation;


    /**
     * 大病医疗
     */
    private BigDecimal majorMedicalExpenses;


    /**
     * 住房贷款利息
     */
    private BigDecimal housingLoanInterest;


    /**
     * 住房租金
     */
    private BigDecimal housingRent;


    /**
     * 赡养老人
     */
    private BigDecimal supportForElderly;


    /**
     * 企业年金
     */
    private BigDecimal corporateAnnuity;


    /**
     * 商业健康保险
     */
    private BigDecimal commercialHealthInsurance;


    /**
     * 递延养老保险
     */
    private BigDecimal deferredPension;


    /**
     * 婴幼儿照护
     */
    private BigDecimal infantCare;


    /**
     * 其它扣除
     */
    private BigDecimal otherDeductions;


    /**
     * 合计扣除
     */
    private BigDecimal totalDeductions;


    /**
     * 导入日期
     */
    private String importDate;


}

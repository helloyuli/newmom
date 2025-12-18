package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 个税附加专项扣除表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class IndividualTaxDeductionsQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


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

    /**
     * 创建人
     */
    private String creator;


    /**
     * 创建人名称
     */
    private String createName;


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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}

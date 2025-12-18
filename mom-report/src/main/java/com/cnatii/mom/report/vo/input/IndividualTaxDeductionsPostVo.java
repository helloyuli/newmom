package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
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
 * 个税附加专项扣除表VO
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增个税附加专项扣除表VO")
public class IndividualTaxDeductionsPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "排序号")
    private Integer sortNumber;

    @Schema(description = "工号")
    private String workNo;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "子女教育")
    private BigDecimal childrenEducation;

    @Schema(description = "继续教育")
    private BigDecimal continuingEducation;

    @Schema(description = "大病医疗")
    private BigDecimal majorMedicalExpenses;

    @Schema(description = "住房贷款利息")
    private BigDecimal housingLoanInterest;

    @Schema(description = "住房租金")
    private BigDecimal housingRent;

    @Schema(description = "赡养老人")
    private BigDecimal supportForElderly;

    @Schema(description = "企业年金")
    private BigDecimal corporateAnnuity;

    @Schema(description = "商业健康保险")
    private BigDecimal commercialHealthInsurance;

    @Schema(description = "递延养老保险")
    private BigDecimal deferredPension;

    @Schema(description = "婴幼儿照护")
    private BigDecimal infantCare;

    @Schema(description = "其它扣除")
    private BigDecimal otherDeductions;

    @Schema(description = "合计扣除")
    private BigDecimal totalDeductions;

}

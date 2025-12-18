package com.cnatii.mom.report.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "个税附加专项扣除表VO")
public class IndividualTaxDeductionsQueryVo extends CommonQueryVo implements Serializable {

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

    @Schema(description = "排序号")
    private Integer sortNumber;

    @Schema(description = "工号")
    private String workNo;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "工号，姓名组合字段")
    private String workNoName;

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

    @Schema(description = "导入日期")
    private String importDate;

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

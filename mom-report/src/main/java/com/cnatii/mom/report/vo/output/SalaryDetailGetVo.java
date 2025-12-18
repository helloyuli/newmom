package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 财务工资表VO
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
@Schema(description = "财务工资表VO")
public class SalaryDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "排序号")
    private Integer sortNumber;

    @Schema(description = "工号")
    private String workNo;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "月份")
    private String month;

    @Schema(description = "标记类型")
    private String salaryType;

    @Schema(description = "部门")
    private String dept;

    @Schema(description = "月度标准")
    private BigDecimal monthlyStandard;

    @Schema(description = "缺勤扣薪")
    private BigDecimal absenteeismPayCut;

    @Schema(description = "计件工资")
    private BigDecimal pieceworkPay;

    @Schema(description = "保底补贴")
    private BigDecimal guaranteedMinimumSubsidy;

    @Schema(description = "产值抽成")
    private BigDecimal outputValueCommission;

    @Schema(description = "代事业部补贴")
    private BigDecimal departmentalSubsidy;

    @Schema(description = "工龄奖")
    private BigDecimal seniorityBonus;

    @Schema(description = "婚假及丧假补贴")
    private BigDecimal marriageBereavementLeaveAllowance;

    @Schema(description = "伙食补贴")
    private BigDecimal mealAllowance;

    @Schema(description = "绩效考核奖")
    private BigDecimal performanceEvaluationAward;

    @Schema(description = "技能津贴")
    private BigDecimal skillAllowance;

    @Schema(description = "满勤奖")
    private BigDecimal fullAttendanceBonus;

    @Schema(description = "代扣社会保险")
    private BigDecimal socialInsuranceWithheld;

    @Schema(description = "计件汇总")
    private BigDecimal pieceworkSummary;

    @Schema(description = "ESG基本工资")
    private BigDecimal esgBaseSalary;

    @Schema(description = "带薪假工资")
    private BigDecimal paidLeaveSalary;

    @Schema(description = "ESG加班工资")
    private BigDecimal esgOvertimePay;

    @Schema(description = "计件考核")
    private BigDecimal pieceworkAssessment;

    @Schema(description = "工资总额")
    private BigDecimal totalSalary;

    @Schema(description = "应发合计")
    private BigDecimal totalAmountDue;

    @Schema(description = "个税")
    private BigDecimal individualIncomeTax;

    @Schema(description = "宿舍费")
    private BigDecimal dormitoryFee;

    @Schema(description = "行政考核扣")
    private BigDecimal administrativeEvaluationDeduction;

    @Schema(description = "实发工资")
    private BigDecimal netSalary;

    @Schema(description = "银行账号")
    private String bankAccountNumber;

    @Schema(description = "签名")
    private String signature;

    @Schema(description = "导入日期")
    private String importDate;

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


}

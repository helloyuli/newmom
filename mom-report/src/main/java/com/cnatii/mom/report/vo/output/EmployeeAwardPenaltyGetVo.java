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
 * 员工奖罚表VO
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
@Schema(description = "员工奖罚表VO")
public class EmployeeAwardPenaltyGetVo implements Serializable {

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

    @Schema(description = "部门全称")
    private String departmentFullName;

    @Schema(description = "A001补退社保")
    private BigDecimal a001SocialInsurance;

    @Schema(description = "A002产值抽成")
    private BigDecimal a002OutputValueCommission;

    @Schema(description = "A003冲负数")
    private BigDecimal a003NegativeNumber;

    @Schema(description = "A004春节路费补贴")
    private BigDecimal a004SpringFestivalTravel;

    @Schema(description = "A005代事业部补贴")
    private BigDecimal a005DepartmentalSubsidy;

    @Schema(description = "A006带薪休假")
    private BigDecimal a006PaidVacation;

    @Schema(description = "A007返厂奖金")
    private BigDecimal a007ReturnFactoryBonus;

    @Schema(description = "A008房租补贴")
    private BigDecimal a008RentalSubsidy;

    @Schema(description = "A009工龄奖")
    private BigDecimal a009SeniorityBonus;

    @Schema(description = "A011婚假及丧假补贴")
    private BigDecimal a011MarriageBereavementLeaveAllowance;

    @Schema(description = "A012伙食补贴")
    private BigDecimal a012MealAllowance;

    @Schema(description = "A013绩效考核奖")
    private BigDecimal a013PerformanceEvaluationAward;

    @Schema(description = "A014技能津贴")
    private BigDecimal a014SkillAllowance;

    @Schema(description = "A015加班工资")
    private BigDecimal a015OvertimePay;

    @Schema(description = "A016满勤奖")
    private BigDecimal a016FullAttendanceBonus;

    @Schema(description = "A017年终奖金")
    private BigDecimal a017YearEndBonus;

    @Schema(description = "A018培训补贴")
    private BigDecimal a018TrainingSubsidy;

    @Schema(description = "A019尾牙补贴")
    private BigDecimal a019TailToothSubsidy;

    @Schema(description = "A020行政考核奖")
    private BigDecimal a020AdministrativeEvaluationAward;

    @Schema(description = "A021学费补贴")
    private BigDecimal a021TuitionSubsidy;

    @Schema(description = "A022招工奖励")
    private BigDecimal a022RecruitmentReward;

    @Schema(description = "A023工艺补贴")
    private BigDecimal a023ProcessSubsidy;

    @Schema(description = "A024出差补贴")
    private BigDecimal a024BusinessTripSubsidy;

    @Schema(description = "B001补料责任落实")
    private BigDecimal b001MaterialResponsibility;

    @Schema(description = "B002补领厂服成本")
    private BigDecimal b002UniformCost;

    @Schema(description = "B003冲负数责任落实")
    private BigDecimal b003NegativeNumberResponsibility;

    @Schema(description = "B004纯净水")
    private BigDecimal b004PurifiedWaterCost;

    @Schema(description = "B005代扣社会保险")
    private BigDecimal b005SocialInsuranceWithheld;

    @Schema(description = "B006代扣住房公积金")
    private BigDecimal b006HousingFundWithheld;

    @Schema(description = "B007固定餐")
    private BigDecimal b007FixedMealCost;

    @Schema(description = "B008绩效考核扣")
    private BigDecimal b008PerformanceEvaluationDeduction;

    @Schema(description = "B009考勤考核")
    private BigDecimal b009AttendanceEvaluation;

    @Schema(description = "B010扣预付工资")
    private BigDecimal b010AdvanceSalaryDeduction;

    @Schema(description = "B011宿舍费")
    private BigDecimal b011DormitoryFee;

    @Schema(description = "B012行政考核扣")
    private BigDecimal b012AdministrativeEvaluationDeduction;

    @Schema(description = "B013原残责任落实")
    private BigDecimal b013DefectiveMaterialResponsibility;

    @Schema(description = "责任落实")
    private String accountabilityImplementation;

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

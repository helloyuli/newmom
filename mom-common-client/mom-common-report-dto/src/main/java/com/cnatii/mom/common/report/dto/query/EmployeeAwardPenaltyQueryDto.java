package com.cnatii.mom.common.report.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 员工奖罚表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class EmployeeAwardPenaltyQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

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
     * 工号名称组合字段
     */
    private String workNoName;


    /**
     * 部门全称
     */
    private String departmentFullName;


    /**
     * A001补退社保
     */
    private BigDecimal a001SocialInsurance;

    /**
     * A002产值抽成
     */
    private BigDecimal a002OutputValueCommission;

    /**
     * A003冲负数
     */
    private BigDecimal a003NegativeNumber;

    /**
     * A004春节路费补贴
     */
    private BigDecimal a004SpringFestivalTravel;

    /**
     * A005代事业部补贴
     */
    private BigDecimal a005DepartmentalSubsidy;

    /**
     * A006带薪休假
     */
    private BigDecimal a006PaidVacation;

    /**
     * A007返厂奖金
     */
    private BigDecimal a007ReturnFactoryBonus;

    /**
     * A008房租补贴
     */
    private BigDecimal a008RentalSubsidy;

    /**
     * A009工龄奖
     */
    private BigDecimal a009SeniorityBonus;

    /**
     * A011婚假及丧假补贴
     */
    private BigDecimal a011MarriageBereavementLeaveAllowance;

    /**
     * A012伙食补贴
     */
    private BigDecimal a012MealAllowance;

    /**
     * A013绩效考核奖
     */
    private BigDecimal a013PerformanceEvaluationAward;

    /**
     * A014技能津贴
     */
    private BigDecimal a014SkillAllowance;

    /**
     * A015加班工资
     */
    private BigDecimal a015OvertimePay;

    /**
     * A016满勤奖
     */
    private BigDecimal a016FullAttendanceBonus;

    /**
     * A017年终奖金
     */
    private BigDecimal a017YearEndBonus;

    /**
     * A018培训补贴
     */
    private BigDecimal a018TrainingSubsidy;

    /**
     * A019尾牙补贴
     */
    private BigDecimal a019TailToothSubsidy;

    /**
     * A020行政考核奖
     */
    private BigDecimal a020AdministrativeEvaluationAward;

    /**
     * A021学费补贴
     */
    private BigDecimal a021TuitionSubsidy;

    /**
     * A022招工奖励
     */
    private BigDecimal a022RecruitmentReward;

    /**
     * A023工艺补贴
     */
    private BigDecimal a023ProcessSubsidy;

    /**
     * A024出差补贴
     */
    private BigDecimal a024BusinessTripSubsidy;

    /**
     * B001补料责任落实
     */
    private BigDecimal b001MaterialResponsibility;

    /**
     * B002补领厂服成本
     */
    private BigDecimal b002UniformCost;

    /**
     * B003冲负数责任落实
     */
    private BigDecimal b003NegativeNumberResponsibility;

    /**
     * B004纯净水
     */
    private BigDecimal b004PurifiedWaterCost;

    /**
     * B005代扣社会保险
     */
    private BigDecimal b005SocialInsuranceWithheld;

    /**
     * B006代扣住房公积金
     */
    private BigDecimal b006HousingFundWithheld;

    /**
     * B007固定餐
     */
    private BigDecimal b007FixedMealCost;

    /**
     * B008绩效考核扣
     */
    private BigDecimal b008PerformanceEvaluationDeduction;

    /**
     * B009考勤考核
     */
    private BigDecimal b009AttendanceEvaluation;

    /**
     * B010扣预付工资
     */
    private BigDecimal b010AdvanceSalaryDeduction;

    /**
     * B011宿舍费
     */
    private BigDecimal b011DormitoryFee;

    /**
     * B012行政考核扣
     */
    private BigDecimal b012AdministrativeEvaluationDeduction;

    /**
     * B013原残责任落实
     */
    private BigDecimal b013DefectiveMaterialResponsibility;

    /**
     * 责任落实
     */
    private String accountabilityImplementation;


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

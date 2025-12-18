package com.cnatii.mom.common.report.dto.modify;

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
 * 财务工资表DTO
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
public class SalaryDetailModifyDto implements Serializable {

    private static final long serialVersionUID=1L;
    /**
    * 是否跳过自动填充数据（更新人，更新时间等）
    */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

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
     * 姓名工号组合字段
     * */
    private String workNoName;

    /**
     * 月份
     */
    private String month;

    /**
     * 标记类型
     */
    private String salaryType;

    /**
     * 部门
     */
    private String dept;

    /**
     * 月度标准
     */
    private BigDecimal monthlyStandard;

    /**
     * 缺勤扣薪
     */
    private BigDecimal absenteeismPayCut;

    /**
     * 计件工资
     */
    private BigDecimal pieceworkPay;

    /**
     * 保底补贴
     */
    private BigDecimal guaranteedMinimumSubsidy;

    /**
     * 产值抽成
     */
    private BigDecimal outputValueCommission;

    /**
     * 代事业部补贴
     */
    private BigDecimal departmentalSubsidy;

    /**
     * 工龄奖
     */
    private BigDecimal seniorityBonus;

    /**
     * 婚假及丧假补贴
     */
    private BigDecimal marriageBereavementLeaveAllowance;

    /**
     * 伙食补贴
     */
    private BigDecimal mealAllowance;

    /**
     * 绩效考核奖
     */
    private BigDecimal performanceEvaluationAward;

    /**
     * 技能津贴
     */
    private BigDecimal skillAllowance;

    /**
     * 满勤奖
     */
    private BigDecimal fullAttendanceBonus;

    /**
     * 代扣社会保险
     */
    private BigDecimal socialInsuranceWithheld;

    /**
     * 计件汇总
     */
    private BigDecimal pieceworkSummary;

    /**
     * ESG基本工资
     */
    private BigDecimal esgBaseSalary;

    /**
     * 带薪假工资
     */
    private BigDecimal paidLeaveSalary;

    /**
     * ESG加班工资
     */
    private BigDecimal esgOvertimePay;

    /**
     * 计件考核
     */
    private BigDecimal pieceworkAssessment;

    /**
     * 工资总额
     */
    private BigDecimal totalSalary;

    /**
     * 应发合计
     */
    private BigDecimal totalAmountDue;

    /**
     * 个税
     */
    private BigDecimal individualIncomeTax;

    /**
     * 宿舍费
     */
    private BigDecimal dormitoryFee;

    /**
     * 行政考核扣
     */
    private BigDecimal administrativeEvaluationDeduction;

    /**
     * 实发工资
     */
    private BigDecimal netSalary;

    /**
     * 银行账号
     */
    private String bankAccountNumber;

    /**
     * 签名
     */
    private String signature;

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

}

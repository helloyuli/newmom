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
 * 计时工资表DTO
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
public class HourlySalaryModifyDto implements Serializable {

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
     * 工号姓名组合字段
     */
    private String workNoName;

    /**
     * 部门全称
     */
    private String departmentFullName;

    /**
     * 职称
     */
    private String title;

    /**
     * 基本工资
     */
    private BigDecimal baseSalary;

    /**
     * 带薪假汇总工资
     */
    private BigDecimal paidLeaveTotalSalary;

    /**
     * 法定休班工资
     */
    private BigDecimal statutoryHolidaySalary;

    /**
     * 工作日加班工资
     */
    private BigDecimal weekdayOvertimeSalary;

    /**
     * 周末加班工资
     */
    private BigDecimal weekendOvertimeSalary;

    /**
     * 法定加班工资
     */
    private BigDecimal statutoryOvertimeSalary;

    /**
     * 合计
     */
    private BigDecimal totalSalary;

    /**
     * 病假
     */
    private BigDecimal sickLeave;

    /**
     * 工伤假
     */
    private BigDecimal workInjuryLeave;

    /**
     * 陪产假
     */
    private BigDecimal maternityLeave;

    /**
     * 丧假
     */
    private BigDecimal bereavementLeave;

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

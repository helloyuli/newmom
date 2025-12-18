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
 * 计时工资表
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
public class HourlySalary extends TenantEntity implements Serializable {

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


}

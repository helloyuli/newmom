package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 研发机构月工资表
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class AgencyMonthWages extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 用户ID
     */
    private String userId;


    /**
     * 员工名称
     */
    private String userName;


    /**
     * 员工工号
     */
    private String workNo;


    /**
     * 班组主键
     */
    private String deptId;

    /**
     * 班组Code
     */
    private String deptCode;


    /**
     * 班组名称
     */
    private String deptName;


    /**
     * 机构编码(字典表)
     */
    private String agencyCode;


    /**
     * 机构名称(字典表)
     */
    private String agencyName;


    /**
     * 月份
     */
    private String month;

    /**
     * 账单日期
     */
    private LocalDate billDate;

    /**
     * 评分
     */
    private BigDecimal rating;

    /**
     * 分值/元
     */
    private BigDecimal scorePerYuan;

    /**
     * 固定薪资
     */
    private BigDecimal fixedPay;


    /**
     * 计件薪资
     */
    private BigDecimal pieceRateSalary;


    /**
     * 加班时长
     */
    private BigDecimal overtimeHours;


    /**
     * 加班单价
     */
    private Integer overtimeUnitPrice;


    /**
     * 加班工资
     */
    private BigDecimal overtimePay;


    /**
     * 补贴
     */
    private BigDecimal subsidy;


    /**
     * 扣款
     */
    private BigDecimal deduction;


    /**
     * 最终工资
     */
    private BigDecimal finalSalary;


    /**
     * 备注
     */
    private String memo;

    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

    /**
     * 同步状态(0:待审核|1:已审核|99:已同步)
     */
    private Integer syncStatus;


}

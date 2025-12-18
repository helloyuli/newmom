package com.cnatii.mom.pdm.vo.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 研发机构月工资表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "研发机构月工资表导入VO")
public class ExportAgencyMonthWagesVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Excel(name = "账单日期")
    private LocalDate billDate;

    @Excel(name = "姓名")
    private String userName;

    @Excel(name = "工号")
    private String workNo;

    @Excel(name = "所属班组")
    private String deptName;

    @Excel(name = "职位")
    private String agencyName;

    @Excel(name = "评分")
    private BigDecimal rating;

    @Excel(name = "分值/元")
    private BigDecimal scorePerYuan;

    @Excel(name = "固定薪资")
    private BigDecimal fixedPay;

    @Excel(name = "计件工资")
    private BigDecimal pieceRateSalary;

    @Excel(name = "加班时间")
    private BigDecimal overtimeHours;

    @Excel(name = "加班单价")
    private Integer overtimeUnitPrice;

    @Excel(name = "加班工资")
    private BigDecimal overtimePay;

    @Excel(name = "补贴")
    private BigDecimal subsidy;

    @Excel(name = "扣款")
    private BigDecimal deduction;

    @Excel(name = "最终工资")
    private BigDecimal finalSalary;

    @Excel(name = "备注")
    private String memo;
}

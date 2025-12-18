package com.cnatii.mom.pdm.vo.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Schema(description = "研发机构月工资表导出VO")
public class EasyAgencyMonthWagesVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ExcelProperty(value = "员工姓名")
    private String userName;

    @ExcelProperty(value = "员工账号")
    private String workNo;

    @ExcelProperty(value = "所属班组")
    private String deptName;

    @ExcelProperty(value = "职位")
    private String agencyName;

    @ExcelProperty(value = "月份")
    private String month;

    @ExcelProperty(value = "评分")
    private BigDecimal rating;

    @ExcelProperty(value = "分值/元")
    private BigDecimal scorePerYuan;

    @ExcelProperty(value = "固定薪资")
    private BigDecimal fixedPay;

    @ExcelProperty(value = "计件工资")
    private BigDecimal pieceRateSalary;

    @ExcelProperty(value = "加班时间")
    private BigDecimal overtimeHours;

    @ExcelProperty(value = "加班单价")
    private Integer overtimeUnitPrice;

    @ExcelProperty(value = "加班工资")
    private BigDecimal overtimePay;

    @ExcelProperty(value = "补贴")
    private BigDecimal subsidy;

    @ExcelProperty(value = "扣款")
    private BigDecimal deduction;

    @ExcelProperty(value = "最终工资")
    private BigDecimal finalSalary;

    @ExcelProperty(value = "同步状态")
    private String syncStatusName;
//    private Integer syncStatus;

    @ExcelProperty(value = "备注")
    private String memo;
}

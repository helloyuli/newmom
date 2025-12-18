package com.cnatii.mom.report.vo.input.poi;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 固定薪及非福利性补贴VO
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@Data
@ExcelIgnoreUnannotated
public class EasyWelfareSubsidiesVo implements Serializable {

    @ExcelProperty(value = "月份", order = 10)
    private String month;

    @ExcelProperty(value = "项目", order = 20)
    private String project;

    @ExcelProperty(value = "金额", order = 30)
    private BigDecimal amountOfMoney;

    @Excel(name = "部门名称")
    private String deptName;

    @Excel(name = "固定薪")
    private BigDecimal fixedSalary;

    @Excel(name = "保底补贴")
    private BigDecimal guaranteeSubsidy;

    @Excel(name = "产值奖励")
    private BigDecimal productivityAward;

    @Excel(name = "计件考核")
    private BigDecimal esgBasicSalary;

    @Excel(name = "代事业部补贴")
    private BigDecimal assistantDeptSubsidy;

    @Excel(name = "绩效考核奖")
    private BigDecimal performanceAppraisalAward;

    @Excel(name = "技能津贴")
    private BigDecimal skillSubsidy;


}
